package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DefaultExecutor;
import kotlinx.coroutines.ResumeUndispatchedRunnable;
/* compiled from: PG */
/* renamed from: ole  reason: default package */
/* loaded from: classes.dex */
public final class ole extends old implements oko {
    private final Executor a;

    public ole(Executor executor) {
        this.a = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    private static final void e(oeo oeoVar, RejectedExecutionException rejectedExecutionException) {
        okl.k(oeoVar, okl.g("The task was rejected", rejectedExecutionException));
    }

    private static final ScheduledFuture h(ScheduledExecutorService scheduledExecutorService, Runnable runnable, oeo oeoVar, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            e(oeoVar, e);
            return null;
        }
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException e) {
            e(oeoVar, e);
            okd okdVar = oks.a;
            osc.a.a(oeoVar, runnable);
        }
    }

    @Override // defpackage.oko
    public final void c(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.a;
        ScheduledFuture scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = h(scheduledExecutorService, new ResumeUndispatchedRunnable(this, cancellableContinuationImpl), cancellableContinuationImpl.b, j);
        }
        if (scheduledFuture != null) {
            cancellableContinuationImpl.s(new ojl(scheduledFuture));
        } else {
            DefaultExecutor.a.c(j, cancellableContinuationImpl);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService;
        Executor executor = this.a;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ole) && ((ole) obj).a == this.a) {
            return true;
        }
        return false;
    }

    @Override // defpackage.oko
    public final oku g(long j, Runnable runnable, oeo oeoVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.a;
        ScheduledFuture scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = h(scheduledExecutorService, runnable, oeoVar, j);
        }
        if (scheduledFuture != null) {
            return new okt(scheduledFuture);
        }
        return DefaultExecutor.a.u(j, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.okd
    public final String toString() {
        return this.a.toString();
    }
}
