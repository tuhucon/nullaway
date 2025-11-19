package com.example.jetcd;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface TokenExactor {

    @Nullable String exact(@NonNull String input);
}
