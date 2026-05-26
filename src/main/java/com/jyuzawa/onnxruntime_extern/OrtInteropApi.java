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
 * struct OrtInteropApi {
 *     OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **);
 *     void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *);
 *     OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *);
 *     OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **);
 *     void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *);
 *     OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **);
 *     OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *);
 *     OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **);
 *     void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *);
 *     OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t);
 *     OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t);
 *     OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *);
 *     OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *);
 * }
 * }
 */
public class OrtInteropApi {

    OrtInteropApi() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_POINTER.withName("CreateExternalResourceImporterForDevice"), onnxruntime_all_h.C_POINTER.withName("ReleaseExternalResourceImporter"), onnxruntime_all_h.C_POINTER.withName("CanImportMemory"), onnxruntime_all_h.C_POINTER.withName("ImportMemory"), onnxruntime_all_h.C_POINTER.withName("ReleaseExternalMemoryHandle"), onnxruntime_all_h.C_POINTER.withName("CreateTensorFromMemory"), onnxruntime_all_h.C_POINTER.withName("CanImportSemaphore"), onnxruntime_all_h.C_POINTER.withName("ImportSemaphore"), onnxruntime_all_h.C_POINTER.withName("ReleaseExternalSemaphoreHandle"), onnxruntime_all_h.C_POINTER.withName("WaitSemaphore"), onnxruntime_all_h.C_POINTER.withName("SignalSemaphore"), onnxruntime_all_h.C_POINTER.withName("InitGraphicsInteropForEpDevice"), onnxruntime_all_h.C_POINTER.withName("DeinitGraphicsInteropForEpDevice")).withName("OrtInteropApi");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **)
     * }
     */
    public static final class CreateExternalResourceImporterForDevice {

        private CreateExternalResourceImporterForDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateExternalResourceImporterForDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateExternalResourceImporterForDevice.Function fi, Arena arena) {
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

    private static final AddressLayout CreateExternalResourceImporterForDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateExternalResourceImporterForDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **)
     * }
     */
    public static final AddressLayout CreateExternalResourceImporterForDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateExternalResourceImporterForDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateExternalResourceImporterForDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **)
     * }
     */
    public static final long CreateExternalResourceImporterForDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **)
     * }
     */
    public static MemorySegment CreateExternalResourceImporterForDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(const OrtEpDevice *, OrtExternalResourceImporter **)
     * }
     */
    public static void CreateExternalResourceImporterForDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *)
     * }
     */
    public static final class ReleaseExternalResourceImporter {

        private ReleaseExternalResourceImporter() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseExternalResourceImporter.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseExternalResourceImporter.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseExternalResourceImporter$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseExternalResourceImporter"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *)
     * }
     */
    public static final AddressLayout ReleaseExternalResourceImporter$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseExternalResourceImporter$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseExternalResourceImporter"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *)
     * }
     */
    public static final long ReleaseExternalResourceImporter$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *)
     * }
     */
    public static MemorySegment ReleaseExternalResourceImporter(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalResourceImporter)(OrtExternalResourceImporter *)
     * }
     */
    public static void ReleaseExternalResourceImporter(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *)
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

            MemorySegment apply(MemorySegment _x0, int _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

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
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CanImportMemory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CanImportMemory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *)
     * }
     */
    public static final AddressLayout CanImportMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CanImportMemory$OFFSET = $LAYOUT.byteOffset(groupElement("CanImportMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *)
     * }
     */
    public static final long CanImportMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *)
     * }
     */
    public static MemorySegment CanImportMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportMemory)(const OrtExternalResourceImporter *, OrtExternalMemoryHandleType, bool *)
     * }
     */
    public static void CanImportMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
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
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static final AddressLayout ImportMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ImportMemory$OFFSET = $LAYOUT.byteOffset(groupElement("ImportMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static final long ImportMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static MemorySegment ImportMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryDescriptor *, OrtExternalMemoryHandle **)
     * }
     */
    public static void ImportMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *)
     * }
     */
    public static final class ReleaseExternalMemoryHandle {

        private ReleaseExternalMemoryHandle() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseExternalMemoryHandle.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseExternalMemoryHandle.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseExternalMemoryHandle$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseExternalMemoryHandle"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *)
     * }
     */
    public static final AddressLayout ReleaseExternalMemoryHandle$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseExternalMemoryHandle$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseExternalMemoryHandle"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *)
     * }
     */
    public static final long ReleaseExternalMemoryHandle$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *)
     * }
     */
    public static MemorySegment ReleaseExternalMemoryHandle(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalMemoryHandle)(OrtExternalMemoryHandle *)
     * }
     */
    public static void ReleaseExternalMemoryHandle(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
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
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static final AddressLayout CreateTensorFromMemory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateTensorFromMemory$OFFSET = $LAYOUT.byteOffset(groupElement("CreateTensorFromMemory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static final long CreateTensorFromMemory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static MemorySegment CreateTensorFromMemory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateTensorFromMemory)(OrtExternalResourceImporter *, const OrtExternalMemoryHandle *, const OrtExternalTensorDescriptor *, OrtValue **)
     * }
     */
    public static void CreateTensorFromMemory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *)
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

            MemorySegment apply(MemorySegment _x0, int _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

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
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CanImportSemaphore$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CanImportSemaphore"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *)
     * }
     */
    public static final AddressLayout CanImportSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CanImportSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("CanImportSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *)
     * }
     */
    public static final long CanImportSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *)
     * }
     */
    public static MemorySegment CanImportSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CanImportSemaphore)(const OrtExternalResourceImporter *, OrtExternalSemaphoreType, bool *)
     * }
     */
    public static void CanImportSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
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
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static final AddressLayout ImportSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ImportSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("ImportSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static final long ImportSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static MemorySegment ImportSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ImportSemaphore)(OrtExternalResourceImporter *, const OrtExternalSemaphoreDescriptor *, OrtExternalSemaphoreHandle **)
     * }
     */
    public static void ImportSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *)
     * }
     */
    public static final class ReleaseExternalSemaphoreHandle {

        private ReleaseExternalSemaphoreHandle() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseExternalSemaphoreHandle.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseExternalSemaphoreHandle.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseExternalSemaphoreHandle$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseExternalSemaphoreHandle"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *)
     * }
     */
    public static final AddressLayout ReleaseExternalSemaphoreHandle$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseExternalSemaphoreHandle$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseExternalSemaphoreHandle"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *)
     * }
     */
    public static final long ReleaseExternalSemaphoreHandle$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *)
     * }
     */
    public static MemorySegment ReleaseExternalSemaphoreHandle(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseExternalSemaphoreHandle)(OrtExternalSemaphoreHandle *)
     * }
     */
    public static void ReleaseExternalSemaphoreHandle(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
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
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final AddressLayout WaitSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long WaitSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("WaitSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final long WaitSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static MemorySegment WaitSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*WaitSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static void WaitSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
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
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final AddressLayout SignalSemaphore$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SignalSemaphore$OFFSET = $LAYOUT.byteOffset(groupElement("SignalSemaphore"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static final long SignalSemaphore$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static MemorySegment SignalSemaphore(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SignalSemaphore)(OrtExternalResourceImporter *, OrtExternalSemaphoreHandle *, OrtSyncStream *, uint64_t)
     * }
     */
    public static void SignalSemaphore(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final class InitGraphicsInteropForEpDevice {

        private InitGraphicsInteropForEpDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(InitGraphicsInteropForEpDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(InitGraphicsInteropForEpDevice.Function fi, Arena arena) {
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

    private static final AddressLayout InitGraphicsInteropForEpDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("InitGraphicsInteropForEpDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final AddressLayout InitGraphicsInteropForEpDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long InitGraphicsInteropForEpDevice$OFFSET = $LAYOUT.byteOffset(groupElement("InitGraphicsInteropForEpDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final long InitGraphicsInteropForEpDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static MemorySegment InitGraphicsInteropForEpDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInteropForEpDevice)(const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static void InitGraphicsInteropForEpDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *)
     * }
     */
    public static final class DeinitGraphicsInteropForEpDevice {

        private DeinitGraphicsInteropForEpDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(DeinitGraphicsInteropForEpDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(DeinitGraphicsInteropForEpDevice.Function fi, Arena arena) {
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

    private static final AddressLayout DeinitGraphicsInteropForEpDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("DeinitGraphicsInteropForEpDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *)
     * }
     */
    public static final AddressLayout DeinitGraphicsInteropForEpDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long DeinitGraphicsInteropForEpDevice$OFFSET = $LAYOUT.byteOffset(groupElement("DeinitGraphicsInteropForEpDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *)
     * }
     */
    public static final long DeinitGraphicsInteropForEpDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *)
     * }
     */
    public static MemorySegment DeinitGraphicsInteropForEpDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInteropForEpDevice)(const OrtEpDevice *)
     * }
     */
    public static void DeinitGraphicsInteropForEpDevice(MemorySegment struct, MemorySegment fieldValue) {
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
