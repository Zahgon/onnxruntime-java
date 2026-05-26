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
 * struct OrtExternalResourceImporterImpl {
 *     uint32_t ort_version_supported;
 *     bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType);
 *     OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **);
 *     void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *);
 *     OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **);
 *     bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType);
 *     OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **);
 *     void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *);
 *     OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t);
 *     OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t);
 *     void (*Release)(OrtExternalResourceImporterImpl *);
 * }
 * }
 */
public class OrtExternalResourceImporterImpl {

    OrtExternalResourceImporterImpl() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("CanImportMemory"), onnxruntime_all_h.C_POINTER.withName("ImportMemory"), onnxruntime_all_h.C_POINTER.withName("ReleaseMemory"), onnxruntime_all_h.C_POINTER.withName("CreateTensorFromMemory"), onnxruntime_all_h.C_POINTER.withName("CanImportSemaphore"), onnxruntime_all_h.C_POINTER.withName("ImportSemaphore"), onnxruntime_all_h.C_POINTER.withName("ReleaseSemaphore"), onnxruntime_all_h.C_POINTER.withName("WaitSemaphore"), onnxruntime_all_h.C_POINTER.withName("SignalSemaphore"), onnxruntime_all_h.C_POINTER.withName("Release")).withName("OrtExternalResourceImporterImpl");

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
     * bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType)
     * }
     */
    public static final class CanImportMemory {

        private CanImportMemory() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CanImportMemory.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CanImportMemory.Function fi, Arena arena) {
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

    private static final AddressLayout CanImportMemory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CanImportMemory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType)
     * }
     */
    public static final AddressLayout CanImportMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CanImportMemory$OFFSET = $LAYOUT.byteOffset(groupElement("CanImportMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType)
     * }
     */
    public static final long CanImportMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType)
     * }
     */
    public static MemorySegment CanImportMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*CanImportMemory)(const OrtExternalResourceImporterImpl *, OrtExternalMemoryHandleType)
     * }
     */
    public static void CanImportMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static final class ImportMemory {

        private ImportMemory() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ImportMemory.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ImportMemory.Function fi, Arena arena) {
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

    private static final AddressLayout ImportMemory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ImportMemory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static final AddressLayout ImportMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ImportMemory$OFFSET = $LAYOUT.byteOffset(groupElement("ImportMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static final long ImportMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static MemorySegment ImportMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static void ImportMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *)
     * }
     */
    public static final class ReleaseMemory {

        private ReleaseMemory() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseMemory.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseMemory.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseMemory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseMemory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *)
     * }
     */
    public static final AddressLayout ReleaseMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseMemory$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *)
     * }
     */
    public static final long ReleaseMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *)
     * }
     */
    public static MemorySegment ReleaseMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseMemory)(OrtExternalResourceImporterImpl *, OrtExternalMemoryHandle *)
     * }
     */
    public static void ReleaseMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static final class CreateTensorFromMemory {

        private CreateTensorFromMemory() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateTensorFromMemory.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateTensorFromMemory.Function fi, Arena arena) {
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

    private static final AddressLayout CreateTensorFromMemory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateTensorFromMemory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static final AddressLayout CreateTensorFromMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateTensorFromMemory$OFFSET = $LAYOUT.byteOffset(groupElement("CreateTensorFromMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static final long CreateTensorFromMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static MemorySegment CreateTensorFromMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporterImpl *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static void CreateTensorFromMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType)
     * }
     */
    public static final class CanImportSemaphore {

        private CanImportSemaphore() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CanImportSemaphore.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CanImportSemaphore.Function fi, Arena arena) {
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

    private static final AddressLayout CanImportSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CanImportSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType)
     * }
     */
    public static final AddressLayout CanImportSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CanImportSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("CanImportSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType)
     * }
     */
    public static final long CanImportSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType)
     * }
     */
    public static MemorySegment CanImportSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*CanImportSemaphore)(const OrtExternalResourceImporterImpl *, OrtExternalSemaphoreType)
     * }
     */
    public static void CanImportSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static final class ImportSemaphore {

        private ImportSemaphore() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ImportSemaphore.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ImportSemaphore.Function fi, Arena arena) {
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

    private static final AddressLayout ImportSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ImportSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static final AddressLayout ImportSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ImportSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("ImportSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static final long ImportSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static MemorySegment ImportSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporterImpl *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static void ImportSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *)
     * }
     */
    public static final class ReleaseSemaphore {

        private ReleaseSemaphore() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseSemaphore.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseSemaphore.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *)
     * }
     */
    public static final AddressLayout ReleaseSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *)
     * }
     */
    public static final long ReleaseSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *)
     * }
     */
    public static MemorySegment ReleaseSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *)
     * }
     */
    public static void ReleaseSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final class WaitSemaphore {

        private WaitSemaphore() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(WaitSemaphore.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(WaitSemaphore.Function fi, Arena arena) {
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

    private static final AddressLayout WaitSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("WaitSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final AddressLayout WaitSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long WaitSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("WaitSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final long WaitSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static MemorySegment WaitSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static void WaitSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final class SignalSemaphore {

        private SignalSemaphore() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SignalSemaphore.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SignalSemaphore.Function fi, Arena arena) {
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

    private static final AddressLayout SignalSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SignalSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final AddressLayout SignalSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SignalSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("SignalSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final long SignalSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static MemorySegment SignalSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporterImpl *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static void SignalSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*Release)(OrtExternalResourceImporterImpl *)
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
     * void (*Release)(OrtExternalResourceImporterImpl *)
     * }
     */
    public static final AddressLayout Release$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Release$OFFSET = $LAYOUT.byteOffset(groupElement("Release"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*Release)(OrtExternalResourceImporterImpl *)
     * }
     */
    public static final long Release$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtExternalResourceImporterImpl *)
     * }
     */
    public static MemorySegment Release(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*Release)(OrtExternalResourceImporterImpl *)
     * }
     */
    public static void Release(MemorySegment struct, MemorySegment fieldValue) {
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
