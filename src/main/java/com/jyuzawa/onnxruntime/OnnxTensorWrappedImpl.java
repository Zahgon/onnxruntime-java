/*
 * Copyright (c) 2026 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.MemorySegment;
import java.util.Collection;
import java.util.stream.Stream;

final class OnnxTensorWrappedImpl extends OnnxTensorImpl {

    // this is kept around to ensure automatic arena's know that we are still using it
    private final MemorySegment tensorData;

    protected OnnxTensorWrappedImpl(TensorInfoImpl tensorInfo, ValueContext valueContext, MemorySegment tensorData) {
        super(tensorInfo, valueContext, null);
        if (!tensorData.isNative()) {
            tensorData = arena.allocate(tensorData.byteSize()).copyFrom(tensorData);
        }
        this.tensorData = tensorData;
    }

    @Override
    protected boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void putScalars(Collection<OnnxTensorImpl> scalars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void getScalars(Stream<OnnxTensorImpl> scalars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MemorySegment toNative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
