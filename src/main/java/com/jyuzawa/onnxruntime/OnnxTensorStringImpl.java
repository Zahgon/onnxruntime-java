/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_CHAR;
import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_POINTER;
import java.lang.foreign.MemorySegment;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.stream.Stream;

final class OnnxTensorStringImpl extends OnnxTensorImpl {

    private String[] buffer;

    OnnxTensorStringImpl(TensorInfoImpl tensorInfo, ValueContext valueContext, MemorySegment ortValueAddress) {
        super(tensorInfo, valueContext, ortValueAddress);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MemorySegment toNative() {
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
}
