/* JLaTeXMathXMLHandler.java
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

package org.scilab.forge.jlatexmath.fop;

import org.apache.fop.render.Graphics2DAdapter;
import org.apache.fop.render.Renderer;
import org.apache.fop.render.RendererContext;
import org.apache.fop.render.XMLHandler;
import org.scilab.forge.jlatexmath.fop.image.loader.Graphics2DImagePainterJLaTeXMath;
import org.w3c.dom.Document;

/**
 * XMLHandler which draws LaTeX through a fop G2DAdapter.
 */
public class JLaTeXMathXMLHandler implements XMLHandler {

    public JLaTeXMathXMLHandler() { }

    public void handleXML(RendererContext context, Document document, String ns) throws Exception {
        Graphics2DAdapter g2dAdapter = context.getRenderer().getGraphics2DAdapter();

        if (g2dAdapter != null) {
            g2dAdapter.paintImage(new Graphics2DImagePainterJLaTeXMath(document), context,
                                  ((Integer) context.getProperty("xpos")).intValue(),
                                  ((Integer) context.getProperty("ypos")).intValue(),
                                  ((Integer) context.getProperty("width")).intValue(),
                                  ((Integer) context.getProperty("height")).intValue());
        }
    }

    public boolean supportsRenderer(Renderer renderer) {
        return renderer.getGraphics2DAdapter() != null;
    }

    public String getMimeType() {
        return JLaTeXMathObj.MIME_TYPE;
    }

    public String getNamespace() {
        return JLaTeXMathObj.JLATEXMATH_NS;
    }
}
