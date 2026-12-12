package com.gnaderi.proximitygame.ui;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FieldGeometryTest {

    @Test
    public void createsOneSixPixelCellForEverySquareMetre() {
        FieldGeometry geometry = FieldGeometry.oneMetreGrid(100, 100, 6, 35);

        assertEquals(600, geometry.getPixelWidth());
        assertEquals(600, geometry.getPixelHeight());
        assertEquals(670, geometry.getPreferredWidth());
        assertEquals(670, geometry.getPreferredHeight());
        assertEquals(6, geometry.toPixelX(10) - geometry.toPixelX(9));
        assertEquals(6, geometry.toPixelY(10) - geometry.toPixelY(9));
    }

    @Test
    public void preservesConfiguredRectangularFieldDimensions() {
        FieldGeometry geometry = FieldGeometry.oneMetreGrid(200, 120, 6, 35);

        assertEquals(1200, geometry.getPixelWidth());
        assertEquals(720, geometry.getPixelHeight());
        assertEquals(1235, geometry.gridLineX(200));
        assertEquals(755, geometry.gridLineY(120));
    }
}
