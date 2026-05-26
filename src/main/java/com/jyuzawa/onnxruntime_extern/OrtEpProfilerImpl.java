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
 * struct OrtEpProfilerImpl {
 *     uint32_t ort_version_supported;
 *     void (*Release)(OrtEpProfilerImpl *);
 *     OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t);
 *     OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t);
 *     OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *);
 *     OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *);
 * }
 * }
 */
public class OrtEpProfilerImpl {

    OrtEpProfilerImpl() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("Release"), onnxruntime_all_h.C_POINTER.withName("StartProfiling"), onnxruntime_all_h.C_POINTER.withName("StartEvent"), onnxruntime_all_h.C_POINTER.withName("StopEvent"), onnxruntime_all_h.C_POINTER.withName("EndProfiling")).withName("OrtEpProfilerImpl");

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
     * void (*Release)(OrtEpProfilerImpl *)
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
     * void (*Release)(OrtEpProfilerImpl *)
     * }
     */
    public static final AddressLayout Release$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Release$OFFSET = $LAYOUT.byteOffset(groupElement("Release"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Release)(OrtEpProfilerImpl *)
     * }
     */
    public static final long Release$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtEpProfilerImpl *)
     * }
     */
    public static MemorySegment Release(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtEpProfilerImpl *)
     * }
     */
    public static void Release(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t)
     * }
     */
    public static final class StartProfiling {

        private StartProfiling() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(StartProfiling.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(StartProfiling.Function fi, Arena arena) {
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

    private static final AddressLayout StartProfiling$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("StartProfiling"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t)
     * }
     */
    public static final AddressLayout StartProfiling$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long StartProfiling$OFFSET = $LAYOUT.byteOffset(groupElement("StartProfiling"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t)
     * }
     */
    public static final long StartProfiling$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t)
     * }
     */
    public static MemorySegment StartProfiling(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartProfiling)(OrtEpProfilerImpl *, int64_t)
     * }
     */
    public static void StartProfiling(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t)
     * }
     */
    public static final class StartEvent {

        private StartEvent() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(StartEvent.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(StartEvent.Function fi, Arena arena) {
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

    private static final AddressLayout StartEvent$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("StartEvent"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t)
     * }
     */
    public static final AddressLayout StartEvent$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long StartEvent$OFFSET = $LAYOUT.byteOffset(groupElement("StartEvent"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t)
     * }
     */
    public static final long StartEvent$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t)
     * }
     */
    public static MemorySegment StartEvent(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StartEvent)(OrtEpProfilerImpl *, uint64_t)
     * }
     */
    public static void StartEvent(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *)
     * }
     */
    public static final class StopEvent {

        private StopEvent() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(StopEvent.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(StopEvent.Function fi, Arena arena) {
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

    private static final AddressLayout StopEvent$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("StopEvent"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *)
     * }
     */
    public static final AddressLayout StopEvent$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long StopEvent$OFFSET = $LAYOUT.byteOffset(groupElement("StopEvent"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *)
     * }
     */
    public static final long StopEvent$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *)
     * }
     */
    public static MemorySegment StopEvent(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*StopEvent)(OrtEpProfilerImpl *, uint64_t, const OrtProfilingEvent *)
     * }
     */
    public static void StopEvent(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *)
     * }
     */
    public static final class EndProfiling {

        private EndProfiling() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(EndProfiling.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(EndProfiling.Function fi, Arena arena) {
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

    private static final AddressLayout EndProfiling$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("EndProfiling"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *)
     * }
     */
    public static final AddressLayout EndProfiling$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long EndProfiling$OFFSET = $LAYOUT.byteOffset(groupElement("EndProfiling"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *)
     * }
     */
    public static final long EndProfiling$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *)
     * }
     */
    public static MemorySegment EndProfiling(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EndProfiling)(OrtEpProfilerImpl *, OrtProfilingEventsContainer *)
     * }
     */
    public static void EndProfiling(MemorySegment struct, MemorySegment fieldValue) {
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
