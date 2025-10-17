package org.bscndr.rules;

import org.bscndr.Rule;

public class ContainsUpperCaseRule implements Rule {
    @Override
    public boolean check(String password) {
        return password != null && password.matches(".*[A-Z].*");
    }

    @Override
    public String message() {
        return "Your password should have at least 1 upper case character.";
    }
}
