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
 * struct OrtSyncNotificationImpl {
 *     uint32_t ort_version_supported;
 *     void (*Release)(OrtSyncNotificationImpl *);
 *     OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *);
 *     OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *);
 *     OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *);
 * }
 * }
 */
public class OrtSyncNotificationImpl {

    OrtSyncNotificationImpl() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("Release"), onnxruntime_all_h.C_POINTER.withName("Activate"), onnxruntime_all_h.C_POINTER.withName("WaitOnDevice"), onnxruntime_all_h.C_POINTER.withName("WaitOnHost")).withName("OrtSyncNotificationImpl");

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
     * void (*Release)(OrtSyncNotificationImpl *)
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
     * void (*Release)(OrtSyncNotificationImpl *)
     * }
     */
    public static final AddressLayout Release$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Release$OFFSET = $LAYOUT.byteOffset(groupElement("Release"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Release)(OrtSyncNotificationImpl *)
     * }
     */
    public static final long Release$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtSyncNotificationImpl *)
     * }
     */
    public static MemorySegment Release(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtSyncNotificationImpl *)
     * }
     */
    public static void Release(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *)
     * }
     */
    public static final class Activate {

        private Activate() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Activate.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Activate.Function fi, Arena arena) {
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

    private static final AddressLayout Activate$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Activate"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *)
     * }
     */
    public static final AddressLayout Activate$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Activate$OFFSET = $LAYOUT.byteOffset(groupElement("Activate"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *)
     * }
     */
    public static final long Activate$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *)
     * }
     */
    public static MemorySegment Activate(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Activate)(OrtSyncNotificationImpl *)
     * }
     */
    public static void Activate(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *)
     * }
     */
    public static final class WaitOnDevice {

        private WaitOnDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(WaitOnDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(WaitOnDevice.Function fi, Arena arena) {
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

    private static final AddressLayout WaitOnDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("WaitOnDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *)
     * }
     */
    public static final AddressLayout WaitOnDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long WaitOnDevice$OFFSET = $LAYOUT.byteOffset(groupElement("WaitOnDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *)
     * }
     */
    public static final long WaitOnDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *)
     * }
     */
    public static MemorySegment WaitOnDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnDevice)(OrtSyncNotificationImpl *, OrtSyncStream *)
     * }
     */
    public static void WaitOnDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *)
     * }
     */
    public static final class WaitOnHost {

        private WaitOnHost() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(WaitOnHost.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(WaitOnHost.Function fi, Arena arena) {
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

    private static final AddressLayout WaitOnHost$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("WaitOnHost"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *)
     * }
     */
    public static final AddressLayout WaitOnHost$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long WaitOnHost$OFFSET = $LAYOUT.byteOffset(groupElement("WaitOnHost"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *)
     * }
     */
    public static final long WaitOnHost$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *)
     * }
     */
    public static MemorySegment WaitOnHost(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitOnHost)(OrtSyncNotificationImpl *)
     * }
     */
    public static void WaitOnHost(MemorySegment struct, MemorySegment fieldValue) {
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
