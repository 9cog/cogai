package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
/* compiled from: PG */
/* renamed from: lut  reason: default package */
/* loaded from: classes.dex */
public final class lut extends AbstractExecutorService {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public boolean g;
    public final ThreadFactory i;
    public final boolean j;
    public final Runnable k;
    public final Runnable l;
    public final lur[] m;
    public final lur[] n;
    public final CountDownLatch o;
    public final AtomicReference p;
    private final int q;
    private boolean r;
    private final boolean s;
    private final lus[] t;
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final AtomicInteger d = new AtomicInteger();
    public final AtomicInteger e = new AtomicInteger();
    public final AtomicInteger f = new AtomicInteger();
    public final AtomicBoolean h = new AtomicBoolean();

    public lut(int i, ThreadFactory threadFactory, Runnable runnable, Runnable runnable2) {
        if (i > 0) {
            this.q = Integer.MAX_VALUE;
            this.i = threadFactory;
            this.j = true;
            this.k = runnable;
            this.l = runnable2;
            this.s = true;
            this.o = new CountDownLatch(i);
            int i2 = i + 1;
            lur[] lurVarArr = new lur[i2];
            lur[] lurVarArr2 = new lur[i2];
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                lurVarArr[i4] = new lur(b, i4);
                lurVarArr2[i4] = new lur(a, i4);
            }
            this.m = lurVarArr;
            this.n = lurVarArr2;
            lus[] lusVarArr = new lus[i];
            lur lurVar = lurVarArr[0];
            while (i3 < i) {
                lur lurVar2 = new lur(lurVar, i3);
                lusVarArr[i3] = new lus(this, i3);
                i3++;
                lurVar = lurVar2;
            }
            this.t = lusVarArr;
            this.p = new AtomicReference(lurVar);
            return;
        }
        throw new IllegalArgumentException(a.ak(i, "numThreads must be positive: "));
    }

    private final void b(boolean z) {
        lur lurVar;
        this.r = true;
        while (true) {
            lur lurVar2 = (lur) this.p.get();
            Object obj = lurVar2.a;
            if (obj == a) {
                return;
            }
            if (obj == b && !z) {
                lurVar = this.n[lurVar2.b];
            } else {
                lurVar = this.n[0];
            }
            if (a.s(this.p, lurVar2, lurVar)) {
                while (lurVar2.a != b) {
                    lus lusVar = this.t[lurVar2.b];
                    Thread thread = lusVar.b;
                    lusVar.i = 3;
                    if (thread != null) {
                        LockSupport.unpark(thread);
                    } else {
                        lusVar.a();
                    }
                    lurVar2 = (lur) lurVar2.a;
                }
            }
        }
    }

    public final void a() {
        if (this.s) {
            this.d.decrementAndGet();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.o.await(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i;
        runnable.getClass();
        if (!this.r) {
            if (this.s) {
                if (this.q != Integer.MAX_VALUE) {
                    do {
                        AtomicInteger atomicInteger = this.d;
                        int i2 = this.q;
                        i = atomicInteger.get();
                        if (i != i2) {
                        }
                    } while (!this.d.compareAndSet(i, i + 1));
                } else {
                    this.d.incrementAndGet();
                }
            }
            lur lurVar = new lur(runnable, -1);
            this.c.add(lurVar);
            while (true) {
                lur lurVar2 = (lur) this.p.get();
                Object obj = lurVar2.a;
                if (obj == b) {
                    int i3 = lurVar2.b;
                    int min = Math.min(i3 + 1, this.t.length);
                    if (min == i3 || a.s(this.p, lurVar2, this.m[min])) {
                        return;
                    }
                } else if (obj == a) {
                    if (!this.c.remove(lurVar)) {
                        return;
                    }
                    a();
                    throw new RejectedExecutionException();
                } else {
                    int i4 = lurVar2.b;
                    if (a.s(this.p, lurVar2, (lur) obj)) {
                        lus lusVar = this.t[i4];
                        Thread thread = lusVar.b;
                        lusVar.i = 1;
                        if (thread != null) {
                            LockSupport.unpark(thread);
                            return;
                        }
                        lusVar.h.e.incrementAndGet();
                        lusVar.b();
                        return;
                    }
                }
            }
        }
        throw new RejectedExecutionException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        if (((lur) this.p.get()).a == a) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        if (this.o.getCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        b(false);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        b(true);
        ArrayList arrayList = new ArrayList();
        if (this.h.compareAndSet(false, true)) {
            while (true) {
                lur lurVar = (lur) this.c.poll();
                if (lurVar == null) {
                    break;
                }
                a();
                arrayList.add((Runnable) lurVar.a);
            }
            this.g = true;
            for (lus lusVar : this.t) {
                Thread thread = lusVar.c;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        return arrayList;
    }
}
