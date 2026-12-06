package com.example.justInvest;

import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;

public class Problem3b {
    /* PASSWORD REQUIREMENTS (for reference)
    • Passwords must be between 8 and 12 characters in length.
    • Passwords must include at least:
        – one upper-case letter
        – one lower-case letter
        – one numerical digit
        – one special character from the following: !, @, #, $, %, *, &
    • Passwords found on a list of common weak passwords must be prohibited. Note that the list should be flexible to
      allow for the addition of new exclusions over time.
    • Passwords matching the username must be prohibited
     */

    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 12;
    private static final String SPECIAL_CHAR = "!@#$%*&";
    private static final Path WEAK_PWD_FILE = Path.of("weakPasswords.txt");

    public String validate(String username, String pwd) throws IOException {
        if(pwd == null || pwd.length() < MIN_LENGTH || pwd.length() > MAX_LENGTH) {
            return "Password be between 8-12 characters";
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for(char c: pwd.toCharArray()) {
            if(Character.isUpperCase(c)) {
                hasUpper = true;
            }
            if (Character.isLowerCase(c)) {
                hasLower = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
            if (SPECIAL_CHAR.indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }

        if(!(hasUpper && hasLower && hasDigit && hasSpecial)) {
            return " Passwords must include at least:\n" +
                    "– one upper-case letter\n" +
                    "– one lower-case letter\n" +
                    "– one numerical digit\n" +
                    "– one special character from the following: !, @, #, $, %, *, &";
        }

        if(isWeak(pwd)) {
            return "Password is too weak or too common to use";
        }

        return null;
    }

    //traverses through weak passwords file and checks if password matches any weak password
    public boolean isWeak(String pwd) throws IOException {
        for(String weakPwd: Files.readAllLines(WEAK_PWD_FILE)) {
            if(pwd.equalsIgnoreCase(weakPwd.trim())) {
                return true; //password is weak
            }
        }
        return false; //password is not weak
    }
}