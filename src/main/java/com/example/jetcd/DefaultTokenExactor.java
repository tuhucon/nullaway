package com.example.jetcd;

import org.jspecify.annotations.Nullable;

public class DefaultTokenExactor implements TokenExactor {

    TokenExactor.@Nullable Nested nested;

    @Override
    public @Nullable String exact(String input) {
        if (input.contains("token")) {
            return "token";
        }
        return null;
    }
}
