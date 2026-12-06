package com.example.justInvest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.*;

public class Problem4cTests {
    @TempDir
    Path temp; //creates a temporary directory used for testing
    private AuthService service;

    //Create a temporary account
    @BeforeEach
    void setUp() throws IOException, GeneralSecurityException {
        Problem2c storage = new Problem2c(temp.resolve("passwd.txt"));
        storage.addUser("Bobby", "Bob123!321".toCharArray(), Role.CLIENT);
        service = new AuthService(storage, new Problem3b());
    }

    private Problem4a createForm(String username, String password) {
        Problem4a form = new Problem4a();
        form.setUsername(username);
        form.setPassword(password);
        return form;
    }

    @Test
    void successfulLogin() throws IOException, GeneralSecurityException {
        PasswordRecord record = service.login(createForm("Bobby", "Bob123!321"));
        assertNotNull(record);
        assertEquals("Bobby", record.getUsername());
        assertEquals(Role.CLIENT, record.getRole());
    }

    @Test
    void incorrectPassword() throws IOException, GeneralSecurityException {
        assertNull(service.login(createForm("Bobby", "WrongPwd1!")));
    }

    @Test
    void nonexistentUsername() throws IOException, GeneralSecurityException {
        assertNull(service.login(createForm("RdmUser", "RdmPwd1!")));
    }
}