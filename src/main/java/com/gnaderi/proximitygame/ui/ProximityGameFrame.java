package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.IPlayable;
import com.gnaderi.proximitygame.game.Playground;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public final class ProximityGameFrame extends JFrame {
    private static final int FIELD_WIDTH = 100;
    private static final int FIELD_HEIGHT = 100;
    private static final int PLAYER_COUNT = 10;
    private static final int PRIVATE_ZONE = 2;

    private final GameBoardPanel boardPanel = new GameBoardPanel();
    private final PlayerTableModel playerTableModel = new PlayerTableModel();
    private final JButton startButton = new JButton("Start");
    private final JButton pauseButton = new JButton("Pause");
    private final JButton resetButton = new JButton("Reset");
    private final JLabel stateLabel = new JLabel("Ready");
    private final JLabel elapsedLabel = new JLabel("Time: 0s");
    private final Timer timer;

    private Playground playground;
    private GameSnapshot snapshot;

    public ProximityGameFrame() {
        super("Proximity Game");
        timer = new Timer(IPlayable.MOVE_TIME_INTERVAL_MILLIS, event -> advanceGame());
        timer.setCoalesce(true);

        setLayout(new BorderLayout(10, 10));
        add(createControlPanel(), BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        add(createPlayerPanel(), BorderLayout.EAST);

        startButton.addActionListener(event -> startGame());
        pauseButton.addActionListener(event -> pauseGame());
        resetButton.addActionListener(event -> resetGame());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                timer.stop();
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        resetGame();
        pack();
        setMinimumSize(new Dimension(900, 680));
        setLocationRelativeTo(null);
    }

    private JPanel createControlPanel() {
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));
        controls.add(startButton);
        controls.add(pauseButton);
        controls.add(resetButton);
        controls.add(new JLabel("   "));
        controls.add(stateLabel);
        controls.add(new JLabel("   "));
        controls.add(elapsedLabel);
        return controls;
    }

    private JPanel createPlayerPanel() {
        JTable table = new JTable(playerTableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);

        JLabel heading = new JLabel("Players");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 16f));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(330, 600));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 8));
        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void startGame() {
        if (snapshot.hasWinner()) {
            return;
        }
        timer.start();
        stateLabel.setText("Running");
        updateButtons();
    }

    private void pauseGame() {
        timer.stop();
        stateLabel.setText("Paused");
        updateButtons();
    }

    private void resetGame() {
        timer.stop();
        playground = new Playground(FIELD_WIDTH, FIELD_HEIGHT, PLAYER_COUNT, PRIVATE_ZONE);
        snapshot = playground.getSnapshot();
        stateLabel.setText("Ready");
        updateView();
    }

    private void advanceGame() {
        snapshot = playground.tick();
        if (snapshot.hasWinner()) {
            timer.stop();
            stateLabel.setText("Winner: Player " + snapshot.getWinnerId());
        }
        updateView();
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
    }
}
