/* FcscoreAtom.java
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

/**
 * An atom with representing an L with a caron.
 */
public class FcscoreAtom extends Atom {

    private int N;

    public FcscoreAtom(int N) {
        this.N = N;
    }

    public int getLeftType() {
        return TeXConstants.TYPE_ORDINARY;
    }

    public int getRightType() {
        return TeXConstants.TYPE_ORDINARY;
    }

    public Box createBox(TeXEnvironment env) {
        final float factor = 12 * SpaceAtom.getFactor(TeXConstants.UNIT_MU, env);

        return new FcscoreBox(N == 5 ? 4 : N, factor * 1f, factor * 0.07f, factor * 0.125f, N == 5);
    }
}
