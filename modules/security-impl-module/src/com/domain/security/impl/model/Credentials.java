package com.domain.security.impl.model;

import java.util.List;

public class Credentials {

    private final List<Credential> credentials = List.of();

    public List<Credential> getCredentials() {return credentials;}

    public String getPassword(String username) {
        return credentials
                .stream()
                .filter(user -> user.username().equals(username))
                .map(Credential::password)
                .findFirst()
                .orElse(null);
    }

}
