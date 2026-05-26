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
 * struct OrtROCMProviderOptions {
 *     int device_id;
 *     int miopen_conv_exhaustive_search;
 *     size_t gpu_mem_limit;
 *     int arena_extend_strategy;
 *     int do_copy_in_default_stream;
 *     int has_user_compute_stream;
 *     void *user_compute_stream;
 *     OrtArenaCfg *default_memory_arena_cfg;
 *     int enable_hip_graph;
 *     int tunable_op_enable;
 *     int tunable_op_tuning_enable;
 *     int tunable_op_max_tuning_duration_ms;
 * }
 * }
 */
public class OrtROCMProviderOptions {

    OrtROCMProviderOptions() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("device_id"), onnxruntime_all_h.C_INT.withName("miopen_conv_exhaustive_search"), onnxruntime_all_h.C_LONG.withName("gpu_mem_limit"), onnxruntime_all_h.C_INT.withName("arena_extend_strategy"), onnxruntime_all_h.C_INT.withName("do_copy_in_default_stream"), onnxruntime_all_h.C_INT.withName("has_user_compute_stream"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("user_compute_stream"), onnxruntime_all_h.C_POINTER.withName("default_memory_arena_cfg"), onnxruntime_all_h.C_INT.withName("enable_hip_graph"), onnxruntime_all_h.C_INT.withName("tunable_op_enable"), onnxruntime_all_h.C_INT.withName("tunable_op_tuning_enable"), onnxruntime_all_h.C_INT.withName("tunable_op_max_tuning_duration_ms")).withName("OrtROCMProviderOptions");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt device_id$LAYOUT = (OfInt) $LAYOUT.select(groupElement("device_id"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int device_id
     * }
     */
    public static final OfInt device_id$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long device_id$OFFSET = $LAYOUT.byteOffset(groupElement("device_id"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int device_id
     * }
     */
    public static final long device_id$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int device_id
     * }
     */
    public static int device_id(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int device_id
     * }
     */
    public static void device_id(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt miopen_conv_exhaustive_search$LAYOUT = (OfInt) $LAYOUT.select(groupElement("miopen_conv_exhaustive_search"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int miopen_conv_exhaustive_search
     * }
     */
    public static final OfInt miopen_conv_exhaustive_search$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long miopen_conv_exhaustive_search$OFFSET = $LAYOUT.byteOffset(groupElement("miopen_conv_exhaustive_search"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int miopen_conv_exhaustive_search
     * }
     */
    public static final long miopen_conv_exhaustive_search$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int miopen_conv_exhaustive_search
     * }
     */
    public static int miopen_conv_exhaustive_search(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int miopen_conv_exhaustive_search
     * }
     */
    public static void miopen_conv_exhaustive_search(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfLong gpu_mem_limit$LAYOUT = (OfLong) $LAYOUT.select(groupElement("gpu_mem_limit"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t gpu_mem_limit
     * }
     */
    public static final OfLong gpu_mem_limit$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long gpu_mem_limit$OFFSET = $LAYOUT.byteOffset(groupElement("gpu_mem_limit"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t gpu_mem_limit
     * }
     */
    public static final long gpu_mem_limit$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t gpu_mem_limit
     * }
     */
    public static long gpu_mem_limit(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t gpu_mem_limit
     * }
     */
    public static void gpu_mem_limit(MemorySegment struct, long fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt arena_extend_strategy$LAYOUT = (OfInt) $LAYOUT.select(groupElement("arena_extend_strategy"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int arena_extend_strategy
     * }
     */
    public static final OfInt arena_extend_strategy$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long arena_extend_strategy$OFFSET = $LAYOUT.byteOffset(groupElement("arena_extend_strategy"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int arena_extend_strategy
     * }
     */
    public static final long arena_extend_strategy$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int arena_extend_strategy
     * }
     */
    public static int arena_extend_strategy(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int arena_extend_strategy
     * }
     */
    public static void arena_extend_strategy(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt do_copy_in_default_stream$LAYOUT = (OfInt) $LAYOUT.select(groupElement("do_copy_in_default_stream"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int do_copy_in_default_stream
     * }
     */
    public static final OfInt do_copy_in_default_stream$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long do_copy_in_default_stream$OFFSET = $LAYOUT.byteOffset(groupElement("do_copy_in_default_stream"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int do_copy_in_default_stream
     * }
     */
    public static final long do_copy_in_default_stream$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int do_copy_in_default_stream
     * }
     */
    public static int do_copy_in_default_stream(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int do_copy_in_default_stream
     * }
     */
    public static void do_copy_in_default_stream(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt has_user_compute_stream$LAYOUT = (OfInt) $LAYOUT.select(groupElement("has_user_compute_stream"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int has_user_compute_stream
     * }
     */
    public static final OfInt has_user_compute_stream$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long has_user_compute_stream$OFFSET = $LAYOUT.byteOffset(groupElement("has_user_compute_stream"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int has_user_compute_stream
     * }
     */
    public static final long has_user_compute_stream$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int has_user_compute_stream
     * }
     */
    public static int has_user_compute_stream(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int has_user_compute_stream
     * }
     */
    public static void has_user_compute_stream(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout user_compute_stream$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("user_compute_stream"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *user_compute_stream
     * }
     */
    public static final AddressLayout user_compute_stream$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long user_compute_stream$OFFSET = $LAYOUT.byteOffset(groupElement("user_compute_stream"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *user_compute_stream
     * }
     */
    public static final long user_compute_stream$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *user_compute_stream
     * }
     */
    public static MemorySegment user_compute_stream(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *user_compute_stream
     * }
     */
    public static void user_compute_stream(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout default_memory_arena_cfg$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("default_memory_arena_cfg"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtArenaCfg *default_memory_arena_cfg
     * }
     */
    public static final AddressLayout default_memory_arena_cfg$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long default_memory_arena_cfg$OFFSET = $LAYOUT.byteOffset(groupElement("default_memory_arena_cfg"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtArenaCfg *default_memory_arena_cfg
     * }
     */
    public static final long default_memory_arena_cfg$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtArenaCfg *default_memory_arena_cfg
     * }
     */
    public static MemorySegment default_memory_arena_cfg(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtArenaCfg *default_memory_arena_cfg
     * }
     */
    public static void default_memory_arena_cfg(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt enable_hip_graph$LAYOUT = (OfInt) $LAYOUT.select(groupElement("enable_hip_graph"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int enable_hip_graph
     * }
     */
    public static final OfInt enable_hip_graph$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long enable_hip_graph$OFFSET = $LAYOUT.byteOffset(groupElement("enable_hip_graph"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int enable_hip_graph
     * }
     */
    public static final long enable_hip_graph$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int enable_hip_graph
     * }
     */
    public static int enable_hip_graph(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int enable_hip_graph
     * }
     */
    public static void enable_hip_graph(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt tunable_op_enable$LAYOUT = (OfInt) $LAYOUT.select(groupElement("tunable_op_enable"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int tunable_op_enable
     * }
     */
    public static final OfInt tunable_op_enable$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long tunable_op_enable$OFFSET = $LAYOUT.byteOffset(groupElement("tunable_op_enable"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int tunable_op_enable
     * }
     */
    public static final long tunable_op_enable$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int tunable_op_enable
     * }
     */
    public static int tunable_op_enable(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int tunable_op_enable
     * }
     */
    public static void tunable_op_enable(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt tunable_op_tuning_enable$LAYOUT = (OfInt) $LAYOUT.select(groupElement("tunable_op_tuning_enable"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int tunable_op_tuning_enable
     * }
     */
    public static final OfInt tunable_op_tuning_enable$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long tunable_op_tuning_enable$OFFSET = $LAYOUT.byteOffset(groupElement("tunable_op_tuning_enable"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int tunable_op_tuning_enable
     * }
     */
    public static final long tunable_op_tuning_enable$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int tunable_op_tuning_enable
     * }
     */
    public static int tunable_op_tuning_enable(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int tunable_op_tuning_enable
     * }
     */
    public static void tunable_op_tuning_enable(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt tunable_op_max_tuning_duration_ms$LAYOUT = (OfInt) $LAYOUT.select(groupElement("tunable_op_max_tuning_duration_ms"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int tunable_op_max_tuning_duration_ms
     * }
     */
    public static final OfInt tunable_op_max_tuning_duration_ms$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long tunable_op_max_tuning_duration_ms$OFFSET = $LAYOUT.byteOffset(groupElement("tunable_op_max_tuning_duration_ms"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int tunable_op_max_tuning_duration_ms
     * }
     */
    public static final long tunable_op_max_tuning_duration_ms$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int tunable_op_max_tuning_duration_ms
     * }
     */
    public static int tunable_op_max_tuning_duration_ms(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int tunable_op_max_tuning_duration_ms
     * }
     */
    public static void tunable_op_max_tuning_duration_ms(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtains a slice of {@code arrayParam} which selects the array element at {@code index}.
     * The returned segment has address {@code arrayParam.address() + index * layout().byteSize()}
     */
    public static MemorySegment asSlice(MemorySegment array, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The size (in bytes) of this struct
     */
    public static long sizeof() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allocate a segment of size {@code layout().byteSize()} using {@code allocator}
     */
    public static MemorySegment allocate(SegmentAllocator allocator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allocate an array of size {@code elementCount} using {@code allocator}.
     * The returned segment has size {@code elementCount * layout().byteSize()}.
     */
    public static MemorySegment allocateArray(long elementCount, SegmentAllocator allocator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reinterprets {@code addr} using target {@code arena} and {@code cleanupAction} (if any).
     * The returned segment has size {@code layout().byteSize()}
     */
    public static MemorySegment reinterpret(MemorySegment addr, Arena arena, Consumer<MemorySegment> cleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reinterprets {@code addr} using target {@code arena} and {@code cleanupAction} (if any).
     * The returned segment has size {@code elementCount * layout().byteSize()}
     */
    public static MemorySegment reinterpret(MemorySegment addr, long elementCount, Arena arena, Consumer<MemorySegment> cleanup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
