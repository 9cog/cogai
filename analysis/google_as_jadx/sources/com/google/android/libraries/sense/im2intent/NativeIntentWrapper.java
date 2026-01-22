package com.google.android.libraries.sense.im2intent;

import android.text.TextUtils;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class NativeIntentWrapper {
    public static final /* synthetic */ int a = 0;
    private static final String b = "NativeIntentWrapper";
    private static final lgq c = lgq.n("im2intent_jni", "im2intent_jni_dev");

    private NativeIntentWrapper() {
    }

    public static boolean a() {
        lgq lgqVar = c;
        int i = ((lmc) lgqVar).c;
        for (int i2 = 0; i2 < i; i2++) {
            String str = (String) lgqVar.get(i2);
            try {
                System.loadLibrary(str);
                jkh.a(3, b, String.format("Native library %s loaded", str));
                return true;
            } catch (UnsatisfiedLinkError unused) {
            }
        }
        jkh.a(6, b, "Could not load any of the native libraries: ".concat(String.valueOf(TextUtils.join(", ", c))));
        return false;
    }

    public static native byte[] nativeFigureIntents(byte[] bArr, byte[] bArr2);
}
