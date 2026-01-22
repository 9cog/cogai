package com.google.android.libraries.sense.processor.vision.particle;

import android.graphics.Bitmap;
/* compiled from: PG */
/* loaded from: classes.dex */
public class HeuristicParticleExtractor {
    public static final Object a = new Object();
    public static boolean b = false;

    public static native void nativeClose(long j);

    public static native int[] nativeExtractFromBitmap(long j, Bitmap bitmap, int i, int i2, int i3);

    public static native long nativeNew();
}
