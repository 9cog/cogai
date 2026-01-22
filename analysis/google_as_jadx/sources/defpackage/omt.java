package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
/* compiled from: PG */
/* renamed from: omt  reason: default package */
/* loaded from: classes.dex */
public final class omt {
    public static final /* synthetic */ int a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object j;
        Object obj = null;
        try {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, Looper.getMainLooper());
            ogo.c(invoke, "null cannot be cast to non-null type android.os.Handler");
            j = new omr((Handler) invoke, null);
        } catch (Throwable th) {
            j = obr.j(th);
        }
        if (true != (j instanceof occ)) {
            obj = j;
        }
        oms omsVar = (oms) obj;
    }
}
