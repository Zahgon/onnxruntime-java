/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import com.jyuzawa.onnxruntime_extern.OrtMIGraphXProviderOptions;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Map;

final class ExecutionProviderMIGraphXConfig extends ExecutionProviderConfig {

    protected ExecutionProviderMIGraphXConfig(Map<String, String> properties) {
        super(properties);
    }

    @Override
    final void appendToSessionOptions(Arena arena, ApiImpl api, MemorySegment sessionOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
