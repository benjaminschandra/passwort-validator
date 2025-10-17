package org.bscndr;

import org.bscndr.rules.*;

import java.util.ArrayList;
import java.util.List;

public class PasswordValidator {

    public PasswordValidator withAllRules() {
        return new PasswordValidator()
                .withRule(new ContainsNumberRule())
                .withRule(new ContainsLowerCaseRule())
                .withRule(new ContainsUpperCaseRule())
                .withRule(new ContainsNoWhitespaceRule())
                .withRule(new MinLengthRule());
    }

    public PasswordValidator withRule(Rule rule) {
        this.rules.add(rule);
        return this;
    }

    private final List<Rule> rules;

    public PasswordValidator() {
        rules = new ArrayList<>();
    }

    public ValidationResult check(String password) {
        var result = new ValidationResult(true);
        rules.forEach(r -> {
            if (!r.check(password)) result.addError(r.message());
        });
        return result;
    }

    public List<Rule> rules() {
        return rules;
    }
}