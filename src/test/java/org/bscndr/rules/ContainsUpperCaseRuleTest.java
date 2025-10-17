package org.bscndr.rules;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContainsUpperCaseRuleTest {

    private ContainsUpperCaseRule rule;

    @BeforeEach
    public void setup() {
        rule = new ContainsUpperCaseRule();
    }

    @Test
    public void testCheck_null_fail() {
        assertFalse(rule.check(null));
    }

    @Test
    public void testCheck_emptyString_fail() {
        assertFalse(rule.check(""));
    }

    @Test
    public void testCheck_no_fail() {
        assertFalse(rule.check("a2cd"));
    }

    @Test
    public void testCheck_with_success() {
        assertTrue(rule.check("aC2dF"));
    }

    @Test
    public void testCheck_only_success() {
        assertTrue(rule.check("LNSLIU"));
    }
}
