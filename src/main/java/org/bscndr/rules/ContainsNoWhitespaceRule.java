package org.bscndr.rules;

import org.bscndr.Rule;

public class ContainsNoWhitespaceRule implements Rule {

    @Override
    public boolean check(String password) {
        return password != null && password.matches("^\\S*$");
    }

    @Override
    public String message() {
        return "Whitespaces are not allowed.";
    }
}
