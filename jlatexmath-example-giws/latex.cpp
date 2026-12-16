/*
 * JLaTeXMath ( http://forge.scilab.org/jlatexmath ) - This file is part of JLaTeXMath
 *
 * Copyright (C) 2012 - Calixte DENIZET & Sylvestre LEDRU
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

#include "LaTeXGenerator.hxx"
#include <jni.h>

JavaVM* create_vm() {
    JavaVM* jvm; JNIEnv* env;

    JavaVMInitArgs args;
    JavaVMOption options[2];

    args.version = JNI_VERSION_1_4;

    args.nOptions = 2;

#ifndef _MSC_VER
    options[0].optionString = const_cast<char*>("-Djava.class.path=./dist/GiwsExample.jar:/usr/share/java/jlatexmath.jar");
#else
    options[0].optionString = const_cast<char*>("-Djava.class.path=./dist/GiwsExample.jar;../../dist/jlatexmath-1.0.3.jar");
#endif

    options[1].optionString = const_cast<char*>("-Xcheck:jni");
    args.options = options;

    args.ignoreUnrecognized = JNI_FALSE;

    JNI_CreateJavaVM(&jvm, (void **)&env, &args);

    return jvm;
}

int main(int argc, char ** argv)
{
    if (argc == 3)
    {
	JavaVM* jvm = create_vm();
	org_scilab_forge_example_giws::LaTeXGenerator * latex = new org_scilab_forge_example_giws::LaTeXGenerator(jvm);
	latex->generate(argv[1], argv[2]);
	
	delete latex;
    }

    return 0;
}
