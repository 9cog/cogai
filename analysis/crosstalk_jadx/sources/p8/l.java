package p8;

import java.util.concurrent.TimeUnit;
import n8.i0;
import n8.k0;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public static final String f12687a = i0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b  reason: collision with root package name */
    public static final long f12688b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f12689c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f12690d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f12691e;

    /* renamed from: f  reason: collision with root package name */
    public static g f12692f;

    /* renamed from: g  reason: collision with root package name */
    public static final i f12693g;

    /* renamed from: h  reason: collision with root package name */
    public static final i f12694h;

    static {
        long f10;
        int a10;
        int e10;
        int e11;
        long f11;
        f10 = k0.f("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f12688b = f10;
        a10 = e8.f.a(i0.a(), 2);
        e10 = k0.e("kotlinx.coroutines.scheduler.core.pool.size", a10, 1, 0, 8, null);
        f12689c = e10;
        e11 = k0.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f12690d = e11;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f11 = k0.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f12691e = timeUnit.toNanos(f11);
        f12692f = e.f12677a;
        f12693g = new j(0);
        f12694h = new j(1);
    }
}
