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
 * struct OrtMIGraphXProviderOptions {
 *     int device_id;
 *     int migraphx_fp16_enable;
 *     int migraphx_fp8_enable;
 *     int migraphx_int8_enable;
 *     int migraphx_use_native_calibration_table;
 *     const char *migraphx_int8_calibration_table_name;
 *     int migraphx_save_compiled_model;
 *     const char *migraphx_save_model_path;
 *     int migraphx_load_compiled_model;
 *     const char *migraphx_load_model_path;
 *     bool migraphx_exhaustive_tune;
 *     size_t migraphx_mem_limit;
 *     int migraphx_arena_extend_strategy;
 * }
 * }
 */
public class OrtMIGraphXProviderOptions {

    OrtMIGraphXProviderOptions() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("device_id"), onnxruntime_all_h.C_INT.withName("migraphx_fp16_enable"), onnxruntime_all_h.C_INT.withName("migraphx_fp8_enable"), onnxruntime_all_h.C_INT.withName("migraphx_int8_enable"), onnxruntime_all_h.C_INT.withName("migraphx_use_native_calibration_table"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("migraphx_int8_calibration_table_name"), onnxruntime_all_h.C_INT.withName("migraphx_save_compiled_model"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("migraphx_save_model_path"), onnxruntime_all_h.C_INT.withName("migraphx_load_compiled_model"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("migraphx_load_model_path"), onnxruntime_all_h.C_BOOL.withName("migraphx_exhaustive_tune"), MemoryLayout.paddingLayout(7), onnxruntime_all_h.C_LONG.withName("migraphx_mem_limit"), onnxruntime_all_h.C_INT.withName("migraphx_arena_extend_strategy"), MemoryLayout.paddingLayout(4)).withName("OrtMIGraphXProviderOptions");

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

    private static final OfInt migraphx_fp16_enable$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_fp16_enable"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_fp16_enable
     * }
     */
    public static final OfInt migraphx_fp16_enable$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_fp16_enable$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_fp16_enable"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_fp16_enable
     * }
     */
    public static final long migraphx_fp16_enable$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_fp16_enable
     * }
     */
    public static int migraphx_fp16_enable(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_fp16_enable
     * }
     */
    public static void migraphx_fp16_enable(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_fp8_enable$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_fp8_enable"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_fp8_enable
     * }
     */
    public static final OfInt migraphx_fp8_enable$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_fp8_enable$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_fp8_enable"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_fp8_enable
     * }
     */
    public static final long migraphx_fp8_enable$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_fp8_enable
     * }
     */
    public static int migraphx_fp8_enable(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_fp8_enable
     * }
     */
    public static void migraphx_fp8_enable(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_int8_enable$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_int8_enable"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_int8_enable
     * }
     */
    public static final OfInt migraphx_int8_enable$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_int8_enable$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_int8_enable"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_int8_enable
     * }
     */
    public static final long migraphx_int8_enable$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_int8_enable
     * }
     */
    public static int migraphx_int8_enable(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_int8_enable
     * }
     */
    public static void migraphx_int8_enable(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_use_native_calibration_table$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_use_native_calibration_table"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_use_native_calibration_table
     * }
     */
    public static final OfInt migraphx_use_native_calibration_table$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_use_native_calibration_table$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_use_native_calibration_table"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_use_native_calibration_table
     * }
     */
    public static final long migraphx_use_native_calibration_table$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_use_native_calibration_table
     * }
     */
    public static int migraphx_use_native_calibration_table(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_use_native_calibration_table
     * }
     */
    public static void migraphx_use_native_calibration_table(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout migraphx_int8_calibration_table_name$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("migraphx_int8_calibration_table_name"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *migraphx_int8_calibration_table_name
     * }
     */
    public static final AddressLayout migraphx_int8_calibration_table_name$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_int8_calibration_table_name$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_int8_calibration_table_name"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *migraphx_int8_calibration_table_name
     * }
     */
    public static final long migraphx_int8_calibration_table_name$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *migraphx_int8_calibration_table_name
     * }
     */
    public static MemorySegment migraphx_int8_calibration_table_name(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *migraphx_int8_calibration_table_name
     * }
     */
    public static void migraphx_int8_calibration_table_name(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_save_compiled_model$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_save_compiled_model"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_save_compiled_model
     * }
     */
    public static final OfInt migraphx_save_compiled_model$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_save_compiled_model$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_save_compiled_model"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_save_compiled_model
     * }
     */
    public static final long migraphx_save_compiled_model$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_save_compiled_model
     * }
     */
    public static int migraphx_save_compiled_model(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_save_compiled_model
     * }
     */
    public static void migraphx_save_compiled_model(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout migraphx_save_model_path$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("migraphx_save_model_path"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *migraphx_save_model_path
     * }
     */
    public static final AddressLayout migraphx_save_model_path$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_save_model_path$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_save_model_path"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *migraphx_save_model_path
     * }
     */
    public static final long migraphx_save_model_path$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *migraphx_save_model_path
     * }
     */
    public static MemorySegment migraphx_save_model_path(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *migraphx_save_model_path
     * }
     */
    public static void migraphx_save_model_path(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_load_compiled_model$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_load_compiled_model"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_load_compiled_model
     * }
     */
    public static final OfInt migraphx_load_compiled_model$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_load_compiled_model$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_load_compiled_model"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_load_compiled_model
     * }
     */
    public static final long migraphx_load_compiled_model$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_load_compiled_model
     * }
     */
    public static int migraphx_load_compiled_model(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_load_compiled_model
     * }
     */
    public static void migraphx_load_compiled_model(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout migraphx_load_model_path$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("migraphx_load_model_path"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *migraphx_load_model_path
     * }
     */
    public static final AddressLayout migraphx_load_model_path$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_load_model_path$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_load_model_path"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *migraphx_load_model_path
     * }
     */
    public static final long migraphx_load_model_path$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *migraphx_load_model_path
     * }
     */
    public static MemorySegment migraphx_load_model_path(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *migraphx_load_model_path
     * }
     */
    public static void migraphx_load_model_path(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfBoolean migraphx_exhaustive_tune$LAYOUT = (OfBoolean) $LAYOUT.select(groupElement("migraphx_exhaustive_tune"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool migraphx_exhaustive_tune
     * }
     */
    public static final OfBoolean migraphx_exhaustive_tune$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_exhaustive_tune$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_exhaustive_tune"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool migraphx_exhaustive_tune
     * }
     */
    public static final long migraphx_exhaustive_tune$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool migraphx_exhaustive_tune
     * }
     */
    public static boolean migraphx_exhaustive_tune(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool migraphx_exhaustive_tune
     * }
     */
    public static void migraphx_exhaustive_tune(MemorySegment struct, boolean fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfLong migraphx_mem_limit$LAYOUT = (OfLong) $LAYOUT.select(groupElement("migraphx_mem_limit"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t migraphx_mem_limit
     * }
     */
    public static final OfLong migraphx_mem_limit$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_mem_limit$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_mem_limit"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t migraphx_mem_limit
     * }
     */
    public static final long migraphx_mem_limit$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t migraphx_mem_limit
     * }
     */
    public static long migraphx_mem_limit(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t migraphx_mem_limit
     * }
     */
    public static void migraphx_mem_limit(MemorySegment struct, long fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt migraphx_arena_extend_strategy$LAYOUT = (OfInt) $LAYOUT.select(groupElement("migraphx_arena_extend_strategy"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int migraphx_arena_extend_strategy
     * }
     */
    public static final OfInt migraphx_arena_extend_strategy$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long migraphx_arena_extend_strategy$OFFSET = $LAYOUT.byteOffset(groupElement("migraphx_arena_extend_strategy"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int migraphx_arena_extend_strategy
     * }
     */
    public static final long migraphx_arena_extend_strategy$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int migraphx_arena_extend_strategy
     * }
     */
    public static int migraphx_arena_extend_strategy(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int migraphx_arena_extend_strategy
     * }
     */
    public static void migraphx_arena_extend_strategy(MemorySegment struct, int fieldValue) {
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
