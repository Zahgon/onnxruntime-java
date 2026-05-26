/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_LONG;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class TensorInfoImpl implements TensorInfo {

    private final OnnxTensorElementDataType type;

    private final List<Long> shape;

    private final MemorySegment shapeData;

    private final long elementCount;

    TensorInfoImpl(OnnxTensorElementDataType type, MemorySegment shapeData, int dimCount, long elementCount) {
        this.type = type;
        List<Long> shape = new ArrayList<>(dimCount);
        for (int i = 0; i < dimCount; i++) {
            shape.add(shapeData.getAtIndex(C_LONG, i));
        }
        this.shape = Collections.unmodifiableList(shape);
        this.shapeData = shapeData;
        this.elementCount = elementCount;
    }

    TensorInfoImpl(OnnxTensorElementDataType type, List<Long> shape) {
        this.type = type;
        this.shape = Collections.unmodifiableList(shape);
        int size = shape.size();
        long elementCount = 1;
        for (int i = 0; i < size; i++) {
            long dim = shape.get(i);
            if (dim <= 0) {
                throw new IllegalArgumentException("Invalid shape: dimension must be greater than zero");
            }
            elementCount *= dim;
        }
        this.shapeData = null;
        this.elementCount = elementCount;
    }

    TensorInfoImpl(OnnxTensorElementDataType type, long size) {
        this(type, Collections.singletonList(size));
    }

    MemorySegment getShapeData(Arena arena) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxTensorElementDataType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Long> getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getElementCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getByteCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDynamicShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final OnnxTensorImpl newValue(ValueContext valueContext, MemorySegment ortValueAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
