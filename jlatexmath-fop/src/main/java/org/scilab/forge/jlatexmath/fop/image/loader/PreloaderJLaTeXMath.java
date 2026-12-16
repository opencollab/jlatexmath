/* PreloaderJLaTeXMath.java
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

import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;

import org.apache.xmlgraphics.image.loader.ImageContext;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageSize;
import org.apache.xmlgraphics.image.loader.impl.AbstractImagePreloader;
import org.scilab.forge.jlatexmath.TeXIcon;
import org.scilab.forge.jlatexmath.fop.JLaTeXMathElement;
import org.scilab.forge.jlatexmath.fop.JLaTeXMathObj;
import org.scilab.forge.jlatexmath.fop.image.ImageJLaTeXMath;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Preloader
 * @author Calixte DENIZET
 */
public class PreloaderJLaTeXMath extends AbstractImagePreloader {

    public PreloaderJLaTeXMath() { }

    /** {@inheritDoc} */
    public ImageInfo preloadImage(String uri, Source src, ImageContext context) {
        Document doc;
        Element e;
        if (src instanceof DOMSource) {
            doc = (Document) ((DOMSource) src).getNode();
            e = doc.getDocumentElement();
        } else {
            return null;
        }

        if (!"latex".equals(e.getTagName())) {
            return null;
        }

        ImageInfo info = new ImageInfo(uri, JLaTeXMathObj.MIME_TYPE);
        ImageSize size = new ImageSize();

        float s = Float.parseFloat(e.getAttribute("size"));
        Color fg = new Color(Integer.parseInt(e.getAttribute("fg")));
        TeXIcon icon = JLaTeXMathElement.calculate(doc, s);
        icon.setForeground(fg);

        size.setSizeInMillipoints((int) (icon.getTrueIconWidth() * 1000), (int) (icon.getTrueIconHeight() * 1000));
        size.setBaselinePositionFromBottom((int) (icon.getTrueIconDepth() * 1000));
        size.setResolution(context.getSourceResolution());
        size.calcPixelsFromSize();
        info.setSize(size);

        ImageJLaTeXMath jlmImage = new ImageJLaTeXMath(info, icon);
        info.getCustomObjects().put(ImageInfo.ORIGINAL_IMAGE, jlmImage);

        return info;
    }
}
