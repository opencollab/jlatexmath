/* Example5.java
 * =========================================================================
 * This file is part of the JLaTeXMath Library - http://jlatexmath.sourceforge.net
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
package org.scilab.forge.jlatexmath.examples.export;

import java.io.IOException;

/**
 * A class to test LaTeX rendering.
 **/
public class Example5 {
    public static void main(String[] args) {

        String latex = "\\begin{array}{|c|l|||r|c|}";
        latex += "\\hline";
        latex += "\\text{Matrix}&\\multicolumn{2}{|c|}{\\text{Multicolumns}}&\\text{Font sizes commands}\\cr";
        latex += "\\hline";
        latex += "\\begin{pmatrix}\\alpha_{11}&\\cdots&\\alpha_{1n}\\cr\\hdotsfor{3}\\cr\\alpha_{n1}&\\cdots&\\alpha_{nn}\\end{pmatrix}&\\Large \\text{Large Right}&\\small \\text{small Left}&\\tiny \\text{tiny Tiny}\\cr";
        latex += "\\hline";
        latex += "\\multicolumn{4}{|c|}{\\Huge \\text{Huge Multicolumns}}\\cr";
        latex += "\\hline";
        latex += "\\end{array}";

        try {
            Convert.toSVG(latex, "Example5.svg", false);
            Convert.toSVG(latex, "Example5_shaped.svg", true);
            Convert.SVGTo("Example5.svg", "Example5.pdf", Convert.PDF);
            Convert.SVGTo("Example5_shaped.svg", "Example5_shaped.pdf", Convert.PDF);
            Convert.SVGTo("Example5.svg", "Example5.ps", Convert.PS);
            Convert.SVGTo("Example5.svg", "Example5.eps", Convert.EPS);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
