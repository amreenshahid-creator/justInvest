package com.example.justInvest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class Problem2cTests {

    @TempDir
    Path temp; //creates a temporary directory used for testing
    int ITERATION_COUNT = 600000;

    private Problem2c createAccess() {
        return new Problem2c(temp.resolve("passwd.txt"));
    }

    @Test
    void testSaltGeneration() {
        Problem2c access = createAccess();

        //Will test the length of the salt and also test that no two salts are the same
        byte[] salt1 = access.generateSalt();
        byte[] salt2 = access.generateSalt();

        assertEquals(16, salt1.length);
        assertEquals(16, salt2.length);
        assertFalse(Arrays.equals(salt1, salt2));
    }

    @Test
    void testHash() throws GeneralSecurityException {
        Problem2c access = createAccess();

        char[] pwd = "Password123!".toCharArray();
        byte[] salt = access.generateSalt();

        byte[] hash1 = access.hashPassword(pwd, salt, ITERATION_COUNT);
        byte[] hash2 = access.hashPassword(pwd, salt, ITERATION_COUNT);

        //tests length and consistency with identical inputs
        assertEquals(16, hash1.length);
        assertArrayEquals(hash1, hash2);
    }

    @Test
    void testDifferentSalts() throws GeneralSecurityException{
        Problem2c access = createAccess();
        char[] pwd = "Password123!".toCharArray();

        byte[] salt1 = access.generateSalt();
        byte[] salt2 = access.generateSalt();

        byte[] hash1 = access.hashPassword(pwd, salt1, ITERATION_COUNT);
        byte[] hash2 = access.hashPassword(pwd, salt2, ITERATION_COUNT);
        assertFalse(Arrays.equals(hash1, hash2), "Hashes should not be equal");
    }

    @Test
    void testDifferentPasswords() throws GeneralSecurityException{
        Problem2c access = createAccess();
        char[] pwd1 = "Password123!".toCharArray();
        char[] pwd2 = "Password321!".toCharArray();

        byte[] salt = access.generateSalt();

        byte[] hash1 = access.hashPassword(pwd1, salt, ITERATION_COUNT);
        byte[] hash2 = access.hashPassword(pwd2, salt, ITERATION_COUNT);
        assertFalse(Arrays.equals(hash1, hash2), "Hashes should not be equal");
    }

    @Test
    void testBase64Encoding() {
        Problem2c access = createAccess();
        byte[] original = access.generateSalt();
        String encoded = access.encode(original);
        byte[] decoded = access.decode(encoded);
        assertArrayEquals(original, decoded);
    }

    @Test
    void testAddAndRetrieveUser() throws Exception {
        Problem2c access = createAccess();

        access.addUser("Sasha", "Password123!".toCharArray(), Role.CLIENT);
        PasswordRecord record = access.getUser("Sasha");

        assertNotNull(record);
        assertEquals("Sasha", record.getUsername());
        assertEquals(Role.CLIENT, record.getRole());
        assertEquals(ITERATION_COUNT, record.getIterationCount());
        assertEquals(16, access.decode(record.getSalt()).length);
        assertEquals(16, access.decode(record.getHash()).length);

        assertArrayEquals(access.hashPassword("Password123!".toCharArray(), access.decode(record.getSalt()), record.getIterationCount()),
                access.decode(record.getHash()));
    }

    @Test
    void testNonUser() throws Exception {
        Problem2c access = createAccess();
        assertNull(access.getUser("RandomUser"));
        access.addUser("Sasha", "Password123!".toCharArray(), Role.CLIENT);
        assertNull(access.getUser("unknown"));
    }

    @Test
    void testDuplicateUsername() throws Exception {
        Problem2c access = createAccess();
        access.addUser("Sasha", "Password123!".toCharArray(), Role.CLIENT);
        assertThrows(IllegalArgumentException.class, () -> access.addUser("Sasha", "Password456!".toCharArray(), Role.TELLER));
        //check role to make sure its unchanged
        assertEquals(Role.CLIENT, access.getUser("Sasha").getRole());
    }

    @Test
    void testInvalidInputs() {
        Problem2c access = createAccess();
        char[] pwd = "Password123!".toCharArray();

        //invalid username
        assertThrows(IllegalArgumentException.class, () -> access.addUser(null, pwd, Role.CLIENT));
        assertThrows(IllegalArgumentException.class, () -> access.addUser("", pwd, Role.CLIENT));
        assertThrows(IllegalArgumentException.class, () -> access.addUser("Sasha:Kim", pwd, Role.CLIENT));

        //invalid pwd
        assertThrows(IllegalArgumentException.class, () -> access.addUser("Sasha", null, Role.CLIENT));
        assertThrows(IllegalArgumentException.class, () -> access.addUser("Sasha", new char[0], Role.CLIENT));

        //invalid role
        assertThrows(IllegalArgumentException.class, () -> access.addUser("Sasha", pwd, null));
    }
}