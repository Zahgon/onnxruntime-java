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
 * struct OrtKernelImpl {
 *     uint32_t ort_version_supported;
 *     uint32_t flags;
 *     OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *);
 *     void (*Release)(OrtKernelImpl *);
 *     OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *);
 *     OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int);
 * }
 * }
 */
public class OrtKernelImpl {

    OrtKernelImpl() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), onnxruntime_all_h.C_INT.withName("flags"), onnxruntime_all_h.C_POINTER.withName("Compute"), onnxruntime_all_h.C_POINTER.withName("Release"), onnxruntime_all_h.C_POINTER.withName("PrePackWeight"), onnxruntime_all_h.C_POINTER.withName("SetSharedPrePackedWeight")).withName("OrtKernelImpl");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt ort_version_supported$LAYOUT = (OfInt) $LAYOUT.select(groupElement("ort_version_supported"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t ort_version_supported
     * }
     */
    public static final OfInt ort_version_supported$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ort_version_supported$OFFSET = $LAYOUT.byteOffset(groupElement("ort_version_supported"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t ort_version_supported
     * }
     */
    public static final long ort_version_supported$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t ort_version_supported
     * }
     */
    public static int ort_version_supported(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t ort_version_supported
     * }
     */
    public static void ort_version_supported(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final OfInt flags$LAYOUT = (OfInt) $LAYOUT.select(groupElement("flags"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t flags
     * }
     */
    public static final OfInt flags$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long flags$OFFSET = $LAYOUT.byteOffset(groupElement("flags"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t flags
     * }
     */
    public static final long flags$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t flags
     * }
     */
    public static int flags(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t flags
     * }
     */
    public static void flags(MemorySegment struct, int fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *)
     * }
     */
    public static final class Compute {

        private Compute() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Compute.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Compute.Function fi, Arena arena) {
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

    private static final AddressLayout Compute$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Compute"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *)
     * }
     */
    public static final AddressLayout Compute$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Compute$OFFSET = $LAYOUT.byteOffset(groupElement("Compute"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *)
     * }
     */
    public static final long Compute$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *)
     * }
     */
    public static MemorySegment Compute(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compute)(OrtKernelImpl *, OrtKernelContext *)
     * }
     */
    public static void Compute(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*Release)(OrtKernelImpl *)
     * }
     */
    public static final class Release {

        private Release() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            void apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.ofVoid(onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Release.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Release.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static void invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Release$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Release"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*Release)(OrtKernelImpl *)
     * }
     */
    public static final AddressLayout Release$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Release$OFFSET = $LAYOUT.byteOffset(groupElement("Release"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Release)(OrtKernelImpl *)
     * }
     */
    public static final long Release$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtKernelImpl *)
     * }
     */
    public static MemorySegment Release(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtKernelImpl *)
     * }
     */
    public static void Release(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *)
     * }
     */
    public static final class PrePackWeight {

        private PrePackWeight() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, int _x2, MemorySegment _x3, MemorySegment _x4, MemorySegment _x5);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(PrePackWeight.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(PrePackWeight.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, int _x2, MemorySegment _x3, MemorySegment _x4, MemorySegment _x5) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout PrePackWeight$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("PrePackWeight"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *)
     * }
     */
    public static final AddressLayout PrePackWeight$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long PrePackWeight$OFFSET = $LAYOUT.byteOffset(groupElement("PrePackWeight"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *)
     * }
     */
    public static final long PrePackWeight$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *)
     * }
     */
    public static MemorySegment PrePackWeight(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*PrePackWeight)(OrtKernelImpl *, const OrtValue *, int, OrtAllocator *, OrtSharedPrePackedWeightCache *, bool *)
     * }
     */
    public static void PrePackWeight(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int)
     * }
     */
    public static final class SetSharedPrePackedWeight {

        private SetSharedPrePackedWeight() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, int _x4);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SetSharedPrePackedWeight.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SetSharedPrePackedWeight.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, int _x4) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout SetSharedPrePackedWeight$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SetSharedPrePackedWeight"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int)
     * }
     */
    public static final AddressLayout SetSharedPrePackedWeight$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SetSharedPrePackedWeight$OFFSET = $LAYOUT.byteOffset(groupElement("SetSharedPrePackedWeight"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int)
     * }
     */
    public static final long SetSharedPrePackedWeight$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int)
     * }
     */
    public static MemorySegment SetSharedPrePackedWeight(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetSharedPrePackedWeight)(OrtKernelImpl *, const void *const *, const size_t *, size_t, int)
     * }
     */
    public static void SetSharedPrePackedWeight(MemorySegment struct, MemorySegment fieldValue) {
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
