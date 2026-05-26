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
 * struct OrtResourceCount {
 *     uint32_t kind;
 *     uint32_t reserved;
 *     union {
 *         uint64_t total_bytes;
 *         uint64_t reserved_words[6];
 *     } value;
 * }
 * }
 */
public class OrtResourceCount {

    OrtResourceCount() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("kind"), onnxruntime_all_h.C_INT.withName("reserved"), OrtResourceCount.value.layout().withName("value")).withName("OrtResourceCount");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt kind$LAYOUT = (OfInt) $LAYOUT.select(groupElement("kind"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t kind
     * }
     */
    public static final OfInt kind$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long kind$OFFSET = $LAYOUT.byteOffset(groupElement("kind"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t kind
     * }
     */
    public static final long kind$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t kind
     * }
     */
    public static int kind(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t kind
     * }
     */
    public static void kind(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt reserved$LAYOUT = (OfInt) $LAYOUT.select(groupElement("reserved"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t reserved
     * }
     */
    public static final OfInt reserved$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long reserved$OFFSET = $LAYOUT.byteOffset(groupElement("reserved"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t reserved
     * }
     */
    public static final long reserved$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t reserved
     * }
     */
    public static int reserved(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t reserved
     * }
     */
    public static void reserved(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * union {
     *     uint64_t total_bytes;
     *     uint64_t reserved_words[6];
     * }
     * }
     */
    public static class value {

        value() {
            // Should not be called directly
        }

        private static final GroupLayout $LAYOUT = MemoryLayout.unionLayout(onnxruntime_all_h.C_LONG.withName("total_bytes"), MemoryLayout.sequenceLayout(6, onnxruntime_all_h.C_LONG).withName("reserved_words")).withName("$anon$983:3");

        /**
         * The layout of this union
         */
        public static final GroupLayout layout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final OfLong total_bytes$LAYOUT = (OfLong) $LAYOUT.select(groupElement("total_bytes"));

        /**
         * Layout for field:
         * {@snippet lang=c :
         * uint64_t total_bytes
         * }
         */
        public static final OfLong total_bytes$layout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final long total_bytes$OFFSET = $LAYOUT.byteOffset(groupElement("total_bytes"));

        /**
         * Offset for field:
         * {@snippet lang=c :
         * uint64_t total_bytes
         * }
         */
        public static final long total_bytes$offset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for field:
         * {@snippet lang=c :
         * uint64_t total_bytes
         * }
         */
        public static long total_bytes(MemorySegment union) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for field:
         * {@snippet lang=c :
         * uint64_t total_bytes
         * }
         */
        public static void total_bytes(MemorySegment union, long fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final SequenceLayout reserved_words$LAYOUT = (SequenceLayout) $LAYOUT.select(groupElement("reserved_words"));

        /**
         * Layout for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static final SequenceLayout reserved_words$layout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final long reserved_words$OFFSET = $LAYOUT.byteOffset(groupElement("reserved_words"));

        /**
         * Offset for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static final long reserved_words$offset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static MemorySegment reserved_words(MemorySegment union) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static void reserved_words(MemorySegment union, MemorySegment fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static long[] reserved_words$DIMS = { 6 };

        /**
         * Dimensions for array field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static long[] reserved_words$dimensions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final VarHandle reserved_words$ELEM_HANDLE = reserved_words$LAYOUT.varHandle(sequenceElement());

        /**
         * Indexed getter for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static long reserved_words(MemorySegment union, long index0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Indexed setter for field:
         * {@snippet lang=c :
         * uint64_t reserved_words[6]
         * }
         */
        public static void reserved_words(MemorySegment union, long index0, long fieldValue) {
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
         * The size (in bytes) of this union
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

    private static final GroupLayout value$LAYOUT = (GroupLayout) $LAYOUT.select(groupElement("value"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * union {
     *     uint64_t total_bytes;
     *     uint64_t reserved_words[6];
     * } value
     * }
     */
    public static final GroupLayout value$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long value$OFFSET = $LAYOUT.byteOffset(groupElement("value"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * union {
     *     uint64_t total_bytes;
     *     uint64_t reserved_words[6];
     * } value
     * }
     */
    public static final long value$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * union {
     *     uint64_t total_bytes;
     *     uint64_t reserved_words[6];
     * } value
     * }
     */
    public static MemorySegment value(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * union {
     *     uint64_t total_bytes;
     *     uint64_t reserved_words[6];
     * } value
     * }
     */
    public static void value(MemorySegment struct, MemorySegment fieldValue) {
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
