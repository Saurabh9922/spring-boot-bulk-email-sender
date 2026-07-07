package com.saurabh.bulkemail.util;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class EmailValidator {

    // Regular expression for email validation.
    // Requires a proper domain with a TLD (e.g. "company.com"),
    // not just any string after the @ (so "user@localhost" is rejected).
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$");

    /**
     * Checks whether an email address is valid.
     */
    public static boolean isValidEmail(String email) {

        if (email == null) {
            return false;
        }

        email = email.trim();

        if (email.isEmpty()) {
            return false;
        }

        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Removes duplicate emails while preserving insertion order.
     */
    public static Set<String> removeDuplicates(List<String> emails) {

        return new LinkedHashSet<>(emails);

    }

}