package com.gnaderi.proximitygame.ui;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class FieldGeometryTest {

    @Test
    public void fitsCompleteSquareFieldWithSquareCells() {
        FieldGeometry geometry = FieldGeometry.fit(800, 600, 100, 100, 35);

        assertEquals(530, geometry.getPixelWidth());
        assertEquals(530, geometry.getPixelHeight());
        assertEquals(5.3d, geometry.getPixelsPerMetre(), 0.0001d);
        assertEquals(
                geometry.gridLineX(10) - geometry.gridLineX(0),
                geometry.gridLineY(10) - geometry.gridLineY(0));
    }

    @Test
    public void expandsCellsWhenAvailableWindowSpaceGrows() {
        FieldGeometry smaller = FieldGeometry.fit(800, 600, 100, 100, 35);
        FieldGeometry larger = FieldGeometry.fit(1200, 1000, 100, 100, 35);

        assertTrue(larger.getPixelsPerMetre() > smaller.getPixelsPerMetre());
        assertEquals(930, larger.getPixelWidth());
        assertEquals(930, larger.getPixelHeight());
    }

    @Test
    public void preservesRectangularFieldAspectRatio() {
        FieldGeometry geometry = FieldGeometry.fit(800, 600, 200, 100, 35);

        assertEquals(730, geometry.getPixelWidth());
        assertEquals(365, geometry.getPixelHeight());
        assertEquals(2d, geometry.getPixelWidth() / (double) geometry.getPixelHeight(), 0.0001d);
    }
}
