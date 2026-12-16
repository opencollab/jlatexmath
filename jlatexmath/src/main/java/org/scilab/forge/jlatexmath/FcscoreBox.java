/* FcscoreBox.java
 * =========================================================================
 * This file is part of the JLaTeXMath Library - http://forge.scilab.org/jlatexmath
 *
 * Copyright (C) 2013 DENIZET Calixte
 *
 * SPDX-License-Identifier: GPL-2.0-or-later WITH Classpath-exception-2.0 OR MIT
 *
 * This program is dual-licensed: you can redistribute it and/or modify it
 * under the terms of either
 *
 *   a) the GNU General Public License as published by the Free Software
 *      Foundation; either version 2 of the License, or (at your option)
 *      any later version, with the Classpath exception (see the LICENSE
 *      and COPYING files); or
 *
 *   b) the MIT License (see the LICENSE-MIT file).
 *
 * This program is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; see the license you have chosen for details.
 *
 */

package org.scilab.forge.jlatexmath;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;

/**
 * A box representing glue.
 */
public class FcscoreBox extends Box {

    private int N;
    private boolean strike;
    private float space;
    private float thickness;

    public FcscoreBox(int N, float h, float thickness, float space, boolean strike) {
        this.N = N;
        this.width = N * (thickness + space) + 2 * space;
        this.height = h;
        this.depth = 0;
        this.strike = strike;
        this.space = space;
        this.thickness = thickness;
    }

    public void draw(Graphics2D g2, float x, float y) {
        AffineTransform transf = g2.getTransform();
        Stroke oldStroke = g2.getStroke();

        final double sx = transf.getScaleX();
        final double sy = transf.getScaleY();
        double s = 1;
        if (sx == sy) {
            // There are rounding problems due to scale factor: lines could have different
            // spacing...
            // So the increment (space+thickness) is done in using integer.
            s = sx;
            AffineTransform t = (AffineTransform) transf.clone();
            t.scale(1 / sx, 1 / sy);
            g2.setTransform(t);
        }

        g2.setStroke(new BasicStroke((float) (s * thickness), BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER));
        float th = thickness / 2.f;
        final Line2D.Float line = new Line2D.Float();
        float xx = x + space;
        xx = (float) (xx * s + (space / 2.f) * s);
        final int inc = (int) Math.round((space + thickness) * s);

        for (int i = 0; i < N; i++) {
            line.setLine(xx + th * s, (y - height) * s, xx + th * s, y * s);
            g2.draw(line);
            xx += inc;
        }

        if (strike) {

            line.setLine((x + space) * s, (y - height / 2.f) * s, xx - s * space / 2, (y - height / 2.f) * s);
            g2.draw(line);
        }

        g2.setTransform(transf);
        g2.setStroke(oldStroke);
    }

    public int getLastFontId() {
        return TeXFont.NO_FONT;
    }
}
