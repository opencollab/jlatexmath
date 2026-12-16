/* Graphics2DImagePainterJLaTeXMath.java
 * =========================================================================
 * This file is part of the JLaTeXMath Library - http://forge.scilab.org/jlatexmath
 *
 * Copyright (C) 2010 DENIZET Calixte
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

/* This file is largely inspired by files wrote by Jeremias Maerki,
 * for the fop plugin of barcode4j available at
 * http://barcode4j.sourceforge.net/
 */

package org.scilab.forge.jlatexmath.fop.image.loader;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import org.apache.xmlgraphics.java2d.Graphics2DImagePainter;
import org.scilab.forge.jlatexmath.TeXIcon;
import org.scilab.forge.jlatexmath.fop.JLaTeXMathElement;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * @author Calixte DENIZET
 */
public class Graphics2DImagePainterJLaTeXMath implements Graphics2DImagePainter {

    private Dimension dim;
    private TeXIcon icon;

    public Graphics2DImagePainterJLaTeXMath(Document doc) {
        Element e = doc.getDocumentElement();
        float size = Float.parseFloat(e.getAttribute("size"));
        Color fg = new Color(Integer.parseInt(e.getAttribute("fg")));
        icon = JLaTeXMathElement.calculate(doc, size);
        icon.setForeground(fg);
        dim = new Dimension((int) (icon.getTrueIconWidth() * 1000), (int) (icon.getTrueIconHeight() * 1000));
    }

    public Graphics2DImagePainterJLaTeXMath(TeXIcon icon) {
        this.icon = icon;
        dim = new Dimension((int) (icon.getTrueIconWidth() * 1000), (int) (icon.getTrueIconHeight() * 1000));
    }

    public int getDepth() {
        return (int) (icon.getTrueIconDepth() * 1000);
    }

    public Dimension getImageSize() {
        return dim;
    }

    public void paint(Graphics2D g2d, Rectangle2D rect2d) {
        g2d.scale(rect2d.getWidth() / dim.width * 1000, rect2d.getHeight() / dim.height * 1000);
        icon.paintIcon(null, g2d, (int) rect2d.getX(), (int) rect2d.getY());
    }
}
