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
 * struct OrtEpApi {
 *     OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **);
 *     void (*ReleaseEpDevice)(OrtEpDevice *);
 *     OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *);
 *     OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *);
 *     const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *);
 *     OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *);
 *     const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *);
 *     const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *);
 *     bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *);
 *     OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *);
 *     OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *);
 *     uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *);
 *     uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *);
 *     const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *);
 *     uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *);
 *     uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *);
 *     OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **);
 *     void (*ReleaseHardwareDevice)(OrtHardwareDevice *);
 *     OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **);
 *     void (*ReleaseKernelRegistry)(OrtKernelRegistry *);
 *     OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *);
 *     OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **);
 *     void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *);
 *     OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *);
 *     OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *);
 *     OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int);
 *     OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *);
 *     OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType);
 *     OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType);
 *     OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t);
 *     OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t);
 *     OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t);
 *     OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **);
 *     void (*ReleaseKernelDef)(OrtKernelDef *);
 *     const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *);
 *     const char *(*KernelDef_GetDomain)(const OrtKernelDef *);
 *     OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *);
 *     const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *);
 *     OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *);
 *     OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *);
 *     OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **);
 *     OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **);
 *     OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t);
 *     OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **);
 *     OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *);
 *     OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **);
 *     OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **);
 *     OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **);
 *     void (*ReleaseKernelImpl)(OrtKernelImpl *);
 *     OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **);
 *     OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **);
 *     void (*ReleaseOpSchema)(OrtOpSchema *);
 *     OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *);
 *     OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *);
 *     OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **);
 *     OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **);
 *     OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *);
 *     OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **);
 *     OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **);
 *     OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *);
 *     OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **);
 *     OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **);
 *     OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *);
 *     OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *);
 *     OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *);
 *     OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **);
 *     void (*ReleaseProfilingEvent)(OrtProfilingEvent *);
 *     OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *);
 *     OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **);
 *     OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *);
 *     OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *);
 *     OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **);
 *     OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t);
 * }
 * }
 */
public class OrtEpApi {

    OrtEpApi() {
        // Should not be called directly
    }

    private static final GroupLayout $LAYOUT = MemoryLayout.structLayout(onnxruntime_all_h.C_POINTER.withName("CreateEpDevice"), onnxruntime_all_h.C_POINTER.withName("ReleaseEpDevice"), onnxruntime_all_h.C_POINTER.withName("EpGraphSupportInfo_AddNodesToFuse"), onnxruntime_all_h.C_POINTER.withName("EpGraphSupportInfo_AddSingleNode"), onnxruntime_all_h.C_POINTER.withName("NodeComputeContext_NodeName"), onnxruntime_all_h.C_POINTER.withName("EpDevice_AddAllocatorInfo"), onnxruntime_all_h.C_POINTER.withName("MemoryInfo_GetMemoryDevice"), onnxruntime_all_h.C_POINTER.withName("Value_GetMemoryDevice"), onnxruntime_all_h.C_POINTER.withName("MemoryDevice_AreEqual"), onnxruntime_all_h.C_POINTER.withName("MemoryDevice_GetDeviceType"), onnxruntime_all_h.C_POINTER.withName("MemoryDevice_GetMemoryType"), onnxruntime_all_h.C_POINTER.withName("MemoryDevice_GetVendorId"), onnxruntime_all_h.C_POINTER.withName("MemoryDevice_GetDeviceId"), onnxruntime_all_h.C_POINTER.withName("SyncStream_GetImpl"), onnxruntime_all_h.C_POINTER.withName("SyncStream_GetSyncId"), onnxruntime_all_h.C_POINTER.withName("GetSyncIdForLastWaitOnSyncStream"), onnxruntime_all_h.C_POINTER.withName("CreateHardwareDevice"), onnxruntime_all_h.C_POINTER.withName("ReleaseHardwareDevice"), onnxruntime_all_h.C_POINTER.withName("CreateKernelRegistry"), onnxruntime_all_h.C_POINTER.withName("ReleaseKernelRegistry"), onnxruntime_all_h.C_POINTER.withName("KernelRegistry_AddKernel"), onnxruntime_all_h.C_POINTER.withName("CreateKernelDefBuilder"), onnxruntime_all_h.C_POINTER.withName("ReleaseKernelDefBuilder"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetOperatorType"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetDomain"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetSinceVersion"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetExecutionProvider"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetInputMemType"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_SetOutputMemType"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_AddTypeConstraint"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_AddInputOutputAliases"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_AddInputOutputMutableAliases"), onnxruntime_all_h.C_POINTER.withName("KernelDefBuilder_Build"), onnxruntime_all_h.C_POINTER.withName("ReleaseKernelDef"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetOperatorType"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetDomain"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetSinceVersion"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetExecutionProvider"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetInputMemType"), onnxruntime_all_h.C_POINTER.withName("KernelDef_GetOutputMemType"), onnxruntime_all_h.C_POINTER.withName("GetTensorDataType"), onnxruntime_all_h.C_POINTER.withName("EpGraphSupportInfo_LookUpKernel"), onnxruntime_all_h.C_POINTER.withName("SharedPrePackedWeightCache_StoreWeightData"), onnxruntime_all_h.C_POINTER.withName("KernelInfo_GetEp"), onnxruntime_all_h.C_POINTER.withName("DeviceEpIncompatibilityDetails_SetDetails"), onnxruntime_all_h.C_POINTER.withName("CreateIfKernel"), onnxruntime_all_h.C_POINTER.withName("CreateLoopKernel"), onnxruntime_all_h.C_POINTER.withName("CreateScanKernel"), onnxruntime_all_h.C_POINTER.withName("ReleaseKernelImpl"), onnxruntime_all_h.C_POINTER.withName("GetEnvConfigEntries"), onnxruntime_all_h.C_POINTER.withName("GetOpSchema"), onnxruntime_all_h.C_POINTER.withName("ReleaseOpSchema"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetSinceVersion"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetNumInputs"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetInputName"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetInputTypeConstraint"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetNumOutputs"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetOutputName"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetOutputTypeConstraint"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetTypeConstraintCount"), onnxruntime_all_h.C_POINTER.withName("OpSchema_GetTypeConstraint"), onnxruntime_all_h.C_POINTER.withName("OpSchemaTypeConstraint_GetTypeParamName"), onnxruntime_all_h.C_POINTER.withName("OpSchemaTypeConstraint_GetAllowedTypes"), onnxruntime_all_h.C_POINTER.withName("OpSchemaTypeConstraint_GetInputIndices"), onnxruntime_all_h.C_POINTER.withName("OpSchemaTypeConstraint_GetOutputIndices"), onnxruntime_all_h.C_POINTER.withName("CreateProfilingEvent"), onnxruntime_all_h.C_POINTER.withName("ReleaseProfilingEvent"), onnxruntime_all_h.C_POINTER.withName("ProfilingEvent_GetCategory"), onnxruntime_all_h.C_POINTER.withName("ProfilingEvent_GetName"), onnxruntime_all_h.C_POINTER.withName("ProfilingEvent_GetTimestampUs"), onnxruntime_all_h.C_POINTER.withName("ProfilingEvent_GetDurationUs"), onnxruntime_all_h.C_POINTER.withName("ProfilingEvent_GetArgValue"), onnxruntime_all_h.C_POINTER.withName("ProfilingEventsContainer_AddEvents")).withName("OrtEpApi");

    /**
     * The layout of this struct
     */
    public static final GroupLayout layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **)
     * }
     */
    public static final class CreateEpDevice {

        private CreateEpDevice() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3, MemorySegment _x4);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateEpDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateEpDevice.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, MemorySegment _x2, MemorySegment _x3, MemorySegment _x4) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateEpDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateEpDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **)
     * }
     */
    public static final AddressLayout CreateEpDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateEpDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateEpDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **)
     * }
     */
    public static final long CreateEpDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **)
     * }
     */
    public static MemorySegment CreateEpDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateEpDevice)(OrtEpFactory *, const OrtHardwareDevice *, const OrtKeyValuePairs *, const OrtKeyValuePairs *, OrtEpDevice **)
     * }
     */
    public static void CreateEpDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseEpDevice)(OrtEpDevice *)
     * }
     */
    public static final class ReleaseEpDevice {

        private ReleaseEpDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseEpDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseEpDevice.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseEpDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseEpDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseEpDevice)(OrtEpDevice *)
     * }
     */
    public static final AddressLayout ReleaseEpDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseEpDevice$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseEpDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseEpDevice)(OrtEpDevice *)
     * }
     */
    public static final long ReleaseEpDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseEpDevice)(OrtEpDevice *)
     * }
     */
    public static MemorySegment ReleaseEpDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseEpDevice)(OrtEpDevice *)
     * }
     */
    public static void ReleaseEpDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *)
     * }
     */
    public static final class EpGraphSupportInfo_AddNodesToFuse {

        private EpGraphSupportInfo_AddNodesToFuse() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(EpGraphSupportInfo_AddNodesToFuse.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(EpGraphSupportInfo_AddNodesToFuse.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1, long _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout EpGraphSupportInfo_AddNodesToFuse$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("EpGraphSupportInfo_AddNodesToFuse"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *)
     * }
     */
    public static final AddressLayout EpGraphSupportInfo_AddNodesToFuse$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long EpGraphSupportInfo_AddNodesToFuse$OFFSET = $LAYOUT.byteOffset(groupElement("EpGraphSupportInfo_AddNodesToFuse"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *)
     * }
     */
    public static final long EpGraphSupportInfo_AddNodesToFuse$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *)
     * }
     */
    public static MemorySegment EpGraphSupportInfo_AddNodesToFuse(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddNodesToFuse)(OrtEpGraphSupportInfo *, const OrtNode *const *, size_t, const OrtNodeFusionOptions *)
     * }
     */
    public static void EpGraphSupportInfo_AddNodesToFuse(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *)
     * }
     */
    public static final class EpGraphSupportInfo_AddSingleNode {

        private EpGraphSupportInfo_AddSingleNode() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(EpGraphSupportInfo_AddSingleNode.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(EpGraphSupportInfo_AddSingleNode.Function fi, Arena arena) {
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

    private static final AddressLayout EpGraphSupportInfo_AddSingleNode$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("EpGraphSupportInfo_AddSingleNode"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *)
     * }
     */
    public static final AddressLayout EpGraphSupportInfo_AddSingleNode$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long EpGraphSupportInfo_AddSingleNode$OFFSET = $LAYOUT.byteOffset(groupElement("EpGraphSupportInfo_AddSingleNode"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *)
     * }
     */
    public static final long EpGraphSupportInfo_AddSingleNode$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *)
     * }
     */
    public static MemorySegment EpGraphSupportInfo_AddSingleNode(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_AddSingleNode)(OrtEpGraphSupportInfo *, const OrtNode *)
     * }
     */
    public static void EpGraphSupportInfo_AddSingleNode(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *)
     * }
     */
    public static final class NodeComputeContext_NodeName {

        private NodeComputeContext_NodeName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(NodeComputeContext_NodeName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(NodeComputeContext_NodeName.Function fi, Arena arena) {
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

    private static final AddressLayout NodeComputeContext_NodeName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("NodeComputeContext_NodeName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *)
     * }
     */
    public static final AddressLayout NodeComputeContext_NodeName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long NodeComputeContext_NodeName$OFFSET = $LAYOUT.byteOffset(groupElement("NodeComputeContext_NodeName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *)
     * }
     */
    public static final long NodeComputeContext_NodeName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *)
     * }
     */
    public static MemorySegment NodeComputeContext_NodeName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*NodeComputeContext_NodeName)(const OrtNodeComputeContext *)
     * }
     */
    public static void NodeComputeContext_NodeName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *)
     * }
     */
    public static final class EpDevice_AddAllocatorInfo {

        private EpDevice_AddAllocatorInfo() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(EpDevice_AddAllocatorInfo.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(EpDevice_AddAllocatorInfo.Function fi, Arena arena) {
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

    private static final AddressLayout EpDevice_AddAllocatorInfo$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("EpDevice_AddAllocatorInfo"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *)
     * }
     */
    public static final AddressLayout EpDevice_AddAllocatorInfo$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long EpDevice_AddAllocatorInfo$OFFSET = $LAYOUT.byteOffset(groupElement("EpDevice_AddAllocatorInfo"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *)
     * }
     */
    public static final long EpDevice_AddAllocatorInfo$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *)
     * }
     */
    public static MemorySegment EpDevice_AddAllocatorInfo(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpDevice_AddAllocatorInfo)(OrtEpDevice *, const OrtMemoryInfo *)
     * }
     */
    public static void EpDevice_AddAllocatorInfo(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *)
     * }
     */
    public static final class MemoryInfo_GetMemoryDevice {

        private MemoryInfo_GetMemoryDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryInfo_GetMemoryDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryInfo_GetMemoryDevice.Function fi, Arena arena) {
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

    private static final AddressLayout MemoryInfo_GetMemoryDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryInfo_GetMemoryDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *)
     * }
     */
    public static final AddressLayout MemoryInfo_GetMemoryDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryInfo_GetMemoryDevice$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryInfo_GetMemoryDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *)
     * }
     */
    public static final long MemoryInfo_GetMemoryDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *)
     * }
     */
    public static MemorySegment MemoryInfo_GetMemoryDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*MemoryInfo_GetMemoryDevice)(const OrtMemoryInfo *)
     * }
     */
    public static void MemoryInfo_GetMemoryDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *)
     * }
     */
    public static final class Value_GetMemoryDevice {

        private Value_GetMemoryDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(Value_GetMemoryDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(Value_GetMemoryDevice.Function fi, Arena arena) {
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

    private static final AddressLayout Value_GetMemoryDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("Value_GetMemoryDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *)
     * }
     */
    public static final AddressLayout Value_GetMemoryDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long Value_GetMemoryDevice$OFFSET = $LAYOUT.byteOffset(groupElement("Value_GetMemoryDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *)
     * }
     */
    public static final long Value_GetMemoryDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *)
     * }
     */
    public static MemorySegment Value_GetMemoryDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const OrtMemoryDevice *(*Value_GetMemoryDevice)(const OrtValue *)
     * }
     */
    public static void Value_GetMemoryDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final class MemoryDevice_AreEqual {

        private MemoryDevice_AreEqual() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            boolean apply(MemorySegment _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_BOOL, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryDevice_AreEqual.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryDevice_AreEqual.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static boolean invoke(MemorySegment funcPtr, MemorySegment _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout MemoryDevice_AreEqual$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryDevice_AreEqual"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout MemoryDevice_AreEqual$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryDevice_AreEqual$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryDevice_AreEqual"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static final long MemoryDevice_AreEqual$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment MemoryDevice_AreEqual(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * bool (*MemoryDevice_AreEqual)(const OrtMemoryDevice *, const OrtMemoryDevice *)
     * }
     */
    public static void MemoryDevice_AreEqual(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *)
     * }
     */
    public static final class MemoryDevice_GetDeviceType {

        private MemoryDevice_GetDeviceType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryDevice_GetDeviceType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryDevice_GetDeviceType.Function fi, Arena arena) {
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

    private static final AddressLayout MemoryDevice_GetDeviceType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryDevice_GetDeviceType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout MemoryDevice_GetDeviceType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryDevice_GetDeviceType$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryDevice_GetDeviceType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *)
     * }
     */
    public static final long MemoryDevice_GetDeviceType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment MemoryDevice_GetDeviceType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtMemoryInfoDeviceType (*MemoryDevice_GetDeviceType)(const OrtMemoryDevice *)
     * }
     */
    public static void MemoryDevice_GetDeviceType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *)
     * }
     */
    public static final class MemoryDevice_GetMemoryType {

        private MemoryDevice_GetMemoryType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryDevice_GetMemoryType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryDevice_GetMemoryType.Function fi, Arena arena) {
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

    private static final AddressLayout MemoryDevice_GetMemoryType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryDevice_GetMemoryType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout MemoryDevice_GetMemoryType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryDevice_GetMemoryType$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryDevice_GetMemoryType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *)
     * }
     */
    public static final long MemoryDevice_GetMemoryType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment MemoryDevice_GetMemoryType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtDeviceMemoryType (*MemoryDevice_GetMemoryType)(const OrtMemoryDevice *)
     * }
     */
    public static void MemoryDevice_GetMemoryType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *)
     * }
     */
    public static final class MemoryDevice_GetVendorId {

        private MemoryDevice_GetVendorId() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryDevice_GetVendorId.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryDevice_GetVendorId.Function fi, Arena arena) {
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

    private static final AddressLayout MemoryDevice_GetVendorId$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryDevice_GetVendorId"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout MemoryDevice_GetVendorId$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryDevice_GetVendorId$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryDevice_GetVendorId"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *)
     * }
     */
    public static final long MemoryDevice_GetVendorId$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment MemoryDevice_GetVendorId(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetVendorId)(const OrtMemoryDevice *)
     * }
     */
    public static void MemoryDevice_GetVendorId(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *)
     * }
     */
    public static final class MemoryDevice_GetDeviceId {

        private MemoryDevice_GetDeviceId() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(MemoryDevice_GetDeviceId.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(MemoryDevice_GetDeviceId.Function fi, Arena arena) {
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

    private static final AddressLayout MemoryDevice_GetDeviceId$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("MemoryDevice_GetDeviceId"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *)
     * }
     */
    public static final AddressLayout MemoryDevice_GetDeviceId$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long MemoryDevice_GetDeviceId$OFFSET = $LAYOUT.byteOffset(groupElement("MemoryDevice_GetDeviceId"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *)
     * }
     */
    public static final long MemoryDevice_GetDeviceId$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *)
     * }
     */
    public static MemorySegment MemoryDevice_GetDeviceId(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint32_t (*MemoryDevice_GetDeviceId)(const OrtMemoryDevice *)
     * }
     */
    public static void MemoryDevice_GetDeviceId(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *)
     * }
     */
    public static final class SyncStream_GetImpl {

        private SyncStream_GetImpl() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SyncStream_GetImpl.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SyncStream_GetImpl.Function fi, Arena arena) {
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

    private static final AddressLayout SyncStream_GetImpl$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SyncStream_GetImpl"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *)
     * }
     */
    public static final AddressLayout SyncStream_GetImpl$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SyncStream_GetImpl$OFFSET = $LAYOUT.byteOffset(groupElement("SyncStream_GetImpl"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *)
     * }
     */
    public static final long SyncStream_GetImpl$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *)
     * }
     */
    public static MemorySegment SyncStream_GetImpl(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const OrtSyncStreamImpl *(*SyncStream_GetImpl)(const OrtSyncStream *)
     * }
     */
    public static void SyncStream_GetImpl(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *)
     * }
     */
    public static final class SyncStream_GetSyncId {

        private SyncStream_GetSyncId() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SyncStream_GetSyncId.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SyncStream_GetSyncId.Function fi, Arena arena) {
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

    private static final AddressLayout SyncStream_GetSyncId$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SyncStream_GetSyncId"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *)
     * }
     */
    public static final AddressLayout SyncStream_GetSyncId$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SyncStream_GetSyncId$OFFSET = $LAYOUT.byteOffset(groupElement("SyncStream_GetSyncId"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *)
     * }
     */
    public static final long SyncStream_GetSyncId$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *)
     * }
     */
    public static MemorySegment SyncStream_GetSyncId(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint64_t (*SyncStream_GetSyncId)(const OrtSyncStream *)
     * }
     */
    public static void SyncStream_GetSyncId(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *)
     * }
     */
    public static final class GetSyncIdForLastWaitOnSyncStream {

        private GetSyncIdForLastWaitOnSyncStream() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetSyncIdForLastWaitOnSyncStream.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetSyncIdForLastWaitOnSyncStream.Function fi, Arena arena) {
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

    private static final AddressLayout GetSyncIdForLastWaitOnSyncStream$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetSyncIdForLastWaitOnSyncStream"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *)
     * }
     */
    public static final AddressLayout GetSyncIdForLastWaitOnSyncStream$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetSyncIdForLastWaitOnSyncStream$OFFSET = $LAYOUT.byteOffset(groupElement("GetSyncIdForLastWaitOnSyncStream"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *)
     * }
     */
    public static final long GetSyncIdForLastWaitOnSyncStream$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *)
     * }
     */
    public static MemorySegment GetSyncIdForLastWaitOnSyncStream(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * uint64_t (*GetSyncIdForLastWaitOnSyncStream)(const OrtSyncStream *, const OrtSyncStream *)
     * }
     */
    public static void GetSyncIdForLastWaitOnSyncStream(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **)
     * }
     */
    public static final class CreateHardwareDevice {

        private CreateHardwareDevice() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(int _x0, int _x1, int _x2, MemorySegment _x3, MemorySegment _x4, MemorySegment _x5);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateHardwareDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateHardwareDevice.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, int _x0, int _x1, int _x2, MemorySegment _x3, MemorySegment _x4, MemorySegment _x5) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateHardwareDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateHardwareDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **)
     * }
     */
    public static final AddressLayout CreateHardwareDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateHardwareDevice$OFFSET = $LAYOUT.byteOffset(groupElement("CreateHardwareDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **)
     * }
     */
    public static final long CreateHardwareDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **)
     * }
     */
    public static MemorySegment CreateHardwareDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateHardwareDevice)(OrtHardwareDeviceType, uint32_t, uint32_t, const char *, const OrtKeyValuePairs *, OrtHardwareDevice **)
     * }
     */
    public static void CreateHardwareDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseHardwareDevice)(OrtHardwareDevice *)
     * }
     */
    public static final class ReleaseHardwareDevice {

        private ReleaseHardwareDevice() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseHardwareDevice.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseHardwareDevice.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseHardwareDevice$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseHardwareDevice"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseHardwareDevice)(OrtHardwareDevice *)
     * }
     */
    public static final AddressLayout ReleaseHardwareDevice$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseHardwareDevice$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseHardwareDevice"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseHardwareDevice)(OrtHardwareDevice *)
     * }
     */
    public static final long ReleaseHardwareDevice$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseHardwareDevice)(OrtHardwareDevice *)
     * }
     */
    public static MemorySegment ReleaseHardwareDevice(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseHardwareDevice)(OrtHardwareDevice *)
     * }
     */
    public static void ReleaseHardwareDevice(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **)
     * }
     */
    public static final class CreateKernelRegistry {

        private CreateKernelRegistry() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateKernelRegistry.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateKernelRegistry.Function fi, Arena arena) {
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

    private static final AddressLayout CreateKernelRegistry$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateKernelRegistry"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **)
     * }
     */
    public static final AddressLayout CreateKernelRegistry$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateKernelRegistry$OFFSET = $LAYOUT.byteOffset(groupElement("CreateKernelRegistry"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **)
     * }
     */
    public static final long CreateKernelRegistry$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **)
     * }
     */
    public static MemorySegment CreateKernelRegistry(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelRegistry)(OrtKernelRegistry **)
     * }
     */
    public static void CreateKernelRegistry(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseKernelRegistry)(OrtKernelRegistry *)
     * }
     */
    public static final class ReleaseKernelRegistry {

        private ReleaseKernelRegistry() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseKernelRegistry.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseKernelRegistry.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseKernelRegistry$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseKernelRegistry"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelRegistry)(OrtKernelRegistry *)
     * }
     */
    public static final AddressLayout ReleaseKernelRegistry$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseKernelRegistry$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseKernelRegistry"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelRegistry)(OrtKernelRegistry *)
     * }
     */
    public static final long ReleaseKernelRegistry$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelRegistry)(OrtKernelRegistry *)
     * }
     */
    public static MemorySegment ReleaseKernelRegistry(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelRegistry)(OrtKernelRegistry *)
     * }
     */
    public static void ReleaseKernelRegistry(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *)
     * }
     */
    public static final class KernelRegistry_AddKernel {

        private KernelRegistry_AddKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelRegistry_AddKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelRegistry_AddKernel.Function fi, Arena arena) {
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

    private static final AddressLayout KernelRegistry_AddKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelRegistry_AddKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *)
     * }
     */
    public static final AddressLayout KernelRegistry_AddKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelRegistry_AddKernel$OFFSET = $LAYOUT.byteOffset(groupElement("KernelRegistry_AddKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *)
     * }
     */
    public static final long KernelRegistry_AddKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *)
     * }
     */
    public static MemorySegment KernelRegistry_AddKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelRegistry_AddKernel)(OrtKernelRegistry *, const OrtKernelDef *, OrtKernelCreateFunc, void *)
     * }
     */
    public static void KernelRegistry_AddKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **)
     * }
     */
    public static final class CreateKernelDefBuilder {

        private CreateKernelDefBuilder() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateKernelDefBuilder.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateKernelDefBuilder.Function fi, Arena arena) {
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

    private static final AddressLayout CreateKernelDefBuilder$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateKernelDefBuilder"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **)
     * }
     */
    public static final AddressLayout CreateKernelDefBuilder$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateKernelDefBuilder$OFFSET = $LAYOUT.byteOffset(groupElement("CreateKernelDefBuilder"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **)
     * }
     */
    public static final long CreateKernelDefBuilder$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **)
     * }
     */
    public static MemorySegment CreateKernelDefBuilder(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateKernelDefBuilder)(OrtKernelDefBuilder **)
     * }
     */
    public static void CreateKernelDefBuilder(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *)
     * }
     */
    public static final class ReleaseKernelDefBuilder {

        private ReleaseKernelDefBuilder() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseKernelDefBuilder.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseKernelDefBuilder.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseKernelDefBuilder$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseKernelDefBuilder"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *)
     * }
     */
    public static final AddressLayout ReleaseKernelDefBuilder$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseKernelDefBuilder$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseKernelDefBuilder"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *)
     * }
     */
    public static final long ReleaseKernelDefBuilder$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *)
     * }
     */
    public static MemorySegment ReleaseKernelDefBuilder(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDefBuilder)(OrtKernelDefBuilder *)
     * }
     */
    public static void ReleaseKernelDefBuilder(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final class KernelDefBuilder_SetOperatorType {

        private KernelDefBuilder_SetOperatorType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetOperatorType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetOperatorType.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_SetOperatorType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetOperatorType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetOperatorType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetOperatorType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetOperatorType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final long KernelDefBuilder_SetOperatorType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetOperatorType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOperatorType)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static void KernelDefBuilder_SetOperatorType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final class KernelDefBuilder_SetDomain {

        private KernelDefBuilder_SetDomain() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetDomain.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetDomain.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_SetDomain$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetDomain"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetDomain$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetDomain$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetDomain"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final long KernelDefBuilder_SetDomain$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetDomain(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetDomain)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static void KernelDefBuilder_SetDomain(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int)
     * }
     */
    public static final class KernelDefBuilder_SetSinceVersion {

        private KernelDefBuilder_SetSinceVersion() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, int _x1, int _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetSinceVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetSinceVersion.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1, int _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout KernelDefBuilder_SetSinceVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetSinceVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetSinceVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetSinceVersion$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetSinceVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int)
     * }
     */
    public static final long KernelDefBuilder_SetSinceVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetSinceVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetSinceVersion)(OrtKernelDefBuilder *, int, int)
     * }
     */
    public static void KernelDefBuilder_SetSinceVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final class KernelDefBuilder_SetExecutionProvider {

        private KernelDefBuilder_SetExecutionProvider() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetExecutionProvider.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetExecutionProvider.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_SetExecutionProvider$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetExecutionProvider"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetExecutionProvider$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetExecutionProvider$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetExecutionProvider"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static final long KernelDefBuilder_SetExecutionProvider$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetExecutionProvider(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetExecutionProvider)(OrtKernelDefBuilder *, const char *)
     * }
     */
    public static void KernelDefBuilder_SetExecutionProvider(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final class KernelDefBuilder_SetInputMemType {

        private KernelDefBuilder_SetInputMemType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, long _x1, int _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetInputMemType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetInputMemType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1, int _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout KernelDefBuilder_SetInputMemType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetInputMemType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetInputMemType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetInputMemType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetInputMemType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final long KernelDefBuilder_SetInputMemType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetInputMemType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetInputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static void KernelDefBuilder_SetInputMemType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final class KernelDefBuilder_SetOutputMemType {

        private KernelDefBuilder_SetOutputMemType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, long _x1, int _x2);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_INT);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_SetOutputMemType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_SetOutputMemType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, long _x1, int _x2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout KernelDefBuilder_SetOutputMemType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_SetOutputMemType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final AddressLayout KernelDefBuilder_SetOutputMemType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_SetOutputMemType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_SetOutputMemType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static final long KernelDefBuilder_SetOutputMemType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static MemorySegment KernelDefBuilder_SetOutputMemType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_SetOutputMemType)(OrtKernelDefBuilder *, size_t, OrtMemType)
     * }
     */
    public static void KernelDefBuilder_SetOutputMemType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t)
     * }
     */
    public static final class KernelDefBuilder_AddTypeConstraint {

        private KernelDefBuilder_AddTypeConstraint() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_AddTypeConstraint.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_AddTypeConstraint.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_AddTypeConstraint$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_AddTypeConstraint"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t)
     * }
     */
    public static final AddressLayout KernelDefBuilder_AddTypeConstraint$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_AddTypeConstraint$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_AddTypeConstraint"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t)
     * }
     */
    public static final long KernelDefBuilder_AddTypeConstraint$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t)
     * }
     */
    public static MemorySegment KernelDefBuilder_AddTypeConstraint(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddTypeConstraint)(OrtKernelDefBuilder *, const char *, const OrtDataType *const *, size_t)
     * }
     */
    public static void KernelDefBuilder_AddTypeConstraint(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final class KernelDefBuilder_AddInputOutputAliases {

        private KernelDefBuilder_AddInputOutputAliases() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_AddInputOutputAliases.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_AddInputOutputAliases.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_AddInputOutputAliases$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_AddInputOutputAliases"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final AddressLayout KernelDefBuilder_AddInputOutputAliases$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_AddInputOutputAliases$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_AddInputOutputAliases"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final long KernelDefBuilder_AddInputOutputAliases$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static MemorySegment KernelDefBuilder_AddInputOutputAliases(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static void KernelDefBuilder_AddInputOutputAliases(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final class KernelDefBuilder_AddInputOutputMutableAliases {

        private KernelDefBuilder_AddInputOutputMutableAliases() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_AddInputOutputMutableAliases.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_AddInputOutputMutableAliases.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_AddInputOutputMutableAliases$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_AddInputOutputMutableAliases"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final AddressLayout KernelDefBuilder_AddInputOutputMutableAliases$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_AddInputOutputMutableAliases$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_AddInputOutputMutableAliases"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static final long KernelDefBuilder_AddInputOutputMutableAliases$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static MemorySegment KernelDefBuilder_AddInputOutputMutableAliases(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_AddInputOutputMutableAliases)(OrtKernelDefBuilder *, const int *, const int *, size_t)
     * }
     */
    public static void KernelDefBuilder_AddInputOutputMutableAliases(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **)
     * }
     */
    public static final class KernelDefBuilder_Build {

        private KernelDefBuilder_Build() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDefBuilder_Build.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDefBuilder_Build.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDefBuilder_Build$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDefBuilder_Build"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **)
     * }
     */
    public static final AddressLayout KernelDefBuilder_Build$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDefBuilder_Build$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDefBuilder_Build"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **)
     * }
     */
    public static final long KernelDefBuilder_Build$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **)
     * }
     */
    public static MemorySegment KernelDefBuilder_Build(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDefBuilder_Build)(OrtKernelDefBuilder *, OrtKernelDef **)
     * }
     */
    public static void KernelDefBuilder_Build(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseKernelDef)(OrtKernelDef *)
     * }
     */
    public static final class ReleaseKernelDef {

        private ReleaseKernelDef() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseKernelDef.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseKernelDef.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseKernelDef$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseKernelDef"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDef)(OrtKernelDef *)
     * }
     */
    public static final AddressLayout ReleaseKernelDef$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseKernelDef$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseKernelDef"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDef)(OrtKernelDef *)
     * }
     */
    public static final long ReleaseKernelDef$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDef)(OrtKernelDef *)
     * }
     */
    public static MemorySegment ReleaseKernelDef(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelDef)(OrtKernelDef *)
     * }
     */
    public static void ReleaseKernelDef(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *)
     * }
     */
    public static final class KernelDef_GetOperatorType {

        private KernelDef_GetOperatorType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetOperatorType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetOperatorType.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetOperatorType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetOperatorType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *)
     * }
     */
    public static final AddressLayout KernelDef_GetOperatorType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetOperatorType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetOperatorType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *)
     * }
     */
    public static final long KernelDef_GetOperatorType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *)
     * }
     */
    public static MemorySegment KernelDef_GetOperatorType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetOperatorType)(const OrtKernelDef *)
     * }
     */
    public static void KernelDef_GetOperatorType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*KernelDef_GetDomain)(const OrtKernelDef *)
     * }
     */
    public static final class KernelDef_GetDomain {

        private KernelDef_GetDomain() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetDomain.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetDomain.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetDomain$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetDomain"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetDomain)(const OrtKernelDef *)
     * }
     */
    public static final AddressLayout KernelDef_GetDomain$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetDomain$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetDomain"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetDomain)(const OrtKernelDef *)
     * }
     */
    public static final long KernelDef_GetDomain$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetDomain)(const OrtKernelDef *)
     * }
     */
    public static MemorySegment KernelDef_GetDomain(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetDomain)(const OrtKernelDef *)
     * }
     */
    public static void KernelDef_GetDomain(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *)
     * }
     */
    public static final class KernelDef_GetSinceVersion {

        private KernelDef_GetSinceVersion() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetSinceVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetSinceVersion.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetSinceVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetSinceVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *)
     * }
     */
    public static final AddressLayout KernelDef_GetSinceVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetSinceVersion$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetSinceVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *)
     * }
     */
    public static final long KernelDef_GetSinceVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *)
     * }
     */
    public static MemorySegment KernelDef_GetSinceVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetSinceVersion)(const OrtKernelDef *, int *, int *)
     * }
     */
    public static void KernelDef_GetSinceVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *)
     * }
     */
    public static final class KernelDef_GetExecutionProvider {

        private KernelDef_GetExecutionProvider() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetExecutionProvider.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetExecutionProvider.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetExecutionProvider$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetExecutionProvider"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *)
     * }
     */
    public static final AddressLayout KernelDef_GetExecutionProvider$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetExecutionProvider$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetExecutionProvider"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *)
     * }
     */
    public static final long KernelDef_GetExecutionProvider$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *)
     * }
     */
    public static MemorySegment KernelDef_GetExecutionProvider(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * const char *(*KernelDef_GetExecutionProvider)(const OrtKernelDef *)
     * }
     */
    public static void KernelDef_GetExecutionProvider(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final class KernelDef_GetInputMemType {

        private KernelDef_GetInputMemType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetInputMemType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetInputMemType.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetInputMemType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetInputMemType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final AddressLayout KernelDef_GetInputMemType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetInputMemType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetInputMemType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final long KernelDef_GetInputMemType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static MemorySegment KernelDef_GetInputMemType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetInputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static void KernelDef_GetInputMemType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final class KernelDef_GetOutputMemType {

        private KernelDef_GetOutputMemType() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelDef_GetOutputMemType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelDef_GetOutputMemType.Function fi, Arena arena) {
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

    private static final AddressLayout KernelDef_GetOutputMemType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelDef_GetOutputMemType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final AddressLayout KernelDef_GetOutputMemType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelDef_GetOutputMemType$OFFSET = $LAYOUT.byteOffset(groupElement("KernelDef_GetOutputMemType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static final long KernelDef_GetOutputMemType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static MemorySegment KernelDef_GetOutputMemType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelDef_GetOutputMemType)(const OrtKernelDef *, size_t, OrtMemType *)
     * }
     */
    public static void KernelDef_GetOutputMemType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **)
     * }
     */
    public static final class GetTensorDataType {

        private GetTensorDataType() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(int _x0, MemorySegment _x1);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetTensorDataType.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetTensorDataType.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, int _x0, MemorySegment _x1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetTensorDataType$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetTensorDataType"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **)
     * }
     */
    public static final AddressLayout GetTensorDataType$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetTensorDataType$OFFSET = $LAYOUT.byteOffset(groupElement("GetTensorDataType"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **)
     * }
     */
    public static final long GetTensorDataType$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **)
     * }
     */
    public static MemorySegment GetTensorDataType(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetTensorDataType)(ONNXTensorElementDataType, const OrtDataType **)
     * }
     */
    public static void GetTensorDataType(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **)
     * }
     */
    public static final class EpGraphSupportInfo_LookUpKernel {

        private EpGraphSupportInfo_LookUpKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(EpGraphSupportInfo_LookUpKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(EpGraphSupportInfo_LookUpKernel.Function fi, Arena arena) {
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

    private static final AddressLayout EpGraphSupportInfo_LookUpKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("EpGraphSupportInfo_LookUpKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **)
     * }
     */
    public static final AddressLayout EpGraphSupportInfo_LookUpKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long EpGraphSupportInfo_LookUpKernel$OFFSET = $LAYOUT.byteOffset(groupElement("EpGraphSupportInfo_LookUpKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **)
     * }
     */
    public static final long EpGraphSupportInfo_LookUpKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **)
     * }
     */
    public static MemorySegment EpGraphSupportInfo_LookUpKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*EpGraphSupportInfo_LookUpKernel)(OrtEpGraphSupportInfo *, const OrtNode *, const OrtKernelDef **)
     * }
     */
    public static void EpGraphSupportInfo_LookUpKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t)
     * }
     */
    public static final class SharedPrePackedWeightCache_StoreWeightData {

        private SharedPrePackedWeightCache_StoreWeightData() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(SharedPrePackedWeightCache_StoreWeightData.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(SharedPrePackedWeightCache_StoreWeightData.Function fi, Arena arena) {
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

    private static final AddressLayout SharedPrePackedWeightCache_StoreWeightData$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("SharedPrePackedWeightCache_StoreWeightData"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t)
     * }
     */
    public static final AddressLayout SharedPrePackedWeightCache_StoreWeightData$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long SharedPrePackedWeightCache_StoreWeightData$OFFSET = $LAYOUT.byteOffset(groupElement("SharedPrePackedWeightCache_StoreWeightData"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t)
     * }
     */
    public static final long SharedPrePackedWeightCache_StoreWeightData$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t)
     * }
     */
    public static MemorySegment SharedPrePackedWeightCache_StoreWeightData(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*SharedPrePackedWeightCache_StoreWeightData)(OrtSharedPrePackedWeightCache *, void **, size_t *, size_t)
     * }
     */
    public static void SharedPrePackedWeightCache_StoreWeightData(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **)
     * }
     */
    public static final class KernelInfo_GetEp {

        private KernelInfo_GetEp() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(KernelInfo_GetEp.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(KernelInfo_GetEp.Function fi, Arena arena) {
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

    private static final AddressLayout KernelInfo_GetEp$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("KernelInfo_GetEp"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **)
     * }
     */
    public static final AddressLayout KernelInfo_GetEp$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long KernelInfo_GetEp$OFFSET = $LAYOUT.byteOffset(groupElement("KernelInfo_GetEp"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **)
     * }
     */
    public static final long KernelInfo_GetEp$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **)
     * }
     */
    public static MemorySegment KernelInfo_GetEp(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*KernelInfo_GetEp)(const OrtKernelInfo *, const OrtEp **)
     * }
     */
    public static void KernelInfo_GetEp(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *)
     * }
     */
    public static final class DeviceEpIncompatibilityDetails_SetDetails {

        private DeviceEpIncompatibilityDetails_SetDetails() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, int _x1, int _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(DeviceEpIncompatibilityDetails_SetDetails.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(DeviceEpIncompatibilityDetails_SetDetails.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1, int _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout DeviceEpIncompatibilityDetails_SetDetails$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("DeviceEpIncompatibilityDetails_SetDetails"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *)
     * }
     */
    public static final AddressLayout DeviceEpIncompatibilityDetails_SetDetails$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long DeviceEpIncompatibilityDetails_SetDetails$OFFSET = $LAYOUT.byteOffset(groupElement("DeviceEpIncompatibilityDetails_SetDetails"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *)
     * }
     */
    public static final long DeviceEpIncompatibilityDetails_SetDetails$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *)
     * }
     */
    public static MemorySegment DeviceEpIncompatibilityDetails_SetDetails(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*DeviceEpIncompatibilityDetails_SetDetails)(OrtDeviceEpIncompatibilityDetails *, uint32_t, int32_t, const char *)
     * }
     */
    public static void DeviceEpIncompatibilityDetails_SetDetails(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **)
     * }
     */
    public static final class CreateIfKernel {

        private CreateIfKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateIfKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateIfKernel.Function fi, Arena arena) {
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

    private static final AddressLayout CreateIfKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateIfKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **)
     * }
     */
    public static final AddressLayout CreateIfKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateIfKernel$OFFSET = $LAYOUT.byteOffset(groupElement("CreateIfKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **)
     * }
     */
    public static final long CreateIfKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **)
     * }
     */
    public static MemorySegment CreateIfKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateIfKernel)(const OrtKernelInfo *, OrtKernelImpl **)
     * }
     */
    public static void CreateIfKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final class CreateLoopKernel {

        private CreateLoopKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateLoopKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateLoopKernel.Function fi, Arena arena) {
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

    private static final AddressLayout CreateLoopKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateLoopKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final AddressLayout CreateLoopKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateLoopKernel$OFFSET = $LAYOUT.byteOffset(groupElement("CreateLoopKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final long CreateLoopKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static MemorySegment CreateLoopKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateLoopKernel)(const OrtKernelInfo *, OrtLoopKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static void CreateLoopKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final class CreateScanKernel {

        private CreateScanKernel() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateScanKernel.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateScanKernel.Function fi, Arena arena) {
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

    private static final AddressLayout CreateScanKernel$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateScanKernel"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final AddressLayout CreateScanKernel$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateScanKernel$OFFSET = $LAYOUT.byteOffset(groupElement("CreateScanKernel"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static final long CreateScanKernel$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static MemorySegment CreateScanKernel(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateScanKernel)(const OrtKernelInfo *, OrtScanKernelHelper *, OrtKernelImpl **)
     * }
     */
    public static void CreateScanKernel(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseKernelImpl)(OrtKernelImpl *)
     * }
     */
    public static final class ReleaseKernelImpl {

        private ReleaseKernelImpl() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseKernelImpl.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseKernelImpl.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseKernelImpl$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseKernelImpl"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelImpl)(OrtKernelImpl *)
     * }
     */
    public static final AddressLayout ReleaseKernelImpl$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseKernelImpl$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseKernelImpl"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelImpl)(OrtKernelImpl *)
     * }
     */
    public static final long ReleaseKernelImpl$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelImpl)(OrtKernelImpl *)
     * }
     */
    public static MemorySegment ReleaseKernelImpl(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseKernelImpl)(OrtKernelImpl *)
     * }
     */
    public static void ReleaseKernelImpl(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **)
     * }
     */
    public static final class GetEnvConfigEntries {

        private GetEnvConfigEntries() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetEnvConfigEntries.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetEnvConfigEntries.Function fi, Arena arena) {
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

    private static final AddressLayout GetEnvConfigEntries$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetEnvConfigEntries"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **)
     * }
     */
    public static final AddressLayout GetEnvConfigEntries$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetEnvConfigEntries$OFFSET = $LAYOUT.byteOffset(groupElement("GetEnvConfigEntries"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **)
     * }
     */
    public static final long GetEnvConfigEntries$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **)
     * }
     */
    public static MemorySegment GetEnvConfigEntries(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetEnvConfigEntries)(OrtKeyValuePairs **)
     * }
     */
    public static void GetEnvConfigEntries(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **)
     * }
     */
    public static final class GetOpSchema {

        private GetOpSchema() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(MemorySegment _x0, int _x1, MemorySegment _x2, MemorySegment _x3);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(GetOpSchema.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(GetOpSchema.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, MemorySegment _x0, int _x1, MemorySegment _x2, MemorySegment _x3) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout GetOpSchema$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("GetOpSchema"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **)
     * }
     */
    public static final AddressLayout GetOpSchema$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long GetOpSchema$OFFSET = $LAYOUT.byteOffset(groupElement("GetOpSchema"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **)
     * }
     */
    public static final long GetOpSchema$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **)
     * }
     */
    public static MemorySegment GetOpSchema(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*GetOpSchema)(const char *, int, const char *, OrtOpSchema **)
     * }
     */
    public static void GetOpSchema(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseOpSchema)(OrtOpSchema *)
     * }
     */
    public static final class ReleaseOpSchema {

        private ReleaseOpSchema() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseOpSchema.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseOpSchema.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseOpSchema$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseOpSchema"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseOpSchema)(OrtOpSchema *)
     * }
     */
    public static final AddressLayout ReleaseOpSchema$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseOpSchema$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseOpSchema"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseOpSchema)(OrtOpSchema *)
     * }
     */
    public static final long ReleaseOpSchema$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseOpSchema)(OrtOpSchema *)
     * }
     */
    public static MemorySegment ReleaseOpSchema(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseOpSchema)(OrtOpSchema *)
     * }
     */
    public static void ReleaseOpSchema(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *)
     * }
     */
    public static final class OpSchema_GetSinceVersion {

        private OpSchema_GetSinceVersion() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetSinceVersion.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetSinceVersion.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetSinceVersion$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetSinceVersion"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *)
     * }
     */
    public static final AddressLayout OpSchema_GetSinceVersion$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetSinceVersion$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetSinceVersion"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *)
     * }
     */
    public static final long OpSchema_GetSinceVersion$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *)
     * }
     */
    public static MemorySegment OpSchema_GetSinceVersion(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetSinceVersion)(const OrtOpSchema *, int *)
     * }
     */
    public static void OpSchema_GetSinceVersion(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final class OpSchema_GetNumInputs {

        private OpSchema_GetNumInputs() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetNumInputs.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetNumInputs.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetNumInputs$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetNumInputs"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final AddressLayout OpSchema_GetNumInputs$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetNumInputs$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetNumInputs"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final long OpSchema_GetNumInputs$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static MemorySegment OpSchema_GetNumInputs(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumInputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static void OpSchema_GetNumInputs(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final class OpSchema_GetInputName {

        private OpSchema_GetInputName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetInputName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetInputName.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetInputName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetInputName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final AddressLayout OpSchema_GetInputName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetInputName$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetInputName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final long OpSchema_GetInputName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static MemorySegment OpSchema_GetInputName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static void OpSchema_GetInputName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final class OpSchema_GetInputTypeConstraint {

        private OpSchema_GetInputTypeConstraint() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetInputTypeConstraint.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetInputTypeConstraint.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetInputTypeConstraint$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetInputTypeConstraint"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final AddressLayout OpSchema_GetInputTypeConstraint$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetInputTypeConstraint$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetInputTypeConstraint"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final long OpSchema_GetInputTypeConstraint$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static MemorySegment OpSchema_GetInputTypeConstraint(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetInputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static void OpSchema_GetInputTypeConstraint(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final class OpSchema_GetNumOutputs {

        private OpSchema_GetNumOutputs() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetNumOutputs.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetNumOutputs.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetNumOutputs$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetNumOutputs"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final AddressLayout OpSchema_GetNumOutputs$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetNumOutputs$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetNumOutputs"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final long OpSchema_GetNumOutputs$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static MemorySegment OpSchema_GetNumOutputs(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetNumOutputs)(const OrtOpSchema *, size_t *)
     * }
     */
    public static void OpSchema_GetNumOutputs(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final class OpSchema_GetOutputName {

        private OpSchema_GetOutputName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetOutputName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetOutputName.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetOutputName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetOutputName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final AddressLayout OpSchema_GetOutputName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetOutputName$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetOutputName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static final long OpSchema_GetOutputName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static MemorySegment OpSchema_GetOutputName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputName)(const OrtOpSchema *, size_t, const char **)
     * }
     */
    public static void OpSchema_GetOutputName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final class OpSchema_GetOutputTypeConstraint {

        private OpSchema_GetOutputTypeConstraint() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetOutputTypeConstraint.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetOutputTypeConstraint.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetOutputTypeConstraint$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetOutputTypeConstraint"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final AddressLayout OpSchema_GetOutputTypeConstraint$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetOutputTypeConstraint$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetOutputTypeConstraint"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final long OpSchema_GetOutputTypeConstraint$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static MemorySegment OpSchema_GetOutputTypeConstraint(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetOutputTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static void OpSchema_GetOutputTypeConstraint(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final class OpSchema_GetTypeConstraintCount {

        private OpSchema_GetTypeConstraintCount() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetTypeConstraintCount.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetTypeConstraintCount.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetTypeConstraintCount$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetTypeConstraintCount"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final AddressLayout OpSchema_GetTypeConstraintCount$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetTypeConstraintCount$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetTypeConstraintCount"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *)
     * }
     */
    public static final long OpSchema_GetTypeConstraintCount$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *)
     * }
     */
    public static MemorySegment OpSchema_GetTypeConstraintCount(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraintCount)(const OrtOpSchema *, size_t *)
     * }
     */
    public static void OpSchema_GetTypeConstraintCount(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final class OpSchema_GetTypeConstraint {

        private OpSchema_GetTypeConstraint() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchema_GetTypeConstraint.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchema_GetTypeConstraint.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchema_GetTypeConstraint$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchema_GetTypeConstraint"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final AddressLayout OpSchema_GetTypeConstraint$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchema_GetTypeConstraint$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchema_GetTypeConstraint"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static final long OpSchema_GetTypeConstraint$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static MemorySegment OpSchema_GetTypeConstraint(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchema_GetTypeConstraint)(const OrtOpSchema *, size_t, const OrtOpSchemaTypeConstraint **)
     * }
     */
    public static void OpSchema_GetTypeConstraint(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **)
     * }
     */
    public static final class OpSchemaTypeConstraint_GetTypeParamName {

        private OpSchemaTypeConstraint_GetTypeParamName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchemaTypeConstraint_GetTypeParamName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchemaTypeConstraint_GetTypeParamName.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchemaTypeConstraint_GetTypeParamName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchemaTypeConstraint_GetTypeParamName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **)
     * }
     */
    public static final AddressLayout OpSchemaTypeConstraint_GetTypeParamName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchemaTypeConstraint_GetTypeParamName$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchemaTypeConstraint_GetTypeParamName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **)
     * }
     */
    public static final long OpSchemaTypeConstraint_GetTypeParamName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **)
     * }
     */
    public static MemorySegment OpSchemaTypeConstraint_GetTypeParamName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetTypeParamName)(const OrtOpSchemaTypeConstraint *, const char **)
     * }
     */
    public static void OpSchemaTypeConstraint_GetTypeParamName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *)
     * }
     */
    public static final class OpSchemaTypeConstraint_GetAllowedTypes {

        private OpSchemaTypeConstraint_GetAllowedTypes() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchemaTypeConstraint_GetAllowedTypes.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchemaTypeConstraint_GetAllowedTypes.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchemaTypeConstraint_GetAllowedTypes$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchemaTypeConstraint_GetAllowedTypes"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *)
     * }
     */
    public static final AddressLayout OpSchemaTypeConstraint_GetAllowedTypes$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchemaTypeConstraint_GetAllowedTypes$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchemaTypeConstraint_GetAllowedTypes"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *)
     * }
     */
    public static final long OpSchemaTypeConstraint_GetAllowedTypes$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *)
     * }
     */
    public static MemorySegment OpSchemaTypeConstraint_GetAllowedTypes(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetAllowedTypes)(const OrtOpSchemaTypeConstraint *, const char *const **, size_t *)
     * }
     */
    public static void OpSchemaTypeConstraint_GetAllowedTypes(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final class OpSchemaTypeConstraint_GetInputIndices {

        private OpSchemaTypeConstraint_GetInputIndices() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchemaTypeConstraint_GetInputIndices.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchemaTypeConstraint_GetInputIndices.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchemaTypeConstraint_GetInputIndices$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchemaTypeConstraint_GetInputIndices"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final AddressLayout OpSchemaTypeConstraint_GetInputIndices$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchemaTypeConstraint_GetInputIndices$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchemaTypeConstraint_GetInputIndices"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final long OpSchemaTypeConstraint_GetInputIndices$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static MemorySegment OpSchemaTypeConstraint_GetInputIndices(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetInputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static void OpSchemaTypeConstraint_GetInputIndices(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final class OpSchemaTypeConstraint_GetOutputIndices {

        private OpSchemaTypeConstraint_GetOutputIndices() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(OpSchemaTypeConstraint_GetOutputIndices.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(OpSchemaTypeConstraint_GetOutputIndices.Function fi, Arena arena) {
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

    private static final AddressLayout OpSchemaTypeConstraint_GetOutputIndices$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("OpSchemaTypeConstraint_GetOutputIndices"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final AddressLayout OpSchemaTypeConstraint_GetOutputIndices$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long OpSchemaTypeConstraint_GetOutputIndices$OFFSET = $LAYOUT.byteOffset(groupElement("OpSchemaTypeConstraint_GetOutputIndices"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static final long OpSchemaTypeConstraint_GetOutputIndices$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static MemorySegment OpSchemaTypeConstraint_GetOutputIndices(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*OpSchemaTypeConstraint_GetOutputIndices)(const OrtOpSchemaTypeConstraint *, const size_t **, size_t *)
     * }
     */
    public static void OpSchemaTypeConstraint_GetOutputIndices(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **)
     * }
     */
    public static final class CreateProfilingEvent {

        private CreateProfilingEvent() {
            // Should not be called directly
        }

        /**
         * The function pointer signature, expressed as a functional interface
         */
        public interface Function {

            MemorySegment apply(int _x0, int _x1, int _x2, MemorySegment _x3, long _x4, long _x5, MemorySegment _x6, MemorySegment _x7, long _x8, MemorySegment _x9);
        }

        private static final FunctionDescriptor $DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_INT, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_LONG, onnxruntime_all_h.C_POINTER);

        /**
         * The descriptor of this function pointer
         */
        public static FunctionDescriptor descriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(CreateProfilingEvent.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(CreateProfilingEvent.Function fi, Arena arena) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final MethodHandle DOWN$MH = Linker.nativeLinker().downcallHandle($DESC);

        /**
         * Invoke the upcall stub {@code funcPtr}, with given parameters
         */
        public static MemorySegment invoke(MemorySegment funcPtr, int _x0, int _x1, int _x2, MemorySegment _x3, long _x4, long _x5, MemorySegment _x6, MemorySegment _x7, long _x8, MemorySegment _x9) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final AddressLayout CreateProfilingEvent$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("CreateProfilingEvent"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **)
     * }
     */
    public static final AddressLayout CreateProfilingEvent$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long CreateProfilingEvent$OFFSET = $LAYOUT.byteOffset(groupElement("CreateProfilingEvent"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **)
     * }
     */
    public static final long CreateProfilingEvent$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **)
     * }
     */
    public static MemorySegment CreateProfilingEvent(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*CreateProfilingEvent)(OrtProfilingEventCategory, int32_t, int32_t, const char *, int64_t, int64_t, const char *const *, const char *const *, size_t, OrtProfilingEvent **)
     * }
     */
    public static void CreateProfilingEvent(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * void (*ReleaseProfilingEvent)(OrtProfilingEvent *)
     * }
     */
    public static final class ReleaseProfilingEvent {

        private ReleaseProfilingEvent() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ReleaseProfilingEvent.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ReleaseProfilingEvent.Function fi, Arena arena) {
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

    private static final AddressLayout ReleaseProfilingEvent$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ReleaseProfilingEvent"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * void (*ReleaseProfilingEvent)(OrtProfilingEvent *)
     * }
     */
    public static final AddressLayout ReleaseProfilingEvent$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ReleaseProfilingEvent$OFFSET = $LAYOUT.byteOffset(groupElement("ReleaseProfilingEvent"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * void (*ReleaseProfilingEvent)(OrtProfilingEvent *)
     * }
     */
    public static final long ReleaseProfilingEvent$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * void (*ReleaseProfilingEvent)(OrtProfilingEvent *)
     * }
     */
    public static MemorySegment ReleaseProfilingEvent(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * void (*ReleaseProfilingEvent)(OrtProfilingEvent *)
     * }
     */
    public static void ReleaseProfilingEvent(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *)
     * }
     */
    public static final class ProfilingEvent_GetCategory {

        private ProfilingEvent_GetCategory() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEvent_GetCategory.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEvent_GetCategory.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEvent_GetCategory$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEvent_GetCategory"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *)
     * }
     */
    public static final AddressLayout ProfilingEvent_GetCategory$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEvent_GetCategory$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEvent_GetCategory"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *)
     * }
     */
    public static final long ProfilingEvent_GetCategory$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *)
     * }
     */
    public static MemorySegment ProfilingEvent_GetCategory(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetCategory)(const OrtProfilingEvent *, OrtProfilingEventCategory *)
     * }
     */
    public static void ProfilingEvent_GetCategory(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **)
     * }
     */
    public static final class ProfilingEvent_GetName {

        private ProfilingEvent_GetName() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEvent_GetName.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEvent_GetName.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEvent_GetName$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEvent_GetName"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **)
     * }
     */
    public static final AddressLayout ProfilingEvent_GetName$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEvent_GetName$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEvent_GetName"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **)
     * }
     */
    public static final long ProfilingEvent_GetName$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **)
     * }
     */
    public static MemorySegment ProfilingEvent_GetName(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetName)(const OrtProfilingEvent *, const char **)
     * }
     */
    public static void ProfilingEvent_GetName(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final class ProfilingEvent_GetTimestampUs {

        private ProfilingEvent_GetTimestampUs() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEvent_GetTimestampUs.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEvent_GetTimestampUs.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEvent_GetTimestampUs$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEvent_GetTimestampUs"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final AddressLayout ProfilingEvent_GetTimestampUs$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEvent_GetTimestampUs$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEvent_GetTimestampUs"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final long ProfilingEvent_GetTimestampUs$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static MemorySegment ProfilingEvent_GetTimestampUs(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetTimestampUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static void ProfilingEvent_GetTimestampUs(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final class ProfilingEvent_GetDurationUs {

        private ProfilingEvent_GetDurationUs() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEvent_GetDurationUs.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEvent_GetDurationUs.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEvent_GetDurationUs$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEvent_GetDurationUs"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final AddressLayout ProfilingEvent_GetDurationUs$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEvent_GetDurationUs$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEvent_GetDurationUs"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static final long ProfilingEvent_GetDurationUs$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static MemorySegment ProfilingEvent_GetDurationUs(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetDurationUs)(const OrtProfilingEvent *, int64_t *)
     * }
     */
    public static void ProfilingEvent_GetDurationUs(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **)
     * }
     */
    public static final class ProfilingEvent_GetArgValue {

        private ProfilingEvent_GetArgValue() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEvent_GetArgValue.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEvent_GetArgValue.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEvent_GetArgValue$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEvent_GetArgValue"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **)
     * }
     */
    public static final AddressLayout ProfilingEvent_GetArgValue$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEvent_GetArgValue$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEvent_GetArgValue"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **)
     * }
     */
    public static final long ProfilingEvent_GetArgValue$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **)
     * }
     */
    public static MemorySegment ProfilingEvent_GetArgValue(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEvent_GetArgValue)(const OrtProfilingEvent *, const char *, const char **)
     * }
     */
    public static void ProfilingEvent_GetArgValue(MemorySegment struct, MemorySegment fieldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t)
     * }
     */
    public static final class ProfilingEventsContainer_AddEvents {

        private ProfilingEventsContainer_AddEvents() {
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

        private static final MethodHandle UP$MH = onnxruntime_all_h.upcallHandle(ProfilingEventsContainer_AddEvents.Function.class, "apply", $DESC);

        /**
         * Allocates a new upcall stub, whose implementation is defined by {@code fi}.
         * The lifetime of the returned segment is managed by {@code arena}
         */
        public static MemorySegment allocate(ProfilingEventsContainer_AddEvents.Function fi, Arena arena) {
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

    private static final AddressLayout ProfilingEventsContainer_AddEvents$LAYOUT = (AddressLayout) $LAYOUT.select(groupElement("ProfilingEventsContainer_AddEvents"));

    /**
     * Layout for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t)
     * }
     */
    public static final AddressLayout ProfilingEventsContainer_AddEvents$layout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final long ProfilingEventsContainer_AddEvents$OFFSET = $LAYOUT.byteOffset(groupElement("ProfilingEventsContainer_AddEvents"));

    /**
     * Offset for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t)
     * }
     */
    public static final long ProfilingEventsContainer_AddEvents$offset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t)
     * }
     */
    public static MemorySegment ProfilingEventsContainer_AddEvents(MemorySegment struct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for field:
     * {@snippet lang=c :
     * OrtStatusPtr (*ProfilingEventsContainer_AddEvents)(OrtProfilingEventsContainer *, const OrtProfilingEvent *const *, size_t)
     * }
     */
    public static void ProfilingEventsContainer_AddEvents(MemorySegment struct, MemorySegment fieldValue) {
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
