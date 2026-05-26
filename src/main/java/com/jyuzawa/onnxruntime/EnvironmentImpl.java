/*
 * Copyright (c) 2022 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime;

import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h$shared.C_POINTER;
import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.C_LONG;
import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.ORT_PROJECTION_JAVA;
import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.OrtArenaAllocator;
import static com.jyuzawa.onnxruntime_extern.onnxruntime_all_h.OrtMemTypeDefault;
import com.jyuzawa.onnxruntime_extern.OrtEnvCreationOptions;
import com.jyuzawa.onnxruntime_extern.onnxruntime_all_h;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class EnvironmentImpl extends ManagedImpl implements Environment {

    private final MemorySegment address;

    final MemorySegment memoryInfo;

    final MemorySegment ortAllocator;

    private final ValueContext valueContext;

    EnvironmentImpl(Builder builder) {
        super(builder.api, Arena.ofShared());
        try (Arena temporarySession = Arena.ofConfined()) {
            MemorySegment options = OrtEnvCreationOptions.allocate(temporarySession);
            OrtEnvCreationOptions.version(options, onnxruntime_all_h.ORT_API_VERSION());
            OrtEnvCreationOptions.logging_severity_level(options, builder.severityLevel.getNumber());
            if (builder.logId != null) {
                OrtEnvCreationOptions.log_id(options, temporarySession.allocateFrom(builder.logId));
            }
            OrtEnvCreationOptions.custom_logging_function(options, OnnxRuntimeLoggingLevel.LOG_CALLBACK);
            if (builder.logParameter != null) {
                OrtEnvCreationOptions.custom_logging_param(options, temporarySession.allocateFrom(builder.logParameter));
            }
            if (builder.useThreadingOptions) {
                MemorySegment threadingOptionsAddress = builder.newThreadingOptions(temporarySession);
                OrtEnvCreationOptions.threading_options(options, threadingOptionsAddress);
            }
            if (builder.config != null) {
                MemorySegment configKeyValuesPointer = temporarySession.allocate(C_POINTER);
                api.CreateKeyValuePairs.apply(configKeyValuesPointer);
                MemorySegment configKeyValues = configKeyValuesPointer.getAtIndex(C_POINTER, 0).reinterpret(C_POINTER.byteSize(), temporarySession, api.ReleaseKeyValuePairs::apply);
                for (Map.Entry<String, String> entry : builder.config.entrySet()) {
                    api.AddKeyValuePair.apply(configKeyValues, temporarySession.allocateFrom(entry.getKey()), temporarySession.allocateFrom(entry.getValue()));
                }
                OrtEnvCreationOptions.config_entries(options, configKeyValues);
            }
            this.address = api.create(arena, out -> api.CreateEnvWithOptions.apply(options, out), api.ReleaseEnv::apply);
            api.checkStatus(api.SetLanguageProjection.apply(address, ORT_PROJECTION_JAVA()));
            this.memoryInfo = api.create(arena, out -> api.CreateCpuMemoryInfo.apply(OrtArenaAllocator(), OrtMemTypeDefault(), out), api.ReleaseMemoryInfo::apply);
            Map<String, Long> arenaConfig = builder.arenaConfig;
            if (arenaConfig == null) {
                // docs say this should NOT be freed
                MemorySegment defaultAllocator = api.create(arena, out -> api.GetAllocatorWithDefaultOptions.apply(out));
                api.RegisterAllocator.apply(address, defaultAllocator);
            } else {
                int size = arenaConfig.size();
                MemorySegment keyArray = temporarySession.allocate(C_POINTER, size);
                MemorySegment valueArray = temporarySession.allocate(C_LONG, size);
                int i = 0;
                for (Map.Entry<String, Long> entry : arenaConfig.entrySet()) {
                    keyArray.setAtIndex(C_POINTER, i, temporarySession.allocateFrom(entry.getKey()));
                    valueArray.setAtIndex(C_LONG, i, entry.getValue());
                    i++;
                }
                MemorySegment arenaConfigAddress = api.create(temporarySession, out -> api.CreateArenaCfgV2.apply(keyArray, valueArray, size, out));
                api.checkStatus(api.CreateAndRegisterAllocator.apply(address, memoryInfo, arenaConfigAddress));
            }
            this.ortAllocator = api.create(arena, out -> api.GetSharedAllocator.apply(address, memoryInfo, out));
            this.valueContext = new ValueContext(api, ortAllocator, memoryInfo, true);
        }
    }

    // TODO: expose this once it actually returns something
    public Map<String, String> getAllocatorStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    MemorySegment address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Session.Builder newSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTelemetryEvents(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Builder implements Environment.Builder {

        private final ApiImpl api;

        private OnnxRuntimeLoggingLevel severityLevel;

        private String logId;

        private String logParameter;

        private boolean useThreadingOptions;

        private Boolean globalDenormalAsZero;

        private Integer globalInterOpNumThreads;

        private Integer globalIntraOpNumThreads;

        private Boolean globalSpinControl;

        private Map<String, Long> arenaConfig;

        private Map<String, String> config;

        Builder(ApiImpl api) {
            this.api = api;
            this.severityLevel = OnnxRuntimeLoggingLevel.DEFAULT;
            this.logId = "onnxruntime-java";
        }

        @Override
        public Builder setLogSeverityLevel(OnnxRuntimeLoggingLevel severityLevel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setLogId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setLogParameter(String logParameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setConfigMap(Map<String, String> config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setGlobalDenormalAsZero(boolean globalDenormalAsZero) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setGlobalInterOpNumThreads(int numThreads) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setGlobalIntraOpNumThreads(int numThreads) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setGlobalSpinControl(boolean globalSpinControl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder setArenaConfig(Map<String, Long> config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private MemorySegment newThreadingOptions(Arena arena) {
            MemorySegment threadingOptions = api.create(arena, out -> api.CreateThreadingOptions.apply(out), api.ReleaseThreadingOptions::apply);
            if (globalDenormalAsZero != null && Boolean.TRUE.equals(globalSpinControl)) {
                api.checkStatus(api.SetGlobalDenormalAsZero.apply(threadingOptions));
            }
            if (globalSpinControl != null) {
                api.checkStatus(api.SetGlobalSpinControl.apply(threadingOptions, globalSpinControl ? 1 : 0));
            }
            if (globalInterOpNumThreads != null) {
                api.checkStatus(api.SetGlobalInterOpNumThreads.apply(threadingOptions, globalInterOpNumThreads));
            }
            if (globalIntraOpNumThreads != null) {
                api.checkStatus(api.SetGlobalIntraOpNumThreads.apply(threadingOptions, globalIntraOpNumThreads));
            }
            return threadingOptions;
        }

        @Override
        public Environment build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public OnnxTensor newTensor(OnnxTensorElementDataType type, List<Long> shape, MemorySegment memorySegment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OnnxTensor newTensor(OnnxTensorElementDataType type, List<Long> shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
