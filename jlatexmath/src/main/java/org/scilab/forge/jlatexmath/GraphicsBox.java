/* GraphicsBox.java
 * =========================================================================
 * This file is part of the JLaTeXMath Library - http://forge.scilab.org/jlatexmath
 *
 * Copyright (C) 2009 DENIZET Calixte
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

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

/**
 * A box representing a box containing a graphics.
 */
public class GraphicsBox extends Box {

    public final static int BILINEAR = 0;
    public final static int NEAREST_NEIGHBOR = 1;
    public final static int BICUBIC = 2;

    private BufferedImage image;
    private float scl;
    private Object interp;

    public GraphicsBox(BufferedImage image, float width, float height, float size, int interpolation) {
        this.image = image;
        this.width = width;
        this.height = height;
        this.scl = 1 / size;
        depth = 0;
        shift = 0;
        switch (interpolation) {
        case BILINEAR :
            interp = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
            break;
        case NEAREST_NEIGHBOR :
            interp = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
            break;
        case BICUBIC :
            interp = RenderingHints.VALUE_INTERPOLATION_BICUBIC;
            break;
        default :
            interp = null;
        }
    }

    public void draw(Graphics2D g2, float x, float y) {
        AffineTransform oldAt = g2.getTransform();
        Object oldKey = null;
        if (interp != null) {
            oldKey = g2.getRenderingHint(RenderingHints.KEY_INTERPOLATION);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, interp);
        }
        g2.translate(x, y - height);
        g2.scale(scl, scl);
        g2.drawImage(image, 0, 0, null);
        g2.setTransform(oldAt);
        if (oldKey != null) {
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, oldKey);
        }
    }

    public int getLastFontId() {
        return 0;
    }
}
