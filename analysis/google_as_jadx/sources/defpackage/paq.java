package defpackage;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.tensorflow.lite.NativeInterpreterWrapper;
import org.tensorflow.lite.TensorImpl;
/* compiled from: PG */
/* renamed from: paq  reason: default package */
/* loaded from: classes.dex */
public final class paq implements AutoCloseable {
    public NativeInterpreterWrapper a;

    public paq(ByteBuffer byteBuffer, pap papVar) {
        this.a = new NativeInterpreterWrapper(byteBuffer, papVar);
        a();
        NativeInterpreterWrapper.getSignatureKeys(this.a.b);
    }

    public final void a() {
        if (this.a != null) {
            return;
        }
        throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, Object obj2) {
        int[] iArr;
        boolean z;
        TensorImpl[] tensorImplArr;
        Object obj3;
        int capacity;
        int capacity2;
        TensorImpl[] tensorImplArr2;
        TensorImpl tensorImpl;
        Object[] objArr = {obj};
        HashMap hashMap = new HashMap();
        hashMap.put(0, obj2);
        a();
        NativeInterpreterWrapper nativeInterpreterWrapper = this.a;
        nativeInterpreterWrapper.inferenceDurationNanoseconds = -1L;
        TensorImpl a = nativeInterpreterWrapper.a();
        Object obj4 = objArr[0];
        if (obj4 != null && !(obj4 instanceof Buffer)) {
            a.i(obj4);
            int[] j = a.j(obj4);
            if (!Arrays.equals(a.b, j)) {
                iArr = j;
                if (iArr != null && NativeInterpreterWrapper.resizeInput(nativeInterpreterWrapper.b, nativeInterpreterWrapper.a, 0, iArr, false)) {
                    nativeInterpreterWrapper.e = false;
                    tensorImpl = nativeInterpreterWrapper.c[0];
                    if (tensorImpl != null) {
                        tensorImpl.h();
                    }
                }
                if (!nativeInterpreterWrapper.e) {
                    z = false;
                } else {
                    z = true;
                    nativeInterpreterWrapper.e = true;
                    NativeInterpreterWrapper.allocateTensors(nativeInterpreterWrapper.b, nativeInterpreterWrapper.a);
                    for (TensorImpl tensorImpl2 : nativeInterpreterWrapper.d) {
                        if (tensorImpl2 != null) {
                            tensorImpl2.h();
                        }
                    }
                }
                TensorImpl a2 = nativeInterpreterWrapper.a();
                obj3 = objArr[0];
                if (obj3 != null) {
                    if (!TensorImpl.hasDelegateBufferHandle(a2.a)) {
                        throw new IllegalArgumentException("Null inputs are allowed only if the Tensor is bound to a buffer handle.");
                    }
                } else {
                    a2.i(obj3);
                    if (obj3 instanceof Buffer) {
                        Buffer buffer = (Buffer) obj3;
                        int b = a2.b();
                        if (obj3 instanceof ByteBuffer) {
                            capacity = buffer.capacity();
                        } else {
                            capacity = buffer.capacity() * obr.bl(a2.c);
                        }
                        if (b == capacity) {
                            if (buffer instanceof ByteBuffer) {
                                ByteBuffer byteBuffer = (ByteBuffer) buffer;
                                if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
                                    TensorImpl.writeDirectBuffer(a2.a, buffer);
                                } else {
                                    a2.d().put(byteBuffer);
                                }
                            } else if (buffer instanceof LongBuffer) {
                                LongBuffer longBuffer = (LongBuffer) buffer;
                                if (longBuffer.isDirect() && longBuffer.order() == ByteOrder.nativeOrder()) {
                                    TensorImpl.writeDirectBuffer(a2.a, buffer);
                                } else {
                                    a2.d().asLongBuffer().put(longBuffer);
                                }
                            } else if (buffer instanceof FloatBuffer) {
                                FloatBuffer floatBuffer = (FloatBuffer) buffer;
                                if (floatBuffer.isDirect() && floatBuffer.order() == ByteOrder.nativeOrder()) {
                                    TensorImpl.writeDirectBuffer(a2.a, buffer);
                                } else {
                                    a2.d().asFloatBuffer().put(floatBuffer);
                                }
                            } else if (buffer instanceof IntBuffer) {
                                IntBuffer intBuffer = (IntBuffer) buffer;
                                if (intBuffer.isDirect() && intBuffer.order() == ByteOrder.nativeOrder()) {
                                    TensorImpl.writeDirectBuffer(a2.a, buffer);
                                } else {
                                    a2.d().asIntBuffer().put(intBuffer);
                                }
                            } else if (buffer instanceof ShortBuffer) {
                                ShortBuffer shortBuffer = (ShortBuffer) buffer;
                                if (shortBuffer.isDirect() && shortBuffer.order() == ByteOrder.nativeOrder()) {
                                    TensorImpl.writeDirectBuffer(a2.a, buffer);
                                } else {
                                    a2.d().asShortBuffer().put(shortBuffer);
                                }
                            } else {
                                throw new IllegalArgumentException("Unexpected input buffer type: ".concat(buffer.toString()));
                            }
                        } else {
                            throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes.", a2.c(), Integer.valueOf(b), Integer.valueOf(capacity)));
                        }
                    } else {
                        int[] j2 = a2.j(obj3);
                        if (Arrays.equals(j2, a2.b)) {
                            if (a2.c == 5 && a2.b.length == 0) {
                                TensorImpl.writeScalar(a2.a, obj3);
                            } else if (obj3.getClass().isArray()) {
                                TensorImpl.writeMultiDimensionalArray(a2.a, obj3);
                            } else {
                                TensorImpl.writeScalar(a2.a, obj3);
                            }
                        } else {
                            throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s.", a2.c(), Arrays.toString(a2.b), Arrays.toString(j2)));
                        }
                    }
                }
                long nanoTime = System.nanoTime();
                NativeInterpreterWrapper.run(nativeInterpreterWrapper.b, nativeInterpreterWrapper.a);
                long nanoTime2 = System.nanoTime() - nanoTime;
                if (z) {
                    for (TensorImpl tensorImpl3 : nativeInterpreterWrapper.d) {
                        if (tensorImpl3 != null) {
                            tensorImpl3.h();
                        }
                    }
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        if (intValue >= 0) {
                            TensorImpl[] tensorImplArr3 = nativeInterpreterWrapper.d;
                            if (intValue < tensorImplArr3.length) {
                                TensorImpl tensorImpl4 = tensorImplArr3[intValue];
                                if (tensorImpl4 == null) {
                                    long j3 = nativeInterpreterWrapper.b;
                                    tensorImpl4 = TensorImpl.e(j3, NativeInterpreterWrapper.getOutputTensorIndex(j3, intValue));
                                    tensorImplArr3[intValue] = tensorImpl4;
                                }
                                Object value = entry.getValue();
                                if (value == null) {
                                    if (!TensorImpl.hasDelegateBufferHandle(tensorImpl4.a)) {
                                        throw new IllegalArgumentException("Null outputs are allowed only if the Tensor is bound to a buffer handle.");
                                    }
                                } else {
                                    tensorImpl4.i(value);
                                    if (value instanceof Buffer) {
                                        Buffer buffer2 = (Buffer) value;
                                        int b2 = tensorImpl4.b();
                                        if (value instanceof ByteBuffer) {
                                            capacity2 = buffer2.capacity();
                                        } else {
                                            capacity2 = buffer2.capacity() * obr.bl(tensorImpl4.c);
                                        }
                                        if (b2 <= capacity2) {
                                            if (buffer2 instanceof ByteBuffer) {
                                                ((ByteBuffer) buffer2).put(tensorImpl4.d());
                                            } else if (buffer2 instanceof FloatBuffer) {
                                                ((FloatBuffer) buffer2).put(tensorImpl4.d().asFloatBuffer());
                                            } else if (buffer2 instanceof LongBuffer) {
                                                ((LongBuffer) buffer2).put(tensorImpl4.d().asLongBuffer());
                                            } else if (buffer2 instanceof IntBuffer) {
                                                ((IntBuffer) buffer2).put(tensorImpl4.d().asIntBuffer());
                                            } else if (buffer2 instanceof ShortBuffer) {
                                                ((ShortBuffer) buffer2).put(tensorImpl4.d().asShortBuffer());
                                            } else {
                                                throw new IllegalArgumentException("Unexpected output buffer type: ".concat(buffer2.toString()));
                                            }
                                        } else {
                                            throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes.", tensorImpl4.c(), Integer.valueOf(b2), Integer.valueOf(capacity2)));
                                        }
                                    } else {
                                        int[] j4 = tensorImpl4.j(value);
                                        if (Arrays.equals(j4, tensorImpl4.b)) {
                                            TensorImpl.readMultiDimensionalArray(tensorImpl4.a, value);
                                        } else {
                                            throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s.", tensorImpl4.c(), Arrays.toString(tensorImpl4.b), Arrays.toString(j4)));
                                        }
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException(a.ak(intValue, "Invalid output Tensor index: "));
                    }
                }
                nativeInterpreterWrapper.inferenceDurationNanoseconds = nanoTime2;
            }
        }
        iArr = null;
        if (iArr != null) {
            nativeInterpreterWrapper.e = false;
            tensorImpl = nativeInterpreterWrapper.c[0];
            if (tensorImpl != null) {
            }
        }
        if (!nativeInterpreterWrapper.e) {
        }
        TensorImpl a22 = nativeInterpreterWrapper.a();
        obj3 = objArr[0];
        if (obj3 != null) {
        }
        long nanoTime3 = System.nanoTime();
        NativeInterpreterWrapper.run(nativeInterpreterWrapper.b, nativeInterpreterWrapper.a);
        long nanoTime22 = System.nanoTime() - nanoTime3;
        if (z) {
        }
        while (r12.hasNext()) {
        }
        nativeInterpreterWrapper.inferenceDurationNanoseconds = nanoTime22;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.a;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.a = null;
        }
    }

    protected final void finalize() {
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
