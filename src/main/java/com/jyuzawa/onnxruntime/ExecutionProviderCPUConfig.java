/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Map;

final class ExecutionProviderCPUConfig extends ExecutionProviderConfig {

    private static final String USE_ARENA = "use_arena";

    protected ExecutionProviderCPUConfig(Map<String, String> properties) {
        super(properties);
    }

    @Override
    void appendToSessionOptions(Arena arena, ApiImpl api, MemorySegment sessionOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
