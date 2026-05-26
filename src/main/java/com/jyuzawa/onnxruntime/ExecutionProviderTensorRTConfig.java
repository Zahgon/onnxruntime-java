/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.MemorySegment;
import java.util.Map;

final class ExecutionProviderTensorRTConfig extends ExecutionProviderObjectConfig {

    ExecutionProviderTensorRTConfig(Map<String, String> properties) {
        super(properties);
    }

    @Override
    protected MemorySegment create(ApiImpl api, MemorySegment out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void release(ApiImpl api, MemorySegment config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MemorySegment update(ApiImpl api, MemorySegment config, MemorySegment keys, MemorySegment values, int numProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MemorySegment append(ApiImpl api, MemorySegment sessionOptions, MemorySegment config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
