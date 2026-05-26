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
 * struct OrtAllocator {
 *     uint32_t version;
 *     void *(*Alloc)(struct OrtAllocator *, size_t);
 *     void (*Free)(struct OrtAllocator *, void *);
 *     const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *);
 *     void *(*Reserve)(struct OrtAllocator *, size_t);
 *     OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **);
 *     void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *);
 *     OrtStatusPtr (*Shrink)(struct OrtAllocator *);
 * }
 * }
 */
public class OrtAllocator {

    OrtAllocator() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("version"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("Alloc"), onnxruntime_all_h.C_POINTER.withName("Free"), onnxruntime_all_h.C_POINTER.withName("Info"), onnxruntime_all_h.C_POINTER.withName("Reserve"), onnxruntime_all_h.C_POINTER.withName("GetStats"), onnxruntime_all_h.C_POINTER.withName("AllocOnStream"), onnxruntime_all_h.C_POINTER.withName("Shrink")).withName("OrtAllocator");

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

    /**
     * {@snippet lang=c :
     * void *(*Alloc)(struct OrtAllocator *, size_t)
     * }
     */
    public static final class Alloc {

        private Alloc() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Alloc.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Alloc.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Alloc$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Alloc"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *(*Alloc)(struct OrtAllocator *, size_t)
     * }
     */
    public static final AddressLayout Alloc$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Alloc$OFFSET = $LAYOUT.byteOffset(groupElement("Alloc"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *(*Alloc)(struct OrtAllocator *, size_t)
     * }
     */
    public static final long Alloc$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *(*Alloc)(struct OrtAllocator *, size_t)
     * }
     */
    public static MemorySegment Alloc(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *(*Alloc)(struct OrtAllocator *, size_t)
     * }
     */
    public static void Alloc(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*Free)(struct OrtAllocator *, void *)
     * }
     */
    public static final class Free {

        private Free() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            void apply(MemorySegment _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.ofVoid(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Free.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Free.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static void invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Free$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Free"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*Free)(struct OrtAllocator *, void *)
     * }
     */
    public static final AddressLayout Free$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Free$OFFSET = $LAYOUT.byteOffset(groupElement("Free"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Free)(struct OrtAllocator *, void *)
     * }
     */
    public static final long Free$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Free)(struct OrtAllocator *, void *)
     * }
     */
    public static MemorySegment Free(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Free)(struct OrtAllocator *, void *)
     * }
     */
    public static void Free(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *)
     * }
     */
    public static final class Info {

        private Info() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Info.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Info.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Info$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Info"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *)
     * }
     */
    public static final AddressLayout Info$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Info$OFFSET = $LAYOUT.byteOffset(groupElement("Info"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *)
     * }
     */
    public static final long Info$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *)
     * }
     */
    public static MemorySegment Info(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const struct OrtMemoryInfo *(*Info)(const struct OrtAllocator *)
     * }
     */
    public static void Info(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void *(*Reserve)(struct OrtAllocator *, size_t)
     * }
     */
    public static final class Reserve {

        private Reserve() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Reserve.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Reserve.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Reserve$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Reserve"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *(*Reserve)(struct OrtAllocator *, size_t)
     * }
     */
    public static final AddressLayout Reserve$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Reserve$OFFSET = $LAYOUT.byteOffset(groupElement("Reserve"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *(*Reserve)(struct OrtAllocator *, size_t)
     * }
     */
    public static final long Reserve$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *(*Reserve)(struct OrtAllocator *, size_t)
     * }
     */
    public static MemorySegment Reserve(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *(*Reserve)(struct OrtAllocator *, size_t)
     * }
     */
    public static void Reserve(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **)
     * }
     */
    public static final class GetStats {

        private GetStats() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetStats.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetStats.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetStats$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetStats"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **)
     * }
     */
    public static final AddressLayout GetStats$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetStats$OFFSET = $LAYOUT.byteOffset(groupElement("GetStats"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **)
     * }
     */
    public static final long GetStats$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **)
     * }
     */
    public static MemorySegment GetStats(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetStats)(const struct OrtAllocator *, OrtKeyValuePairs **)
     * }
     */
    public static void GetStats(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *)
     * }
     */
    public static final class AllocOnStream {

        private AllocOnStream() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, long _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(AllocOnStream.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(AllocOnStream.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout AllocOnStream$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("AllocOnStream"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *)
     * }
     */
    public static final AddressLayout AllocOnStream$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long AllocOnStream$OFFSET = $LAYOUT.byteOffset(groupElement("AllocOnStream"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *)
     * }
     */
    public static final long AllocOnStream$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *)
     * }
     */
    public static MemorySegment AllocOnStream(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *(*AllocOnStream)(struct OrtAllocator *, size_t, OrtSyncStream *)
     * }
     */
    public static void AllocOnStream(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*Shrink)(struct OrtAllocator *)
     * }
     */
    public static final class Shrink {

        private Shrink() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Shrink.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Shrink.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Shrink$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Shrink"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Shrink)(struct OrtAllocator *)
     * }
     */
    public static final AddressLayout Shrink$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Shrink$OFFSET = $LAYOUT.byteOffset(groupElement("Shrink"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Shrink)(struct OrtAllocator *)
     * }
     */
    public static final long Shrink$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Shrink)(struct OrtAllocator *)
     * }
     */
    public static MemorySegment Shrink(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Shrink)(struct OrtAllocator *)
     * }
     */
    public static void Shrink(MemorySegment struct, MemorySegment fieldValue) {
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
