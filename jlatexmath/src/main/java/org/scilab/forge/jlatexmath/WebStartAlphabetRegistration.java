/* WebStartAlphabetRegistration.java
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

import org.scilab.forge.jlatexmath.cyrillic.CyrillicRegistration;
import org.scilab.forge.jlatexmath.greek.GreekRegistration;

public class WebStartAlphabetRegistration implements AlphabetRegistration {

    private Character.UnicodeBlock[] blocks;
    private AlphabetRegistration reg;

    private WebStartAlphabetRegistration(Character.UnicodeBlock[] blocks) {
        this.blocks = blocks;
    }

    public static void register(Character.UnicodeBlock[] blocks) {
        DefaultTeXFont.registerAlphabet(new WebStartAlphabetRegistration(blocks));
    }

    public Character.UnicodeBlock[] getUnicodeBlock() {
        return blocks;
    }

    public Object getPackage() throws AlphabetRegistrationException {
        if (blocks == JLM_GREEK) {
            reg = new GreekRegistration();
        } else if (blocks == JLM_CYRILLIC) {
            reg = new CyrillicRegistration();
        } else {
            throw new AlphabetRegistrationException("Invalid Unicode Block");
        }
        return reg;
    }

    public String getTeXFontFileName() {
        return reg.getTeXFontFileName();
    }
}
