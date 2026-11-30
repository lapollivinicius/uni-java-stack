package com.domain.app;

import com.domain.security.SecurityAuth;
import com.domain.security.impl.SecurityAuthImpl;

import java.util.ServiceLoader;

public class Main {

    public static void main(String[] args) {

        // we need a ServiceLoader to get services providers by modules
        // it loads all services [] that is using this class, an iterable
        SecurityAuth securityAuth = ServiceLoader
                .load(SecurityAuth.class)
                .findFirst()
                .orElseThrow();

        boolean isAuthenticated = securityAuth.authenticate("A", "B");
        System.out.println(isAuthenticated);

        SecurityAuthImpl sai = new SecurityAuthImpl();
        System.out.println(sai.authenticate("B", "A"));

    }

}