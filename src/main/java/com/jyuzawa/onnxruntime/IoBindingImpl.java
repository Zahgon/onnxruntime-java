/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class IoBindingImpl implements IoBinding {

    private final ApiImpl api;

    private final Arena arena;

    private final MemorySegment ioBinding;

    private final MemorySegment runOptions;

    private final NamedCollectionImpl<OnnxValue> inputs;

    private final NamedCollectionImpl<OnnxValue> outputs;

    private final MemorySegment session;

    IoBindingImpl(Builder builder) {
        // NOTE: this is shared since we want to allow closing from another thread.
        this.arena = Arena.ofShared();
        this.api = builder.api;
        this.session = builder.session.address();
        this.ioBinding = builder.api.create(arena, out -> builder.api.CreateIoBinding.apply(session, out), api.ReleaseIoBinding::apply);
        this.runOptions = api.create(arena, out -> api.CreateRunOptions.apply(out), api.ReleaseRunOptions::apply);
        Map<String, String> config = builder.config;
        if (config != null && !config.isEmpty()) {
            for (Map.Entry<String, String> entry : config.entrySet()) {
                api.checkStatus(api.AddRunConfigEntry.apply(runOptions, arena.allocateFrom(entry.getKey()), arena.allocateFrom(entry.getValue())));
            }
        }
        List<NodeInfoImpl> rawInputs = builder.inputs;
        List<NodeInfoImpl> rawOutputs = builder.outputs;
        ValueContext valueContext = new ValueContext(builder.api, builder.session.environment.ortAllocator, builder.session.environment.memoryInfo, false);
        this.inputs = add(rawInputs, valueContext, api, ioBinding, true);
        this.outputs = add(rawOutputs, valueContext, api, ioBinding, false);
    }

    private static final NamedCollectionImpl<OnnxValue> add(List<NodeInfoImpl> nodes, ValueContext valueContext, ApiImpl api, MemorySegment ioBinding, boolean isInput) {
        LinkedHashMap<String, OnnxValue> out = new LinkedHashMap<>(nodes.size());
        for (NodeInfoImpl node : nodes) {
            OnnxValueImpl output = node.getTypeInfo().newValue(valueContext, null);
            MemorySegment valueAddress = output.getNative();
            out.put(node.getName(), output);
            final MemorySegment result;
            if (isInput) {
                result = api.BindInput.apply(ioBinding, node.nameSegment, valueAddress);
            } else {
                result = api.BindOutput.apply(ioBinding, node.nameSegment, valueAddress);
            }
            api.checkStatus(result);
        }
        return new NamedCollectionImpl<>(out);
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Builder implements IoBinding.Builder {

        final ApiImpl api;

        final SessionImpl session;

        private Map<String, String> config;

        final List<NodeInfoImpl> inputs;

        final List<NodeInfoImpl> outputs;

        public Builder(SessionImpl session) {
            this.api = session.api;
            this.session = session;
            this.inputs = new ArrayList<>(session.inputs.size());
            this.outputs = new ArrayList<>(session.outputs.size());
        }

        @Override
        public IoBinding build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setConfigMap(Map<String, String> config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void accumulate(List<NodeInfoImpl> list, NodeInfoImpl nodeInfo) {
            if (nodeInfo == null) {
                throw new IllegalArgumentException("node info missing");
            }
            list.add(nodeInfo);
        }

        @Override
        public Builder bindInput(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder bindInput(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder bindOutput(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder bindOutput(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public IoBinding setLogSeverityLevel(OnnxRuntimeLoggingLevel level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IoBinding setLogVerbosityLevel(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IoBinding setRunTag(String runTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NamedCollection<OnnxValue> getInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NamedCollection<OnnxValue> getOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IoBinding synchronizeBoundInputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IoBinding synchronizeBoundOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
