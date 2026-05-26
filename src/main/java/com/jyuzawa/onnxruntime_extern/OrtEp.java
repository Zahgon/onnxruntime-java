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
 * struct OrtEp {
 *     uint32_t ort_version_supported;
 *     const char *(*GetName)(const OrtEp *);
 *     OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *);
 *     OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **);
 *     void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t);
 *     OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *);
 *     OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *);
 *     OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t);
 *     OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *);
 *     OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool);
 *     OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **);
 *     OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **);
 *     const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *);
 *     OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **);
 *     OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *);
 *     OrtStatusPtr (*Sync)(OrtEp *);
 *     OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **);
 *     bool (*IsGraphCaptureEnabled)(const OrtEp *);
 *     bool (*IsGraphCaptured)(const OrtEp *, int);
 *     OrtStatusPtr (*ReplayGraph)(OrtEp *, int);
 *     OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *);
 *     OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *);
 * }
 * }
 */
public class OrtEp {

    OrtEp() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("GetName"), onnxruntime_all_h.C_POINTER.withName("GetCapability"), onnxruntime_all_h.C_POINTER.withName("Compile"), onnxruntime_all_h.C_POINTER.withName("ReleaseNodeComputeInfos"), onnxruntime_all_h.C_POINTER.withName("GetPreferredDataLayout"), onnxruntime_all_h.C_POINTER.withName("ShouldConvertDataLayoutForOp"), onnxruntime_all_h.C_POINTER.withName("SetDynamicOptions"), onnxruntime_all_h.C_POINTER.withName("OnRunStart"), onnxruntime_all_h.C_POINTER.withName("OnRunEnd"), onnxruntime_all_h.C_POINTER.withName("CreateAllocator"), onnxruntime_all_h.C_POINTER.withName("CreateSyncStreamForDevice"), onnxruntime_all_h.C_POINTER.withName("GetCompiledModelCompatibilityInfo"), onnxruntime_all_h.C_POINTER.withName("GetKernelRegistry"), onnxruntime_all_h.C_POINTER.withName("IsConcurrentRunSupported"), onnxruntime_all_h.C_POINTER.withName("Sync"), onnxruntime_all_h.C_POINTER.withName("CreateProfiler"), onnxruntime_all_h.C_POINTER.withName("IsGraphCaptureEnabled"), onnxruntime_all_h.C_POINTER.withName("IsGraphCaptured"), onnxruntime_all_h.C_POINTER.withName("ReplayGraph"), onnxruntime_all_h.C_POINTER.withName("GetGraphCaptureNodeAssignmentPolicy"), onnxruntime_all_h.C_POINTER.withName("GetAvailableResource")).withName("OrtEp");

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
     * const char *(*GetName)(const OrtEp *)
     * }
     */
    public static final class GetName {

        private GetName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetName.Function fi, Arena arena) {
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

    private static final AddressLayout GetName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEp *)
     * }
     */
    public static final AddressLayout GetName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetName$OFFSET = $LAYOUT.byteOffset(groupElement("GetName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEp *)
     * }
     */
    public static final long GetName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEp *)
     * }
     */
    public static MemorySegment GetName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEp *)
     * }
     */
    public static void GetName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *)
     * }
     */
    public static final class GetCapability {

        private GetCapability() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetCapability.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetCapability.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetCapability$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetCapability"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *)
     * }
     */
    public static final AddressLayout GetCapability$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetCapability$OFFSET = $LAYOUT.byteOffset(groupElement("GetCapability"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *)
     * }
     */
    public static final long GetCapability$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *)
     * }
     */
    public static MemorySegment GetCapability(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCapability)(OrtEp *, const OrtGraph *, OrtEpGraphSupportInfo *)
     * }
     */
    public static void GetCapability(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **)
     * }
     */
    public static final class Compile {

        private Compile() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, MemorySegment _x4, MemorySegment _x5);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Compile.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Compile.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, MemorySegment _x4, MemorySegment _x5) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout Compile$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Compile"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **)
     * }
     */
    public static final AddressLayout Compile$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Compile$OFFSET = $LAYOUT.byteOffset(groupElement("Compile"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **)
     * }
     */
    public static final long Compile$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **)
     * }
     */
    public static MemorySegment Compile(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Compile)(OrtEp *, const OrtGraph **, const OrtNode **, size_t, OrtNodeComputeInfo **, OrtNode **)
     * }
     */
    public static void Compile(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t)
     * }
     */
    public static final class ReleaseNodeComputeInfos {

        private ReleaseNodeComputeInfos() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            void apply(MemorySegment _x0, MemorySegment _x1, long _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.ofVoid(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseNodeComputeInfos.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseNodeComputeInfos.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static void invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ReleaseNodeComputeInfos$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseNodeComputeInfos"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t)
     * }
     */
    public static final AddressLayout ReleaseNodeComputeInfos$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseNodeComputeInfos$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseNodeComputeInfos"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t)
     * }
     */
    public static final long ReleaseNodeComputeInfos$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t)
     * }
     */
    public static MemorySegment ReleaseNodeComputeInfos(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseNodeComputeInfos)(OrtEp *, OrtNodeComputeInfo **, size_t)
     * }
     */
    public static void ReleaseNodeComputeInfos(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *)
     * }
     */
    public static final class GetPreferredDataLayout {

        private GetPreferredDataLayout() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetPreferredDataLayout.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetPreferredDataLayout.Function fi, Arena arena) {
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

    private static final AddressLayout GetPreferredDataLayout$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetPreferredDataLayout"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *)
     * }
     */
    public static final AddressLayout GetPreferredDataLayout$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetPreferredDataLayout$OFFSET = $LAYOUT.byteOffset(groupElement("GetPreferredDataLayout"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *)
     * }
     */
    public static final long GetPreferredDataLayout$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *)
     * }
     */
    public static MemorySegment GetPreferredDataLayout(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetPreferredDataLayout)(OrtEp *, OrtEpDataLayout *)
     * }
     */
    public static void GetPreferredDataLayout(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *)
     * }
     */
    public static final class ShouldConvertDataLayoutForOp {

        private ShouldConvertDataLayoutForOp() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, int _x3, MemorySegment _x4);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ShouldConvertDataLayoutForOp.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ShouldConvertDataLayoutForOp.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, int _x3, MemorySegment _x4) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ShouldConvertDataLayoutForOp$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ShouldConvertDataLayoutForOp"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *)
     * }
     */
    public static final AddressLayout ShouldConvertDataLayoutForOp$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ShouldConvertDataLayoutForOp$OFFSET = $LAYOUT.byteOffset(groupElement("ShouldConvertDataLayoutForOp"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *)
     * }
     */
    public static final long ShouldConvertDataLayoutForOp$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *)
     * }
     */
    public static MemorySegment ShouldConvertDataLayoutForOp(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ShouldConvertDataLayoutForOp)(OrtEp *, const char *, const char *, OrtEpDataLayout, int *)
     * }
     */
    public static void ShouldConvertDataLayoutForOp(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t)
     * }
     */
    public static final class SetDynamicOptions {

        private SetDynamicOptions() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SetDynamicOptions.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SetDynamicOptions.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout SetDynamicOptions$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SetDynamicOptions"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t)
     * }
     */
    public static final AddressLayout SetDynamicOptions$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SetDynamicOptions$OFFSET = $LAYOUT.byteOffset(groupElement("SetDynamicOptions"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t)
     * }
     */
    public static final long SetDynamicOptions$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t)
     * }
     */
    public static MemorySegment SetDynamicOptions(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SetDynamicOptions)(OrtEp *, const char *const *, const char *const *, size_t)
     * }
     */
    public static void SetDynamicOptions(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *)
     * }
     */
    public static final class OnRunStart {

        private OnRunStart() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OnRunStart.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OnRunStart.Function fi, Arena arena) {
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

    private static final AddressLayout OnRunStart$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OnRunStart"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *)
     * }
     */
    public static final AddressLayout OnRunStart$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OnRunStart$OFFSET = $LAYOUT.byteOffset(groupElement("OnRunStart"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *)
     * }
     */
    public static final long OnRunStart$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *)
     * }
     */
    public static MemorySegment OnRunStart(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunStart)(OrtEp *, const OrtRunOptions *)
     * }
     */
    public static void OnRunStart(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool)
     * }
     */
    public static final class OnRunEnd {

        private OnRunEnd() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, boolean _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_BOOL);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OnRunEnd.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OnRunEnd.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, boolean _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout OnRunEnd$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OnRunEnd"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool)
     * }
     */
    public static final AddressLayout OnRunEnd$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OnRunEnd$OFFSET = $LAYOUT.byteOffset(groupElement("OnRunEnd"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool)
     * }
     */
    public static final long OnRunEnd$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool)
     * }
     */
    public static MemorySegment OnRunEnd(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OnRunEnd)(OrtEp *, const OrtRunOptions *, bool)
     * }
     */
    public static void OnRunEnd(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **)
     * }
     */
    public static final class CreateAllocator {

        private CreateAllocator() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateAllocator.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateAllocator.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateAllocator$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateAllocator"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **)
     * }
     */
    public static final AddressLayout CreateAllocator$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateAllocator$OFFSET = $LAYOUT.byteOffset(groupElement("CreateAllocator"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **)
     * }
     */
    public static final long CreateAllocator$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **)
     * }
     */
    public static MemorySegment CreateAllocator(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEp *, const OrtMemoryInfo *, OrtAllocator **)
     * }
     */
    public static void CreateAllocator(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **)
     * }
     */
    public static final class CreateSyncStreamForDevice {

        private CreateSyncStreamForDevice() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateSyncStreamForDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateSyncStreamForDevice.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateSyncStreamForDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateSyncStreamForDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **)
     * }
     */
    public static final AddressLayout CreateSyncStreamForDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateSyncStreamForDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateSyncStreamForDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **)
     * }
     */
    public static final long CreateSyncStreamForDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **)
     * }
     */
    public static MemorySegment CreateSyncStreamForDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEp *, const OrtMemoryDevice *, OrtSyncStreamImpl **)
     * }
     */
    public static void CreateSyncStreamForDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *)
     * }
     */
    public static final class GetCompiledModelCompatibilityInfo {

        private GetCompiledModelCompatibilityInfo() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetCompiledModelCompatibilityInfo.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetCompiledModelCompatibilityInfo.Function fi, Arena arena) {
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

    private static final AddressLayout GetCompiledModelCompatibilityInfo$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetCompiledModelCompatibilityInfo"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *)
     * }
     */
    public static final AddressLayout GetCompiledModelCompatibilityInfo$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetCompiledModelCompatibilityInfo$OFFSET = $LAYOUT.byteOffset(groupElement("GetCompiledModelCompatibilityInfo"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *)
     * }
     */
    public static final long GetCompiledModelCompatibilityInfo$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *)
     * }
     */
    public static MemorySegment GetCompiledModelCompatibilityInfo(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetCompiledModelCompatibilityInfo)(OrtEp *, const OrtGraph *)
     * }
     */
    public static void GetCompiledModelCompatibilityInfo(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **)
     * }
     */
    public static final class GetKernelRegistry {

        private GetKernelRegistry() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetKernelRegistry.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetKernelRegistry.Function fi, Arena arena) {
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

    private static final AddressLayout GetKernelRegistry$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetKernelRegistry"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **)
     * }
     */
    public static final AddressLayout GetKernelRegistry$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetKernelRegistry$OFFSET = $LAYOUT.byteOffset(groupElement("GetKernelRegistry"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **)
     * }
     */
    public static final long GetKernelRegistry$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **)
     * }
     */
    public static MemorySegment GetKernelRegistry(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetKernelRegistry)(OrtEp *, const OrtKernelRegistry **)
     * }
     */
    public static void GetKernelRegistry(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *)
     * }
     */
    public static final class IsConcurrentRunSupported {

        private IsConcurrentRunSupported() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(IsConcurrentRunSupported.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(IsConcurrentRunSupported.Function fi, Arena arena) {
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

    private static final AddressLayout IsConcurrentRunSupported$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("IsConcurrentRunSupported"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *)
     * }
     */
    public static final AddressLayout IsConcurrentRunSupported$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long IsConcurrentRunSupported$OFFSET = $LAYOUT.byteOffset(groupElement("IsConcurrentRunSupported"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *)
     * }
     */
    public static final long IsConcurrentRunSupported$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *)
     * }
     */
    public static MemorySegment IsConcurrentRunSupported(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*IsConcurrentRunSupported)(OrtEp *, bool *)
     * }
     */
    public static void IsConcurrentRunSupported(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*Sync)(OrtEp *)
     * }
     */
    public static final class Sync {

        private Sync() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Sync.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Sync.Function fi, Arena arena) {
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

    private static final AddressLayout Sync$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Sync"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Sync)(OrtEp *)
     * }
     */
    public static final AddressLayout Sync$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Sync$OFFSET = $LAYOUT.byteOffset(groupElement("Sync"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Sync)(OrtEp *)
     * }
     */
    public static final long Sync$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Sync)(OrtEp *)
     * }
     */
    public static MemorySegment Sync(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*Sync)(OrtEp *)
     * }
     */
    public static void Sync(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **)
     * }
     */
    public static final class CreateProfiler {

        private CreateProfiler() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateProfiler.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateProfiler.Function fi, Arena arena) {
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

    private static final AddressLayout CreateProfiler$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateProfiler"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **)
     * }
     */
    public static final AddressLayout CreateProfiler$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateProfiler$OFFSET = $LAYOUT.byteOffset(groupElement("CreateProfiler"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **)
     * }
     */
    public static final long CreateProfiler$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **)
     * }
     */
    public static MemorySegment CreateProfiler(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfiler)(OrtEp *, OrtEpProfilerImpl **)
     * }
     */
    public static void CreateProfiler(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*IsGraphCaptureEnabled)(const OrtEp *)
     * }
     */
    public static final class IsGraphCaptureEnabled {

        private IsGraphCaptureEnabled() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            boolean apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_BOOL, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(IsGraphCaptureEnabled.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(IsGraphCaptureEnabled.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static boolean invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout IsGraphCaptureEnabled$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("IsGraphCaptureEnabled"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptureEnabled)(const OrtEp *)
     * }
     */
    public static final AddressLayout IsGraphCaptureEnabled$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long IsGraphCaptureEnabled$OFFSET = $LAYOUT.byteOffset(groupElement("IsGraphCaptureEnabled"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptureEnabled)(const OrtEp *)
     * }
     */
    public static final long IsGraphCaptureEnabled$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptureEnabled)(const OrtEp *)
     * }
     */
    public static MemorySegment IsGraphCaptureEnabled(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptureEnabled)(const OrtEp *)
     * }
     */
    public static void IsGraphCaptureEnabled(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*IsGraphCaptured)(const OrtEp *, int)
     * }
     */
    public static final class IsGraphCaptured {

        private IsGraphCaptured() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            boolean apply(MemorySegment _x0, int _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_BOOL, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(IsGraphCaptured.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(IsGraphCaptured.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static boolean invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout IsGraphCaptured$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("IsGraphCaptured"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptured)(const OrtEp *, int)
     * }
     */
    public static final AddressLayout IsGraphCaptured$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long IsGraphCaptured$OFFSET = $LAYOUT.byteOffset(groupElement("IsGraphCaptured"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptured)(const OrtEp *, int)
     * }
     */
    public static final long IsGraphCaptured$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptured)(const OrtEp *, int)
     * }
     */
    public static MemorySegment IsGraphCaptured(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*IsGraphCaptured)(const OrtEp *, int)
     * }
     */
    public static void IsGraphCaptured(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ReplayGraph)(OrtEp *, int)
     * }
     */
    public static final class ReplayGraph {

        private ReplayGraph() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, int _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReplayGraph.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReplayGraph.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ReplayGraph$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReplayGraph"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ReplayGraph)(OrtEp *, int)
     * }
     */
    public static final AddressLayout ReplayGraph$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReplayGraph$OFFSET = $LAYOUT.byteOffset(groupElement("ReplayGraph"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ReplayGraph)(OrtEp *, int)
     * }
     */
    public static final long ReplayGraph$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ReplayGraph)(OrtEp *, int)
     * }
     */
    public static MemorySegment ReplayGraph(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ReplayGraph)(OrtEp *, int)
     * }
     */
    public static void ReplayGraph(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *)
     * }
     */
    public static final class GetGraphCaptureNodeAssignmentPolicy {

        private GetGraphCaptureNodeAssignmentPolicy() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetGraphCaptureNodeAssignmentPolicy.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetGraphCaptureNodeAssignmentPolicy.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetGraphCaptureNodeAssignmentPolicy$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetGraphCaptureNodeAssignmentPolicy"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *)
     * }
     */
    public static final AddressLayout GetGraphCaptureNodeAssignmentPolicy$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetGraphCaptureNodeAssignmentPolicy$OFFSET = $LAYOUT.byteOffset(groupElement("GetGraphCaptureNodeAssignmentPolicy"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *)
     * }
     */
    public static final long GetGraphCaptureNodeAssignmentPolicy$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *)
     * }
     */
    public static MemorySegment GetGraphCaptureNodeAssignmentPolicy(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtGraphCaptureNodeAssignmentPolicy (*GetGraphCaptureNodeAssignmentPolicy)(const OrtEp *)
     * }
     */
    public static void GetGraphCaptureNodeAssignmentPolicy(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *)
     * }
     */
    public static final class GetAvailableResource {

        private GetAvailableResource() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetAvailableResource.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetAvailableResource.Function fi, Arena arena) {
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

    private static final AddressLayout GetAvailableResource$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetAvailableResource"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *)
     * }
     */
    public static final AddressLayout GetAvailableResource$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetAvailableResource$OFFSET = $LAYOUT.byteOffset(groupElement("GetAvailableResource"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *)
     * }
     */
    public static final long GetAvailableResource$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *)
     * }
     */
    public static MemorySegment GetAvailableResource(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetAvailableResource)(const OrtEp *, OrtResourceCount *)
     * }
     */
    public static void GetAvailableResource(MemorySegment struct, MemorySegment fieldValue) {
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
