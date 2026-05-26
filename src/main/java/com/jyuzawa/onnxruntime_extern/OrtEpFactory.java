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
 * struct OrtEpFactory {
 *     uint32_t ort_version_supported;
 *     const char *(*GetName)(const OrtEpFactory *);
 *     const char *(*GetVendor)(const OrtEpFactory *);
 *     OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *);
 *     OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **);
 *     void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *);
 *     uint32_t (*GetVendorId)(const OrtEpFactory *);
 *     const char *(*GetVersion)(const OrtEpFactory *);
 *     OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *);
 *     OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **);
 *     void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *);
 *     OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **);
 *     bool (*IsStreamAware)(const OrtEpFactory *);
 *     OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **);
 *     OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *);
 *     OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **);
 *     OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *);
 *     OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t);
 *     OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *);
 *     OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *);
 * }
 * }
 */
public class OrtEpFactory {

    OrtEpFactory() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_INT.withName("ort_version_supported"), MemoryLayout.paddingLayout(4), onnxruntime_all_h.C_POINTER.withName("GetName"), onnxruntime_all_h.C_POINTER.withName("GetVendor"), onnxruntime_all_h.C_POINTER.withName("GetSupportedDevices"), onnxruntime_all_h.C_POINTER.withName("CreateEp"), onnxruntime_all_h.C_POINTER.withName("ReleaseEp"), onnxruntime_all_h.C_POINTER.withName("GetVendorId"), onnxruntime_all_h.C_POINTER.withName("GetVersion"), onnxruntime_all_h.C_POINTER.withName("ValidateCompiledModelCompatibilityInfo"), onnxruntime_all_h.C_POINTER.withName("CreateAllocator"), onnxruntime_all_h.C_POINTER.withName("ReleaseAllocator"), onnxruntime_all_h.C_POINTER.withName("CreateDataTransfer"), onnxruntime_all_h.C_POINTER.withName("IsStreamAware"), onnxruntime_all_h.C_POINTER.withName("CreateSyncStreamForDevice"), onnxruntime_all_h.C_POINTER.withName("GetHardwareDeviceIncompatibilityDetails"), onnxruntime_all_h.C_POINTER.withName("CreateExternalResourceImporterForDevice"), onnxruntime_all_h.C_POINTER.withName("GetNumCustomOpDomains"), onnxruntime_all_h.C_POINTER.withName("GetCustomOpDomains"), onnxruntime_all_h.C_POINTER.withName("InitGraphicsInterop"), onnxruntime_all_h.C_POINTER.withName("DeinitGraphicsInterop")).withName("OrtEpFactory");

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
     * const char *(*GetName)(const OrtEpFactory *)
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
     * const char *(*GetName)(const OrtEpFactory *)
     * }
     */
    public static final AddressLayout GetName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetName$OFFSET = $LAYOUT.byteOffset(groupElement("GetName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEpFactory *)
     * }
     */
    public static final long GetName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEpFactory *)
     * }
     */
    public static MemorySegment GetName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetName)(const OrtEpFactory *)
     * }
     */
    public static void GetName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*GetVendor)(const OrtEpFactory *)
     * }
     */
    public static final class GetVendor {

        private GetVendor() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVendor.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVendor.Function fi, Arena arena) {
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

    private static final AddressLayout GetVendor$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVendor"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*GetVendor)(const OrtEpFactory *)
     * }
     */
    public static final AddressLayout GetVendor$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVendor$OFFSET = $LAYOUT.byteOffset(groupElement("GetVendor"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetVendor)(const OrtEpFactory *)
     * }
     */
    public static final long GetVendor$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetVendor)(const OrtEpFactory *)
     * }
     */
    public static MemorySegment GetVendor(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetVendor)(const OrtEpFactory *)
     * }
     */
    public static void GetVendor(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *)
     * }
     */
    public static final class GetSupportedDevices {

        private GetSupportedDevices() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3, long _x4, MemorySegment _x5);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetSupportedDevices.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetSupportedDevices.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3, long _x4, MemorySegment _x5) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetSupportedDevices$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetSupportedDevices"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *)
     * }
     */
    public static final AddressLayout GetSupportedDevices$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetSupportedDevices$OFFSET = $LAYOUT.byteOffset(groupElement("GetSupportedDevices"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *)
     * }
     */
    public static final long GetSupportedDevices$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *)
     * }
     */
    public static MemorySegment GetSupportedDevices(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetSupportedDevices)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, OrtEpDevice **, size_t, size_t *)
     * }
     */
    public static void GetSupportedDevices(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **)
     * }
     */
    public static final class CreateEp {

        private CreateEp() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, MemorySegment _x4, MemorySegment _x5, MemorySegment _x6);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateEp.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateEp.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, long _x3, MemorySegment _x4, MemorySegment _x5, MemorySegment _x6) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateEp$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateEp"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **)
     * }
     */
    public static final AddressLayout CreateEp$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateEp$OFFSET = $LAYOUT.byteOffset(groupElement("CreateEp"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **)
     * }
     */
    public static final long CreateEp$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **)
     * }
     */
    public static MemorySegment CreateEp(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEp)(OrtEpFactory *, const OrtHardwareDevice *const *, const OrtKeyValuePairs *const *, size_t, const OrtSessionOptions *, const OrtLogger *, OrtEp **)
     * }
     */
    public static void CreateEp(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *)
     * }
     */
    public static final class ReleaseEp {

        private ReleaseEp() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseEp.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseEp.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseEp$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseEp"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *)
     * }
     */
    public static final AddressLayout ReleaseEp$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseEp$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseEp"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *)
     * }
     */
    public static final long ReleaseEp$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *)
     * }
     */
    public static MemorySegment ReleaseEp(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseEp)(OrtEpFactory *, struct OrtEp *)
     * }
     */
    public static void ReleaseEp(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * uint32_t (*GetVendorId)(const OrtEpFactory *)
     * }
     */
    public static final class GetVendorId {

        private GetVendorId() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVendorId.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVendorId.Function fi, Arena arena) {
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

    private static final AddressLayout GetVendorId$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVendorId"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t (*GetVendorId)(const OrtEpFactory *)
     * }
     */
    public static final AddressLayout GetVendorId$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVendorId$OFFSET = $LAYOUT.byteOffset(groupElement("GetVendorId"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t (*GetVendorId)(const OrtEpFactory *)
     * }
     */
    public static final long GetVendorId$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t (*GetVendorId)(const OrtEpFactory *)
     * }
     */
    public static MemorySegment GetVendorId(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t (*GetVendorId)(const OrtEpFactory *)
     * }
     */
    public static void GetVendorId(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*GetVersion)(const OrtEpFactory *)
     * }
     */
    public static final class GetVersion {

        private GetVersion() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetVersion.Function fi, Arena arena) {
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

    private static final AddressLayout GetVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*GetVersion)(const OrtEpFactory *)
     * }
     */
    public static final AddressLayout GetVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetVersion$OFFSET = $LAYOUT.byteOffset(groupElement("GetVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*GetVersion)(const OrtEpFactory *)
     * }
     */
    public static final long GetVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*GetVersion)(const OrtEpFactory *)
     * }
     */
    public static MemorySegment GetVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*GetVersion)(const OrtEpFactory *)
     * }
     */
    public static void GetVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *)
     * }
     */
    public static final class ValidateCompiledModelCompatibilityInfo {

        private ValidateCompiledModelCompatibilityInfo() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3, MemorySegment _x4);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ValidateCompiledModelCompatibilityInfo.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ValidateCompiledModelCompatibilityInfo.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3, MemorySegment _x4) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout ValidateCompiledModelCompatibilityInfo$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ValidateCompiledModelCompatibilityInfo"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *)
     * }
     */
    public static final AddressLayout ValidateCompiledModelCompatibilityInfo$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ValidateCompiledModelCompatibilityInfo$OFFSET = $LAYOUT.byteOffset(groupElement("ValidateCompiledModelCompatibilityInfo"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *)
     * }
     */
    public static final long ValidateCompiledModelCompatibilityInfo$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *)
     * }
     */
    public static MemorySegment ValidateCompiledModelCompatibilityInfo(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ValidateCompiledModelCompatibilityInfo)(OrtEpFactory *, const OrtHardwareDevice *const *, size_t, const char *, OrtCompiledModelCompatibility *)
     * }
     */
    public static void ValidateCompiledModelCompatibilityInfo(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **)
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

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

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
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateAllocator$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateAllocator"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **)
     * }
     */
    public static final AddressLayout CreateAllocator$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateAllocator$OFFSET = $LAYOUT.byteOffset(groupElement("CreateAllocator"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **)
     * }
     */
    public static final long CreateAllocator$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **)
     * }
     */
    public static MemorySegment CreateAllocator(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateAllocator)(OrtEpFactory *, const OrtMemoryInfo *, const OrtKeyValuePairs *, OrtAllocator **)
     * }
     */
    public static void CreateAllocator(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *)
     * }
     */
    public static final class ReleaseAllocator {

        private ReleaseAllocator() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseAllocator.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseAllocator.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseAllocator$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseAllocator"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *)
     * }
     */
    public static final AddressLayout ReleaseAllocator$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseAllocator$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseAllocator"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *)
     * }
     */
    public static final long ReleaseAllocator$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *)
     * }
     */
    public static MemorySegment ReleaseAllocator(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseAllocator)(OrtEpFactory *, OrtAllocator *)
     * }
     */
    public static void ReleaseAllocator(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **)
     * }
     */
    public static final class CreateDataTransfer {

        private CreateDataTransfer() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateDataTransfer.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateDataTransfer.Function fi, Arena arena) {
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

    private static final AddressLayout CreateDataTransfer$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateDataTransfer"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **)
     * }
     */
    public static final AddressLayout CreateDataTransfer$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateDataTransfer$OFFSET = $LAYOUT.byteOffset(groupElement("CreateDataTransfer"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **)
     * }
     */
    public static final long CreateDataTransfer$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **)
     * }
     */
    public static MemorySegment CreateDataTransfer(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateDataTransfer)(OrtEpFactory *, OrtDataTransferImpl **)
     * }
     */
    public static void CreateDataTransfer(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*IsStreamAware)(const OrtEpFactory *)
     * }
     */
    public static final class IsStreamAware {

        private IsStreamAware() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(IsStreamAware.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(IsStreamAware.Function fi, Arena arena) {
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

    private static final AddressLayout IsStreamAware$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("IsStreamAware"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*IsStreamAware)(const OrtEpFactory *)
     * }
     */
    public static final AddressLayout IsStreamAware$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long IsStreamAware$OFFSET = $LAYOUT.byteOffset(groupElement("IsStreamAware"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*IsStreamAware)(const OrtEpFactory *)
     * }
     */
    public static final long IsStreamAware$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*IsStreamAware)(const OrtEpFactory *)
     * }
     */
    public static MemorySegment IsStreamAware(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*IsStreamAware)(const OrtEpFactory *)
     * }
     */
    public static void IsStreamAware(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **)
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

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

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
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateSyncStreamForDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateSyncStreamForDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **)
     * }
     */
    public static final AddressLayout CreateSyncStreamForDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateSyncStreamForDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateSyncStreamForDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **)
     * }
     */
    public static final long CreateSyncStreamForDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **)
     * }
     */
    public static MemorySegment CreateSyncStreamForDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateSyncStreamForDevice)(OrtEpFactory *, const OrtMemoryDevice *, const OrtKeyValuePairs *, OrtSyncStreamImpl **)
     * }
     */
    public static void CreateSyncStreamForDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *)
     * }
     */
    public static final class GetHardwareDeviceIncompatibilityDetails {

        private GetHardwareDeviceIncompatibilityDetails() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetHardwareDeviceIncompatibilityDetails.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetHardwareDeviceIncompatibilityDetails.Function fi, Arena arena) {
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

    private static final AddressLayout GetHardwareDeviceIncompatibilityDetails$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetHardwareDeviceIncompatibilityDetails"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *)
     * }
     */
    public static final AddressLayout GetHardwareDeviceIncompatibilityDetails$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetHardwareDeviceIncompatibilityDetails$OFFSET = $LAYOUT.byteOffset(groupElement("GetHardwareDeviceIncompatibilityDetails"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *)
     * }
     */
    public static final long GetHardwareDeviceIncompatibilityDetails$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *)
     * }
     */
    public static MemorySegment GetHardwareDeviceIncompatibilityDetails(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetHardwareDeviceIncompatibilityDetails)(OrtEpFactory *, const OrtHardwareDevice *, OrtDeviceEpIncompatibilityDetails *)
     * }
     */
    public static void GetHardwareDeviceIncompatibilityDetails(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **)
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

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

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
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateExternalResourceImporterForDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateExternalResourceImporterForDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **)
     * }
     */
    public static final AddressLayout CreateExternalResourceImporterForDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateExternalResourceImporterForDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateExternalResourceImporterForDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **)
     * }
     */
    public static final long CreateExternalResourceImporterForDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **)
     * }
     */
    public static MemorySegment CreateExternalResourceImporterForDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateExternalResourceImporterForDevice)(OrtEpFactory *, const OrtEpDevice *, OrtExternalResourceImporterImpl **)
     * }
     */
    public static void CreateExternalResourceImporterForDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *)
     * }
     */
    public static final class GetNumCustomOpDomains {

        private GetNumCustomOpDomains() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetNumCustomOpDomains.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetNumCustomOpDomains.Function fi, Arena arena) {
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

    private static final AddressLayout GetNumCustomOpDomains$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetNumCustomOpDomains"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *)
     * }
     */
    public static final AddressLayout GetNumCustomOpDomains$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetNumCustomOpDomains$OFFSET = $LAYOUT.byteOffset(groupElement("GetNumCustomOpDomains"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *)
     * }
     */
    public static final long GetNumCustomOpDomains$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *)
     * }
     */
    public static MemorySegment GetNumCustomOpDomains(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetNumCustomOpDomains)(OrtEpFactory *, size_t *)
     * }
     */
    public static void GetNumCustomOpDomains(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t)
     * }
     */
    public static final class GetCustomOpDomains {

        private GetCustomOpDomains() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetCustomOpDomains.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetCustomOpDomains.Function fi, Arena arena) {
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

    private static final AddressLayout GetCustomOpDomains$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetCustomOpDomains"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t)
     * }
     */
    public static final AddressLayout GetCustomOpDomains$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetCustomOpDomains$OFFSET = $LAYOUT.byteOffset(groupElement("GetCustomOpDomains"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t)
     * }
     */
    public static final long GetCustomOpDomains$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t)
     * }
     */
    public static MemorySegment GetCustomOpDomains(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetCustomOpDomains)(OrtEpFactory *, OrtCustomOpDomain **, size_t)
     * }
     */
    public static void GetCustomOpDomains(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final class InitGraphicsInterop {

        private InitGraphicsInterop() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(InitGraphicsInterop.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(InitGraphicsInterop.Function fi, Arena arena) {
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

    private static final AddressLayout InitGraphicsInterop$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("InitGraphicsInterop"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final AddressLayout InitGraphicsInterop$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long InitGraphicsInterop$OFFSET = $LAYOUT.byteOffset(groupElement("InitGraphicsInterop"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static final long InitGraphicsInterop$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static MemorySegment InitGraphicsInterop(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*InitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *, const OrtGraphicsInteropConfig *)
     * }
     */
    public static void InitGraphicsInterop(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *)
     * }
     */
    public static final class DeinitGraphicsInterop {

        private DeinitGraphicsInterop() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(DeinitGraphicsInterop.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(DeinitGraphicsInterop.Function fi, Arena arena) {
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

    private static final AddressLayout DeinitGraphicsInterop$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("DeinitGraphicsInterop"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *)
     * }
     */
    public static final AddressLayout DeinitGraphicsInterop$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long DeinitGraphicsInterop$OFFSET = $LAYOUT.byteOffset(groupElement("DeinitGraphicsInterop"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *)
     * }
     */
    public static final long DeinitGraphicsInterop$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *)
     * }
     */
    public static MemorySegment DeinitGraphicsInterop(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeinitGraphicsInterop)(OrtEpFactory *, const OrtEpDevice *)
     * }
     */
    public static void DeinitGraphicsInterop(MemorySegment struct, MemorySegment fieldValue) {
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
