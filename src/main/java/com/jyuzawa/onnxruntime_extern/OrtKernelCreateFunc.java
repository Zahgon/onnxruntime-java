/*
 * Copyright (c) 2026 James Yuzawa (https://www.jyuzawa.com/)
 * SPDX-License-Identifier: MIT
 */
package com.jyuzawa.onnxruntime_extern;

import static java.lang.foreign.MemoryLayout.PathElement.*;
import static java.lang.foreign.ValueLayout.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * {@snippet lang=c :
 * typedef OrtStatus *(*OrtKernelCreateFunc)(void *, const OrtKernelInfo *, OrtKernelImpl **)
 * }
 */
public final class OrtKernelCreateFunc {

    private OrtKernelCreateFunc() {
        // Should not be called directly
    }

    /**
     * The function pointer signature, expressed as a functional interface
     */
    public interface Function {

        MemorySegment apply(MemorySegment kernel_create_func_state, MemorySegment info, MemorySegment kernel_out);
    }

    private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

    /**
     * The descriptor of this function pointer
     */
    public static FunctionDescriptor descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OrtKernelCreateFunc.Function.class, "apply", $DESC);

    /**
     * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
     * The lifetime of the returned segment is managed by {@code arena}
     */
    public static MemorySegment allocate(OrtKernelCreateFunc.Function fi, Arena arena) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

    /**
     * Invoke the upcall stub {@code funcPtr}, with given parameters
     */
    public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment kernel_create_func_state, MemorySegment info, MemorySegment kernel_out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
