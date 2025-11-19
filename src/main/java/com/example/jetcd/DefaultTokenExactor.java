package com.example.jetcd;

import org.jspecify.annotations.NonNull;

public class DefaultTokenExactor implements TokenExactor {


    @Override
    public String exact(@NonNull String input) {
        if (input.contains("token")) {
            return "token";
        }
        return null;
    }
}
