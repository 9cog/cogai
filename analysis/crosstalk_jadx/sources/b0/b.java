package b0;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b<I, O> extends d<O> implements Runnable {

    /* renamed from: g  reason: collision with root package name */
    private b0.a<? super I, ? extends O> f5453g;

    /* renamed from: h  reason: collision with root package name */
    private final BlockingQueue<Boolean> f5454h = new LinkedBlockingQueue(1);

    /* renamed from: i  reason: collision with root package name */
    private final CountDownLatch f5455i = new CountDownLatch(1);

    /* renamed from: j  reason: collision with root package name */
    private b5.a<? extends I> f5456j;

    /* renamed from: k  reason: collision with root package name */
    volatile b5.a<? extends O> f5457k;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b5.a f5458e;

        a(b5.a aVar) {
            this.f5458e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    b.this.b(f.e(this.f5458e));
                } catch (CancellationException unused) {
                    b.this.cancel(false);
                    b.this.f5457k = null;
                    return;
                } catch (ExecutionException e10) {
                    b.this.c(e10.getCause());
                }
                b.this.f5457k = null;
            } catch (Throwable th) {
                b.this.f5457k = null;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(b0.a<? super I, ? extends O> aVar, b5.a<? extends I> aVar2) {
        this.f5453g = (b0.a) w0.h.k(aVar);
        this.f5456j = (b5.a) w0.h.k(aVar2);
    }

    private void f(Future<?> future, boolean z9) {
        if (future != null) {
            future.cancel(z9);
        }
    }

    private <E> void h(BlockingQueue<E> blockingQueue, E e10) {
        boolean z9 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E i(BlockingQueue<E> blockingQueue) {
        E take;
        boolean z9 = false;
        while (true) {
            try {
                take = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    @Override // b0.d, java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        if (super.cancel(z9)) {
            h(this.f5454h, Boolean.valueOf(z9));
            f(this.f5456j, z9);
            f(this.f5457k, z9);
            return true;
        }
        return false;
    }

    @Override // b0.d, java.util.concurrent.Future
    public O get() {
        if (!isDone()) {
            b5.a<? extends I> aVar = this.f5456j;
            if (aVar != null) {
                aVar.get();
            }
            this.f5455i.await();
            b5.a<? extends O> aVar2 = this.f5457k;
            if (aVar2 != null) {
                aVar2.get();
            }
        }
        return (O) super.get();
    }

    @Override // b0.d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            b5.a<? extends I> aVar = this.f5456j;
            if (aVar != null) {
                long nanoTime = System.nanoTime();
                aVar.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (!this.f5455i.await(j10, timeUnit)) {
                throw new TimeoutException();
            }
            j10 -= Math.max(0L, System.nanoTime() - nanoTime2);
            b5.a<? extends O> aVar2 = this.f5457k;
            if (aVar2 != null) {
                aVar2.get(j10, timeUnit);
            }
        }
        return (O) super.get(j10, timeUnit);
    }

    @Override // java.lang.Runnable
    public void run() {
        b5.a<? extends O> apply;
        try {
            try {
                try {
                    apply = this.f5453g.apply(f.e(this.f5456j));
                    this.f5457k = apply;
                } catch (Throwable th) {
                    this.f5453g = null;
                    this.f5456j = null;
                    this.f5455i.countDown();
                    throw th;
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e10) {
                c(e10.getCause());
            }
        } catch (Error e11) {
            e = e11;
            c(e);
            this.f5453g = null;
            this.f5456j = null;
            this.f5455i.countDown();
            return;
        } catch (UndeclaredThrowableException e12) {
            e = e12.getCause();
            c(e);
            this.f5453g = null;
            this.f5456j = null;
            this.f5455i.countDown();
            return;
        } catch (Exception e13) {
            e = e13;
            c(e);
            this.f5453g = null;
            this.f5456j = null;
            this.f5455i.countDown();
            return;
        }
        if (!isCancelled()) {
            apply.g(new a(apply), a0.a.a());
            this.f5453g = null;
            this.f5456j = null;
            this.f5455i.countDown();
            return;
        }
        apply.cancel(((Boolean) i(this.f5454h)).booleanValue());
        this.f5457k = null;
        this.f5453g = null;
        this.f5456j = null;
        this.f5455i.countDown();
    }
}
