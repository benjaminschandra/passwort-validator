package org.bscndr.rules;

import org.bscndr.Rule;

public class MinLengthRule implements Rule {

    private static final int MIN_LENGTH = 12;

    @Override
    public boolean check(String password) {
        return password != null && password.length() >= MIN_LENGTH;
    }

    @Override
    public String message() {
        return "Your password should have at least 12 characters.";
    }
}
