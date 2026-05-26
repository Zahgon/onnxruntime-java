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

public class onnxruntime_all_h extends onnxruntime_all_h$shared {

    onnxruntime_all_h() {
        // Should not be called directly
    }

    static final Arena LIBRARY_ARENA = Arena.ofAuto();

    static {
    }

    static final SymbolLookup SYMBOL_LOOKUP = SymbolLookup.loaderLookup().or(Linker.nativeLinker().defaultLookup());

    private static final int ORT_API_VERSION = (int) 26L;

    /**
     * {@snippet lang=c :
     * #define ORT_API_VERSION 26
     * }
     */
    public static int ORT_API_VERSION() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UNDEFINED = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UNDEFINED = 0
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UNDEFINED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT = 1
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT8 = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT8 = 2
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT8 = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT8 = 3
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT16 = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT16 = 4
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT16 = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT16 = 5
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT32 = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT32 = 6
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT64 = (int) 7L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT64 = 7
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_STRING = (int) 8L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_STRING = 8
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_STRING() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_BOOL = (int) 9L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_BOOL = 9
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_BOOL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT16 = (int) 10L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT16 = 10
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_DOUBLE = (int) 11L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_DOUBLE = 11
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_DOUBLE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT32 = (int) 12L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT32 = 12
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT64 = (int) 13L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT64 = 13
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX64 = (int) 14L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX64 = 14
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX128 = (int) 15L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX128 = 15
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_COMPLEX128() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_BFLOAT16 = (int) 16L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_BFLOAT16 = 16
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_BFLOAT16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FN = (int) 17L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FN = 17
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FNUZ = (int) 18L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FNUZ = 18
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E4M3FNUZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2 = (int) 19L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2 = 19
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2FNUZ = (int) 20L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2FNUZ = 20
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT8E5M2FNUZ() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT4 = (int) 21L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT4 = 21
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT4() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT4 = (int) 22L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT4 = 22
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT4() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT4E2M1 = (int) 23L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT4E2M1 = 23
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_FLOAT4E2M1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT2 = (int) 24L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT2 = 24
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_UINT2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT2 = (int) 25L;

    /**
     * {@snippet lang=c :
     * enum ONNXTensorElementDataType.ONNX_TENSOR_ELEMENT_DATA_TYPE_INT2 = 25
     * }
     */
    public static int ONNX_TENSOR_ELEMENT_DATA_TYPE_INT2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_UNKNOWN = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_UNKNOWN = 0
     * }
     */
    public static int ONNX_TYPE_UNKNOWN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_TENSOR = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_TENSOR = 1
     * }
     */
    public static int ONNX_TYPE_TENSOR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_SEQUENCE = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_SEQUENCE = 2
     * }
     */
    public static int ONNX_TYPE_SEQUENCE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_MAP = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_MAP = 3
     * }
     */
    public static int ONNX_TYPE_MAP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_OPAQUE = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_OPAQUE = 4
     * }
     */
    public static int ONNX_TYPE_OPAQUE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_SPARSETENSOR = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_SPARSETENSOR = 5
     * }
     */
    public static int ONNX_TYPE_SPARSETENSOR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ONNX_TYPE_OPTIONAL = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum ONNXType.ONNX_TYPE_OPTIONAL = 6
     * }
     */
    public static int ONNX_TYPE_OPTIONAL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_UNDEFINED = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseFormat.ORT_SPARSE_UNDEFINED = 0
     * }
     */
    public static int ORT_SPARSE_UNDEFINED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_COO = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseFormat.ORT_SPARSE_COO = 1
     * }
     */
    public static int ORT_SPARSE_COO() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_CSRC = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseFormat.ORT_SPARSE_CSRC = 2
     * }
     */
    public static int ORT_SPARSE_CSRC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_BLOCK_SPARSE = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseFormat.ORT_SPARSE_BLOCK_SPARSE = 4
     * }
     */
    public static int ORT_SPARSE_BLOCK_SPARSE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_COO_INDICES = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseIndicesFormat.ORT_SPARSE_COO_INDICES = 0
     * }
     */
    public static int ORT_SPARSE_COO_INDICES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_CSR_INNER_INDICES = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseIndicesFormat.ORT_SPARSE_CSR_INNER_INDICES = 1
     * }
     */
    public static int ORT_SPARSE_CSR_INNER_INDICES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_CSR_OUTER_INDICES = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseIndicesFormat.ORT_SPARSE_CSR_OUTER_INDICES = 2
     * }
     */
    public static int ORT_SPARSE_CSR_OUTER_INDICES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SPARSE_BLOCK_SPARSE_INDICES = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtSparseIndicesFormat.ORT_SPARSE_BLOCK_SPARSE_INDICES = 3
     * }
     */
    public static int ORT_SPARSE_BLOCK_SPARSE_INDICES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_LOGGING_LEVEL_VERBOSE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtLoggingLevel.ORT_LOGGING_LEVEL_VERBOSE = 0
     * }
     */
    public static int ORT_LOGGING_LEVEL_VERBOSE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_LOGGING_LEVEL_INFO = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtLoggingLevel.ORT_LOGGING_LEVEL_INFO = 1
     * }
     */
    public static int ORT_LOGGING_LEVEL_INFO() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_LOGGING_LEVEL_WARNING = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtLoggingLevel.ORT_LOGGING_LEVEL_WARNING = 2
     * }
     */
    public static int ORT_LOGGING_LEVEL_WARNING() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_LOGGING_LEVEL_ERROR = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtLoggingLevel.ORT_LOGGING_LEVEL_ERROR = 3
     * }
     */
    public static int ORT_LOGGING_LEVEL_ERROR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_LOGGING_LEVEL_FATAL = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtLoggingLevel.ORT_LOGGING_LEVEL_FATAL = 4
     * }
     */
    public static int ORT_LOGGING_LEVEL_FATAL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OK = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_OK = 0
     * }
     */
    public static int ORT_OK() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_FAIL = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_FAIL = 1
     * }
     */
    public static int ORT_FAIL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_INVALID_ARGUMENT = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_INVALID_ARGUMENT = 2
     * }
     */
    public static int ORT_INVALID_ARGUMENT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_NO_SUCHFILE = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_NO_SUCHFILE = 3
     * }
     */
    public static int ORT_NO_SUCHFILE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_NO_MODEL = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_NO_MODEL = 4
     * }
     */
    public static int ORT_NO_MODEL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_ENGINE_ERROR = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_ENGINE_ERROR = 5
     * }
     */
    public static int ORT_ENGINE_ERROR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_RUNTIME_EXCEPTION = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_RUNTIME_EXCEPTION = 6
     * }
     */
    public static int ORT_RUNTIME_EXCEPTION() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_INVALID_PROTOBUF = (int) 7L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_INVALID_PROTOBUF = 7
     * }
     */
    public static int ORT_INVALID_PROTOBUF() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_MODEL_LOADED = (int) 8L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_MODEL_LOADED = 8
     * }
     */
    public static int ORT_MODEL_LOADED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_NOT_IMPLEMENTED = (int) 9L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_NOT_IMPLEMENTED = 9
     * }
     */
    public static int ORT_NOT_IMPLEMENTED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_INVALID_GRAPH = (int) 10L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_INVALID_GRAPH = 10
     * }
     */
    public static int ORT_INVALID_GRAPH() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EP_FAIL = (int) 11L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_EP_FAIL = 11
     * }
     */
    public static int ORT_EP_FAIL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_MODEL_LOAD_CANCELED = (int) 12L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_MODEL_LOAD_CANCELED = 12
     * }
     */
    public static int ORT_MODEL_LOAD_CANCELED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_MODEL_REQUIRES_COMPILATION = (int) 13L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_MODEL_REQUIRES_COMPILATION = 13
     * }
     */
    public static int ORT_MODEL_REQUIRES_COMPILATION() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_NOT_FOUND = (int) 14L;

    /**
     * {@snippet lang=c :
     * enum OrtErrorCode.ORT_NOT_FOUND = 14
     * }
     */
    public static int ORT_NOT_FOUND() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_UNDEFINED = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_UNDEFINED = 0
     * }
     */
    public static int ORT_OP_ATTR_UNDEFINED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_INT = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_INT = 1
     * }
     */
    public static int ORT_OP_ATTR_INT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_INTS = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_INTS = 2
     * }
     */
    public static int ORT_OP_ATTR_INTS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_FLOAT = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_FLOAT = 3
     * }
     */
    public static int ORT_OP_ATTR_FLOAT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_FLOATS = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_FLOATS = 4
     * }
     */
    public static int ORT_OP_ATTR_FLOATS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_STRING = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_STRING = 5
     * }
     */
    public static int ORT_OP_ATTR_STRING() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_STRINGS = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_STRINGS = 6
     * }
     */
    public static int ORT_OP_ATTR_STRINGS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_GRAPH = (int) 7L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_GRAPH = 7
     * }
     */
    public static int ORT_OP_ATTR_GRAPH() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_OP_ATTR_TENSOR = (int) 8L;

    /**
     * {@snippet lang=c :
     * enum OrtOpAttrType.ORT_OP_ATTR_TENSOR = 8
     * }
     */
    public static int ORT_OP_ATTR_TENSOR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * typedef OrtStatus *OrtStatusPtr
     * }
     */
    public static final AddressLayout OrtStatusPtr = onnxruntime_all_h.C_POINTER;

    private static final int ORT_DISABLE_ALL = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum GraphOptimizationLevel.ORT_DISABLE_ALL = 0
     * }
     */
    public static int ORT_DISABLE_ALL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_ENABLE_BASIC = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum GraphOptimizationLevel.ORT_ENABLE_BASIC = 1
     * }
     */
    public static int ORT_ENABLE_BASIC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_ENABLE_EXTENDED = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum GraphOptimizationLevel.ORT_ENABLE_EXTENDED = 2
     * }
     */
    public static int ORT_ENABLE_EXTENDED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_ENABLE_LAYOUT = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum GraphOptimizationLevel.ORT_ENABLE_LAYOUT = 3
     * }
     */
    public static int ORT_ENABLE_LAYOUT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_ENABLE_ALL = (int) 99L;

    /**
     * {@snippet lang=c :
     * enum GraphOptimizationLevel.ORT_ENABLE_ALL = 99
     * }
     */
    public static int ORT_ENABLE_ALL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_SEQUENTIAL = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum ExecutionMode.ORT_SEQUENTIAL = 0
     * }
     */
    public static int ORT_SEQUENTIAL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PARALLEL = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum ExecutionMode.ORT_PARALLEL = 1
     * }
     */
    public static int ORT_PARALLEL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_C = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_C = 0
     * }
     */
    public static int ORT_PROJECTION_C() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_CPLUSPLUS = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_CPLUSPLUS = 1
     * }
     */
    public static int ORT_PROJECTION_CPLUSPLUS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_CSHARP = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_CSHARP = 2
     * }
     */
    public static int ORT_PROJECTION_CSHARP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_PYTHON = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_PYTHON = 3
     * }
     */
    public static int ORT_PROJECTION_PYTHON() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_JAVA = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_JAVA = 4
     * }
     */
    public static int ORT_PROJECTION_JAVA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_WINML = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_WINML = 5
     * }
     */
    public static int ORT_PROJECTION_WINML() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_PROJECTION_NODEJS = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum OrtLanguageProjection.ORT_PROJECTION_NODEJS = 6
     * }
     */
    public static int ORT_PROJECTION_NODEJS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtInvalidAllocator = (int) -1L;

    /**
     * {@snippet lang=c :
     * enum OrtAllocatorType.OrtInvalidAllocator = -1
     * }
     */
    public static int OrtInvalidAllocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceAllocator = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtAllocatorType.OrtDeviceAllocator = 0
     * }
     */
    public static int OrtDeviceAllocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtArenaAllocator = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtAllocatorType.OrtArenaAllocator = 1
     * }
     */
    public static int OrtArenaAllocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtReadOnlyAllocator = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtAllocatorType.OrtReadOnlyAllocator = 2
     * }
     */
    public static int OrtReadOnlyAllocator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemTypeCPUInput = (int) -2L;

    /**
     * {@snippet lang=c :
     * enum OrtMemType.OrtMemTypeCPUInput = -2
     * }
     */
    public static int OrtMemTypeCPUInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemTypeCPUOutput = (int) -1L;

    /**
     * {@snippet lang=c :
     * enum OrtMemType.OrtMemTypeCPUOutput = -1
     * }
     */
    public static int OrtMemTypeCPUOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemTypeCPU = (int) -1L;

    /**
     * {@snippet lang=c :
     * enum OrtMemType.OrtMemTypeCPU = -1
     * }
     */
    public static int OrtMemTypeCPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemTypeDefault = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtMemType.OrtMemTypeDefault = 0
     * }
     */
    public static int OrtMemTypeDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceMemoryType_DEFAULT = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceMemoryType.OrtDeviceMemoryType_DEFAULT = 0
     * }
     */
    public static int OrtDeviceMemoryType_DEFAULT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceMemoryType_HOST_ACCESSIBLE = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceMemoryType.OrtDeviceMemoryType_HOST_ACCESSIBLE = 5
     * }
     */
    public static int OrtDeviceMemoryType_HOST_ACCESSIBLE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemoryInfoDeviceType_CPU = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtMemoryInfoDeviceType.OrtMemoryInfoDeviceType_CPU = 0
     * }
     */
    public static int OrtMemoryInfoDeviceType_CPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemoryInfoDeviceType_GPU = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtMemoryInfoDeviceType.OrtMemoryInfoDeviceType_GPU = 1
     * }
     */
    public static int OrtMemoryInfoDeviceType_GPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemoryInfoDeviceType_FPGA = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtMemoryInfoDeviceType.OrtMemoryInfoDeviceType_FPGA = 2
     * }
     */
    public static int OrtMemoryInfoDeviceType_FPGA() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtMemoryInfoDeviceType_NPU = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtMemoryInfoDeviceType.OrtMemoryInfoDeviceType_NPU = 3
     * }
     */
    public static int OrtMemoryInfoDeviceType_NPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtHardwareDeviceType_CPU = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtHardwareDeviceType.OrtHardwareDeviceType_CPU = 0
     * }
     */
    public static int OrtHardwareDeviceType_CPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtHardwareDeviceType_GPU = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtHardwareDeviceType.OrtHardwareDeviceType_GPU = 1
     * }
     */
    public static int OrtHardwareDeviceType_GPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtHardwareDeviceType_NPU = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtHardwareDeviceType.OrtHardwareDeviceType_NPU = 2
     * }
     */
    public static int OrtHardwareDeviceType_NPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_DEFAULT = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_DEFAULT = 0
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_DEFAULT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_PREFER_CPU = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_PREFER_CPU = 1
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_PREFER_CPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_PREFER_NPU = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_PREFER_NPU = 2
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_PREFER_NPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_PREFER_GPU = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_PREFER_GPU = 3
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_PREFER_GPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_MAX_PERFORMANCE = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_MAX_PERFORMANCE = 4
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_MAX_PERFORMANCE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_MAX_EFFICIENCY = (int) 5L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_MAX_EFFICIENCY = 5
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_MAX_EFFICIENCY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtExecutionProviderDevicePolicy_MIN_OVERALL_POWER = (int) 6L;

    /**
     * {@snippet lang=c :
     * enum OrtExecutionProviderDevicePolicy.OrtExecutionProviderDevicePolicy_MIN_OVERALL_POWER = 6
     * }
     */
    public static int OrtExecutionProviderDevicePolicy_MIN_OVERALL_POWER() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceEpIncompatibility_NONE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceEpIncompatibilityReason.OrtDeviceEpIncompatibility_NONE = 0
     * }
     */
    public static int OrtDeviceEpIncompatibility_NONE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceEpIncompatibility_DRIVER_INCOMPATIBLE = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceEpIncompatibilityReason.OrtDeviceEpIncompatibility_DRIVER_INCOMPATIBLE = 1
     * }
     */
    public static int OrtDeviceEpIncompatibility_DRIVER_INCOMPATIBLE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceEpIncompatibility_DEVICE_INCOMPATIBLE = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceEpIncompatibilityReason.OrtDeviceEpIncompatibility_DEVICE_INCOMPATIBLE = 2
     * }
     */
    public static int OrtDeviceEpIncompatibility_DEVICE_INCOMPATIBLE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceEpIncompatibility_MISSING_DEPENDENCY = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceEpIncompatibilityReason.OrtDeviceEpIncompatibility_MISSING_DEPENDENCY = 4
     * }
     */
    public static int OrtDeviceEpIncompatibility_MISSING_DEPENDENCY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtDeviceEpIncompatibility_UNKNOWN = (int) -2147483648L;

    /**
     * {@snippet lang=c :
     * enum OrtDeviceEpIncompatibilityReason.OrtDeviceEpIncompatibility_UNKNOWN = -2147483648
     * }
     */
    public static int OrtDeviceEpIncompatibility_UNKNOWN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCudnnConvAlgoSearchExhaustive = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtCudnnConvAlgoSearch.OrtCudnnConvAlgoSearchExhaustive = 0
     * }
     */
    public static int OrtCudnnConvAlgoSearchExhaustive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCudnnConvAlgoSearchHeuristic = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtCudnnConvAlgoSearch.OrtCudnnConvAlgoSearchHeuristic = 1
     * }
     */
    public static int OrtCudnnConvAlgoSearchHeuristic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCudnnConvAlgoSearchDefault = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtCudnnConvAlgoSearch.OrtCudnnConvAlgoSearchDefault = 2
     * }
     */
    public static int OrtCudnnConvAlgoSearchDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtGetApiBase {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtGetApiBase");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * const OrtApiBase *OrtGetApiBase()
     * }
     */
    public static FunctionDescriptor OrtGetApiBase$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * const OrtApiBase *OrtGetApiBase()
     * }
     */
    public static MethodHandle OrtGetApiBase$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * const OrtApiBase *OrtGetApiBase()
     * }
     */
    public static MemorySegment OrtGetApiBase$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * const OrtApiBase *OrtGetApiBase()
     * }
     */
    public static MemorySegment OrtGetApiBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * typedef const struct OrtCustomHandleType {
     *     char __place_holder;
     * } *OrtCustomThreadHandle
     * }
     */
    public static final AddressLayout OrtCustomThreadHandle = onnxruntime_all_h.C_POINTER;

    private static final int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_RESOURCE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalMemoryHandleType.ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_RESOURCE = 0
     * }
     */
    public static int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_RESOURCE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_HEAP = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalMemoryHandleType.ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_HEAP = 1
     * }
     */
    public static int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_D3D12_HEAP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_WIN32 = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalMemoryHandleType.ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_WIN32 = 2
     * }
     */
    public static int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_WIN32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_OPAQUE_FD = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalMemoryHandleType.ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_OPAQUE_FD = 3
     * }
     */
    public static int ORT_EXTERNAL_MEMORY_HANDLE_TYPE_VK_MEMORY_OPAQUE_FD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_SEMAPHORE_D3D12_FENCE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalSemaphoreType.ORT_EXTERNAL_SEMAPHORE_D3D12_FENCE = 0
     * }
     */
    public static int ORT_EXTERNAL_SEMAPHORE_D3D12_FENCE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_WIN32 = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalSemaphoreType.ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_WIN32 = 1
     * }
     */
    public static int ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_WIN32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_OPAQUE_FD = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtExternalSemaphoreType.ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_OPAQUE_FD = 2
     * }
     */
    public static int ORT_EXTERNAL_SEMAPHORE_VK_TIMELINE_SEMAPHORE_OPAQUE_FD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_GRAPHICS_API_NONE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtGraphicsApi.ORT_GRAPHICS_API_NONE = 0
     * }
     */
    public static int ORT_GRAPHICS_API_NONE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_GRAPHICS_API_D3D12 = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtGraphicsApi.ORT_GRAPHICS_API_D3D12 = 1
     * }
     */
    public static int ORT_GRAPHICS_API_D3D12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int ORT_GRAPHICS_API_VULKAN = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtGraphicsApi.ORT_GRAPHICS_API_VULKAN = 2
     * }
     */
    public static int ORT_GRAPHICS_API_VULKAN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompiledModelCompatibility_EP_NOT_APPLICABLE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtCompiledModelCompatibility.OrtCompiledModelCompatibility_EP_NOT_APPLICABLE = 0
     * }
     */
    public static int OrtCompiledModelCompatibility_EP_NOT_APPLICABLE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompiledModelCompatibility_EP_SUPPORTED_OPTIMAL = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtCompiledModelCompatibility.OrtCompiledModelCompatibility_EP_SUPPORTED_OPTIMAL = 1
     * }
     */
    public static int OrtCompiledModelCompatibility_EP_SUPPORTED_OPTIMAL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompiledModelCompatibility_EP_SUPPORTED_PREFER_RECOMPILATION = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtCompiledModelCompatibility.OrtCompiledModelCompatibility_EP_SUPPORTED_PREFER_RECOMPILATION = 2
     * }
     */
    public static int OrtCompiledModelCompatibility_EP_SUPPORTED_PREFER_RECOMPILATION() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompiledModelCompatibility_EP_UNSUPPORTED = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtCompiledModelCompatibility.OrtCompiledModelCompatibility_EP_UNSUPPORTED = 3
     * }
     */
    public static int OrtCompiledModelCompatibility_EP_UNSUPPORTED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int INPUT_OUTPUT_REQUIRED = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtCustomOpInputOutputCharacteristic.INPUT_OUTPUT_REQUIRED = 0
     * }
     */
    public static int INPUT_OUTPUT_REQUIRED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int INPUT_OUTPUT_OPTIONAL = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtCustomOpInputOutputCharacteristic.INPUT_OUTPUT_OPTIONAL = 1
     * }
     */
    public static int INPUT_OUTPUT_OPTIONAL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int INPUT_OUTPUT_VARIADIC = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtCustomOpInputOutputCharacteristic.INPUT_OUTPUT_VARIADIC = 2
     * }
     */
    public static int INPUT_OUTPUT_VARIADIC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompileApiFlags_NONE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtCompileApiFlags.OrtCompileApiFlags_NONE = 0
     * }
     */
    public static int OrtCompileApiFlags_NONE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompileApiFlags_ERROR_IF_NO_NODES_COMPILED = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtCompileApiFlags.OrtCompileApiFlags_ERROR_IF_NO_NODES_COMPILED = 1
     * }
     */
    public static int OrtCompileApiFlags_ERROR_IF_NO_NODES_COMPILED() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtCompileApiFlags_ERROR_IF_OUTPUT_FILE_EXISTS = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtCompileApiFlags.OrtCompileApiFlags_ERROR_IF_OUTPUT_FILE_EXISTS = 2
     * }
     */
    public static int OrtCompileApiFlags_ERROR_IF_OUTPUT_FILE_EXISTS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_CUDA {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_CUDA");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CUDA(OrtSessionOptions *options, int device_id)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_CUDA$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CUDA(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_CUDA$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CUDA(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_CUDA$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CUDA(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_CUDA(MemorySegment options, int device_id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_ROCM {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_ROCM");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_ROCM(OrtSessionOptions *options, int device_id)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_ROCM$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_ROCM(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_ROCM$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_ROCM(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_ROCM$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_ROCM(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_ROCM(MemorySegment options, int device_id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_MIGraphX {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_MIGraphX");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_MIGraphX(OrtSessionOptions *options, int device_id)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_MIGraphX$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_MIGraphX(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_MIGraphX$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_MIGraphX(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_MIGraphX$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_MIGraphX(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_MIGraphX(MemorySegment options, int device_id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_Dnnl {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_Dnnl");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Dnnl(OrtSessionOptions *options, int use_arena)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_Dnnl$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Dnnl(OrtSessionOptions *options, int use_arena)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_Dnnl$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Dnnl(OrtSessionOptions *options, int use_arena)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_Dnnl$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Dnnl(OrtSessionOptions *options, int use_arena)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_Dnnl(MemorySegment options, int use_arena) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_Tensorrt {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_Tensorrt");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Tensorrt(OrtSessionOptions *options, int device_id)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_Tensorrt$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Tensorrt(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_Tensorrt$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Tensorrt(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_Tensorrt$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_Tensorrt(OrtSessionOptions *options, int device_id)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_Tensorrt(MemorySegment options, int device_id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtProfilingEventCategory_SESSION = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtProfilingEventCategory.OrtProfilingEventCategory_SESSION = 0
     * }
     */
    public static int OrtProfilingEventCategory_SESSION() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtProfilingEventCategory_NODE = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtProfilingEventCategory.OrtProfilingEventCategory_NODE = 1
     * }
     */
    public static int OrtProfilingEventCategory_NODE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtProfilingEventCategory_KERNEL = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum OrtProfilingEventCategory.OrtProfilingEventCategory_KERNEL = 2
     * }
     */
    public static int OrtProfilingEventCategory_KERNEL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtProfilingEventCategory_API = (int) 3L;

    /**
     * {@snippet lang=c :
     * enum OrtProfilingEventCategory.OrtProfilingEventCategory_API = 3
     * }
     */
    public static int OrtProfilingEventCategory_API() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtResourceCountKind_None = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtResourceCountKind.OrtResourceCountKind_None = 0
     * }
     */
    public static int OrtResourceCountKind_None() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtResourceCountKind_TotalBytes = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtResourceCountKind.OrtResourceCountKind_TotalBytes = 1
     * }
     */
    public static int OrtResourceCountKind_TotalBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtEpDataLayout_NCHW = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtEpDataLayout.OrtEpDataLayout_NCHW = 0
     * }
     */
    public static int OrtEpDataLayout_NCHW() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtEpDataLayout_NHWC = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtEpDataLayout.OrtEpDataLayout_NHWC = 1
     * }
     */
    public static int OrtEpDataLayout_NHWC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtEpDataLayout_Default = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtEpDataLayout.OrtEpDataLayout_Default = 0
     * }
     */
    public static int OrtEpDataLayout_Default() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtGraphCaptureNodeAssignmentPolicy_ALL_NODES_ON_EP = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum OrtGraphCaptureNodeAssignmentPolicy.OrtGraphCaptureNodeAssignmentPolicy_ALL_NODES_ON_EP = 0
     * }
     */
    public static int OrtGraphCaptureNodeAssignmentPolicy_ALL_NODES_ON_EP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int OrtGraphCaptureNodeAssignmentPolicy_ALLOW_CPU_FOR_SHAPES = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum OrtGraphCaptureNodeAssignmentPolicy.OrtGraphCaptureNodeAssignmentPolicy_ALLOW_CPU_FOR_SHAPES = 1
     * }
     */
    public static int OrtGraphCaptureNodeAssignmentPolicy_ALLOW_CPU_FOR_SHAPES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_USE_NONE = (int) 0L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_USE_NONE = 0
     * }
     */
    public static int COREML_FLAG_USE_NONE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_USE_CPU_ONLY = (int) 1L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_USE_CPU_ONLY = 1
     * }
     */
    public static int COREML_FLAG_USE_CPU_ONLY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_ENABLE_ON_SUBGRAPH = (int) 2L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_ENABLE_ON_SUBGRAPH = 2
     * }
     */
    public static int COREML_FLAG_ENABLE_ON_SUBGRAPH() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_ONLY_ENABLE_DEVICE_WITH_ANE = (int) 4L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_ONLY_ENABLE_DEVICE_WITH_ANE = 4
     * }
     */
    public static int COREML_FLAG_ONLY_ENABLE_DEVICE_WITH_ANE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_ONLY_ALLOW_STATIC_INPUT_SHAPES = (int) 8L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_ONLY_ALLOW_STATIC_INPUT_SHAPES = 8
     * }
     */
    public static int COREML_FLAG_ONLY_ALLOW_STATIC_INPUT_SHAPES() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_CREATE_MLPROGRAM = (int) 16L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_CREATE_MLPROGRAM = 16
     * }
     */
    public static int COREML_FLAG_CREATE_MLPROGRAM() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_USE_CPU_AND_GPU = (int) 32L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_USE_CPU_AND_GPU = 32
     * }
     */
    public static int COREML_FLAG_USE_CPU_AND_GPU() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int COREML_FLAG_LAST = (int) 32L;

    /**
     * {@snippet lang=c :
     * enum COREMLFlags.COREML_FLAG_LAST = 32
     * }
     */
    public static int COREML_FLAG_LAST() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class OrtSessionOptionsAppendExecutionProvider_CoreML {

        public static final FunctionDescriptor DESC = FunctionDescriptor.of(onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_POINTER, onnxruntime_all_h.C_INT);

        public static final MemorySegment ADDR = SYMBOL_LOOKUP.findOrThrow("OrtSessionOptionsAppendExecutionProvider_CoreML");

        public static final MethodHandle HANDLE = Linker.nativeLinker().downcallHandle(ADDR, DESC);
    }

    /**
     * Function descriptor for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CoreML(OrtSessionOptions *options, uint32_t coreml_flags)
     * }
     */
    public static FunctionDescriptor OrtSessionOptionsAppendExecutionProvider_CoreML$descriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Downcall method handle for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CoreML(OrtSessionOptions *options, uint32_t coreml_flags)
     * }
     */
    public static MethodHandle OrtSessionOptionsAppendExecutionProvider_CoreML$handle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Address for:
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CoreML(OrtSessionOptions *options, uint32_t coreml_flags)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_CoreML$address() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * OrtStatusPtr OrtSessionOptionsAppendExecutionProvider_CoreML(OrtSessionOptions *options, uint32_t coreml_flags)
     * }
     */
    public static MemorySegment OrtSessionOptionsAppendExecutionProvider_CoreML(MemorySegment options, int coreml_flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@snippet lang=c :
     * #define ORT_FILE "jextract$macro.h"
     * }
     */
    public static MemorySegment ORT_FILE() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
