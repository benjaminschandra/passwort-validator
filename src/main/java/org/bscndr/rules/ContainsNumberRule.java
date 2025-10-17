package org.bscndr.rules;

import org.bscndr.Rule;

public class ContainsNumberRule implements Rule {

    @Override
    public boolean check(String password) {
        return password != null && password.matches(".*[0-9].*");
    }

    @Override
    public String message() {
        return "Your password should have at least 1 digit.";
    }
}
