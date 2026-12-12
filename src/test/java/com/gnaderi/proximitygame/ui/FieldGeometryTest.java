package com.gnaderi.proximitygame.ui;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FieldGeometryTest {

    @Test
    public void preservesSquareFieldAspectRatioInsideRectangularPanel() {
        FieldGeometry geometry = FieldGeometry.fit(800, 600, 100, 100, 35);

        assertEquals(530, geometry.getPixelWidth());
        assertEquals(530, geometry.getPixelHeight());
        assertEquals(5.3d, geometry.getPixelsPerMetre(), 0.0001d);
    }

    @Test
    public void usesSamePixelScaleForHorizontalAndVerticalDistance() {
        FieldGeometry geometry = FieldGeometry.fit(800, 600, 200, 100, 35);

        int horizontalTenMetres = geometry.toPixelX(10) - geometry.toPixelX(0);
        int verticalTenMetres = geometry.toPixelY(10) - geometry.toPixelY(0);

        assertEquals(horizontalTenMetres, verticalTenMetres);
        assertEquals(730, geometry.getPixelWidth());
        assertEquals(365, geometry.getPixelHeight());
    }
}
