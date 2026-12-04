package com.example.justInvest;
import java.time.LocalTime;
import java.util.*;

public class Problem1c {
    private static final LocalTime OPENING = LocalTime.of(9,0);
    private static final LocalTime CLOSING = LocalTime.of(17, 0);

    private final Map<Role, Set<Permission>> rolePermissions = Map.of(
            Role.CLIENT, Set.of(Permission.VIEW_ACCOUNT_BALANCE,
                    Permission.VIEW_INVEST_PORT,
                    Permission.VIEW_ADVISOR_CONTACT),

            Role.PREMIUM_CLIENT, Set.of(Permission.VIEW_ACCOUNT_BALANCE,
                    Permission.VIEW_INVEST_PORT,
                    Permission.MODIFY_INVEST_PORT,
                    Permission.VIEW_ADVISOR_CONTACT,
                    Permission.VIEW_PLANNER_CONTACT),

            Role.FINANCIAL_PLANNER, Set.of(Permission.VIEW_ACCOUNT_BALANCE,
                    Permission.VIEW_INVEST_PORT,
                    Permission.MODIFY_INVEST_PORT,
                    Permission.VIEW_MONEY_MARKET,
                    Permission.VIEW_PRIVATE_CONSUMER),

            Role.FINANCIAL_ADVISOR, Set.of( Permission.VIEW_ACCOUNT_BALANCE,
                    Permission.VIEW_INVEST_PORT,
                    Permission.MODIFY_INVEST_PORT,
                    Permission.VIEW_PRIVATE_CONSUMER),

            Role.TELLER, Set.of(Permission.VIEW_ACCOUNT_BALANCE, Permission.VIEW_INVEST_PORT)
    );

    public Set<Permission> getPermissions(Role role) {
        if(role == null) {
            return Set.of();
        }

        return rolePermissions.getOrDefault(role, Set.of());
    }

    public boolean hasPermission(Role role, Permission permission, LocalTime localTime) {
        return permission != null && getPermissions(role).contains(permission) && hasAccess(role, localTime);
    }

    public boolean hasAccess(Role role, LocalTime time) {
        if(role == null || time == null) {
            return false;
        }

        if(role == Role.TELLER) {
            if(!time.isBefore(OPENING) && time.isBefore(CLOSING)) {
                return true;
            }
            else {
                return false;
            }
        }
        return true;
    }
}
