/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_POINTER;
import java.lang.foreign.MemorySegment;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Stream;

abstract class OnnxMapImpl<K, T extends OnnxTensorImpl> extends OnnxValueImpl implements OnnxMap, OnnxTypedMap<K> {

    private final Map<K, OnnxTensorImpl> data;

    private final Map<K, OnnxValue> unmodifiableData;

    protected final MapInfoImpl mapInfo;

    private T keyVector;

    private OnnxTensorImpl valueVector;

    protected OnnxMapImpl(MapInfoImpl mapInfo, ValueContext valueContext, MemorySegment ortValueAddress) {
        super(OnnxType.MAP, valueContext, ortValueAddress);
        this.data = new LinkedHashMap<>();
        this.mapInfo = mapInfo;
        if (ortValueAddress != null) {
            ApiImpl api = valueContext.api();
            MemorySegment ortAllocator = valueContext.ortAllocatorAddress();
            MemorySegment keyAddress = api.create(arena, out -> api.GetValue.apply(ortValueAddress, 0, ortAllocator, out));
            MemorySegment valueAddress = api.create(arena, out -> api.GetValue.apply(ortValueAddress, 1, ortAllocator, out));
            MemorySegment keyInfo = api.create(arena, out -> api.GetTensorTypeAndShape.apply(keyAddress, out), api.ReleaseTensorTypeAndShapeInfo::apply);
            int size = Math.toIntExact(api.extractLong(arena, out -> api.GetTensorShapeElementCount.apply(keyInfo, out)));
            this.keyVector = newKeyVector(size, keyAddress);
            this.valueVector = newValueVector(size, valueAddress);
            valueVector.getScalars(explodeKeyVector(keyVector).map(this::set));
        }
        this.unmodifiableData = Collections.unmodifiableMap(data);
    }

    @Override
    void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final OnnxTensorImpl newValueVector(int size, MemorySegment valueAddress) {
        return new TensorInfoImpl(mapInfo.getValueType().getTensorInfo().getType(), size).newValue(valueContext, valueAddress);
    }

    private final T newKeyVector(int size, MemorySegment keyAddress) {
        return newKeyVector(new TensorInfoImpl(mapInfo.getKeyType(), size), keyAddress);
    }

    protected abstract T newKeyVector(TensorInfoImpl tensorInfo, MemorySegment keyAddress);

    protected abstract void implodeKeyVector(T keyVector, Set<K> keys);

    protected abstract Stream<K> explodeKeyVector(T keyVector);

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final MapInfo getInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxMap asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final NoSuchElementException fail() {
        return new NoSuchElementException("Invalid access of OnnxMap with key type " + mapInfo.getKeyType());
    }

    @Override
    public OnnxTypedMap<Long> asLongMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxTypedMap<String> asStringMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MemorySegment toNative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxTensorImpl set(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxValue put(K key, OnnxValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void putAll(Map<? extends K, ? extends OnnxValue> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxValue get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OnnxValue remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Set<K> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Collection<OnnxValue> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Set<Entry<K, OnnxValue>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
