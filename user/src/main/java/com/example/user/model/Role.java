package com.example.user.model;

import com.example.user.exception.InvalidRoleException;

public enum Role {
    ADMIN,
    STUDENT,
    ENSEIGNANT;

    public static Role fromString(String roleStr) {
        for (Role role : Role.values()) {
            if (role.name().equalsIgnoreCase(roleStr)) {
                return role;
            }
        }
        throw new InvalidRoleException("Invalid role: " + roleStr + ". Allowed roles are: ADMIN, STUDENT, ENSEIGNANT");
    }
    }

// An enum is a special "class" that represents
// a group of constants (unchangeable variables).

