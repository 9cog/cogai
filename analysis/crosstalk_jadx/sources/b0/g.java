package b0;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import x.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class g<V> implements b5.a<V> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a<V> extends g<V> {

        /* renamed from: e  reason: collision with root package name */
        private final Throwable f5471e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(Throwable th) {
            this.f5471e = th;
        }

        @Override // b0.g, java.util.concurrent.Future
        public V get() {
            throw new ExecutionException(this.f5471e);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f5471e + "]]";
        }
    }

    /* loaded from: classes.dex */
    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Throwable th) {
            super(th);
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        @Override // java.lang.Comparable
        /* renamed from: k */
        public int compareTo(Delayed delayed) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c<V> extends g<V> {

        /* renamed from: f  reason: collision with root package name */
        static final g<Object> f5472f = new c(null);

        /* renamed from: e  reason: collision with root package name */
        private final V f5473e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(V v9) {
            this.f5473e = v9;
        }

        @Override // b0.g, java.util.concurrent.Future
        public V get() {
            return this.f5473e;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f5473e + "]]";
        }
    }

    g() {
    }

    public static <V> b5.a<V> i() {
        return c.f5472f;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        return false;
    }

    @Override // b5.a
    public void g(Runnable runnable, Executor executor) {
        w0.h.k(runnable);
        w0.h.k(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            r0.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public abstract V get();

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) {
        w0.h.k(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
