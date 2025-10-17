package org.bscndr;

public interface Rule {

    boolean check(String password);
    String message();
}
