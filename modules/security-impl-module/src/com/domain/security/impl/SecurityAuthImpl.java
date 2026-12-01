package com.domain.security.impl;

import com.domain.security.SecurityAuth;
import com.domain.security.impl.model.Credentials;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Objects;

public class SecurityAuthImpl implements SecurityAuth {

    @Override
    public boolean authenticate(
            String username,
            String password
    ) {
        if (username == null || password == null) return false;
        String currentPassword = getCredentials().getPassword(username);
        return currentPassword != null && currentPassword.equals(password);
    }

    public Credentials getCredentials() {
        try (
                Reader reader = new InputStreamReader(
                        Objects.requireNonNull(
                                getClass().getResourceAsStream("/data.json")
                        )
                )
        ) {
            return new Gson().fromJson(reader, Credentials.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}