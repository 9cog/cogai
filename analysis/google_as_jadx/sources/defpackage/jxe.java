package defpackage;

import android.os.Handler;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: jxe  reason: default package */
/* loaded from: classes.dex */
public final class jxe {
    private static final Object a = new Object();
    private static Thread b;
    private static volatile Handler c;

    public static Handler a() {
        if (c == null) {
            synchronized (a) {
                if (c == null) {
                    c = new Handler(Looper.getMainLooper());
                }
            }
        }
        return c;
    }

    public static boolean b() {
        return c(Thread.currentThread());
    }

    public static boolean c(Thread thread) {
        if (b == null) {
            b = Looper.getMainLooper().getThread();
        }
        if (thread == b) {
            return true;
        }
        return false;
    }
}
