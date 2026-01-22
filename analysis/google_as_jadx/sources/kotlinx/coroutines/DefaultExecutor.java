package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DefaultExecutor extends ola implements Runnable {
    private static volatile Thread _thread;
    public static final DefaultExecutor a;
    private static volatile int debugStatus;
    private static final long g;

    static {
        Long l;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        a = defaultExecutor;
        defaultExecutor.n(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        g = timeUnit.toNanos(l.longValue());
    }

    private DefaultExecutor() {
    }

    private final synchronized boolean A() {
        if (B()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private static final boolean B() {
        int i = debugStatus;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    private static final void C() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    private final synchronized Thread y() {
        Thread thread = _thread;
        if (thread == null) {
            Thread thread2 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread2;
            thread2.setContextClassLoader(a.getClass().getClassLoader());
            thread2.setDaemon(true);
            thread2.start();
            return thread2;
        }
        return thread;
    }

    private final synchronized void z() {
        if (!B()) {
            return;
        }
        debugStatus = 3;
        ((ola) this).e.c(null);
        this.f.c(null);
        notifyAll();
    }

    @Override // defpackage.oky
    protected final Thread e() {
        Thread thread = _thread;
        if (thread == null) {
            return y();
        }
        return thread;
    }

    @Override // defpackage.ola, defpackage.oko
    public final oku g(long j, Runnable runnable, oeo oeoVar) {
        return u(j, runnable);
    }

    @Override // defpackage.ola
    public final void h(Runnable runnable) {
        if (debugStatus == 4) {
            C();
        }
        super.h(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oky
    public final void i(long j, EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        C();
    }

    @Override // defpackage.ola, defpackage.oky
    public final void j() {
        debugStatus = 4;
        super.j();
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadLocal threadLocal = omh.a;
        omh.a.set(this);
        try {
            if (A()) {
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long k = k();
                    if (k == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = g + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            break;
                        }
                        k = ogl.l(Long.MAX_VALUE, j2);
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (k > 0) {
                        if (B()) {
                            break;
                        }
                        LockSupport.parkNanos(this, k);
                    }
                }
            }
            _thread = null;
            z();
            if (!x()) {
                e();
            }
        } catch (Throwable th) {
            _thread = null;
            z();
            if (!x()) {
                e();
            }
            throw th;
        }
    }

    @Override // defpackage.okd
    public final String toString() {
        return "DefaultExecutor";
    }
}
