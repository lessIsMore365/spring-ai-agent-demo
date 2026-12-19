package org.example.springaiagentdemo.security;

import org.springframework.stereotype.Component;

@Component
public class DemoCurrentUserProvider
        implements CurrentUserProvider {

    @Override
    public String getCurrentUserId() {
        return "U1001";
    }
}