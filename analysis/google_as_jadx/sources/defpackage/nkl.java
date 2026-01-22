package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: nkl  reason: default package */
/* loaded from: classes.dex */
public final class nkl implements Executor {
    private final Thread.UncaughtExceptionHandler a;
    private final Queue b = new ConcurrentLinkedQueue();
    private final AtomicReference c = new AtomicReference();

    public nkl(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    public final void a() {
        while (a.r(this.c, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnable = (Runnable) this.b.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        this.c.set(null);
                        if (this.b.isEmpty()) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    this.c.set(null);
                    throw th;
                }
            }
        }
    }

    public final void b(Runnable runnable) {
        a.x(runnable, "runnable is null");
        this.b.add(runnable);
    }

    public final void c() {
        boolean z;
        if (Thread.currentThread() == this.c.get()) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Not called from the SynchronizationContext");
    }

    public final par d(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        nkk nkkVar = new nkk(runnable);
        return new par(nkkVar, (ScheduledFuture) scheduledExecutorService.schedule(new nkj(this, nkkVar, runnable), j, timeUnit));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
