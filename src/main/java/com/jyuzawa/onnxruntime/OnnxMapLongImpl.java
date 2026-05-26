/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.MemorySegment;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

final class OnnxMapLongImpl extends OnnxMapImpl<Long, OnnxTensorLongImpl> {

    OnnxMapLongImpl(MapInfoImpl mapInfo, ValueContext valueContext, MemorySegment ortValueAddress) {
        super(mapInfo, valueContext, ortValueAddress);
    }

    @Override
    protected OnnxTensorLongImpl newKeyVector(TensorInfoImpl tensorInfo, MemorySegment keyAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxTypedMap<Long> asLongMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void implodeKeyVector(OnnxTensorLongImpl keyVector, Set<Long> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Stream<Long> explodeKeyVector(OnnxTensorLongImpl keyVector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
