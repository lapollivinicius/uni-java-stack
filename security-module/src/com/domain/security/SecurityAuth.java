package com.domain.security;

public interface SecurityAuth {
    boolean authenticate(String username, String password);
}