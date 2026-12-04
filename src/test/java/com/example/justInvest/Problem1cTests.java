package com.example.justInvest;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Problem1cTests {
    private final Problem1c accessControl = new Problem1c();

    @Test
    void testClientPermissions() {
        assertTrue(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_ADVISOR_CONTACT, LocalTime.of(12, 0)));

        assertFalse(accessControl.hasPermission(Role.CLIENT, Permission.MODIFY_INVEST_PORT, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_PLANNER_CONTACT, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_MONEY_MARKET, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.CLIENT, Permission.VIEW_PRIVATE_CONSUMER, LocalTime.of(12, 0)));
    }

    @Test
    void testPremiumClientPermissions() {
        assertTrue(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.MODIFY_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_ADVISOR_CONTACT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_PLANNER_CONTACT, LocalTime.of(12, 0)));

        assertFalse(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_MONEY_MARKET, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.PREMIUM_CLIENT, Permission.VIEW_PRIVATE_CONSUMER, LocalTime.of(12, 0)));
    }

    @Test
    void testFinancialPlannerPermissions() {
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.MODIFY_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_MONEY_MARKET, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_PRIVATE_CONSUMER, LocalTime.of(12, 0)));

        assertFalse(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_ADVISOR_CONTACT, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.FINANCIAL_PLANNER, Permission.VIEW_PLANNER_CONTACT, LocalTime.of(12, 0)));
    }

    @Test
    void testFinancialAdvisorPermissions() {
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.MODIFY_INVEST_PORT, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_PRIVATE_CONSUMER, LocalTime.of(12, 0)));

        assertFalse(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_ADVISOR_CONTACT, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_PLANNER_CONTACT, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.FINANCIAL_ADVISOR, Permission.VIEW_MONEY_MARKET, LocalTime.of(12, 0)));

    }

    @Test
    void testTellerPermissions() {
        assertTrue(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_ACCOUNT_BALANCE));
        assertTrue(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_INVEST_PORT));

        assertFalse(accessControl.getPermissions(Role.TELLER).contains(Permission.MODIFY_INVEST_PORT));
        assertFalse(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_ADVISOR_CONTACT));
        assertFalse(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_PLANNER_CONTACT));
        assertFalse(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_MONEY_MARKET));
        assertFalse(accessControl.getPermissions(Role.TELLER).contains(Permission.VIEW_PRIVATE_CONSUMER));
    }


    @Test
    void testBusinessHours() {
        assertFalse(accessControl.hasAccess(Role.TELLER, LocalTime.of(8, 59, 59)));
        assertFalse(accessControl.hasAccess(Role.TELLER, LocalTime.of(8, 59)));
        assertTrue(accessControl.hasAccess(Role.TELLER, LocalTime.of(9, 0)));
        assertTrue(accessControl.hasAccess(Role.TELLER, LocalTime.of(12, 0)));
        assertTrue(accessControl.hasAccess(Role.TELLER, LocalTime.of(16, 59)));
        assertFalse(accessControl.hasAccess(Role.TELLER, LocalTime.of(17, 0)));
        assertFalse(accessControl.hasAccess(Role.TELLER, LocalTime.of(20, 0)));
    }

    @Test
    void testTellerAuthorization() {
        assertTrue(accessControl.hasPermission(Role.TELLER, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(12, 0)));
        assertFalse(accessControl.hasPermission(Role.TELLER, Permission.VIEW_ACCOUNT_BALANCE, LocalTime.of(20, 0)));
        assertFalse(accessControl.hasPermission(Role.TELLER, Permission.MODIFY_INVEST_PORT, LocalTime.of(12, 0)));
    }
}
