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
 * struct OrtDataTransferImpl {
 *     uint32_t ort_version_supported;
 *     void (*Release)(OrtDataTransferImpl *);
 *     bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *);
 *     OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t);
 * }
 * }
 */
public class OrtDataTransferImpl {

    OrtDataTransferImpl() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("Release"), onnxruntime_all_h.C_POINTER.withName("CanCopy"), onnxruntime_all_h.C_POINTER.withName("CopyTensors")).withName("OrtDataTransferImpl");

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

    /**
     * {@snippet lang=c :
     * void (*Release)(OrtDataTransferImpl *)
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
     * void (*Release)(OrtDataTransferImpl *)
     * }
     */
    public static final AddressLayout Release$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Release$OFFSET = $LAYOUT.byteOffset(groupElement("Release"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Release)(OrtDataTransferImpl *)
     * }
     */
    public static final long Release$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtDataTransferImpl *)
     * }
     */
    public static MemorySegment Release(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtDataTransferImpl *)
     * }
     */
    public static void Release(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final class CanCopy {

        private CanCopy() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            boolean apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_BOOL, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CanCopy.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CanCopy.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static boolean invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CanCopy$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CanCopy"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout CanCopy$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CanCopy$OFFSET = $LAYOUT.byteOffset(groupElement("CanCopy"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final long CanCopy$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment CanCopy(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*CanCopy)(const OrtDataTransferImpl *, const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static void CanCopy(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t)
     * }
     */
    public static final class CopyTensors {

        private CopyTensors() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3, long _x4);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CopyTensors.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CopyTensors.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3, long _x4) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CopyTensors$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CopyTensors"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t)
     * }
     */
    public static final AddressLayout CopyTensors$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CopyTensors$OFFSET = $LAYOUT.byteOffset(groupElement("CopyTensors"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t)
     * }
     */
    public static final long CopyTensors$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t)
     * }
     */
    public static MemorySegment CopyTensors(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CopyTensors)(OrtDataTransferImpl *, const OrtValue **, OrtValue **, OrtSyncStream **, size_t)
     * }
     */
    public static void CopyTensors(MemorySegment struct, MemorySegment fieldValue) {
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
