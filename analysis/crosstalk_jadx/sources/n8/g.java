package n8;

import java.util.Collection;
import java.util.List;
import java.util.ServiceLoader;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Collection<i8.h0> f12119a;

    static {
        g8.c a10;
        List e10;
        a10 = g8.g.a(ServiceLoader.load(i8.h0.class, i8.h0.class.getClassLoader()).iterator());
        e10 = g8.i.e(a10);
        f12119a = e10;
    }

    public static final Collection<i8.h0> a() {
        return f12119a;
    }

    public static final void b(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
