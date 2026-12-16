/* JLaTeXMathObj.java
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

import org.apache.fop.fo.FONode;
import org.apache.fop.fo.XMLObj;

public class JLaTeXMathObj extends XMLObj {

    public static final String JLATEXMATH_NS = "http://forge.scilab.org/p/jlatexmath";
    public static final String MIME_TYPE = "image/latex";

    public JLaTeXMathObj(FONode parent) {
        super(parent);
    }

    public String getNamespaceURI() {
        return JLATEXMATH_NS;
    }

    public String getNormalNamespacePrefix() {
        return "latex";
    }
}
