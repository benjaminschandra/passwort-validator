package org.bscndr.rules;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContainsNumberRuleTest {

    private ContainsNumberRule rule;

    @BeforeEach
    public void setup() {
        rule = new ContainsNumberRule();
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
        assertFalse(rule.check("abcd"));
    }

    @Test
    public void testCheck_with_success() {
        assertTrue(rule.check("ab2d"));
    }

    @Test
    public void testCheck_only_success() {
        assertTrue(rule.check("1234"));
    }
}
