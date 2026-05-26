/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.MemorySegment;

final class NodeInfoImpl implements NodeInfo {

    private final String name;

    final MemorySegment nameSegment;

    private final TypeInfoImpl typeInfo;

    NodeInfoImpl(String name, MemorySegment nameSegment, TypeInfoImpl typeInfo) {
        this.name = name;
        this.nameSegment = nameSegment;
        this.typeInfo = typeInfo;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeInfoImpl getTypeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
