package org.scilab.forge.jlatexmath;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import org.junit.Test;

public class LongdivTest {

    @Test
    public void testLongdiv() {
        assertNotNull(new TeXFormula("\\longdiv{125}{5}").createTeXIcon(TeXConstants.STYLE_DISPLAY, 20));
    }

    // Used to loop forever, see https://github.com/opencollab/jlatexmath/issues/66
    @Test(timeout = 5000)
    public void testInvalidArgumentsAreRejected() {
        String[] bad = {
            "\\longdiv{10}{}", "\\longdiv{10}{0}", "\\longdiv{-10}{3}",
            "\\longdiv{10}{-3}", "\\longdiv{-10}{-3}",
        };
        for (String latex : bad) {
            try {
                new TeXFormula(latex);
                fail("Expected a ParseException for " + latex);
            } catch (ParseException e) {
                // expected
            }
        }
    }
}
