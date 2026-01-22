package org.tensorflow.lite.nnapi;

import org.tensorflow.lite.TensorFlowLite;
/* compiled from: PG */
/* loaded from: classes.dex */
public class NnApiDelegateImpl implements AutoCloseable, pan {
    public long a;

    public NnApiDelegateImpl() {
        TensorFlowLite.a();
        this.a = createDelegate(-1, null, null, null, -1, false, true, false, 0L);
    }

    private static native long createDelegate(int i, String str, String str2, String str3, int i2, boolean z, boolean z2, boolean z3, long j);

    private static native void deleteDelegate(long j);

    @Override // defpackage.pan
    public final long a() {
        return this.a;
    }

    @Override // java.lang.AutoCloseable, defpackage.pan, java.io.Closeable
    public final void close() {
        long j = this.a;
        if (j != 0) {
            deleteDelegate(j);
            this.a = 0L;
        }
    }
}
