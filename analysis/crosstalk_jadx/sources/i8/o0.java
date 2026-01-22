package i8;

import i8.b1;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
/* loaded from: classes.dex */
public final class o0 extends b1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: m  reason: collision with root package name */
    public static final o0 f9745m;

    /* renamed from: n  reason: collision with root package name */
    private static final long f9746n;

    static {
        Long l10;
        o0 o0Var = new o0();
        f9745m = o0Var;
        a1.Y(o0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f9746n = timeUnit.toNanos(l10.longValue());
    }

    private o0() {
    }

    private final synchronized void u0() {
        if (x0()) {
            debugStatus = 3;
            p0();
            kotlin.jvm.internal.k.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread v0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean w0() {
        return debugStatus == 4;
    }

    private final boolean x0() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean y0() {
        if (x0()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.k.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void z0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // i8.c1
    protected Thread e0() {
        Thread thread = _thread;
        return thread == null ? v0() : thread;
    }

    @Override // i8.c1
    protected void f0(long j10, b1.a aVar) {
        z0();
    }

    @Override // i8.b1
    public void k0(Runnable runnable) {
        if (w0()) {
            z0();
        }
        super.k0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean n02;
        k2.f9731a.d(this);
        c.a();
        try {
            if (!y0()) {
                if (n02) {
                    return;
                }
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long b02 = b0();
                if (b02 == Long.MAX_VALUE) {
                    c.a();
                    long nanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f9746n + nanoTime;
                    }
                    long j11 = j10 - nanoTime;
                    if (j11 <= 0) {
                        _thread = null;
                        u0();
                        c.a();
                        if (n0()) {
                            return;
                        }
                        e0();
                        return;
                    }
                    b02 = e8.f.d(b02, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (b02 > 0) {
                    if (x0()) {
                        _thread = null;
                        u0();
                        c.a();
                        if (n0()) {
                            return;
                        }
                        e0();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, b02);
                }
            }
        } finally {
            _thread = null;
            u0();
            c.a();
            if (!n0()) {
                e0();
            }
        }
    }

    @Override // i8.b1, i8.a1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
