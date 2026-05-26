/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.MemorySegment;

final class MapInfoImpl implements MapInfo {

    private final OnnxTensorElementDataType keyType;

    private final TypeInfoImpl valueType;

    MapInfoImpl(OnnxTensorElementDataType keyType, TypeInfoImpl valueType) {
        this.keyType = keyType;
        this.valueType = valueType;
    }

    @Override
    public OnnxTensorElementDataType getKeyType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeInfoImpl getValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final OnnxValueImpl newValue(ValueContext valueContext, MemorySegment ortValueAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
