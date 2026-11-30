package com.domain.security.impl;

import com.domain.security.SecurityAuth;

public class SecurityAuthImpl implements SecurityAuth {

    @Override
    public boolean authenticate(
            String username,
            String password
    ) {
        if (username == null || password == null) return false;
        return username.equals("A") && password.equals("B");
    }

}