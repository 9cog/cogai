package com.google.android.libraries.assistant.soda.data;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SodaDataProviderJni {
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/data/SodaDataProviderJni");
    public final ReadWriteLock b = new ReentrantReadWriteLock();
    public boolean c = false;
    private final hqn d;

    public SodaDataProviderJni(hqn hqnVar) {
        this.d = hqnVar;
    }

    private final void getData(long j, long j2, byte[] bArr) {
        mzb mzbVar = (mzb) ((mns) mzb.a.createBuilder().e(bArr, mnl.a())).m();
        knj.E(this.d.c(), new hqo(this, j, j2), lzj.a);
    }

    private final void onShutdown() {
        this.b.writeLock().lock();
        try {
            this.c = true;
        } finally {
            this.b.writeLock().unlock();
        }
    }

    public native void nativeHandleDataResponse(long j, long j2, byte[] bArr);
}
