package com.example.jetcd;

import org.jspecify.annotations.Nullable;

public interface TokenExactor {

    public static interface Nested {

    }

    @Nullable String exact(String input);
}
