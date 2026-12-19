/* URLAlphabetRegistration.java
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

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;

public class URLAlphabetRegistration implements AlphabetRegistration {

    private URL url;
    private String language;
    private AlphabetRegistration pack = null;
    private Character.UnicodeBlock[] blocks;

    private URLAlphabetRegistration(URL url, String language, Character.UnicodeBlock[] blocks) {
        this.url = url;
        this.language = language;
        this.blocks = blocks;
    }

    public static void register(URL url, String language, Character.UnicodeBlock[] blocks) {
        DefaultTeXFont.registerAlphabet(new URLAlphabetRegistration(url, language, blocks));
    }

    public Character.UnicodeBlock[] getUnicodeBlock() {
        return blocks;
    }

    public Object getPackage() throws AlphabetRegistrationException {
        URL urls[] = {url};
        language = language.toLowerCase(Locale.ROOT);
        String name = "org.scilab.forge.jlatexmath." + language
                      + "." + Character.toString(Character.toUpperCase(language.charAt(0)))
                      + language.substring(1, language.length()) + "Registration";

        try {
            // kept open: the alphabet loads its fonts through it later
            ClassLoader loader = new URLClassLoader(urls); // NOPMD - CloseResource
            pack = (AlphabetRegistration) Class.forName(name, true, loader).newInstance();
        } catch (ClassNotFoundException e) {
            throw new AlphabetRegistrationException("Class at " + url + " cannot be got.", e);
        } catch (Exception e) {
            throw new AlphabetRegistrationException("Problem in loading the class at " + url + " :\n" + e.getMessage(), e);
        }
        return pack;
    }

    public String getTeXFontFileName() {
        return pack.getTeXFontFileName();
    }
}
