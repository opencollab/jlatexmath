package org.scilab.forge.jlatexmath;

import static org.junit.Assert.assertEquals;

import java.util.Locale;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * Parsing must not depend on the default locale. Under a Turkish locale,
 * String.toLowerCase() maps 'I' to a dotless 'ı', which used to break
 * upper-case units, colour names and roman numerals.
 */
public class LocaleIndependenceTest {

    private static final Locale TURKISH = new Locale("tr", "TR");

    private Locale saved;

    @Before
    public void saveLocale() {
        saved = Locale.getDefault();
    }

    @After
    public void restoreLocale() {
        Locale.setDefault(saved);
    }

    private static int width(String latex) {
        return new TeXFormula(latex).createTeXIcon(TeXConstants.STYLE_DISPLAY, 20).getIconWidth();
    }

    private static int widthIn(Locale locale, String latex) {
        Locale.setDefault(locale);
        return width(latex);
    }

    @Test
    public void testUpperCaseUnit() {
        int expected = widthIn(Locale.ROOT, "a\\hspace{1in}b");
        assertEquals(expected, widthIn(Locale.ROOT, "a\\hspace{1IN}b"));
        assertEquals(expected, widthIn(TURKISH, "a\\hspace{1IN}b"));
    }

    @Test
    public void testUpperCaseSpaceUnit() {
        int expected = widthIn(Locale.ROOT, "a\\rule{1in}{1pt}b");
        assertEquals(expected, widthIn(TURKISH, "a\\rule{1IN}{1pt}b"));
    }

    @Test
    public void testLowerRomanNumeral() {
        Locale.setDefault(TURKISH);
        assertEquals(width("xiv"), width("\\roman{14}"));
    }

    @Test
    public void testUpperCaseColorName() {
        int expected = widthIn(Locale.ROOT, "\\textcolor{white}{x}");
        assertEquals(expected, widthIn(TURKISH, "\\textcolor{WHITE}{x}"));
    }
}
