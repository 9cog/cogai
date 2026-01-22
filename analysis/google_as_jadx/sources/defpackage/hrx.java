package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hrx  reason: default package */
/* loaded from: classes.dex */
public final class hrx extends lyp implements mar {
    public static final /* synthetic */ int c = 0;
    public final Handler a;
    public final kzi b;

    public hrx(Handler handler, kzi kziVar) {
        this.a = handler;
        this.b = kziVar;
    }

    public static int h(Delayed delayed, Delayed delayed2) {
        int i = (delayed2.getDelay(TimeUnit.MILLISECONDS) > delayed.getDelay(TimeUnit.MILLISECONDS) ? 1 : (delayed2.getDelay(TimeUnit.MILLISECONDS) == delayed.getDelay(TimeUnit.MILLISECONDS) ? 0 : -1));
        if (i > 0) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    private final map i(Runnable runnable, long j, long j2, TimeUnit timeUnit, boolean z) {
        long millis = timeUnit.toMillis(j);
        hru hruVar = new hru(this, runnable, millis + SystemClock.elapsedRealtime(), timeUnit.toMillis(j2), z);
        this.a.postDelayed(hruVar, millis);
        j(hruVar, hruVar);
        return hruVar;
    }

    private final void j(man manVar, final Runnable runnable) {
        manVar.c(new Runnable() { // from class: hrs
            @Override // java.lang.Runnable
            public final void run() {
                hrx.this.a.removeCallbacks(runnable);
            }
        }, lzj.a);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lyp, defpackage.maq
    public final man b(final Callable callable) {
        hrv hrvVar = new hrv(1);
        this.b.c(hrvVar);
        ((Boolean) hrvVar.a()).booleanValue();
        final mbc mbcVar = new mbc();
        this.a.post(new Runnable() { // from class: hrt
            @Override // java.lang.Runnable
            public final void run() {
                int i = hrx.c;
                mbc mbcVar2 = mbc.this;
                try {
                    mbcVar2.d(callable.call());
                } catch (Exception e) {
                    mbcVar2.n(e);
                    throw new RuntimeException(e);
                }
            }
        });
        return mbcVar;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: d */
    public final map schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return schedule(Executors.callable(runnable), j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: e */
    public final map schedule(Callable callable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j);
        hrw hrwVar = new hrw(this, callable, SystemClock.elapsedRealtime() + millis);
        this.a.postDelayed(hrwVar, millis);
        j(hrwVar, hrwVar);
        return hrwVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: f */
    public final map scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return i(runnable, j, j2, timeUnit, true);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: g */
    public final map scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return i(runnable, j, j2, timeUnit, false);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lyp, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* bridge */ /* synthetic */ Future submit(Callable callable) {
        return submit(callable);
    }
}
