package p8;

import i8.g0;
import i8.g1;
import java.util.concurrent.Executor;
import n8.i0;
import n8.k0;
/* loaded from: classes.dex */
public final class b extends g1 implements Executor {

    /* renamed from: h  reason: collision with root package name */
    public static final b f12674h = new b();

    /* renamed from: i  reason: collision with root package name */
    private static final g0 f12675i;

    static {
        int a10;
        int e10;
        m mVar = m.f12695g;
        a10 = e8.f.a(64, i0.a());
        e10 = k0.e("kotlinx.coroutines.io.parallelism", a10, 0, 0, 12, null);
        f12675i = mVar.R(e10);
    }

    private b() {
    }

    @Override // i8.g0
    public void P(q7.g gVar, Runnable runnable) {
        f12675i.P(gVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        P(q7.h.f14064e, runnable);
    }

    @Override // i8.g0
    public String toString() {
        return "Dispatchers.IO";
    }
}
