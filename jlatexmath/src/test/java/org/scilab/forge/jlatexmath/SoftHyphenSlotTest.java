package org.scilab.forge.jlatexmath;

import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JLabel;

import org.junit.Test;

/**
 * Symbols mapped to slot 173 (U+00AD, SOFT HYPHEN) must be painted.
 * Since JDK-8208377 (JDK 25), AWT draws default-ignorable characters as an
 * invisible glyph, even if the font has a glyph for them.
 * See https://github.com/opencollab/jlatexmath/issues/111
 */
public class SoftHyphenSlotTest {

    private static int paintedPixels(String latex) {
        TeXIcon icon = new TeXFormula(latex).createTeXIcon(TeXConstants.STYLE_DISPLAY, 40);
        BufferedImage image = new BufferedImage(icon.getIconWidth(), icon.getIconHeight(),
                                                BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        JLabel label = new JLabel();
        label.setForeground(Color.BLACK);
        icon.paintIcon(label, g2, 0, 0);
        g2.dispose();
        int count = 0;
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if ((image.getRGB(x, y) >>> 24) != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    @Test
    public void testSlot173SymbolsArePainted() {
        String[] symbols = {"\\Omega", "\\varOmega", "\\otimes", "\\nleqslant",
                            "\\rightleftharpoons", "\\mathbf{\\Omega}", "\\mathrm{\\Omega}",
                            "\\mathsf{\\Omega}", "\\mathtt{\\Omega}", "\\boldsymbol{\\Omega}"};
        for (String s : symbols) {
            assertTrue(s + " is not painted", paintedPixels(s) > 0);
        }
    }
}
