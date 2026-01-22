package a0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.concurrent.futures.c;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* renamed from: f  reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f2f = new a();

    /* renamed from: e  reason: collision with root package name */
    private final Handler f3e;

    /* loaded from: classes.dex */
    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return a0.a.d();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    class b implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f4a;

        b(Runnable runnable) {
            this.f4a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            this.f4a.run();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableScheduledFutureC0000c<V> implements RunnableScheduledFuture<V> {

        /* renamed from: e  reason: collision with root package name */
        final AtomicReference<c.a<V>> f6e = new AtomicReference<>(null);

        /* renamed from: f  reason: collision with root package name */
        private final long f7f;

        /* renamed from: g  reason: collision with root package name */
        private final Callable<V> f8g;

        /* renamed from: h  reason: collision with root package name */
        private final b5.a<V> f9h;

        /* renamed from: a0.c$c$a */
        /* loaded from: classes.dex */
        class a implements c.InterfaceC0024c<V> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Handler f10a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Callable f11b;

            /* renamed from: a0.c$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0001a implements Runnable {
                RunnableC0001a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableScheduledFutureC0000c.this.f6e.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f10a.removeCallbacks(RunnableScheduledFutureC0000c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f10a = handler;
                this.f11b = callable;
            }

            @Override // androidx.concurrent.futures.c.InterfaceC0024c
            public Object a(c.a<V> aVar) {
                aVar.a(new RunnableC0001a(), a0.a.a());
                RunnableScheduledFutureC0000c.this.f6e.set(aVar);
                return "HandlerScheduledFuture-" + this.f11b.toString();
            }
        }

        RunnableScheduledFutureC0000c(Handler handler, long j10, Callable<V> callable) {
            this.f7f = j10;
            this.f8g = callable;
            this.f9h = androidx.concurrent.futures.c.a(new a(handler, callable));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            return this.f9h.cancel(z9);
        }

        @Override // java.util.concurrent.Future
        public V get() {
            return this.f9h.get();
        }

        @Override // java.util.concurrent.Future
        public V get(long j10, TimeUnit timeUnit) {
            return this.f9h.get(j10, timeUnit);
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f7f - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.lang.Comparable
        /* renamed from: i */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f9h.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f9h.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            c.a<V> andSet = this.f6e.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.c(this.f8g.call());
                } catch (Exception e10) {
                    andSet.f(e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Handler handler) {
        this.f3e = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f3e + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f3e.post(runnable)) {
            throw a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long uptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        RunnableScheduledFutureC0000c runnableScheduledFutureC0000c = new RunnableScheduledFutureC0000c(this.f3e, uptimeMillis, callable);
        return this.f3e.postAtTime(runnableScheduledFutureC0000c, uptimeMillis) ? runnableScheduledFutureC0000c : b0.f.g(a());
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }
}
