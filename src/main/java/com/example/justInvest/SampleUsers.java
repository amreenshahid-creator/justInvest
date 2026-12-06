package com.example.justInvest;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class SampleUsers {

    public static void main(String[] args) throws IOException, GeneralSecurityException {

        Problem2c storage = new Problem2c();

        //These are all taken from the sample users given in the assignment details
        addSampleUser(storage, "Sasha Kim", Role.CLIENT);
        addSampleUser(storage, "Emery Blake", Role.CLIENT);
        addSampleUser(storage, "Noor Abbasi", Role.PREMIUM_CLIENT);
        addSampleUser(storage, "Zuri Adebayo", Role.PREMIUM_CLIENT);
        addSampleUser(storage, "Mikael Chen", Role.FINANCIAL_ADVISOR);
        addSampleUser(storage, "Jordan Riley", Role.FINANCIAL_ADVISOR);
        addSampleUser(storage, "Ellis Nakamura", Role.FINANCIAL_PLANNER);
        addSampleUser(storage, "Harper Diaz", Role.FINANCIAL_PLANNER);
        addSampleUser(storage, "Alex Hayes", Role.TELLER);
        addSampleUser(storage, "Adair Patel", Role.TELLER);

        System.out.println("Sample users initialized.");
    }

    private static void addSampleUser(Problem2c storage, String username, Role role) throws IOException, GeneralSecurityException {
        if (storage.getUser(username) == null) {
            //All users have the same pwd for easier testing purposes
            storage.addUser(username, "Sysc4810!".toCharArray(), role);
        }
    }
}
