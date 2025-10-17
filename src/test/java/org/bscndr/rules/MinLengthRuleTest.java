package org.bscndr.rules;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MinLengthRuleTest {

    private MinLengthRule rule;

    @BeforeEach
    public void setup() {
        rule = new MinLengthRule();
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
    public void testCheck_tooShort_fail() {
        assertFalse(rule.check("0123"));
    }

    @Test
    public void testCheck_nearlyTooShort_fail() {
        assertFalse(rule.check("0123456789A"));
    }

    @Test
    public void testCheck_exact_success() {
        assertTrue(rule.check("0123456789AB"));
    }

    @Test
    public void testCheck_longer_success() {
        assertTrue(rule.check("0123456789ABCDEFG"));
    }

    @Test
    public void testCheck_veryLong_success() {
        assertTrue(rule.check("lioahfn32u9028bfiuo2nbfiuh9782h90fbi23g89fhbibf92hf39g39fb32if"));
    }
}
