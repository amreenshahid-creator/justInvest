package com.example.justInvest;

import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.util.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class Problem2c {
    private static final int ITERATION_COUNT = 600000;
    private static final int SALT_LENGTH = 16; //in bytes
    private static final int HASH_LENGTH = 128; //in bits
    private final SecureRandom random = new SecureRandom();
    private final Path pwdFile;

    public Problem2c() {
        this(Path.of("passwd.txt"));
    }

    //For testing
    public Problem2c(Path passwordFile) {
        this.pwdFile = passwordFile;
    }

    public byte[] generateSalt() {
        byte[] bytes = new byte[SALT_LENGTH];
        random.nextBytes(bytes);
        return bytes;
    }

    public byte[] hashPassword(char[] pwd, byte[] salt, int iterationCount) throws GeneralSecurityException {
        //Specifies the inputs for hashing
        PBEKeySpec pbeKeySpec = new PBEKeySpec(pwd, salt, iterationCount, HASH_LENGTH);

        try {
            //Performs computation with given algorithm
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            //Applies the algorithm and converts to bytes
            return factory.generateSecret(pbeKeySpec).getEncoded();

        } finally {
            pbeKeySpec.clearPassword();
        }
    }

    //======= These methods are used to convert data bc PasswordRecord stores Strings =======

    public String encode(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }

    public byte[] decode(String data) {
        return Base64.getDecoder().decode(data);
    }
    //========================================================================================

    public synchronized void addUser(String username, char[] pwd, Role role) throws GeneralSecurityException, IOException {
        if (username == null || username.isBlank() || username.contains(":") || username.contains("\n") || username.contains("\r")
                || pwd == null || pwd.length == 0
                || role == null) {
            throw new IllegalArgumentException("Invalid user information");
        }

        if (getUser(username) != null) {
            throw new IllegalArgumentException("Username already exists");
        }

        byte[] salt = generateSalt();
        byte[] hash = hashPassword(pwd, salt, ITERATION_COUNT);
        String saltString = encode(salt);
        String hashString = encode(hash);
        PasswordRecord passwordRecord = new PasswordRecord(username, role, ITERATION_COUNT, saltString, hashString);
        String record = String.join(":", passwordRecord.getUsername(), passwordRecord.getRole().name(), String.valueOf(passwordRecord.getIterationCount()), passwordRecord.getSalt(), passwordRecord.getHash());

        //writes the passwd.txt
        Files.writeString(pwdFile, record + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public PasswordRecord getUser(String username) throws IOException {
        if (Files.notExists(pwdFile)) {
            return null;
        }

        //go through the records if no matching user is found return null
        for (String line : Files.readAllLines(pwdFile)) {
            String[] fields = line.split(":", -1);

            if (fields.length == 5 && fields[0].equals(username)) {
                return new PasswordRecord(fields[0], Role.valueOf(fields[1]), Integer.parseInt(fields[2]), fields[3], fields[4]);
            }
        }
        return null;
    }
}