/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h$shared.C_LONG;
import java.lang.foreign.MemorySegment;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Stream;

abstract class OnnxTensorImpl extends OnnxValueImpl implements OnnxTensor {

    protected TensorInfoImpl tensorInfo;

    protected OnnxTensorImpl(TensorInfoImpl tensorInfo, ValueContext valueContext, MemorySegment ortValueAddress) {
        super(OnnxType.TENSOR, valueContext, ortValueAddress);
        // handle dynamic shaped tensor outputs: we will need to read the shape
        if (ortValueAddress != null && tensorInfo.isDynamicShape()) {
            ApiImpl api = valueContext.api();
            MemorySegment ortTensorInfo = api.create(arena, out -> api.GetTensorTypeAndShape.apply(ortValueAddress, out), api.ReleaseTensorTypeAndShapeInfo::apply);
            OnnxTensorElementDataType dataType = OnnxTensorElementDataType.forNumber(api.extractInt(arena, out -> api.GetTensorElementType.apply(ortTensorInfo, out)));
            int dimCount = api.extractInt(arena, out -> api.GetDimensionsCount.apply(ortTensorInfo, out));
            MemorySegment dims = arena.allocate(C_LONG, dimCount);
            api.checkStatus(api.GetDimensions.apply(ortTensorInfo, dims, dimCount));
            long elementCount = api.extractInt(arena, out -> api.GetTensorShapeElementCount.apply(ortTensorInfo, out));
            this.tensorInfo = new TensorInfoImpl(dataType, dims, dimCount, elementCount);
        } else {
            this.tensorInfo = tensorInfo;
        }
    }

    protected abstract boolean isInitialized();

    @Override
    public final OnnxTensor asTensor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxTensor asTensor(List<Long> shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final TensorInfo getInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final NoSuchElementException fail() {
        return new NoSuchElementException("Invalid access of OnnxTensor with type " + tensorInfo.getType());
    }

    @Override
    public ByteBuffer getByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ShortBuffer getShortBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntBuffer getIntBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LongBuffer getLongBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FloatBuffer getFloatBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DoubleBuffer getDoubleBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getStringBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract void putScalars(Collection<OnnxTensorImpl> scalars);

    abstract void getScalars(Stream<OnnxTensorImpl> scalars);
}
