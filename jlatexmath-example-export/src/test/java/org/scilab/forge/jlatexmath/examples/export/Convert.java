/* SPDX-License-Identifier: GPL-2.0-or-later WITH Classpath-exception-2.0 OR MIT */

package org.scilab.forge.jlatexmath.examples.export;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

import javax.swing.JLabel;

import org.apache.batik.dom.GenericDOMImplementation;
import org.apache.batik.svggen.SVGGeneratorContext;
import org.apache.batik.svggen.SVGGraphics2D;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.fop.configuration.DefaultConfigurationBuilder;
import org.apache.fop.render.ps.EPSTranscoder;
import org.apache.fop.render.ps.PSTranscoder;
import org.apache.fop.svg.AbstractFOPTranscoder;
import org.apache.fop.svg.PDFTranscoder;
import org.scilab.forge.jlatexmath.DefaultTeXFont;
import org.scilab.forge.jlatexmath.TeXConstants;
import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXIcon;
import org.scilab.forge.jlatexmath.cyrillic.CyrillicRegistration;
import org.scilab.forge.jlatexmath.greek.GreekRegistration;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;

public class Convert {

    public static final int PDF = 0;
    public static final int PS = 1;
    public static final int EPS = 2;

    // Font directories of the jlatexmath modules, relative to this module.
    private static final String[] FONT_DIRS = {
        "../jlatexmath/src/main/resources/org/scilab/forge/jlatexmath/fonts",
        "../jlatexmath-font-cyrillic/src/main/resources/org/scilab/forge/jlatexmath/cyrillic/fonts",
        "../jlatexmath-font-greek/src/main/resources/org/scilab/forge/jlatexmath/greek/fonts",
    };

    /**
     * Register the jlatexmath fonts with FOP so that text in a non-shaped SVG
     * is rendered with them instead of falling back to the base-14 fonts
     * (which lack many of the glyphs, e.g. U+00AD used for \Omega).
     */
    private static void configureFonts(AbstractFOPTranscoder trans) throws Exception {
        StringBuilder cfg = new StringBuilder("<cfg><fonts>");
        for (String dir : FONT_DIRS) {
            addFonts(new File(dir), cfg);
        }
        cfg.append("</fonts></cfg>");
        byte[] xml = cfg.toString().getBytes("UTF-8");
        trans.configure(new DefaultConfigurationBuilder().build(new ByteArrayInputStream(xml)));
    }

    private static void addFonts(File dir, StringBuilder cfg) {
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File f : files) {
            String name = f.getName();
            if (f.isDirectory()) {
                addFonts(f, cfg);
            } else if (name.endsWith(".ttf")) {
                // The font family name is the file name, e.g. jlm_cmr10
                String family = name.substring(0, name.length() - 4);
                cfg.append("<font kerning=\"yes\" embed-url=\"");
                cfg.append(f.getAbsoluteFile().toURI());
                cfg.append("\"><font-triplet name=\"");
                cfg.append(family);
                cfg.append("\" style=\"normal\" weight=\"normal\"/></font>");
            }
        }
    }

    public static void toSVG(String latex, String file, boolean fontAsShapes) throws IOException {
        DOMImplementation domImpl = GenericDOMImplementation.getDOMImplementation();
        String svgNS = "http://www.w3.org/2000/svg";
        Document document = domImpl.createDocument(svgNS, "svg", null);
        SVGGeneratorContext ctx = SVGGeneratorContext.createDefault(document);

        SVGGraphics2D g2 = new SVGGraphics2D(ctx, fontAsShapes);

        DefaultTeXFont.registerAlphabet(new CyrillicRegistration());
        DefaultTeXFont.registerAlphabet(new GreekRegistration());

        TeXFormula formula = new TeXFormula(latex);
        TeXIcon icon = formula.createTeXIcon(TeXConstants.STYLE_DISPLAY, 20);
        icon.setInsets(new Insets(5, 5, 5, 5));
        g2.setSVGCanvasSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));
        g2.setColor(Color.white);
        g2.fillRect(0, 0, icon.getIconWidth(), icon.getIconHeight());

        JLabel jl = new JLabel();
        jl.setForeground(new Color(0, 0, 0));
        icon.paintIcon(jl, g2, 0, 0);

        boolean useCSS = true;
        FileOutputStream svgs = new FileOutputStream("target/" + file);
        Writer out = new OutputStreamWriter(svgs, "UTF-8");
        g2.stream(out, useCSS);
        svgs.flush();
        svgs.close();
    }

    public static void SVGTo(String inSVG, String out, int type) {
        AbstractFOPTranscoder trans;
        switch (type) {
        case PDF:
            trans = new PDFTranscoder();
            break;
        case PS:
            trans = new PSTranscoder();
            break;
        case EPS:
            trans = new EPSTranscoder();
            break;
        default:
            trans = null;
        }

        try {
            configureFonts(trans);
            String filename = "target/" + inSVG;
            System.out.println("transcoding "
                               + filename);
            TranscoderInput input = new TranscoderInput(new FileInputStream(filename));
            OutputStream os = new FileOutputStream("target/" + out);
            TranscoderOutput output = new TranscoderOutput(os);
            trans.transcode(input, output);
            os.flush();
            os.close();
        } catch (Exception e) {
            System.out.println(
                "Problem when exporting " + inSVG + " to " + out + "!\n" + e.toString());
            throw new RuntimeException(e);
        }
    }
}
