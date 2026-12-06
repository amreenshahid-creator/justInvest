package com.example.justInvest;

import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.*;

public class Problem3cTests {
    @TempDir
    Path temp; //creates a temporary directory used for testing
    private final Problem3b checker = new Problem3b();

    private AuthService createService() {
        return new AuthService(new Problem2c(temp.resolve("passwd.txt")), checker);
    }

    private Problem3a createForm(String username, String password) {
        Problem3a form = new Problem3a();
        form.setUsername(username);
        form.setPassword(password);
        return form;
    }

    //======================== Password Checker Tests ==========================
    @Test
    void testValidPassword() throws IOException {
        assertNull(checker.validate("Bobby", "Bob123!321"));
    }

    @Test
    void testMinLengthPassword() throws IOException {
        assertNull(checker.validate("Bobby", "Bob1234!"));
    }

    @Test
    void testBelowMinLength() throws IOException {
        assertNotNull(checker.validate("Bobby", "Bob123!"));
    }

    @Test
    void testMaxLengthPassword() throws IOException {
        assertNull(checker.validate("Bobby", "Bob12345678!"));
    }

    @Test
    void testAboveMaxLength() throws IOException {
        assertNotNull(checker.validate("Bobby", "Bob123456789!"));
    }

    @Test
    void testNoUppercase() throws IOException {
        assertNotNull(checker.validate("Bobby", "bob123!321"));
    }

    @Test
    void testNoLowercase() throws IOException {
        assertNotNull(checker.validate("Bobby", "BOB123!321"));
    }

    @Test
    void testNoDigit() throws IOException {
        assertNotNull(checker.validate("Bobby", "BobBob!!"));
    }

    @Test
    void testNoSpecialCharacter() throws IOException {
        assertNotNull(checker.validate("Bobby", "Bob321123"));
    }

    @Test
    void testWeakPassword() throws IOException {
        assertNotNull(checker.validate("Bobby", "Password1!"));
    }


    //====================== Enrolment Mechanism Tests =========================

    @Test
    void successfulEnrolment() throws IOException, GeneralSecurityException {
        AuthService service = createService();
        assertNull(service.register(createForm("Bobby", "Bob123!321")));
    }

    @Test
    void unsuccessfulEnrolment() throws IOException, GeneralSecurityException {
        AuthService service = createService();
        assertNotNull(service.register(createForm("Bobby", "123")));
        assertFalse(Files.exists(temp.resolve("passwd.txt")));
    }
}
