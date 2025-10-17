package org.bscndr;

import org.bscndr.rules.ContainsNumberRule;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {
/*
    private PasswordValidator validator;

    @BeforeEach
    public void setup() {
        validator = new PasswordValidator().withAllRules();
    }

    @Test
    public void testCheck_valid_success() {
        var result = validator.check("abcd1234ABCD");

        assertTrue(result.valid());
        assertTrue(result.messages().isEmpty());
    }

    @Test
    public void testCheck_null_fail() {
        var result = validator.check(null);

        assertFalse(result.valid());
        assertRuleMessagesAreInResult(result, validator.rules());
    }

    @Test
    public void testCheck_emptyString_fail() {
        var result = validator.check("");

        assertFalse(result.valid());
        assertRuleMessagesAreInResult(result, validator.rules());
    }

    @Test
    public void testCheck_nonValid_fail() {
        var result = validator.check("abcd");
        assertFalse(result.valid());
        assertRuleMessagesAreInResult(result, validator.rules());
    }

    private void assertMessageIsInResult(ValidationResult result, String message) {
        assertTrue(result.messages().contains(message));
    }

    private void assertRuleMessagesAreInResult(ValidationResult result, List<Rule> rules) {
        rules.forEach(r -> assertMessageIsInResult(result, r.message()));
    }*/
}
