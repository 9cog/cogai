package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: osf  reason: default package */
/* loaded from: classes.dex */
public final class osf {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;

    static {
        long z;
        long z2;
        String a2 = ors.a("kotlinx.coroutines.scheduler.default.name");
        if (a2 == null) {
            a2 = "DefaultDispatcher";
        }
        a = a2;
        z = okl.z("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        b = z;
        c = okl.B("kotlinx.coroutines.scheduler.core.pool.size", ogl.i(ors.a, 2), 1, 0, 8);
        d = okl.B("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z2 = okl.z("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE);
        e = timeUnit.toNanos(z2);
    }
}
