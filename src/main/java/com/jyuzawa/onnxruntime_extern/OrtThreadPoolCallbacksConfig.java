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
 * struct OrtThreadPoolCallbacksConfig {
 *     uint32_t version;
 *     OrtThreadPoolWorkEnqueueFn on_enqueue;
 *     OrtThreadPoolWorkStartFn on_start_work;
 *     OrtThreadPoolWorkStopFn on_stop_work;
 *     OrtThreadPoolWorkAbandonFn on_abandon;
 *     void *user_context;
 * }
 * }
 */
public class OrtThreadPoolCallbacksConfig {

    OrtThreadPoolCallbacksConfig() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("version"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("on_enqueue"), onnxruntime_all_h.C_POINTER.withName("on_start_work"), onnxruntime_all_h.C_POINTER.withName("on_stop_work"), onnxruntime_all_h.C_POINTER.withName("on_abandon"), onnxruntime_all_h.C_POINTER.withName("user_context")).withName("OrtThreadPoolCallbacksConfig");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt version$LAYOUT = (OfInt) $LAYOUT.select(groupElement("version"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t version
     * }
     */
    public static final OfInt version$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long version$OFFSET = $LAYOUT.byteOffset(groupElement("version"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t version
     * }
     */
    public static final long version$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t version
     * }
     */
    public static int version(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t version
     * }
     */
    public static void version(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout on_enqueue$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("on_enqueue"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkEnqueueFn on_enqueue
     * }
     */
    public static final AddressLayout on_enqueue$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long on_enqueue$OFFSET = $LAYOUT.byteOffset(groupElement("on_enqueue"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkEnqueueFn on_enqueue
     * }
     */
    public static final long on_enqueue$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkEnqueueFn on_enqueue
     * }
     */
    public static MemorySegment on_enqueue(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkEnqueueFn on_enqueue
     * }
     */
    public static void on_enqueue(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout on_start_work$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("on_start_work"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStartFn on_start_work
     * }
     */
    public static final AddressLayout on_start_work$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long on_start_work$OFFSET = $LAYOUT.byteOffset(groupElement("on_start_work"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStartFn on_start_work
     * }
     */
    public static final long on_start_work$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStartFn on_start_work
     * }
     */
    public static MemorySegment on_start_work(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStartFn on_start_work
     * }
     */
    public static void on_start_work(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout on_stop_work$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("on_stop_work"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStopFn on_stop_work
     * }
     */
    public static final AddressLayout on_stop_work$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long on_stop_work$OFFSET = $LAYOUT.byteOffset(groupElement("on_stop_work"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStopFn on_stop_work
     * }
     */
    public static final long on_stop_work$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStopFn on_stop_work
     * }
     */
    public static MemorySegment on_stop_work(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkStopFn on_stop_work
     * }
     */
    public static void on_stop_work(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout on_abandon$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("on_abandon"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkAbandonFn on_abandon
     * }
     */
    public static final AddressLayout on_abandon$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long on_abandon$OFFSET = $LAYOUT.byteOffset(groupElement("on_abandon"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkAbandonFn on_abandon
     * }
     */
    public static final long on_abandon$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkAbandonFn on_abandon
     * }
     */
    public static MemorySegment on_abandon(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtThreadPoolWorkAbandonFn on_abandon
     * }
     */
    public static void on_abandon(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout user_context$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("user_context"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *user_context
     * }
     */
    public static final AddressLayout user_context$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long user_context$OFFSET = $LAYOUT.byteOffset(groupElement("user_context"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *user_context
     * }
     */
    public static final long user_context$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *user_context
     * }
     */
    public static MemorySegment user_context(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *user_context
     * }
     */
    public static void user_context(MemorySegment struct, MemorySegment fieldValue) {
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
