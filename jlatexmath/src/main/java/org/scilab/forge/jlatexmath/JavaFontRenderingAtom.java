/* ScaleAtom.java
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

import java.awt.Font;

/**
 * The string rendering is made in using Java Graphics2D.drawString.
 */
public class JavaFontRenderingAtom extends Atom {

    private String str;
    private int type;
    private TeXFormula.FontInfos fontInfos;

    public JavaFontRenderingAtom(String str, int type) {
        this.str = str;
        this.type = type;
    }

    public JavaFontRenderingAtom(String str, TeXFormula.FontInfos fontInfos) {
        this(str, 0);
        this.fontInfos = fontInfos;
    }

    public Box createBox(TeXEnvironment env) {
        if (fontInfos == null) {
            return new JavaFontRenderingBox(str, type, DefaultTeXFont.getSizeFactor(env.getStyle()));
        } else {
            DefaultTeXFont dtf = (DefaultTeXFont) env.getTeXFont();
            int type = dtf.isIt ? Font.ITALIC : Font.PLAIN;
            type = type | (dtf.isBold ? Font.BOLD : 0);
            boolean kerning = dtf.isRoman;
            Font font;
            if (dtf.isSs) {
                if (fontInfos.sansserif == null) {
                    font = new Font(fontInfos.serif, Font.PLAIN, 10);
                } else {
                    font = new Font(fontInfos.sansserif, Font.PLAIN, 10);
                }
            } else {
                if (fontInfos.serif == null) {
                    font = new Font(fontInfos.sansserif, Font.PLAIN, 10);
                } else {
                    font = new Font(fontInfos.serif, Font.PLAIN, 10);
                }
            }
            return new JavaFontRenderingBox(str, type, DefaultTeXFont.getSizeFactor(env.getStyle()), font, kerning);
        }
    }
}
