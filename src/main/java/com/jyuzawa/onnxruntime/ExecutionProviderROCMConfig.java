/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import com.jyuzawa.onnxruntime_extern.OrtROCMProviderOptions;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Map;

final class ExecutionProviderROCMConfig extends ExecutionProviderConfig {

    protected ExecutionProviderROCMConfig(Map<String, String> properties) {
        super(properties);
    }

    @Override
    final void appendToSessionOptions(Arena arena, ApiImpl api, MemorySegment sessionOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
