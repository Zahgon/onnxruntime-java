/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;

abstract class ExecutionProviderConfig {

    protected static final String TRUE_VALUE = "1";

    protected final Map<String, String> properties;

    protected ExecutionProviderConfig(Map<String, String> properties) {
        this.properties = properties;
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<String> get(String key) {
        return Optional.ofNullable(properties.get(key));
    }

    protected void copyInteger(String key, MemorySegment config, BiConsumer<MemorySegment, Integer> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void copyBoolean(String key, MemorySegment config, BiConsumer<MemorySegment, Boolean> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void copyLong(String key, MemorySegment config, BiConsumer<MemorySegment, Long> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void copyString(String key, MemorySegment config, Arena arena, BiConsumer<MemorySegment, MemorySegment> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract void appendToSessionOptions(Arena arena, ApiImpl api, MemorySegment sessionOptions);
}
