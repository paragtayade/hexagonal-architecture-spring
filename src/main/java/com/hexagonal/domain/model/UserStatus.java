package com.hexagonal.domain.model;

/**
 * Enumeration representing the status of a user.
 */
public enum UserStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive");

    private final String displayName;

    UserStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isActive() {
        return this == ACTIVE;
    }

    public boolean isInactive() {
        return this == INACTIVE;
    }
}