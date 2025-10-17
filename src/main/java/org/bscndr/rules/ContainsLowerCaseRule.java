package org.bscndr.rules;

import org.bscndr.Rule;

public class ContainsLowerCaseRule implements Rule {
    @Override
    public boolean check(String password) {
        return password != null && password.matches(".*[a-z].*");
    }

    @Override
    public String message() {
        return "Your password should have at least 1 lower case character.";
    }
}
