package org.scilab.forge.jlatexmath;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

/**
 * A ParseException raised from a lower-level error must keep that error as
 * its cause, so the original stack trace is not lost.
 */
public class ExceptionCauseTest {

    private static boolean hasCause(Throwable t, Class<? extends Throwable> type) {
        for (Throwable c = t.getCause(); c != null; c = c.getCause()) {
            if (type.isInstance(c)) {
                return true;
            }
        }
        return false;
    }

    private static void assertCause(String latex, Class<? extends Throwable> type) {
        try {
            new TeXFormula(latex);
            fail("Expected a ParseException for " + latex);
        } catch (ParseException e) {
            assertTrue(latex + ": cause chain lacks " + type.getSimpleName(), hasCause(e, type));
        }
    }

    @Test
    public void testLongdivKeepsNumberFormatException() {
        assertCause("\\longdiv{a}{3}", NumberFormatException.class);
    }

    @Test
    public void testHvspaceKeepsNumberFormatException() {
        assertCause("\\hspace{1.2.3pt}", NumberFormatException.class);
    }
}
