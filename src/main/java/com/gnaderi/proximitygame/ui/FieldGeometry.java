package com.gnaderi.proximitygame.ui;

final class FieldGeometry {
    private final int fieldWidthMetres;
    private final int fieldHeightMetres;
    private final int left;
    private final int top;
    private final int pixelWidth;
    private final int pixelHeight;
    private final double pixelsPerMetre;

    private FieldGeometry(
            int fieldWidthMetres,
            int fieldHeightMetres,
            int left,
            int top,
            int pixelWidth,
            int pixelHeight,
            double pixelsPerMetre) {
        this.fieldWidthMetres = fieldWidthMetres;
        this.fieldHeightMetres = fieldHeightMetres;
        this.left = left;
        this.top = top;
        this.pixelWidth = pixelWidth;
        this.pixelHeight = pixelHeight;
        this.pixelsPerMetre = pixelsPerMetre;
    }

    static FieldGeometry fit(
            int panelWidth,
            int panelHeight,
            int fieldWidthMetres,
            int fieldHeightMetres,
            int margin) {
        if (panelWidth <= 0
                || panelHeight <= 0
                || fieldWidthMetres <= 0
                || fieldHeightMetres <= 0
                || margin < 0) {
            throw new IllegalArgumentException("Invalid field geometry");
        }

        int availableWidth = Math.max(1, panelWidth - margin * 2);
        int availableHeight = Math.max(1, panelHeight - margin * 2);
        double scale = Math.min(
                availableWidth / (double) fieldWidthMetres,
                availableHeight / (double) fieldHeightMetres);
        int pixelWidth = Math.max(1, (int) Math.round(fieldWidthMetres * scale));
        int pixelHeight = Math.max(1, (int) Math.round(fieldHeightMetres * scale));
        int left = (panelWidth - pixelWidth) / 2;
        int top = (panelHeight - pixelHeight) / 2;

        return new FieldGeometry(
                fieldWidthMetres,
                fieldHeightMetres,
                left,
                top,
                pixelWidth,
                pixelHeight,
                scale);
    }

    int toPixelX(int xCoordinate) {
        return left + (int) Math.round((xCoordinate + 0.5d) * pixelsPerMetre);
    }

    int toPixelY(int yCoordinate) {
        return top + (int) Math.round((yCoordinate + 0.5d) * pixelsPerMetre);
    }

    int gridLineX(int metre) {
        return left + (int) Math.round(metre * pixelsPerMetre);
    }

    int gridLineY(int metre) {
        return top + (int) Math.round(metre * pixelsPerMetre);
    }

    int metresToPixels(double metres) {
        return Math.max(1, (int) Math.round(metres * pixelsPerMetre));
    }

    int getLeft() {
        return left;
    }

    int getTop() {
        return top;
    }

    int getPixelWidth() {
        return pixelWidth;
    }

    int getPixelHeight() {
        return pixelHeight;
    }

    int getFieldWidthMetres() {
        return fieldWidthMetres;
    }

    int getFieldHeightMetres() {
        return fieldHeightMetres;
    }

    double getPixelsPerMetre() {
        return pixelsPerMetre;
    }
}
