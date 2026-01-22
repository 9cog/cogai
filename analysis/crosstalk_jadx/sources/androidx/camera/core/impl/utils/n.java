package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Handler f2478a;

    private n() {
    }

    public static Handler a() {
        if (f2478a != null) {
            return f2478a;
        }
        synchronized (n.class) {
            if (f2478a == null) {
                f2478a = androidx.core.os.i.a(Looper.getMainLooper());
            }
        }
        return f2478a;
    }
}
