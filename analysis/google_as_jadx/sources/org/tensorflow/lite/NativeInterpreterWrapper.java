package org.tensorflow.lite;

import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;
/* compiled from: PG */
/* loaded from: classes.dex */
public class NativeInterpreterWrapper implements AutoCloseable {
    public long a;
    public long b;
    public TensorImpl[] c;
    public TensorImpl[] d;
    public boolean e;
    private long f;
    private ByteBuffer g;
    private final List h;
    private final List i;
    public long inferenceDurationNanoseconds = -1;

    public NativeInterpreterWrapper(ByteBuffer byteBuffer, pap papVar) {
        pap papVar2;
        boolean z;
        pan b;
        this.e = false;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.i = arrayList2;
        TensorFlowLite.a();
        if (byteBuffer != null) {
            this.g = byteBuffer;
            long createErrorReporter = createErrorReporter(512);
            long createModelWithBuffer = createModelWithBuffer(this.g, createErrorReporter);
            if (papVar == null) {
                papVar2 = new pap();
            } else {
                papVar2 = papVar;
            }
            this.a = createErrorReporter;
            this.f = createModelWithBuffer;
            ArrayList arrayList3 = new ArrayList();
            long createInterpreter = createInterpreter(createModelWithBuffer, createErrorReporter, papVar2.a, true, arrayList3);
            this.b = createInterpreter;
            if (hasUnresolvedFlexOp(createInterpreter) && (b = b(papVar2.a())) != null) {
                arrayList2.add(b);
                arrayList.add(b);
            }
            for (pan panVar : papVar2.a()) {
                if (papVar2.d != 1 && !(panVar instanceof pat)) {
                    throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
                }
                this.h.add(panVar);
            }
            for (pao paoVar : DesugarCollections.unmodifiableList(papVar2.c)) {
                pan a = paoVar.a();
                this.i.add(a);
                this.h.add(a);
            }
            for (pan panVar2 : this.h) {
                if (panVar2 instanceof pat) {
                    pat patVar = (pat) panVar2;
                    obr obrVar = patVar.c;
                    patVar.b = new NnApiDelegateImpl();
                    patVar.a = true;
                }
            }
            arrayList3.ensureCapacity(this.h.size());
            for (pan panVar3 : this.h) {
                arrayList3.add(Long.valueOf(panVar3.a()));
            }
            if (!arrayList3.isEmpty()) {
                delete(0L, 0L, this.b);
                int i = papVar2.a;
                z = true;
                this.b = createInterpreter(createModelWithBuffer, createErrorReporter, i, true, arrayList3);
            } else {
                z = true;
            }
            this.c = new TensorImpl[getInputCount(this.b)];
            this.d = new TensorImpl[getOutputCount(this.b)];
            allocateTensors(this.b, createErrorReporter);
            this.e = z;
            return;
        }
        throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
    }

    public static native long allocateTensors(long j, long j2);

    private static pan b(List list) {
        try {
            Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (cls.isInstance((pan) it.next())) {
                    return null;
                }
            }
            return (pan) cls.getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private static native long createErrorReporter(int i);

    private static native long createInterpreter(long j, long j2, int i, boolean z, List list);

    private static native long createModelWithBuffer(ByteBuffer byteBuffer, long j);

    private static native void delete(long j, long j2, long j3);

    private static native long deleteCancellationFlag(long j);

    private static native int getInputCount(long j);

    private static native int getInputTensorIndex(long j, int i);

    private static native int getOutputCount(long j);

    public static native int getOutputTensorIndex(long j, int i);

    public static native String[] getSignatureKeys(long j);

    private static native boolean hasUnresolvedFlexOp(long j);

    public static native boolean resizeInput(long j, long j2, int i, int[] iArr, boolean z);

    public static native void run(long j, long j2);

    public final TensorImpl a() {
        TensorImpl[] tensorImplArr = this.c;
        if (tensorImplArr.length > 0) {
            TensorImpl tensorImpl = tensorImplArr[0];
            if (tensorImpl == null) {
                long j = this.b;
                TensorImpl e = TensorImpl.e(j, getInputTensorIndex(j, 0));
                tensorImplArr[0] = e;
                return e;
            }
            return tensorImpl;
        }
        throw new IllegalArgumentException("Invalid input Tensor index: 0");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.c;
            if (i >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i];
            if (tensorImpl != null) {
                tensorImpl.f();
                this.c[i] = null;
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.d;
            if (i2 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i2];
            if (tensorImpl2 != null) {
                tensorImpl2.f();
                this.d[i2] = null;
            }
            i2++;
        }
        delete(this.a, this.f, this.b);
        deleteCancellationFlag(0L);
        this.a = 0L;
        this.f = 0L;
        this.b = 0L;
        this.g = null;
        this.e = false;
        this.h.clear();
        for (pan panVar : this.i) {
            panVar.close();
        }
        this.i.clear();
    }
}
