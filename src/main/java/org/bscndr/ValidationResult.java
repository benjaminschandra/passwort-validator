package org.bscndr;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private boolean valid;
    private final List<String> messages;

    public ValidationResult(boolean valid) {
        this.valid = valid;
        this.messages = new ArrayList<>();
    }

    public void addError(String message) {
        valid = false;
        messages.add(message);
    }

    public boolean valid() { return valid; }

    public List<String> messages() {
        return messages;
    }
}
