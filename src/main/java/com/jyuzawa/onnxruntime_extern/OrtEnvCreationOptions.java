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
 * struct OrtEnvCreationOptions {
 *     uint32_t version;
 *     int32_t logging_severity_level;
 *     const char *log_id;
 *     OrtLoggingFunction custom_logging_function;
 *     void *custom_logging_param;
 *     const OrtThreadingOptions *threading_options;
 *     const OrtKeyValuePairs *config_entries;
 * }
 * }
 */
public class OrtEnvCreationOptions {

    OrtEnvCreationOptions() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("version"), onnxruntime_all_h.C_INT.withName("logging_severity_level"), onnxruntime_all_h.C_POINTER.withName("log_id"), onnxruntime_all_h.C_POINTER.withName("custom_logging_function"), onnxruntime_all_h.C_POINTER.withName("custom_logging_param"), onnxruntime_all_h.C_POINTER.withName("threading_options"), onnxruntime_all_h.C_POINTER.withName("config_entries")).withName("OrtEnvCreationOptions");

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

    private static final OfInt logging_severity_level$LAYOUT = (OfInt) $LAYOUT.select(groupElement("logging_severity_level"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int32_t logging_severity_level
     * }
     */
    public static final OfInt logging_severity_level$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long logging_severity_level$OFFSET = $LAYOUT.byteOffset(groupElement("logging_severity_level"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int32_t logging_severity_level
     * }
     */
    public static final long logging_severity_level$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int32_t logging_severity_level
     * }
     */
    public static int logging_severity_level(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int32_t logging_severity_level
     * }
     */
    public static void logging_severity_level(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout log_id$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("log_id"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *log_id
     * }
     */
    public static final AddressLayout log_id$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long log_id$OFFSET = $LAYOUT.byteOffset(groupElement("log_id"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *log_id
     * }
     */
    public static final long log_id$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *log_id
     * }
     */
    public static MemorySegment log_id(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *log_id
     * }
     */
    public static void log_id(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout custom_logging_function$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("custom_logging_function"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtLoggingFunction custom_logging_function
     * }
     */
    public static final AddressLayout custom_logging_function$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long custom_logging_function$OFFSET = $LAYOUT.byteOffset(groupElement("custom_logging_function"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtLoggingFunction custom_logging_function
     * }
     */
    public static final long custom_logging_function$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtLoggingFunction custom_logging_function
     * }
     */
    public static MemorySegment custom_logging_function(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtLoggingFunction custom_logging_function
     * }
     */
    public static void custom_logging_function(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout custom_logging_param$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("custom_logging_param"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *custom_logging_param
     * }
     */
    public static final AddressLayout custom_logging_param$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long custom_logging_param$OFFSET = $LAYOUT.byteOffset(groupElement("custom_logging_param"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *custom_logging_param
     * }
     */
    public static final long custom_logging_param$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *custom_logging_param
     * }
     */
    public static MemorySegment custom_logging_param(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *custom_logging_param
     * }
     */
    public static void custom_logging_param(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout threading_options$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("threading_options"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const OrtThreadingOptions *threading_options
     * }
     */
    public static final AddressLayout threading_options$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long threading_options$OFFSET = $LAYOUT.byteOffset(groupElement("threading_options"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const OrtThreadingOptions *threading_options
     * }
     */
    public static final long threading_options$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const OrtThreadingOptions *threading_options
     * }
     */
    public static MemorySegment threading_options(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const OrtThreadingOptions *threading_options
     * }
     */
    public static void threading_options(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final AddressLayout config_entries$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("config_entries"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const OrtKeyValuePairs *config_entries
     * }
     */
    public static final AddressLayout config_entries$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long config_entries$OFFSET = $LAYOUT.byteOffset(groupElement("config_entries"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const OrtKeyValuePairs *config_entries
     * }
     */
    public static final long config_entries$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const OrtKeyValuePairs *config_entries
     * }
     */
    public static MemorySegment config_entries(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const OrtKeyValuePairs *config_entries
     * }
     */
    public static void config_entries(MemorySegment struct, MemorySegment fieldValue) {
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
