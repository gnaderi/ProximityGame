package com.gnaderi.proximitygame.ui;

final class FieldGeometry {
    private final int fieldWidthMetres;
    private final int fieldHeightMetres;
    private final int pixelsPerMetre;
    private final int margin;

    private FieldGeometry(int fieldWidthMetres, int fieldHeightMetres, int pixelsPerMetre, int margin) {
        this.fieldWidthMetres = fieldWidthMetres;
        this.fieldHeightMetres = fieldHeightMetres;
        this.pixelsPerMetre = pixelsPerMetre;
        this.margin = margin;
    }

    static FieldGeometry oneMetreGrid(
            int fieldWidthMetres,
            int fieldHeightMetres,
            int pixelsPerMetre,
            int margin) {
        if (fieldWidthMetres <= 0 || fieldHeightMetres <= 0 || pixelsPerMetre <= 0 || margin < 0) {
            throw new IllegalArgumentException("Invalid field geometry");
        }
        return new FieldGeometry(fieldWidthMetres, fieldHeightMetres, pixelsPerMetre, margin);
    }

    int toPixelX(int xCoordinate) {
        return margin + xCoordinate * pixelsPerMetre + pixelsPerMetre / 2;
    }

    int toPixelY(int yCoordinate) {
        return margin + yCoordinate * pixelsPerMetre + pixelsPerMetre / 2;
    }

    int gridLineX(int metre) {
        return margin + metre * pixelsPerMetre;
    }

    int gridLineY(int metre) {
        return margin + metre * pixelsPerMetre;
    }

    int metresToPixels(double metres) {
        return Math.max(1, (int) Math.round(metres * pixelsPerMetre));
    }

    int getLeft() {
        return margin;
    }

    int getTop() {
        return margin;
    }

    int getPixelWidth() {
        return fieldWidthMetres * pixelsPerMetre;
    }

    int getPixelHeight() {
        return fieldHeightMetres * pixelsPerMetre;
    }

    int getPreferredWidth() {
        return getPixelWidth() + margin * 2;
    }

    int getPreferredHeight() {
        return getPixelHeight() + margin * 2;
    }

    int getFieldWidthMetres() {
        return fieldWidthMetres;
    }

    int getFieldHeightMetres() {
        return fieldHeightMetres;
    }

    int getPixelsPerMetre() {
        return pixelsPerMetre;
    }
}
