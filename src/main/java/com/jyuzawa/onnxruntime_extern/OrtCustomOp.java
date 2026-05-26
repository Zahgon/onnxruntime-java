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
 * struct OrtCustomOp {
 *     uint32_t version;
 *     void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *);
 *     const char *(*GetName)(const struct OrtCustomOp *);
 *     const char *(*GetExecutionProviderType)(const struct OrtCustomOp *);
 *     ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t);
 *     size_t (*GetInputTypeCount)(const struct OrtCustomOp *);
 *     ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t);
 *     size_t (*GetOutputTypeCount)(const struct OrtCustomOp *);
 *     void (*KernelCompute)(void *, OrtKernelContext *);
 *     void (*KernelDestroy)(void *);
 *     OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t);
 *     OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t);
 *     OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t);
 *     int (*GetVariadicInputMinArity)(const struct OrtCustomOp *);
 *     int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *);
 *     int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *);
 *     int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *);
 *     OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **);
 *     OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *);
 *     OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *);
 *     int (*GetStartVersion)(const struct OrtCustomOp *);
 *     int (*GetEndVersion)(const struct OrtCustomOp *);
 *     size_t (*GetMayInplace)(int **, int **);
 *     void (*ReleaseMayInplace)(int *, int *);
 *     size_t (*GetAliasMap)(int **, int **);
 *     void (*ReleaseAliasMap)(int *, int *);
 * }
 * }
 */
public class OrtCustomOp {

    OrtCustomOp() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("version"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("CreateKernel"), onnxruntime_all_h.C_POINTER.withName("GetName"), onnxruntime_all_h.C_POINTER.withName("GetExecutionProviderType"), onnxruntime_all_h.C_POINTER.withName("GetInputType"), onnxruntime_all_h.C_POINTER.withName("GetInputTypeCount"), onnxruntime_all_h.C_POINTER.withName("GetOutputType"), onnxruntime_all_h.C_POINTER.withName("GetOutputTypeCount"), onnxruntime_all_h.C_POINTER.withName("KernelCompute"), onnxruntime_all_h.C_POINTER.withName("KernelDestroy"), onnxruntime_all_h.C_POINTER.withName("GetInputCharacteristic"), onnxruntime_all_h.C_POINTER.withName("GetOutputCharacteristic"), onnxruntime_all_h.C_POINTER.withName("GetInputMemoryType"), onnxruntime_all_h.C_POINTER.withName("GetVariadicInputMinArity"), onnxruntime_all_h.C_POINTER.withName("GetVariadicInputHomogeneity"), onnxruntime_all_h.C_POINTER.withName("GetVariadicOutputMinArity"), onnxruntime_all_h.C_POINTER.withName("GetVariadicOutputHomogeneity"), onnxruntime_all_h.C_POINTER.withName("CreateKernelV2"), onnxruntime_all_h.C_POINTER.withName("KernelComputeV2"), onnxruntime_all_h.C_POINTER.withName("InferOutputShapeFn"), onnxruntime_all_h.C_POINTER.withName("GetStartVersion"), onnxruntime_all_h.C_POINTER.withName("GetEndVersion"), onnxruntime_all_h.C_POINTER.withName("GetMayInplace"), onnxruntime_all_h.C_POINTER.withName("ReleaseMayInplace"), onnxruntime_all_h.C_POINTER.withName("GetAliasMap"), onnxruntime_all_h.C_POINTER.withName("ReleaseAliasMap")).withName("OrtCustomOp");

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
     * void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *)
     * }
     */
    public static final class CreateKernel {

        private CreateKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateKernel.Function fi, Arena arena) {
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

    private static final AddressLayout CreateKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *)
     * }
     */
    public static final AddressLayout CreateKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateKernel$OFFSET = $LAYOUT.byteOffset(groupElement("CreateKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *)
     * }
     */
    public static final long CreateKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *)
     * }
     */
    public static MemorySegment CreateKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void *(*CreateKernel)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *)
     * }
     */
    public static void CreateKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*GetName)(const struct OrtCustomOp *)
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
     * const char *(*GetName)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetName$OFFSET = $LAYOUT.byteOffset(groupElement("GetName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const struct OrtCustomOp *)
     * }
     */
    public static void GetName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*GetExecutionProviderType)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetExecutionProviderType {

        private GetExecutionProviderType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetExecutionProviderType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetExecutionProviderType.Function fi, Arena arena) {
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

    private static final AddressLayout GetExecutionProviderType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetExecutionProviderType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*GetExecutionProviderType)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetExecutionProviderType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetExecutionProviderType$OFFSET = $LAYOUT.byteOffset(groupElement("GetExecutionProviderType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetExecutionProviderType)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetExecutionProviderType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetExecutionProviderType)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetExecutionProviderType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetExecutionProviderType)(const struct OrtCustomOp *)
     * }
     */
    public static void GetExecutionProviderType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final class GetInputType {

        private GetInputType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetInputType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetInputType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetInputType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetInputType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final AddressLayout GetInputType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetInputType$OFFSET = $LAYOUT.byteOffset(groupElement("GetInputType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final long GetInputType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static MemorySegment GetInputType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetInputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static void GetInputType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * size_t (*GetInputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetInputTypeCount {

        private GetInputTypeCount() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            long apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetInputTypeCount.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetInputTypeCount.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static long invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetInputTypeCount$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetInputTypeCount"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t (*GetInputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetInputTypeCount$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetInputTypeCount$OFFSET = $LAYOUT.byteOffset(groupElement("GetInputTypeCount"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t (*GetInputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetInputTypeCount$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t (*GetInputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetInputTypeCount(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t (*GetInputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static void GetInputTypeCount(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final class GetOutputType {

        private GetOutputType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetOutputType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetOutputType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetOutputType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetOutputType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final AddressLayout GetOutputType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetOutputType$OFFSET = $LAYOUT.byteOffset(groupElement("GetOutputType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final long GetOutputType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static MemorySegment GetOutputType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * ONNXTensorElementDataType (*GetOutputType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static void GetOutputType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * size_t (*GetOutputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetOutputTypeCount {

        private GetOutputTypeCount() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            long apply(MemorySegment _x0);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetOutputTypeCount.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetOutputTypeCount.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static long invoke(MemorySegment funcPtr, MemorySegment _x0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetOutputTypeCount$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetOutputTypeCount"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t (*GetOutputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetOutputTypeCount$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetOutputTypeCount$OFFSET = $LAYOUT.byteOffset(groupElement("GetOutputTypeCount"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t (*GetOutputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetOutputTypeCount$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t (*GetOutputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetOutputTypeCount(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t (*GetOutputTypeCount)(const struct OrtCustomOp *)
     * }
     */
    public static void GetOutputTypeCount(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*KernelCompute)(void *, OrtKernelContext *)
     * }
     */
    public static final class KernelCompute {

        private KernelCompute() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelCompute.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelCompute.Function fi, Arena arena) {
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

    private static final AddressLayout KernelCompute$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelCompute"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*KernelCompute)(void *, OrtKernelContext *)
     * }
     */
    public static final AddressLayout KernelCompute$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelCompute$OFFSET = $LAYOUT.byteOffset(groupElement("KernelCompute"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*KernelCompute)(void *, OrtKernelContext *)
     * }
     */
    public static final long KernelCompute$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*KernelCompute)(void *, OrtKernelContext *)
     * }
     */
    public static MemorySegment KernelCompute(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*KernelCompute)(void *, OrtKernelContext *)
     * }
     */
    public static void KernelCompute(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*KernelDestroy)(void *)
     * }
     */
    public static final class KernelDestroy {

        private KernelDestroy() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDestroy.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDestroy.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDestroy$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDestroy"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*KernelDestroy)(void *)
     * }
     */
    public static final AddressLayout KernelDestroy$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDestroy$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDestroy"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*KernelDestroy)(void *)
     * }
     */
    public static final long KernelDestroy$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*KernelDestroy)(void *)
     * }
     */
    public static MemorySegment KernelDestroy(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*KernelDestroy)(void *)
     * }
     */
    public static void KernelDestroy(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final class GetInputCharacteristic {

        private GetInputCharacteristic() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetInputCharacteristic.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetInputCharacteristic.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetInputCharacteristic$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetInputCharacteristic"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final AddressLayout GetInputCharacteristic$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetInputCharacteristic$OFFSET = $LAYOUT.byteOffset(groupElement("GetInputCharacteristic"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final long GetInputCharacteristic$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static MemorySegment GetInputCharacteristic(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetInputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static void GetInputCharacteristic(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final class GetOutputCharacteristic {

        private GetOutputCharacteristic() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetOutputCharacteristic.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetOutputCharacteristic.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetOutputCharacteristic$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetOutputCharacteristic"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final AddressLayout GetOutputCharacteristic$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetOutputCharacteristic$OFFSET = $LAYOUT.byteOffset(groupElement("GetOutputCharacteristic"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final long GetOutputCharacteristic$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static MemorySegment GetOutputCharacteristic(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtCustomOpInputOutputCharacteristic (*GetOutputCharacteristic)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static void GetOutputCharacteristic(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final class GetInputMemoryType {

        private GetInputMemoryType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            int apply(MemorySegment _x0, long _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetInputMemoryType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetInputMemoryType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static int invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetInputMemoryType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetInputMemoryType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final AddressLayout GetInputMemoryType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetInputMemoryType$OFFSET = $LAYOUT.byteOffset(groupElement("GetInputMemoryType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static final long GetInputMemoryType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static MemorySegment GetInputMemoryType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtMemType (*GetInputMemoryType)(const struct OrtCustomOp *, size_t)
     * }
     */
    public static void GetInputMemoryType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetVariadicInputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetVariadicInputMinArity {

        private GetVariadicInputMinArity() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVariadicInputMinArity.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVariadicInputMinArity.Function fi, Arena arena) {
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

    private static final AddressLayout GetVariadicInputMinArity$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVariadicInputMinArity"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetVariadicInputMinArity$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVariadicInputMinArity$OFFSET = $LAYOUT.byteOffset(groupElement("GetVariadicInputMinArity"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetVariadicInputMinArity$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetVariadicInputMinArity(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static void GetVariadicInputMinArity(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetVariadicInputHomogeneity {

        private GetVariadicInputHomogeneity() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVariadicInputHomogeneity.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVariadicInputHomogeneity.Function fi, Arena arena) {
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

    private static final AddressLayout GetVariadicInputHomogeneity$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVariadicInputHomogeneity"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetVariadicInputHomogeneity$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVariadicInputHomogeneity$OFFSET = $LAYOUT.byteOffset(groupElement("GetVariadicInputHomogeneity"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetVariadicInputHomogeneity$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetVariadicInputHomogeneity(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetVariadicInputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static void GetVariadicInputHomogeneity(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetVariadicOutputMinArity {

        private GetVariadicOutputMinArity() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVariadicOutputMinArity.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVariadicOutputMinArity.Function fi, Arena arena) {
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

    private static final AddressLayout GetVariadicOutputMinArity$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVariadicOutputMinArity"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetVariadicOutputMinArity$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVariadicOutputMinArity$OFFSET = $LAYOUT.byteOffset(groupElement("GetVariadicOutputMinArity"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetVariadicOutputMinArity$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetVariadicOutputMinArity(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputMinArity)(const struct OrtCustomOp *)
     * }
     */
    public static void GetVariadicOutputMinArity(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetVariadicOutputHomogeneity {

        private GetVariadicOutputHomogeneity() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVariadicOutputHomogeneity.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVariadicOutputHomogeneity.Function fi, Arena arena) {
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

    private static final AddressLayout GetVariadicOutputHomogeneity$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVariadicOutputHomogeneity"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetVariadicOutputHomogeneity$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVariadicOutputHomogeneity$OFFSET = $LAYOUT.byteOffset(groupElement("GetVariadicOutputHomogeneity"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetVariadicOutputHomogeneity$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetVariadicOutputHomogeneity(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetVariadicOutputHomogeneity)(const struct OrtCustomOp *)
     * }
     */
    public static void GetVariadicOutputHomogeneity(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **)
     * }
     */
    public static final class CreateKernelV2 {

        private CreateKernelV2() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateKernelV2.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateKernelV2.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateKernelV2$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateKernelV2"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **)
     * }
     */
    public static final AddressLayout CreateKernelV2$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateKernelV2$OFFSET = $LAYOUT.byteOffset(groupElement("CreateKernelV2"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **)
     * }
     */
    public static final long CreateKernelV2$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **)
     * }
     */
    public static MemorySegment CreateKernelV2(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelV2)(const struct OrtCustomOp *, const OrtApi *, const OrtKernelInfo *, void **)
     * }
     */
    public static void CreateKernelV2(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *)
     * }
     */
    public static final class KernelComputeV2 {

        private KernelComputeV2() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelComputeV2.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelComputeV2.Function fi, Arena arena) {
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

    private static final AddressLayout KernelComputeV2$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelComputeV2"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *)
     * }
     */
    public static final AddressLayout KernelComputeV2$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelComputeV2$OFFSET = $LAYOUT.byteOffset(groupElement("KernelComputeV2"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *)
     * }
     */
    public static final long KernelComputeV2$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *)
     * }
     */
    public static MemorySegment KernelComputeV2(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelComputeV2)(void *, OrtKernelContext *)
     * }
     */
    public static void KernelComputeV2(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *)
     * }
     */
    public static final class InferOutputShapeFn {

        private InferOutputShapeFn() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(InferOutputShapeFn.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(InferOutputShapeFn.Function fi, Arena arena) {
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

    private static final AddressLayout InferOutputShapeFn$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("InferOutputShapeFn"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *)
     * }
     */
    public static final AddressLayout InferOutputShapeFn$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long InferOutputShapeFn$OFFSET = $LAYOUT.byteOffset(groupElement("InferOutputShapeFn"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *)
     * }
     */
    public static final long InferOutputShapeFn$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *)
     * }
     */
    public static MemorySegment InferOutputShapeFn(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InferOutputShapeFn)(const struct OrtCustomOp *, OrtShapeInferContext *)
     * }
     */
    public static void InferOutputShapeFn(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetStartVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetStartVersion {

        private GetStartVersion() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetStartVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetStartVersion.Function fi, Arena arena) {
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

    private static final AddressLayout GetStartVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetStartVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetStartVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetStartVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetStartVersion$OFFSET = $LAYOUT.byteOffset(groupElement("GetStartVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetStartVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetStartVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetStartVersion)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetStartVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetStartVersion)(const struct OrtCustomOp *)
     * }
     */
    public static void GetStartVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * int (*GetEndVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final class GetEndVersion {

        private GetEndVersion() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetEndVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetEndVersion.Function fi, Arena arena) {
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

    private static final AddressLayout GetEndVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetEndVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * int (*GetEndVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final AddressLayout GetEndVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetEndVersion$OFFSET = $LAYOUT.byteOffset(groupElement("GetEndVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * int (*GetEndVersion)(const struct OrtCustomOp *)
     * }
     */
    public static final long GetEndVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * int (*GetEndVersion)(const struct OrtCustomOp *)
     * }
     */
    public static MemorySegment GetEndVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * int (*GetEndVersion)(const struct OrtCustomOp *)
     * }
     */
    public static void GetEndVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * size_t (*GetMayInplace)(int **, int **)
     * }
     */
    public static final class GetMayInplace {

        private GetMayInplace() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            long apply(MemorySegment _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetMayInplace.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetMayInplace.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static long invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetMayInplace$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetMayInplace"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t (*GetMayInplace)(int **, int **)
     * }
     */
    public static final AddressLayout GetMayInplace$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetMayInplace$OFFSET = $LAYOUT.byteOffset(groupElement("GetMayInplace"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t (*GetMayInplace)(int **, int **)
     * }
     */
    public static final long GetMayInplace$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t (*GetMayInplace)(int **, int **)
     * }
     */
    public static MemorySegment GetMayInplace(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t (*GetMayInplace)(int **, int **)
     * }
     */
    public static void GetMayInplace(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseMayInplace)(int *, int *)
     * }
     */
    public static final class ReleaseMayInplace {

        private ReleaseMayInplace() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseMayInplace.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseMayInplace.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseMayInplace$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseMayInplace"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseMayInplace)(int *, int *)
     * }
     */
    public static final AddressLayout ReleaseMayInplace$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseMayInplace$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseMayInplace"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseMayInplace)(int *, int *)
     * }
     */
    public static final long ReleaseMayInplace$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseMayInplace)(int *, int *)
     * }
     */
    public static MemorySegment ReleaseMayInplace(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseMayInplace)(int *, int *)
     * }
     */
    public static void ReleaseMayInplace(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * size_t (*GetAliasMap)(int **, int **)
     * }
     */
    public static final class GetAliasMap {

        private GetAliasMap() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            long apply(MemorySegment _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetAliasMap.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetAliasMap.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static long invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetAliasMap$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetAliasMap"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * size_t (*GetAliasMap)(int **, int **)
     * }
     */
    public static final AddressLayout GetAliasMap$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetAliasMap$OFFSET = $LAYOUT.byteOffset(groupElement("GetAliasMap"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * size_t (*GetAliasMap)(int **, int **)
     * }
     */
    public static final long GetAliasMap$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * size_t (*GetAliasMap)(int **, int **)
     * }
     */
    public static MemorySegment GetAliasMap(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * size_t (*GetAliasMap)(int **, int **)
     * }
     */
    public static void GetAliasMap(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseAliasMap)(int *, int *)
     * }
     */
    public static final class ReleaseAliasMap {

        private ReleaseAliasMap() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseAliasMap.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseAliasMap.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseAliasMap$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseAliasMap"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseAliasMap)(int *, int *)
     * }
     */
    public static final AddressLayout ReleaseAliasMap$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseAliasMap$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseAliasMap"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseAliasMap)(int *, int *)
     * }
     */
    public static final long ReleaseAliasMap$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseAliasMap)(int *, int *)
     * }
     */
    public static MemorySegment ReleaseAliasMap(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseAliasMap)(int *, int *)
     * }
     */
    public static void ReleaseAliasMap(MemorySegment struct, MemorySegment fieldValue) {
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
