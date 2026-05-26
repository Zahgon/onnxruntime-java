/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_POINTER;
import java.lang.foreign.MemorySegment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

final class OnnxSequenceImpl extends OnnxValueImpl implements OnnxSequence {

    private final List<OnnxValueImpl> data;

    private final List<OnnxValue> unmodifiableData;

    private final TypeInfoImpl typeInfo;

    OnnxSequenceImpl(TypeInfoImpl typeInfo, ValueContext valueContext, MemorySegment ortValueAddress) {
        super(OnnxType.SEQUENCE, valueContext, ortValueAddress);
        if (ortValueAddress == null) {
            this.data = new ArrayList<>();
        } else {
            ApiImpl api = valueContext.api();
            int outputs = Math.toIntExact(api.extractLong(arena, out -> api.GetValueCount.apply(ortValueAddress, out)));
            this.data = new ArrayList<>(outputs);
            for (int i = 0; i < outputs; i++) {
                final int index = i;
                MemorySegment valueAddress = api.create(arena, out -> api.GetValue.apply(ortValueAddress, index, valueContext.ortAllocatorAddress(), out));
                OnnxValueImpl value = typeInfo.newValue(valueContext, valueAddress);
                data.add(value);
            }
        }
        this.unmodifiableData = Collections.unmodifiableList(data);
        this.typeInfo = typeInfo;
    }

    @Override
    void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxSequence asSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeInfo getInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private OnnxValueImpl newItem() {
        return typeInfo.newValue(valueContext, null);
    }

    @Override
    public OnnxValue add() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MemorySegment toNative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(OnnxValue e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(Collection<? extends OnnxValue> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int index, Collection<? extends OnnxValue> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxValue set(int index, OnnxValue element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int index, OnnxValue element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<OnnxValue> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxValue get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxValue remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator<OnnxValue> listIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator<OnnxValue> listIterator(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<OnnxValue> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
