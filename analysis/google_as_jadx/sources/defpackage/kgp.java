package defpackage;

import android.graphics.Bitmap;
/* compiled from: PG */
/* renamed from: kgp  reason: default package */
/* loaded from: classes.dex */
public interface kgp {
    long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5);

    long initializeFrameBufferReleaseCallback(long j);

    long initializeFrameManager();

    long initializeIsolationCallback();

    long initializeResultsCallback();

    byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4);

    boolean receiveProcessContext(long j, long j2, byte[] bArr);

    void start(long j);
}
