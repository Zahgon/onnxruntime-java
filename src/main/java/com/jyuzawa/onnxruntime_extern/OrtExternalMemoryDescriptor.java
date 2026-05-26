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
 * struct OrtExternalMemoryDescriptor {
 *     uint32_t version;
 *     OrtExternalMemoryHandleType handle_type;
 *     void *native_handle;
 *     size_t size_bytes;
 *     size_t offset_bytes;
 * }
 * }
 */
public class OrtExternalMemoryDescriptor {

    OrtExternalMemoryDescriptor() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("version"), onnxruntime_all_h.C_INT.withName("handle_type"), onnxruntime_all_h.C_POINTER.withName("native_handle"), onnxruntime_all_h.C_LONG.withName("size_bytes"), onnxruntime_all_h.C_LONG.withName("offset_bytes")).withName("OrtExternalMemoryDescriptor");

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

    private static final OfInt handle_type$LAYOUT = (OfInt) $LAYOUT.select(groupElement("handle_type"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtExternalMemoryHandleType handle_type
     * }
     */
    public static final OfInt handle_type$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long handle_type$OFFSET = $LAYOUT.byteOffset(groupElement("handle_type"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtExternalMemoryHandleType handle_type
     * }
     */
    public static final long handle_type$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtExternalMemoryHandleType handle_type
     * }
     */
    public static int handle_type(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtExternalMemoryHandleType handle_type
     * }
     */
    public static void handle_type(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout native_handle$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("native_handle"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *native_handle
     * }
     */
    public static final AddressLayout native_handle$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long native_handle$OFFSET = $LAYOUT.byteOffset(groupElement("native_handle"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *native_handle
     * }
     */
    public static final long native_handle$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *native_handle
     * }
     */
    public static MemorySegment native_handle(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *native_handle
     * }
     */
    public static void native_handle(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfLong size_bytes$LAYOUT = (OfLong) $LAYOUT.select(groupElement("size_bytes"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t size_bytes
     * }
     */
    public static final OfLong size_bytes$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long size_bytes$OFFSET = $LAYOUT.byteOffset(groupElement("size_bytes"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t size_bytes
     * }
     */
    public static final long size_bytes$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t size_bytes
     * }
     */
    public static long size_bytes(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t size_bytes
     * }
     */
    public static void size_bytes(MemorySegment struct, long fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfLong offset_bytes$LAYOUT = (OfLong) $LAYOUT.select(groupElement("offset_bytes"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t offset_bytes
     * }
     */
    public static final OfLong offset_bytes$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long offset_bytes$OFFSET = $LAYOUT.byteOffset(groupElement("offset_bytes"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t offset_bytes
     * }
     */
    public static final long offset_bytes$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t offset_bytes
     * }
     */
    public static long offset_bytes(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t offset_bytes
     * }
     */
    public static void offset_bytes(MemorySegment struct, long fieldValue) {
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
