/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class NamedCollectionImpl<V> implements NamedCollection<V> {

    private final Map<String, V> map;

    private final List<V> list;

    NamedCollectionImpl(LinkedHashMap<String, V> map) {
        this.map = Collections.unmodifiableMap(map);
        List<V> rawList = new ArrayList<>(map.size());
        rawList.addAll(map.values());
        this.list = Collections.unmodifiableList(rawList);
    }

    @Override
    public V get(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, V> getMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<V> getList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
