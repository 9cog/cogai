package defpackage;

import android.graphics.Bitmap;
/* compiled from: PG */
/* renamed from: kgq  reason: default package */
/* loaded from: classes.dex */
final class kgq implements kgp {
    @Override // defpackage.kgp
    public final long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5) {
        return 1L;
    }

    @Override // defpackage.kgp
    public final long initializeFrameBufferReleaseCallback(long j) {
        return 1L;
    }

    @Override // defpackage.kgp
    public final long initializeFrameManager() {
        return 1L;
    }

    @Override // defpackage.kgp
    public final long initializeIsolationCallback() {
        return 1L;
    }

    @Override // defpackage.kgp
    public final long initializeResultsCallback() {
        return 1L;
    }

    @Override // defpackage.kgp
    public final byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4) {
        return kgv.a.toByteArray();
    }

    @Override // defpackage.kgp
    public final boolean receiveProcessContext(long j, long j2, byte[] bArr) {
        return true;
    }

    @Override // defpackage.kgp
    public final void start(long j) {
    }
}
