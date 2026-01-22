package defpackage;

import android.text.TextUtils;
import android.util.Log;
/* compiled from: PG */
/* renamed from: mid  reason: default package */
/* loaded from: classes.dex */
public final class mid {
    private static final lgq a = lgq.u("textclassifier3_jni_agsa", "textclassifier3_jni_aiai", "textclassifier3_jni_aosp", "textclassifier3_jni_gmscore", "textclassifier3_jni_google3", "textclassifier3_jni_tclib", "textclassifier3_jni_tclib_assistant", "textclassifier3_jni_tclib-experimental", "tclibapitest_jni", "nga_jni", "nga_jni_tclib_testing");
    private static final lgq b = lgq.n("com/google/android/apps/gsa/nga/testing/headless/inject/libnga_jni_headless.so", "com/google/android/apps/gsa/nga/engine/annotators/libnga_jni_tclib_testing.so");
    private static final Object c = new Object();
    private static Boolean d;

    private mid() {
    }

    public static void a() {
        int i;
        boolean booleanValue;
        synchronized (c) {
            if (d == null) {
                try {
                    Class.forName("com.google.knowledge.cerebra.sense.textclassifier.lib3.DoNotLoadJniLibs");
                    d = false;
                } catch (ClassNotFoundException unused) {
                    d = true;
                }
            }
            booleanValue = d.booleanValue();
        }
        if (!booleanValue) {
            return;
        }
        lgq lgqVar = a;
        int i2 = ((lmc) lgqVar).c;
        for (int i3 = 0; i3 < i2; i3++) {
            String str = (String) lgqVar.get(i3);
            try {
                System.loadLibrary(str);
                return;
            } catch (UnsatisfiedLinkError e) {
                if (e.getMessage() != null && !e.getMessage().contains("findLibrary returned null") && !e.getMessage().contains("not found")) {
                    Log.w("tclib", "Failed to load ".concat(String.valueOf(str)), e);
                }
            }
        }
        lgq lgqVar2 = b;
        int i4 = ((lmc) lgqVar2).c;
        for (i = 0; i < i4; i++) {
            try {
                lud.a((String) lgqVar2.get(i));
                return;
            } catch (UnsatisfiedLinkError unused2) {
            }
        }
        lgl lglVar = new lgl();
        lglVar.i(a);
        lglVar.i(b);
        throw new UnsatisfiedLinkError("Could not load any of the native libraries: " + TextUtils.join(", ", lglVar.f()) + " in the classloader " + String.valueOf(mid.class.getClassLoader()));
    }
}
