package com.example.justInvest;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.security.MessageDigest;

@Service
public class AuthService {
    private final Problem2c storage;
    private final Problem3b checker;

    //Used for testing
    public AuthService() {
        this(new Problem2c(), new Problem3b());
    }

    public AuthService(Problem2c passwordStorage, Problem3b passwordChecker) {
        this.storage = passwordStorage;
        this.checker = passwordChecker;
    }

    public String register(Problem3a form) throws IOException, GeneralSecurityException {
        String username = form.getUsername();
        String password = form.getPassword();

        if (username == null || username.isBlank()) {
            return "Username is required.";
        }

        if (storage.getUser(username) != null) {
            return "Username already exists.";
        }

        String error = checker.validate(username, password);

        if (error != null) {
            return error;
        }

        char[] pwd = password.toCharArray();

        try {
            storage.addUser(username, pwd, Role.CLIENT);
        } finally {
            Arrays.fill(pwd, '\0');
        }
        return null;
    }

    public PasswordRecord login(Problem4a form) throws IOException, GeneralSecurityException {
        String username = form.getUsername();
        String password = form.getPassword();

        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            return null;
        }
        PasswordRecord record = storage.getUser(username);

        if (record == null) {
            return null;
        }

        byte[] salt = storage.decode(record.getSalt());
        byte[] storedHash = storage.decode(record.getHash());

        char[] pwd = password.toCharArray();

        try {
            byte[] calculatedHash = storage.hashPassword(pwd, salt, record.getIterationCount());
            if (MessageDigest.isEqual(storedHash, calculatedHash)) {
                return record;
            }
            return null;

        } finally {
            Arrays.fill(pwd, '\0');
        }
    }

    public PasswordRecord getUser(String username) throws IOException {
        return storage.getUser(username);
    }
}