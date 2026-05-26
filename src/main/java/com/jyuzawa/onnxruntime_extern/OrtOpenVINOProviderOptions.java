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
 * struct OrtOpenVINOProviderOptions {
 *     const char *device_type;
 *     unsigned char enable_npu_fast_compile;
 *     const char *device_id;
 *     size_t num_of_threads;
 *     const char *cache_dir;
 *     void *context;
 *     unsigned char enable_opencl_throttling;
 *     unsigned char enable_dynamic_shapes;
 * }
 * }
 */
public class OrtOpenVINOProviderOptions {

    OrtOpenVINOProviderOptions() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_POINTER.withName("device_type"), onnxruntime_all_h.C_CHAR.withName("enable_npu_fast_compile"), MemoryLayout.paddingLayout(7), onnxruntime_all_h.C_POINTER.withName("device_id"), onnxruntime_all_h.C_LONG.withName("num_of_threads"), onnxruntime_all_h.C_POINTER.withName("cache_dir"), onnxruntime_all_h.C_POINTER.withName("context"), onnxruntime_all_h.C_CHAR.withName("enable_opencl_throttling"), onnxruntime_all_h.C_CHAR.withName("enable_dynamic_shapes"), MemoryLayout.paddingLayout(6)).withName("OrtOpenVINOProviderOptions");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout device_type$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("device_type"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *device_type
     * }
     */
    public static final AddressLayout device_type$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long device_type$OFFSET = $LAYOUT.byteOffset(groupElement("device_type"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *device_type
     * }
     */
    public static final long device_type$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *device_type
     * }
     */
    public static MemorySegment device_type(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *device_type
     * }
     */
    public static void device_type(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfByte enable_npu_fast_compile$LAYOUT = (OfByte) $LAYOUT.select(groupElement("enable_npu_fast_compile"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * unsigned char enable_npu_fast_compile
     * }
     */
    public static final OfByte enable_npu_fast_compile$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long enable_npu_fast_compile$OFFSET = $LAYOUT.byteOffset(groupElement("enable_npu_fast_compile"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * unsigned char enable_npu_fast_compile
     * }
     */
    public static final long enable_npu_fast_compile$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * unsigned char enable_npu_fast_compile
     * }
     */
    public static byte enable_npu_fast_compile(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * unsigned char enable_npu_fast_compile
     * }
     */
    public static void enable_npu_fast_compile(MemorySegment struct, byte fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout device_id$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("device_id"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *device_id
     * }
     */
    public static final AddressLayout device_id$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long device_id$OFFSET = $LAYOUT.byteOffset(groupElement("device_id"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *device_id
     * }
     */
    public static final long device_id$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *device_id
     * }
     */
    public static MemorySegment device_id(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *device_id
     * }
     */
    public static void device_id(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfLong num_of_threads$LAYOUT = (OfLong) $LAYOUT.select(groupElement("num_of_threads"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t num_of_threads
     * }
     */
    public static final OfLong num_of_threads$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long num_of_threads$OFFSET = $LAYOUT.byteOffset(groupElement("num_of_threads"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t num_of_threads
     * }
     */
    public static final long num_of_threads$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t num_of_threads
     * }
     */
    public static long num_of_threads(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t num_of_threads
     * }
     */
    public static void num_of_threads(MemorySegment struct, long fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout cache_dir$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("cache_dir"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *cache_dir
     * }
     */
    public static final AddressLayout cache_dir$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long cache_dir$OFFSET = $LAYOUT.byteOffset(groupElement("cache_dir"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *cache_dir
     * }
     */
    public static final long cache_dir$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *cache_dir
     * }
     */
    public static MemorySegment cache_dir(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *cache_dir
     * }
     */
    public static void cache_dir(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout context$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("context"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *context
     * }
     */
    public static final AddressLayout context$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long context$OFFSET = $LAYOUT.byteOffset(groupElement("context"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *context
     * }
     */
    public static final long context$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *context
     * }
     */
    public static MemorySegment context(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *context
     * }
     */
    public static void context(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfByte enable_opencl_throttling$LAYOUT = (OfByte) $LAYOUT.select(groupElement("enable_opencl_throttling"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * unsigned char enable_opencl_throttling
     * }
     */
    public static final OfByte enable_opencl_throttling$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long enable_opencl_throttling$OFFSET = $LAYOUT.byteOffset(groupElement("enable_opencl_throttling"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * unsigned char enable_opencl_throttling
     * }
     */
    public static final long enable_opencl_throttling$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * unsigned char enable_opencl_throttling
     * }
     */
    public static byte enable_opencl_throttling(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * unsigned char enable_opencl_throttling
     * }
     */
    public static void enable_opencl_throttling(MemorySegment struct, byte fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfByte enable_dynamic_shapes$LAYOUT = (OfByte) $LAYOUT.select(groupElement("enable_dynamic_shapes"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * unsigned char enable_dynamic_shapes
     * }
     */
    public static final OfByte enable_dynamic_shapes$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long enable_dynamic_shapes$OFFSET = $LAYOUT.byteOffset(groupElement("enable_dynamic_shapes"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * unsigned char enable_dynamic_shapes
     * }
     */
    public static final long enable_dynamic_shapes$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * unsigned char enable_dynamic_shapes
     * }
     */
    public static byte enable_dynamic_shapes(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * unsigned char enable_dynamic_shapes
     * }
     */
    public static void enable_dynamic_shapes(MemorySegment struct, byte fieldValue) {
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
