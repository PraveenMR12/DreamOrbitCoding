package com.dreamorbit.user_reg;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserRegistration {

    Pattern pattern;
    Matcher matcher;
    boolean isValid;
    public boolean validateFirstName(String firstName) {
        pattern = Pattern.compile("^[A-Z][a-z]{3,10}$");
        matcher = pattern.matcher(firstName);
        isValid = matcher.matches();
        return isValid;
    }

    public boolean validateLastName(String lastName) {
        pattern = Pattern.compile("^[A-Z][a-z]{3,9}$");
        matcher = pattern.matcher(lastName);
        isValid = matcher.matches();
        return isValid;
    }

    public boolean validateNumber(String phoneNumber) {
        pattern = Pattern.compile("[6-9][0-9]{9}");
        matcher = pattern.matcher(phoneNumber);
        isValid = matcher.matches();
        return isValid;
    }

    public boolean validatePassword(String password) {
        pattern = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_=+;:']).{8,}$");
        matcher = pattern.matcher(password);
        isValid = matcher.matches();
        return isValid;
    }

    public boolean validateEmail(String email) {
        pattern = Pattern.compile("^[a-zA-Z0-9!@#$%]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}$");
        matcher = pattern.matcher(email);
        isValid = matcher.matches();
        return isValid;
    }
}
