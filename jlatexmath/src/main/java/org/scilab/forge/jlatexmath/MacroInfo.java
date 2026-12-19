/* MacroInfo.java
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

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

public class MacroInfo {

    public static HashMap<String, MacroInfo> Commands = new HashMap<String, MacroInfo>(300);
    public static HashMap<String, Object> Packages = new HashMap<String, Object>();

    public Object pack;
    public Method macro;
    public int nbArgs;
    public boolean hasOptions = false;
    public int posOpts;

    public MacroInfo(Object pack, Method macro, int nbArgs) {
        this.pack = pack;
        this.macro = macro;
        this.nbArgs = nbArgs;
    }

    public MacroInfo(Object pack, Method macro, int nbArgs, int posOpts) {
        this(pack, macro, nbArgs);
        this.hasOptions = true;
        this.posOpts = posOpts;
    }

    public MacroInfo(int nbArgs, int posOpts) {
        this(null, (Method) null, nbArgs);
        this.hasOptions = true;
        this.posOpts = posOpts;
    }

    public MacroInfo(int nbArgs) {
        this(null, (Method) null, nbArgs);
    }

    public MacroInfo(String className, String methodName, float nbArgs) {
        int nba = (int) nbArgs;
        Class<?>[] args = new Class<?>[] {TeXParser.class, String[].class};

        try {
            Object pack = Packages.get(className);
            if (pack == null) {
                Class<?> cl = Class.forName(className);
                pack = cl.getConstructor(new Class[0]).newInstance(new Object[0]);
                Packages.put(className, pack);
            }
            this.pack = pack;
            this.macro = pack.getClass().getDeclaredMethod(methodName, args);
            this.nbArgs = nba;
        } catch (Exception e) {
            System.err.println("Cannot load package " + className + ":");
            System.err.println(e.toString());
        }
    }

    public MacroInfo(String className, String methodName, float nbArgs, float posOpts) {
        int nba = (int) nbArgs;
        Class<?>[] args = new Class<?>[] {TeXParser.class, String[].class};

        try {
            Object pack = Packages.get(className);
            if (pack == null) {
                Class<?> cl = Class.forName(className);
                pack = cl.getConstructor(new Class[0]).newInstance(new Object[0]);
                Packages.put(className, pack);
            }
            this.pack = pack;
            this.macro = pack.getClass().getDeclaredMethod(methodName, args);
            this.nbArgs = nba;
            this.hasOptions = true;
            this.posOpts = (int) posOpts;
        } catch (Exception e) {
            System.err.println("Cannot load package " + className + ":");
            System.err.println(e.toString());
        }
    }

    public Object invoke(final TeXParser tp, final String[] args) throws ParseException {
        Object[] argsMethod = {(Object) tp, (Object) args};
        try {
            return macro.invoke(pack, argsMethod);
        } catch (IllegalAccessException e) {
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + ":" + tp.getCol() + "\n", e);
        } catch (IllegalArgumentException e) {
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + ":" + tp.getCol() + "\n", e);
        } catch (InvocationTargetException e) {
            Throwable th = e.getCause();
            throw new ParseException("Problem with command " + args[0] + " at position " + tp.getLine() + ":" + tp.getCol() + "\n" + th.getMessage(), th);
        }
    }
}
