package i8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class b1 extends c1 implements r0 {

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9704j = AtomicReferenceFieldUpdater.newUpdater(b1.class, Object.class, "_queue");

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9705k = AtomicReferenceFieldUpdater.newUpdater(b1.class, Object.class, "_delayed");

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9706l = AtomicIntegerFieldUpdater.newUpdater(b1.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* loaded from: classes.dex */
    public static abstract class a implements Runnable, Comparable<a>, x0, n8.o0 {
        private volatile Object _heap;

        /* renamed from: e  reason: collision with root package name */
        public long f9707e;

        /* renamed from: f  reason: collision with root package name */
        private int f9708f;

        @Override // i8.x0
        public final void dispose() {
            n8.h0 h0Var;
            n8.h0 h0Var2;
            synchronized (this) {
                Object obj = this._heap;
                h0Var = e1.f9714a;
                if (obj == h0Var) {
                    return;
                }
                b bVar = obj instanceof b ? (b) obj : null;
                if (bVar != null) {
                    bVar.g(this);
                }
                h0Var2 = e1.f9714a;
                this._heap = h0Var2;
                o7.r rVar = o7.r.f12379a;
            }
        }

        @Override // n8.o0
        public void g(n8.n0<?> n0Var) {
            n8.h0 h0Var;
            Object obj = this._heap;
            h0Var = e1.f9714a;
            if (!(obj != h0Var)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = n0Var;
        }

        @Override // n8.o0
        public int getIndex() {
            return this.f9708f;
        }

        @Override // n8.o0
        public n8.n0<?> k() {
            Object obj = this._heap;
            if (obj instanceof n8.n0) {
                return (n8.n0) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* renamed from: m */
        public int compareTo(a aVar) {
            int i10 = ((this.f9707e - aVar.f9707e) > 0L ? 1 : ((this.f9707e - aVar.f9707e) == 0L ? 0 : -1));
            if (i10 > 0) {
                return 1;
            }
            return i10 < 0 ? -1 : 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0040 A[Catch: all -> 0x0048, TryCatch #1 {, blocks: (B:3:0x0001, B:8:0x000c, B:12:0x001a, B:29:0x0045, B:9:0x000d, B:17:0x0021, B:25:0x0037, B:27:0x0040, B:28:0x0042, B:18:0x0024, B:22:0x002e), top: B:37:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int n(long j10, b bVar, b1 b1Var) {
            n8.h0 h0Var;
            long j11;
            long j12;
            int i10;
            synchronized (this) {
                Object obj = this._heap;
                h0Var = e1.f9714a;
                if (obj == h0Var) {
                    i10 = 2;
                } else {
                    synchronized (bVar) {
                        a b10 = bVar.b();
                        if (b1Var.m0()) {
                            return 1;
                        }
                        if (b10 != null) {
                            long j13 = b10.f9707e;
                            if (j13 - j10 < 0) {
                                j10 = j13;
                            }
                            if (j10 - bVar.f9709c > 0) {
                            }
                            j11 = this.f9707e;
                            j12 = bVar.f9709c;
                            if (j11 - j12 < 0) {
                                this.f9707e = j12;
                            }
                            bVar.a(this);
                            i10 = 0;
                        }
                        bVar.f9709c = j10;
                        j11 = this.f9707e;
                        j12 = bVar.f9709c;
                        if (j11 - j12 < 0) {
                        }
                        bVar.a(this);
                        i10 = 0;
                    }
                }
                return i10;
            }
        }

        public final boolean o(long j10) {
            return j10 - this.f9707e >= 0;
        }

        @Override // n8.o0
        public void setIndex(int i10) {
            this.f9708f = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f9707e + ']';
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends n8.n0<a> {

        /* renamed from: c  reason: collision with root package name */
        public long f9709c;

        public b(long j10) {
            this.f9709c = j10;
        }
    }

    private final void i0() {
        n8.h0 h0Var;
        n8.h0 h0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9704j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f9704j;
                h0Var = e1.f9715b;
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, null, h0Var)) {
                    return;
                }
            } else if (obj instanceof n8.u) {
                ((n8.u) obj).d();
                return;
            } else {
                h0Var2 = e1.f9715b;
                if (obj == h0Var2) {
                    return;
                }
                n8.u uVar = new n8.u(8, true);
                kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                uVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f9704j, this, obj, uVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable j0() {
        n8.h0 h0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9704j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof n8.u) {
                kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                n8.u uVar = (n8.u) obj;
                Object j10 = uVar.j();
                if (j10 != n8.u.f12166h) {
                    return (Runnable) j10;
                }
                androidx.concurrent.futures.b.a(f9704j, this, obj, uVar.i());
            } else {
                h0Var = e1.f9715b;
                if (obj == h0Var) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f9704j, this, obj, null)) {
                    kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean l0(Runnable runnable) {
        n8.h0 h0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9704j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f9704j, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof n8.u) {
                kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                n8.u uVar = (n8.u) obj;
                int a10 = uVar.a(runnable);
                if (a10 == 0) {
                    return true;
                }
                if (a10 == 1) {
                    androidx.concurrent.futures.b.a(f9704j, this, obj, uVar.i());
                } else if (a10 == 2) {
                    return false;
                }
            } else {
                h0Var = e1.f9715b;
                if (obj == h0Var) {
                    return false;
                }
                n8.u uVar2 = new n8.u(8, true);
                kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                uVar2.a((Runnable) obj);
                uVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f9704j, this, obj, uVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m0() {
        return f9706l.get(this) != 0;
    }

    private final void o0() {
        a i10;
        c.a();
        long nanoTime = System.nanoTime();
        while (true) {
            b bVar = (b) f9705k.get(this);
            if (bVar == null || (i10 = bVar.i()) == null) {
                return;
            }
            f0(nanoTime, i10);
        }
    }

    private final int r0(long j10, a aVar) {
        if (m0()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9705k;
        b bVar = (b) atomicReferenceFieldUpdater.get(this);
        if (bVar == null) {
            androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, null, new b(j10));
            Object obj = atomicReferenceFieldUpdater.get(this);
            kotlin.jvm.internal.k.b(obj);
            bVar = (b) obj;
        }
        return aVar.n(j10, bVar, this);
    }

    private final void s0(boolean z9) {
        f9706l.set(this, z9 ? 1 : 0);
    }

    private final boolean t0(a aVar) {
        b bVar = (b) f9705k.get(this);
        return (bVar != null ? bVar.e() : null) == aVar;
    }

    @Override // i8.g0
    public final void P(q7.g gVar, Runnable runnable) {
        k0(runnable);
    }

    @Override // i8.a1
    protected long W() {
        a e10;
        long b10;
        n8.h0 h0Var;
        if (super.W() == 0) {
            return 0L;
        }
        Object obj = f9704j.get(this);
        if (obj != null) {
            if (!(obj instanceof n8.u)) {
                h0Var = e1.f9715b;
                return obj == h0Var ? Long.MAX_VALUE : 0L;
            } else if (!((n8.u) obj).g()) {
                return 0L;
            }
        }
        b bVar = (b) f9705k.get(this);
        if (bVar == null || (e10 = bVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = e10.f9707e;
        c.a();
        b10 = e8.f.b(j10 - System.nanoTime(), 0L);
        return b10;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053  */
    @Override // i8.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long b0() {
        Runnable j02;
        a aVar;
        if (c0()) {
            return 0L;
        }
        b bVar = (b) f9705k.get(this);
        if (bVar == null || bVar.d()) {
            j02 = j0();
            if (j02 == null) {
                j02.run();
                return 0L;
            }
            return W();
        }
        c.a();
        long nanoTime = System.nanoTime();
        do {
            synchronized (bVar) {
                a b10 = bVar.b();
                aVar = null;
                if (b10 != null) {
                    a aVar2 = b10;
                    if (aVar2.o(nanoTime) ? l0(aVar2) : false) {
                        aVar = bVar.h(0);
                    }
                }
            }
        } while (aVar != null);
        j02 = j0();
        if (j02 == null) {
        }
    }

    public void k0(Runnable runnable) {
        if (l0(runnable)) {
            g0();
        } else {
            o0.f9745m.k0(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean n0() {
        n8.h0 h0Var;
        if (a0()) {
            b bVar = (b) f9705k.get(this);
            if (bVar == null || bVar.d()) {
                Object obj = f9704j.get(this);
                if (obj != null) {
                    if (obj instanceof n8.u) {
                        return ((n8.u) obj).g();
                    }
                    h0Var = e1.f9715b;
                    if (obj != h0Var) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p0() {
        f9704j.set(this, null);
        f9705k.set(this, null);
    }

    public final void q0(long j10, a aVar) {
        int r02 = r0(j10, aVar);
        if (r02 == 0) {
            if (t0(aVar)) {
                g0();
            }
        } else if (r02 == 1) {
            f0(j10, aVar);
        } else if (r02 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @Override // i8.a1
    public void shutdown() {
        k2.f9731a.c();
        s0(true);
        i0();
        do {
        } while (b0() <= 0);
        o0();
    }
}
