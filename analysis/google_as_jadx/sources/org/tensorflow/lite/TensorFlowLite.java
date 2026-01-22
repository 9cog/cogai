package org.tensorflow.lite;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class TensorFlowLite {
    public static final AtomicBoolean[] b;
    private static final String[][] c;
    private static final Throwable d;
    public static final Logger a = Logger.getLogger(TensorFlowLite.class.getName());
    private static volatile boolean e = false;

    static {
        String[] strArr;
        String[][] strArr2 = {new String[]{"tensorflowlite_jni", "tensorflowlite_jni_stable"}, new String[]{"tensorflowlite_jni_gms_client"}};
        c = strArr2;
        int i = 0;
        UnsatisfiedLinkError unsatisfiedLinkError = null;
        for (int i2 = 0; i2 < 2; i2++) {
            for (String str : strArr2[i2]) {
                try {
                    System.loadLibrary(str);
                    a.logp(Level.INFO, "org.tensorflow.lite.TensorFlowLite", "<clinit>", a.aq(str, "Loaded native library: "));
                    break;
                } catch (UnsatisfiedLinkError e2) {
                    a.logp(Level.INFO, "org.tensorflow.lite.TensorFlowLite", "<clinit>", "Didn't load native library: ".concat(String.valueOf(str)));
                    if (unsatisfiedLinkError == null) {
                        unsatisfiedLinkError = e2;
                    } else {
                        unsatisfiedLinkError.addSuppressed(e2);
                    }
                }
            }
        }
        d = unsatisfiedLinkError;
        a.y();
        b = new AtomicBoolean[3];
        while (true) {
            a.y();
            if (i < 3) {
                b[i] = new AtomicBoolean();
                i++;
            } else {
                return;
            }
        }
    }

    private TensorFlowLite() {
    }

    public static void a() {
        if (e) {
            return;
        }
        try {
            nativeDoNothing();
            e = true;
        } catch (UnsatisfiedLinkError e2) {
            Throwable th = d;
            if (th == null) {
                th = e2;
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():\n  ".concat(th.toString()));
            unsatisfiedLinkError.initCause(e2);
            throw unsatisfiedLinkError;
        }
    }

    private static native void nativeDoNothing();
}
