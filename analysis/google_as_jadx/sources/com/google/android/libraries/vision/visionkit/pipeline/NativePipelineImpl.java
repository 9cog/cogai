package com.google.android.libraries.vision.visionkit.pipeline;

import android.graphics.Bitmap;
import android.util.Log;
/* compiled from: PG */
/* loaded from: classes.dex */
public class NativePipelineImpl implements kgp {
    private mnl a;
    private kgr b;
    private kgr c;

    public NativePipelineImpl(kgr kgrVar, kgr kgrVar2, mnl mnlVar) {
        this.b = kgrVar;
        this.c = kgrVar2;
        this.a = mnlVar;
    }

    public void closeFileDescriptor(int i) {
        Log.w("VKP", "closeFileDescriptor called but is not available for this pipeline. Ignoring call.");
    }

    @Override // defpackage.kgp
    public native long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5);

    @Override // defpackage.kgp
    public native long initializeFrameBufferReleaseCallback(long j);

    @Override // defpackage.kgp
    public native long initializeFrameManager();

    @Override // defpackage.kgp
    public native long initializeIsolationCallback();

    @Override // defpackage.kgp
    public native long initializeResultsCallback();

    public void onReleaseAtTimestampUs(long j) {
        this.b.d.u(j);
    }

    public void onResult(byte[] bArr) {
        try {
            mnl mnlVar = this.a;
            kgr kgrVar = this.c;
            kgk kgkVar = kgk.a;
            String concat = "Pipeline received results: ".concat(String.valueOf(String.valueOf((kgv) mnz.parseFrom(kgv.a, bArr, mnlVar))));
            Object[] objArr = new Object[0];
            if (kgkVar.d(4)) {
                Log.i(kgkVar.b, kgkVar.b(kgrVar, concat, objArr));
            }
        } catch (mor e) {
            kgk kgkVar2 = kgk.a;
            Object[] objArr2 = new Object[0];
            if (kgkVar2.d(6)) {
                Log.e(kgkVar2.b, kgkVar2.a("Error in result from JNI layer", objArr2), e);
            }
        }
    }

    public int openFileDescriptor(String str) {
        Log.w("VKP", "openFileDescriptor called but is not available for this pipeline. Ignoring call.");
        return -1;
    }

    @Override // defpackage.kgp
    public native byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4);

    @Override // defpackage.kgp
    public native boolean receiveProcessContext(long j, long j2, byte[] bArr);

    @Override // defpackage.kgp
    public native void start(long j);

    public NativePipelineImpl(String str, kgr kgrVar, kgr kgrVar2, mnl mnlVar) {
        this(kgrVar, kgrVar2, mnlVar);
        System.loadLibrary(str);
    }
}
