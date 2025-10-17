package org.bscndr.rules;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContainsNoWhitespaceRuleTest {

    private ContainsNoWhitespaceRule rule;

    @BeforeEach
    public void setup() {
        rule = new ContainsNoWhitespaceRule();
    }

    @Test
    public void testCheck_null_fail() {
        assertFalse(rule.check(null));
    }

    @Test
    public void testCheck_emptyString_fail() {
        assertTrue(rule.check(""));
    }

    @Test
    public void testCheck_with_fail() {
        assertFalse(rule.check("lna23 Anfl4"));
    }

    @Test
    public void testCheck_no_fail() {
        assertTrue(rule.check("lnalA234knf"));
    }

    @Test
    public void testCheck_space_fail() {
        assertFalse(rule.check(" "));
    }
    @Test
    public void testCheck_newline_fail() {
        assertFalse(rule.check("\n"));
    }
    @Test
    public void testCheck_tab_fail() {
        assertFalse(rule.check("\t"));
    }
}
