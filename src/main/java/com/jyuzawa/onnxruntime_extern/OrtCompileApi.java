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
 * struct OrtCompileApi {
 *     void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *);
 *     OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **);
 *     OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t);
 *     OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t);
 *     OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool);
 *     OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t);
 *     OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel);
 *     OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *);
 *     OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *);
 * }
 * }
 */
public class OrtCompileApi {

    OrtCompileApi() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_POINTER.withName("ReleaseModelCompilationOptions"), onnxruntime_all_h.C_POINTER.withName("CreateModelCompilationOptionsFromSessionOptions"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetInputModelPath"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetInputModelFromBuffer"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetOutputModelPath"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetOutputModelExternalInitializersFile"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetOutputModelBuffer"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetEpContextEmbedMode"), onnxruntime_all_h.C_POINTER.withName("CompileModel"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetFlags"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetEpContextBinaryInformation"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetGraphOptimizationLevel"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetOutputModelWriteFunc"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc"), onnxruntime_all_h.C_POINTER.withName("ModelCompilationOptions_SetInputModel")).withName("OrtCompileApi");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *)
     * }
     */
    public static final class ReleaseModelCompilationOptions {

        private ReleaseModelCompilationOptions() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseModelCompilationOptions.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseModelCompilationOptions.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseModelCompilationOptions$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseModelCompilationOptions"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *)
     * }
     */
    public static final AddressLayout ReleaseModelCompilationOptions$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseModelCompilationOptions$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseModelCompilationOptions"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *)
     * }
     */
    public static final long ReleaseModelCompilationOptions$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *)
     * }
     */
    public static MemorySegment ReleaseModelCompilationOptions(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseModelCompilationOptions)(OrtModelCompilationOptions *)
     * }
     */
    public static void ReleaseModelCompilationOptions(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **)
     * }
     */
    public static final class CreateModelCompilationOptionsFromSessionOptions {

        private CreateModelCompilationOptionsFromSessionOptions() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateModelCompilationOptionsFromSessionOptions.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateModelCompilationOptionsFromSessionOptions.Function fi, Arena arena) {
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

    private static final AddressLayout CreateModelCompilationOptionsFromSessionOptions$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateModelCompilationOptionsFromSessionOptions"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **)
     * }
     */
    public static final AddressLayout CreateModelCompilationOptionsFromSessionOptions$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateModelCompilationOptionsFromSessionOptions$OFFSET = $LAYOUT.byteOffset(groupElement("CreateModelCompilationOptionsFromSessionOptions"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **)
     * }
     */
    public static final long CreateModelCompilationOptionsFromSessionOptions$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **)
     * }
     */
    public static MemorySegment CreateModelCompilationOptionsFromSessionOptions(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateModelCompilationOptionsFromSessionOptions)(const OrtEnv *, const OrtSessionOptions *, OrtModelCompilationOptions **)
     * }
     */
    public static void CreateModelCompilationOptionsFromSessionOptions(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final class ModelCompilationOptions_SetInputModelPath {

        private ModelCompilationOptions_SetInputModelPath() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetInputModelPath.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetInputModelPath.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetInputModelPath$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetInputModelPath"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetInputModelPath$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetInputModelPath$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetInputModelPath"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final long ModelCompilationOptions_SetInputModelPath$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetInputModelPath(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static void ModelCompilationOptions_SetInputModelPath(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t)
     * }
     */
    public static final class ModelCompilationOptions_SetInputModelFromBuffer {

        private ModelCompilationOptions_SetInputModelFromBuffer() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, long _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetInputModelFromBuffer.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetInputModelFromBuffer.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ModelCompilationOptions_SetInputModelFromBuffer$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetInputModelFromBuffer"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetInputModelFromBuffer$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetInputModelFromBuffer$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetInputModelFromBuffer"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t)
     * }
     */
    public static final long ModelCompilationOptions_SetInputModelFromBuffer$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetInputModelFromBuffer(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModelFromBuffer)(OrtModelCompilationOptions *, const void *, size_t)
     * }
     */
    public static void ModelCompilationOptions_SetInputModelFromBuffer(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final class ModelCompilationOptions_SetOutputModelPath {

        private ModelCompilationOptions_SetOutputModelPath() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetOutputModelPath.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetOutputModelPath.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetOutputModelPath$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetOutputModelPath"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetOutputModelPath$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetOutputModelPath$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetOutputModelPath"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static final long ModelCompilationOptions_SetOutputModelPath$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetOutputModelPath(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelPath)(OrtModelCompilationOptions *, const char *)
     * }
     */
    public static void ModelCompilationOptions_SetOutputModelPath(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t)
     * }
     */
    public static final class ModelCompilationOptions_SetOutputModelExternalInitializersFile {

        private ModelCompilationOptions_SetOutputModelExternalInitializersFile() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, long _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetOutputModelExternalInitializersFile.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetOutputModelExternalInitializersFile.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ModelCompilationOptions_SetOutputModelExternalInitializersFile$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetOutputModelExternalInitializersFile"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetOutputModelExternalInitializersFile$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetOutputModelExternalInitializersFile$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetOutputModelExternalInitializersFile"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t)
     * }
     */
    public static final long ModelCompilationOptions_SetOutputModelExternalInitializersFile$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetOutputModelExternalInitializersFile(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelExternalInitializersFile)(OrtModelCompilationOptions *, const char *, size_t)
     * }
     */
    public static void ModelCompilationOptions_SetOutputModelExternalInitializersFile(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *)
     * }
     */
    public static final class ModelCompilationOptions_SetOutputModelBuffer {

        private ModelCompilationOptions_SetOutputModelBuffer() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetOutputModelBuffer.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetOutputModelBuffer.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetOutputModelBuffer$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetOutputModelBuffer"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetOutputModelBuffer$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetOutputModelBuffer$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetOutputModelBuffer"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *)
     * }
     */
    public static final long ModelCompilationOptions_SetOutputModelBuffer$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetOutputModelBuffer(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelBuffer)(OrtModelCompilationOptions *, OrtAllocator *, void **, size_t *)
     * }
     */
    public static void ModelCompilationOptions_SetOutputModelBuffer(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool)
     * }
     */
    public static final class ModelCompilationOptions_SetEpContextEmbedMode {

        private ModelCompilationOptions_SetEpContextEmbedMode() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, boolean _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_BOOL);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetEpContextEmbedMode.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetEpContextEmbedMode.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, boolean _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ModelCompilationOptions_SetEpContextEmbedMode$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetEpContextEmbedMode"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetEpContextEmbedMode$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetEpContextEmbedMode$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetEpContextEmbedMode"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool)
     * }
     */
    public static final long ModelCompilationOptions_SetEpContextEmbedMode$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetEpContextEmbedMode(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextEmbedMode)(OrtModelCompilationOptions *, bool)
     * }
     */
    public static void ModelCompilationOptions_SetEpContextEmbedMode(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *)
     * }
     */
    public static final class CompileModel {

        private CompileModel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CompileModel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CompileModel.Function fi, Arena arena) {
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

    private static final AddressLayout CompileModel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CompileModel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *)
     * }
     */
    public static final AddressLayout CompileModel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CompileModel$OFFSET = $LAYOUT.byteOffset(groupElement("CompileModel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *)
     * }
     */
    public static final long CompileModel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *)
     * }
     */
    public static MemorySegment CompileModel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CompileModel)(const OrtEnv *, const OrtModelCompilationOptions *)
     * }
     */
    public static void CompileModel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t)
     * }
     */
    public static final class ModelCompilationOptions_SetFlags {

        private ModelCompilationOptions_SetFlags() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetFlags.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetFlags.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetFlags$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetFlags"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetFlags$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetFlags$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetFlags"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t)
     * }
     */
    public static final long ModelCompilationOptions_SetFlags$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetFlags(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetFlags)(OrtModelCompilationOptions *, uint32_t)
     * }
     */
    public static void ModelCompilationOptions_SetFlags(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *)
     * }
     */
    public static final class ModelCompilationOptions_SetEpContextBinaryInformation {

        private ModelCompilationOptions_SetEpContextBinaryInformation() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetEpContextBinaryInformation.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetEpContextBinaryInformation.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetEpContextBinaryInformation$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetEpContextBinaryInformation"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetEpContextBinaryInformation$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetEpContextBinaryInformation$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetEpContextBinaryInformation"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *)
     * }
     */
    public static final long ModelCompilationOptions_SetEpContextBinaryInformation$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetEpContextBinaryInformation(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetEpContextBinaryInformation)(OrtModelCompilationOptions *, const char *, const char *)
     * }
     */
    public static void ModelCompilationOptions_SetEpContextBinaryInformation(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel)
     * }
     */
    public static final class ModelCompilationOptions_SetGraphOptimizationLevel {

        private ModelCompilationOptions_SetGraphOptimizationLevel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetGraphOptimizationLevel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetGraphOptimizationLevel.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetGraphOptimizationLevel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetGraphOptimizationLevel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetGraphOptimizationLevel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetGraphOptimizationLevel$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetGraphOptimizationLevel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel)
     * }
     */
    public static final long ModelCompilationOptions_SetGraphOptimizationLevel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetGraphOptimizationLevel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetGraphOptimizationLevel)(OrtModelCompilationOptions *, GraphOptimizationLevel)
     * }
     */
    public static void ModelCompilationOptions_SetGraphOptimizationLevel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *)
     * }
     */
    public static final class ModelCompilationOptions_SetOutputModelWriteFunc {

        private ModelCompilationOptions_SetOutputModelWriteFunc() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetOutputModelWriteFunc.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetOutputModelWriteFunc.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetOutputModelWriteFunc$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetOutputModelWriteFunc"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetOutputModelWriteFunc$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetOutputModelWriteFunc$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetOutputModelWriteFunc"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *)
     * }
     */
    public static final long ModelCompilationOptions_SetOutputModelWriteFunc$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetOutputModelWriteFunc(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelWriteFunc)(OrtModelCompilationOptions *, OrtWriteBufferFunc, void *)
     * }
     */
    public static void ModelCompilationOptions_SetOutputModelWriteFunc(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *)
     * }
     */
    public static final class ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc {

        private ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *)
     * }
     */
    public static final long ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc)(OrtModelCompilationOptions *, OrtGetInitializerLocationFunc, void *)
     * }
     */
    public static void ModelCompilationOptions_SetOutputModelGetInitializerLocationFunc(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *)
     * }
     */
    public static final class ModelCompilationOptions_SetInputModel {

        private ModelCompilationOptions_SetInputModel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ModelCompilationOptions_SetInputModel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ModelCompilationOptions_SetInputModel.Function fi, Arena arena) {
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

    private static final AddressLayout ModelCompilationOptions_SetInputModel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ModelCompilationOptions_SetInputModel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *)
     * }
     */
    public static final AddressLayout ModelCompilationOptions_SetInputModel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ModelCompilationOptions_SetInputModel$OFFSET = $LAYOUT.byteOffset(groupElement("ModelCompilationOptions_SetInputModel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *)
     * }
     */
    public static final long ModelCompilationOptions_SetInputModel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *)
     * }
     */
    public static MemorySegment ModelCompilationOptions_SetInputModel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ModelCompilationOptions_SetInputModel)(OrtModelCompilationOptions *, const OrtModel *)
     * }
     */
    public static void ModelCompilationOptions_SetInputModel(MemorySegment struct, MemorySegment fieldValue) {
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
