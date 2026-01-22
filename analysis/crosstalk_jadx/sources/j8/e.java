package j8;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import o7.k;
import o7.l;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final d f10976a;
    private static volatile Choreographer choreographer;

    static {
        Object a10;
        try {
            k.a aVar = k.f12370e;
            a10 = k.a(new c(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            k.a aVar2 = k.f12370e;
            a10 = k.a(l.a(th));
        }
        f10976a = k.c(a10) ? null : a10;
    }

    public static final Handler a(Looper looper, boolean z9) {
        Object newInstance;
        if (z9) {
            if (Build.VERSION.SDK_INT >= 28) {
                newInstance = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
                kotlin.jvm.internal.k.c(newInstance, "null cannot be cast to non-null type android.os.Handler");
            } else {
                try {
                    newInstance = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
                } catch (NoSuchMethodException unused) {
                    return new Handler(looper);
                }
            }
            return (Handler) newInstance;
        }
        return new Handler(looper);
    }
}
