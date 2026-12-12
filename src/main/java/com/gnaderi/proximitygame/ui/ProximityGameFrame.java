package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.PlayerStatus;
import com.gnaderi.proximitygame.game.Playground;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Point;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public final class ProximityGameFrame extends JFrame {
    private final GameBoardPanel boardPanel = new GameBoardPanel();
    private final JPanel boardContainer = new JPanel(new GridBagLayout());
    private final JScrollPane boardScrollPane = new JScrollPane(boardContainer);
    private final PlayerTableModel playerTableModel = new PlayerTableModel();
    private final JTable playerTable = new JTable(playerTableModel);
    private final JButton startButton = new JButton("Start");
    private final JButton pauseButton = new JButton("Pause");
    private final JButton resetButton = new JButton("Reset");
    private final JButton newGameButton = new JButton("New Game...");
    private final JComboBox<GameSpeed> speedSelector = new JComboBox<GameSpeed>(GameSpeed.values());
    private final JLabel stateLabel = new JLabel("Ready");
    private final JLabel elapsedLabel = new JLabel("Time: 0s");
    private final JTextArea eventLog = new JTextArea(9, 30);
    private final Timer timer;

    private GameConfiguration configuration = GameConfiguration.defaultConfiguration();
    private Playground playground;
    private GameSnapshot snapshot;

    public ProximityGameFrame() {
        super("Proximity Game");
        speedSelector.setSelectedItem(GameSpeed.TEN_TIMES);
        timer = new Timer(selectedSpeed().getTimerDelayMillis(), event -> advanceGame());
        timer.setCoalesce(true);

        boardContainer.setBackground(boardPanel.getBackground());
        boardContainer.add(boardPanel);
        boardScrollPane.getViewport().setBackground(boardPanel.getBackground());
        boardScrollPane.getHorizontalScrollBar().setUnitIncrement(GameBoardPanel.PIXELS_PER_METRE * 3);
        boardScrollPane.getVerticalScrollBar().setUnitIncrement(GameBoardPanel.PIXELS_PER_METRE * 3);

        setLayout(new BorderLayout(10, 10));
        add(createControlPanel(), BorderLayout.NORTH);
        add(boardScrollPane, BorderLayout.CENTER);
        add(createPlayerPanel(), BorderLayout.EAST);

        startButton.addActionListener(event -> startGame());
        pauseButton.addActionListener(event -> pauseGame());
        resetButton.addActionListener(event -> resetGame());
        newGameButton.addActionListener(event -> configureNewGame());
        speedSelector.addActionListener(event -> changeSpeed());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                timer.stop();
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        resetGame();
        pack();
        setMinimumSize(new Dimension(1000, 720));
        setLocationRelativeTo(null);
    }

    private JPanel createControlPanel() {
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));
        controls.add(startButton);
        controls.add(pauseButton);
        controls.add(resetButton);
        controls.add(newGameButton);
        controls.add(new JLabel("   Speed:"));
        controls.add(speedSelector);
        controls.add(new JLabel("   "));
        controls.add(stateLabel);
        controls.add(new JLabel("   "));
        controls.add(elapsedLabel);
        return controls;
    }

    private JPanel createPlayerPanel() {
        playerTable.setFillsViewportHeight(true);
        playerTable.setRowHeight(24);
        playerTable.setRowSelectionAllowed(false);
        playerTable.getTableHeader().setReorderingAllowed(false);

        JLabel heading = new JLabel("Players");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 16f));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane tableScrollPane = new JScrollPane(playerTable);
        tableScrollPane.setPreferredSize(new Dimension(340, 360));

        eventLog.setEditable(false);
        eventLog.setLineWrap(true);
        eventLog.setWrapStyleWord(true);
        JScrollPane eventScrollPane = new JScrollPane(eventLog);
        eventScrollPane.setPreferredSize(new Dimension(340, 190));
        eventScrollPane.setBorder(BorderFactory.createTitledBorder("Game events"));

        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 8));
        panel.add(heading, BorderLayout.NORTH);
        panel.add(tableScrollPane, BorderLayout.CENTER);
        panel.add(eventScrollPane, BorderLayout.SOUTH);
        return panel;
    }

    private void startGame() {
        if (snapshot.hasWinner()) {
            return;
        }
        timer.start();
        stateLabel.setText("Running at " + selectedSpeed());
        appendEvent(snapshot.getElapsedSeconds() == 0 ? "Game started." : "Game resumed.");
        updateButtons();
    }

    private void pauseGame() {
        timer.stop();
        stateLabel.setText("Paused");
        appendEvent("Game paused.");
        updateButtons();
    }

    private void resetGame() {
        timer.stop();
        playground = new Playground(
                configuration.getWidth(),
                configuration.getHeight(),
                configuration.getPlayerCount(),
                configuration.getPrivateZone());
        snapshot = playground.getSnapshot();
        stateLabel.setText("Ready");
        eventLog.setText("");
        appendEvent(
                "New " + configuration.getWidth() + "m x " + configuration.getHeight()
                        + "m game with " + configuration.getPlayerCount()
                        + " players and a " + configuration.getPrivateZone()
                        + "m proximity radius ready at " + selectedSpeed() + ".");
        updateView();
        boardScrollPane.getViewport().setViewPosition(new Point(0, 0));
    }

    private void configureNewGame() {
        boolean wasRunning = timer.isRunning();
        String previousState = stateLabel.getText();
        timer.stop();

        GameConfiguration newConfiguration = GameConfigurationDialog.showDialog(this, configuration);
        if (newConfiguration != null) {
            configuration = newConfiguration;
            resetGame();
            return;
        }

        if (wasRunning) {
            timer.start();
        }
        stateLabel.setText(previousState);
        updateButtons();
    }

    private void changeSpeed() {
        int delay = selectedSpeed().getTimerDelayMillis();
        timer.setDelay(delay);
        timer.setInitialDelay(delay);
        if (timer.isRunning()) {
            stateLabel.setText("Running at " + selectedSpeed());
            appendEvent("Speed changed to " + selectedSpeed() + ".");
        }
    }

    private void advanceGame() {
        GameSnapshot previousSnapshot = snapshot;
        snapshot = playground.tick();
        appendGameEvents(previousSnapshot, snapshot);
        if (snapshot.hasWinner()) {
            timer.stop();
            stateLabel.setText("Winner: Player " + snapshot.getWinnerId());
        }
        updateView();
    }

    private void appendGameEvents(GameSnapshot previousSnapshot, GameSnapshot currentSnapshot) {
        for (PlayerSnapshot currentPlayer : currentSnapshot.getPlayers()) {
            PlayerSnapshot previousPlayer = previousSnapshot.getPlayers().get(currentPlayer.getId());

            if (currentPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getYellowCards() > previousPlayer.getYellowCards()) {
                appendTimedEvent(currentSnapshot, "Player " + currentPlayer.getId() + " received a yellow card.");
            }

            if (previousPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getStatus() == PlayerStatus.TEMPORARILY_EJECTED) {
                appendTimedEvent(
                        currentSnapshot,
                        "Player " + currentPlayer.getId()
                                + " received a second yellow card and waits outside for 10s.");
            } else if (previousPlayer.getStatus() == PlayerStatus.TEMPORARILY_EJECTED
                    && currentPlayer.getStatus() == PlayerStatus.ACTIVE) {
                appendTimedEvent(currentSnapshot, "Player " + currentPlayer.getId() + " returned to the field.");
            } else if (previousPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getStatus() == PlayerStatus.PERMANENTLY_EJECTED) {
                appendTimedEvent(
                        currentSnapshot,
                        "Player " + currentPlayer.getId() + " received a second yellow card and was ejected.");
            }
        }

        if (!previousSnapshot.hasWinner() && currentSnapshot.hasWinner()) {
            appendTimedEvent(currentSnapshot, "Player " + currentSnapshot.getWinnerId() + " won the game.");
        }
    }

    private void appendTimedEvent(GameSnapshot gameSnapshot, String message) {
        appendEvent("[" + gameSnapshot.getElapsedSeconds() + "s] " + message);
    }

    private void appendEvent(String message) {
        eventLog.append(message + System.lineSeparator());
        eventLog.setCaretPosition(eventLog.getDocument().getLength());
    }

    private GameSpeed selectedSpeed() {
        return (GameSpeed) speedSelector.getSelectedItem();
    }

    private void updateView() {
        boardPanel.setSnapshot(snapshot);
        playerTableModel.setSnapshot(snapshot);
        elapsedLabel.setText("Time: " + snapshot.getElapsedSeconds() + "s");
        updateButtons();
    }

    private void updateButtons() {
        boolean running = timer.isRunning();
        boolean finished = snapshot != null && snapshot.hasWinner();
        startButton.setEnabled(!running && !finished);
        pauseButton.setEnabled(running);
        resetButton.setEnabled(true);
        newGameButton.setEnabled(true);
        speedSelector.setEnabled(!finished);
    }
}
