package k8;

import i8.o2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.w;
import n8.e0;
import n8.f0;
import n8.g0;
import n8.h0;
import n8.q0;
import n8.z;
import o7.k;
import o7.r;
import y7.q;
/* loaded from: classes.dex */
public class b<E> implements d<E> {

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f11372e = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f11373f = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f11374g = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* renamed from: h  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f11375h = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: i  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11376i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11377j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11378k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11379l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f11380m = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;

    /* renamed from: b  reason: collision with root package name */
    private final int f11381b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* renamed from: c  reason: collision with root package name */
    public final y7.l<E, r> f11382c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* renamed from: d  reason: collision with root package name */
    private final q<q8.b<?>, Object, Object, y7.l<Throwable, r>> f11383d;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class a implements e<E>, o2 {

        /* renamed from: e  reason: collision with root package name */
        private Object f11384e;

        /* renamed from: f  reason: collision with root package name */
        private i8.m<? super Boolean> f11385f;

        public a() {
            h0 h0Var;
            h0Var = k8.c.f11408p;
            this.f11384e = h0Var;
        }

        private final Object f(i<E> iVar, int i10, long j10, q7.d<? super Boolean> dVar) {
            q7.d b10;
            h0 h0Var;
            h0 h0Var2;
            Boolean a10;
            h0 h0Var3;
            h0 h0Var4;
            h0 h0Var5;
            Object c10;
            b<E> bVar = b.this;
            b10 = r7.c.b(dVar);
            i8.m b11 = i8.o.b(b10);
            try {
                this.f11385f = b11;
                Object r02 = bVar.r0(iVar, i10, j10, this);
                h0Var = k8.c.f11405m;
                if (r02 == h0Var) {
                    bVar.e0(this, iVar, i10);
                } else {
                    h0Var2 = k8.c.f11407o;
                    y7.l<Throwable, r> lVar = null;
                    if (r02 == h0Var2) {
                        if (j10 < bVar.I()) {
                            iVar.b();
                        }
                        i iVar2 = (i) b.f11377j.get(bVar);
                        while (true) {
                            if (bVar.P()) {
                                h();
                                break;
                            }
                            long andIncrement = b.f11373f.getAndIncrement(bVar);
                            int i11 = k8.c.f11394b;
                            long j11 = andIncrement / i11;
                            int i12 = (int) (andIncrement % i11);
                            if (iVar2.f12117g != j11) {
                                i B = bVar.B(j11, iVar2);
                                if (B != null) {
                                    iVar2 = B;
                                }
                            }
                            Object r03 = bVar.r0(iVar2, i12, andIncrement, this);
                            h0Var3 = k8.c.f11405m;
                            if (r03 == h0Var3) {
                                bVar.e0(this, iVar2, i12);
                                break;
                            }
                            h0Var4 = k8.c.f11407o;
                            if (r03 != h0Var4) {
                                h0Var5 = k8.c.f11406n;
                                if (r03 == h0Var5) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                iVar2.b();
                                this.f11384e = r03;
                                this.f11385f = null;
                                a10 = kotlin.coroutines.jvm.internal.b.a(true);
                                y7.l<E, r> lVar2 = bVar.f11382c;
                                if (lVar2 != null) {
                                    lVar = z.a(lVar2, r03, b11.getContext());
                                }
                            } else if (andIncrement < bVar.I()) {
                                iVar2.b();
                            }
                        }
                    } else {
                        iVar.b();
                        this.f11384e = r02;
                        this.f11385f = null;
                        a10 = kotlin.coroutines.jvm.internal.b.a(true);
                        y7.l<E, r> lVar3 = bVar.f11382c;
                        if (lVar3 != null) {
                            lVar = z.a(lVar3, r02, b11.getContext());
                        }
                    }
                    b11.g(a10, lVar);
                }
                Object w9 = b11.w();
                c10 = r7.d.c();
                if (w9 == c10) {
                    kotlin.coroutines.jvm.internal.h.c(dVar);
                }
                return w9;
            } catch (Throwable th) {
                b11.I();
                throw th;
            }
        }

        private final boolean g() {
            this.f11384e = k8.c.z();
            Throwable E = b.this.E();
            if (E == null) {
                return false;
            }
            throw g0.a(E);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            Object a10;
            i8.m<? super Boolean> mVar = this.f11385f;
            kotlin.jvm.internal.k.b(mVar);
            this.f11385f = null;
            this.f11384e = k8.c.z();
            Throwable E = b.this.E();
            if (E == null) {
                k.a aVar = o7.k.f12370e;
                a10 = Boolean.FALSE;
            } else {
                k.a aVar2 = o7.k.f12370e;
                a10 = o7.l.a(E);
            }
            mVar.resumeWith(o7.k.a(a10));
        }

        @Override // k8.e
        public Object a(q7.d<? super Boolean> dVar) {
            boolean g10;
            i<E> iVar;
            h0 h0Var;
            h0 h0Var2;
            h0 h0Var3;
            b<E> bVar = b.this;
            i<E> iVar2 = (i) b.f11377j.get(bVar);
            while (true) {
                if (bVar.P()) {
                    g10 = g();
                    break;
                }
                long andIncrement = b.f11373f.getAndIncrement(bVar);
                int i10 = k8.c.f11394b;
                long j10 = andIncrement / i10;
                int i11 = (int) (andIncrement % i10);
                if (iVar2.f12117g != j10) {
                    i<E> B = bVar.B(j10, iVar2);
                    if (B == null) {
                        continue;
                    } else {
                        iVar = B;
                    }
                } else {
                    iVar = iVar2;
                }
                Object r02 = bVar.r0(iVar, i11, andIncrement, null);
                h0Var = k8.c.f11405m;
                if (r02 == h0Var) {
                    throw new IllegalStateException("unreachable".toString());
                }
                h0Var2 = k8.c.f11407o;
                if (r02 == h0Var2) {
                    if (andIncrement < bVar.I()) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                } else {
                    h0Var3 = k8.c.f11406n;
                    if (r02 == h0Var3) {
                        return f(iVar, i11, andIncrement, dVar);
                    }
                    iVar.b();
                    this.f11384e = r02;
                    g10 = true;
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(g10);
        }

        @Override // i8.o2
        public void e(e0<?> e0Var, int i10) {
            i8.m<? super Boolean> mVar = this.f11385f;
            if (mVar != null) {
                mVar.e(e0Var, i10);
            }
        }

        public final boolean i(E e10) {
            boolean B;
            i8.m<? super Boolean> mVar = this.f11385f;
            kotlin.jvm.internal.k.b(mVar);
            this.f11385f = null;
            this.f11384e = e10;
            Boolean bool = Boolean.TRUE;
            y7.l<E, r> lVar = b.this.f11382c;
            B = k8.c.B(mVar, bool, lVar != null ? z.a(lVar, e10, mVar.getContext()) : null);
            return B;
        }

        public final void j() {
            Object a10;
            i8.m<? super Boolean> mVar = this.f11385f;
            kotlin.jvm.internal.k.b(mVar);
            this.f11385f = null;
            this.f11384e = k8.c.z();
            Throwable E = b.this.E();
            if (E == null) {
                k.a aVar = o7.k.f12370e;
                a10 = Boolean.FALSE;
            } else {
                k.a aVar2 = o7.k.f12370e;
                a10 = o7.l.a(E);
            }
            mVar.resumeWith(o7.k.a(a10));
        }

        @Override // k8.e
        public E next() {
            h0 h0Var;
            h0 h0Var2;
            E e10 = (E) this.f11384e;
            h0Var = k8.c.f11408p;
            if (e10 != h0Var) {
                h0Var2 = k8.c.f11408p;
                this.f11384e = h0Var2;
                if (e10 != k8.c.z()) {
                    return e10;
                }
                throw g0.a(b.this.F());
            }
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k8.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0174b implements o2 {

        /* renamed from: e  reason: collision with root package name */
        private final i8.l<Boolean> f11387e;

        /* renamed from: f  reason: collision with root package name */
        private final /* synthetic */ i8.m<Boolean> f11388f;

        public final i8.l<Boolean> a() {
            return this.f11387e;
        }

        @Override // i8.o2
        public void e(e0<?> e0Var, int i10) {
            this.f11388f.e(e0Var, i10);
        }
    }

    /* loaded from: classes.dex */
    static final class c extends kotlin.jvm.internal.l implements q<q8.b<?>, Object, Object, y7.l<? super Throwable, ? extends r>> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ b<E> f11389e;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class a extends kotlin.jvm.internal.l implements y7.l<Throwable, r> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Object f11390e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ b<E> f11391f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ q8.b<?> f11392g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, b<E> bVar, q8.b<?> bVar2) {
                super(1);
                this.f11390e = obj;
                this.f11391f = bVar;
                this.f11392g = bVar2;
            }

            public final void a(Throwable th) {
                if (this.f11390e != k8.c.z()) {
                    z.b(this.f11391f.f11382c, this.f11390e, this.f11392g.getContext());
                }
            }

            @Override // y7.l
            public /* bridge */ /* synthetic */ r invoke(Throwable th) {
                a(th);
                return r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<E> bVar) {
            super(3);
            this.f11389e = bVar;
        }

        @Override // y7.q
        /* renamed from: a */
        public final y7.l<Throwable, r> b(q8.b<?> bVar, Object obj, Object obj2) {
            return new a(obj2, this.f11389e, bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(int i10, y7.l<? super E, r> lVar) {
        long A;
        h0 h0Var;
        this.f11381b = i10;
        this.f11382c = lVar;
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        A = k8.c.A(i10);
        this.bufferEnd = A;
        this.completedExpandBuffersAndPauseFlag = D();
        i iVar = new i(0L, null, this, 3);
        this.sendSegment = iVar;
        this.receiveSegment = iVar;
        if (U()) {
            iVar = k8.c.f11393a;
            kotlin.jvm.internal.k.c(iVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = iVar;
        this.f11383d = lVar != 0 ? new c(this) : null;
        h0Var = k8.c.f11411s;
        this._closeCause = h0Var;
    }

    private final i<E> A(long j10, i<E> iVar, long j11) {
        Object c10;
        boolean z9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11378k;
        y7.p pVar = (y7.p) k8.c.y();
        do {
            c10 = n8.d.c(iVar, j10, pVar);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                if (e0Var.f12117g >= b10.f12117g) {
                    break;
                } else if (!b10.q()) {
                    z9 = false;
                    continue;
                    break;
                } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                    if (e0Var.m()) {
                        e0Var.k();
                    }
                } else if (b10.m()) {
                    b10.k();
                }
            }
            z9 = true;
            continue;
        } while (!z9);
        if (f0.c(c10)) {
            x();
            Z(j10, iVar);
        } else {
            i<E> iVar2 = (i) f0.b(c10);
            long j12 = iVar2.f12117g;
            if (j12 <= j10) {
                return iVar2;
            }
            int i10 = k8.c.f11394b;
            if (f11374g.compareAndSet(this, j11 + 1, i10 * j12)) {
                K((iVar2.f12117g * i10) - j11);
                return null;
            }
        }
        L(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i<E> B(long j10, i<E> iVar) {
        Object c10;
        boolean z9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11377j;
        y7.p pVar = (y7.p) k8.c.y();
        do {
            c10 = n8.d.c(iVar, j10, pVar);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                z9 = true;
                if (e0Var.f12117g < b10.f12117g) {
                    if (!b10.q()) {
                        z9 = false;
                        continue;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                        if (e0Var.m()) {
                            e0Var.k();
                            continue;
                        } else {
                            continue;
                        }
                    } else if (b10.m()) {
                        b10.k();
                    }
                }
            }
        } while (!z9);
        if (f0.c(c10)) {
            x();
            if (iVar.f12117g * k8.c.f11394b >= I()) {
                return null;
            }
        } else {
            iVar = (i) f0.b(c10);
            if (!U() && j10 <= D() / k8.c.f11394b) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f11378k;
                while (true) {
                    e0 e0Var2 = (e0) atomicReferenceFieldUpdater2.get(this);
                    if (e0Var2.f12117g >= iVar.f12117g || !iVar.q()) {
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, e0Var2, iVar)) {
                        if (e0Var2.m()) {
                            e0Var2.k();
                        }
                    } else if (iVar.m()) {
                        iVar.k();
                    }
                }
            }
            long j11 = iVar.f12117g;
            if (j11 <= j10) {
                return iVar;
            }
            int i10 = k8.c.f11394b;
            v0(j11 * i10);
            if (iVar.f12117g * i10 >= I()) {
                return null;
            }
        }
        iVar.b();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i<E> C(long j10, i<E> iVar) {
        Object c10;
        boolean z9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11376i;
        y7.p pVar = (y7.p) k8.c.y();
        do {
            c10 = n8.d.c(iVar, j10, pVar);
            if (f0.c(c10)) {
                break;
            }
            e0 b10 = f0.b(c10);
            while (true) {
                e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                z9 = true;
                if (e0Var.f12117g < b10.f12117g) {
                    if (!b10.q()) {
                        z9 = false;
                        continue;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, b10)) {
                        if (e0Var.m()) {
                            e0Var.k();
                            continue;
                        } else {
                            continue;
                        }
                    } else if (b10.m()) {
                        b10.k();
                    }
                }
            }
        } while (!z9);
        if (f0.c(c10)) {
            x();
            if (iVar.f12117g * k8.c.f11394b >= G()) {
                return null;
            }
        } else {
            iVar = (i) f0.b(c10);
            long j11 = iVar.f12117g;
            if (j11 <= j10) {
                return iVar;
            }
            int i10 = k8.c.f11394b;
            w0(j11 * i10);
            if (iVar.f12117g * i10 >= G()) {
                return null;
            }
        }
        iVar.b();
        return null;
    }

    private final long D() {
        return f11374g.get(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable F() {
        Throwable E = E();
        return E == null ? new j("Channel was closed") : E;
    }

    private final void K(long j10) {
        boolean z9;
        if ((f11375h.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            do {
                if ((f11375h.get(this) & 4611686018427387904L) != 0) {
                    z9 = true;
                    continue;
                } else {
                    z9 = false;
                    continue;
                }
            } while (z9);
        }
    }

    static /* synthetic */ void L(b bVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bVar.K(j10);
    }

    private final void M() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11380m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? k8.c.f11409q : k8.c.f11410r));
        if (obj == null) {
            return;
        }
        y7.l lVar = (y7.l) w.b(obj, 1);
        ((y7.l) obj).invoke(E());
    }

    private final boolean N(i<E> iVar, int i10, long j10) {
        Object w9;
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        h0 h0Var6;
        h0 h0Var7;
        do {
            w9 = iVar.w(i10);
            if (w9 != null) {
                h0Var2 = k8.c.f11397e;
                if (w9 != h0Var2) {
                    if (w9 == k8.c.f11396d) {
                        return true;
                    }
                    h0Var3 = k8.c.f11402j;
                    if (w9 == h0Var3 || w9 == k8.c.z()) {
                        return false;
                    }
                    h0Var4 = k8.c.f11401i;
                    if (w9 == h0Var4) {
                        return false;
                    }
                    h0Var5 = k8.c.f11400h;
                    if (w9 == h0Var5) {
                        return false;
                    }
                    h0Var6 = k8.c.f11399g;
                    if (w9 == h0Var6) {
                        return true;
                    }
                    h0Var7 = k8.c.f11398f;
                    return w9 != h0Var7 && j10 == G();
                }
            }
            h0Var = k8.c.f11400h;
        } while (!iVar.r(i10, w9, h0Var));
        z();
        return false;
    }

    private final boolean O(long j10, boolean z9) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            w(j10 & 1152921504606846975L);
            if (z9 && J()) {
                return false;
            }
        } else if (i10 != 3) {
            throw new IllegalStateException(("unexpected close status: " + i10).toString());
        } else {
            v(j10 & 1152921504606846975L);
        }
        return true;
    }

    private final boolean Q(long j10) {
        return O(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean S(long j10) {
        return O(j10, false);
    }

    private final boolean U() {
        long D = D();
        return D == 0 || D == Long.MAX_VALUE;
    }

    private final long V(i<E> iVar) {
        h0 h0Var;
        do {
            int i10 = k8.c.f11394b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (iVar.f12117g * k8.c.f11394b) + i10;
                    if (j10 >= G()) {
                        while (true) {
                            Object w9 = iVar.w(i10);
                            if (w9 != null) {
                                h0Var = k8.c.f11397e;
                                if (w9 != h0Var) {
                                    if (w9 == k8.c.f11396d) {
                                        return j10;
                                    }
                                }
                            }
                            if (iVar.r(i10, w9, k8.c.z())) {
                                iVar.p();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                } else {
                    iVar = (i) iVar.g();
                }
            }
        } while (iVar != null);
        return -1L;
    }

    private final void W() {
        long j10;
        long w9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11372e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
            w9 = k8.c.w(1152921504606846975L & j10, 1);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w9));
    }

    private final void X() {
        long j10;
        long w9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11372e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            w9 = k8.c.w(1152921504606846975L & j10, 3);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w9));
    }

    private final void Y() {
        long j10;
        long j11;
        int i10;
        long w9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11372e;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i11 = (int) (j10 >> 60);
            if (i11 == 0) {
                j11 = j10 & 1152921504606846975L;
                i10 = 2;
            } else if (i11 != 1) {
                return;
            } else {
                j11 = j10 & 1152921504606846975L;
                i10 = 3;
            }
            w9 = k8.c.w(j11, i10);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, w9));
    }

    private final void Z(long j10, i<E> iVar) {
        boolean z9;
        i<E> iVar2;
        i<E> iVar3;
        while (iVar.f12117g < j10 && (iVar3 = (i) iVar.e()) != null) {
            iVar = iVar3;
        }
        while (true) {
            if (!iVar.h() || (iVar2 = (i) iVar.e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11378k;
                while (true) {
                    e0 e0Var = (e0) atomicReferenceFieldUpdater.get(this);
                    z9 = true;
                    if (e0Var.f12117g >= iVar.f12117g) {
                        break;
                    } else if (!iVar.q()) {
                        z9 = false;
                        break;
                    } else if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, e0Var, iVar)) {
                        if (e0Var.m()) {
                            e0Var.k();
                        }
                    } else if (iVar.m()) {
                        iVar.k();
                    }
                }
                if (z9) {
                    return;
                }
            } else {
                iVar = iVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(i8.l<? super E> lVar) {
        k.a aVar = o7.k.f12370e;
        lVar.resumeWith(o7.k.a(o7.l.a(F())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(o2 o2Var, i<E> iVar, int i10) {
        d0();
        o2Var.e(iVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(o2 o2Var, i<E> iVar, int i10) {
        o2Var.e(iVar, i10 + k8.c.f11394b);
    }

    static /* synthetic */ <E> Object g0(b<E> bVar, q7.d<? super E> dVar) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        i<E> iVar = (i) f11377j.get(bVar);
        while (!bVar.P()) {
            long andIncrement = f11373f.getAndIncrement(bVar);
            int i10 = k8.c.f11394b;
            long j10 = andIncrement / i10;
            int i11 = (int) (andIncrement % i10);
            if (iVar.f12117g != j10) {
                i<E> B = bVar.B(j10, iVar);
                if (B == null) {
                    continue;
                } else {
                    iVar = B;
                }
            }
            Object r02 = bVar.r0(iVar, i11, andIncrement, null);
            h0Var = k8.c.f11405m;
            if (r02 == h0Var) {
                throw new IllegalStateException("unexpected".toString());
            }
            h0Var2 = k8.c.f11407o;
            if (r02 != h0Var2) {
                h0Var3 = k8.c.f11406n;
                if (r02 == h0Var3) {
                    return bVar.h0(iVar, i11, andIncrement, dVar);
                }
                iVar.b();
                return r02;
            } else if (andIncrement < bVar.I()) {
                iVar.b();
            }
        }
        throw g0.a(bVar.F());
    }

    private final Object h0(i<E> iVar, int i10, long j10, q7.d<? super E> dVar) {
        q7.d b10;
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        Object c10;
        b10 = r7.c.b(dVar);
        i8.m b11 = i8.o.b(b10);
        try {
            Object r02 = r0(iVar, i10, j10, b11);
            h0Var = k8.c.f11405m;
            if (r02 == h0Var) {
                e0(b11, iVar, i10);
            } else {
                h0Var2 = k8.c.f11407o;
                y7.l<Throwable, r> lVar = null;
                lVar = null;
                if (r02 == h0Var2) {
                    if (j10 < I()) {
                        iVar.b();
                    }
                    i iVar2 = (i) f11377j.get(this);
                    while (true) {
                        if (P()) {
                            b0(b11);
                            break;
                        }
                        long andIncrement = f11373f.getAndIncrement(this);
                        int i11 = k8.c.f11394b;
                        long j11 = andIncrement / i11;
                        int i12 = (int) (andIncrement % i11);
                        if (iVar2.f12117g != j11) {
                            i B = B(j11, iVar2);
                            if (B != null) {
                                iVar2 = B;
                            }
                        }
                        r02 = r0(iVar2, i12, andIncrement, b11);
                        h0Var3 = k8.c.f11405m;
                        if (r02 == h0Var3) {
                            i8.m mVar = b11 instanceof o2 ? b11 : null;
                            if (mVar != null) {
                                e0(mVar, iVar2, i12);
                            }
                        } else {
                            h0Var4 = k8.c.f11407o;
                            if (r02 != h0Var4) {
                                h0Var5 = k8.c.f11406n;
                                if (r02 == h0Var5) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                iVar2.b();
                                y7.l<E, r> lVar2 = this.f11382c;
                                if (lVar2 != null) {
                                    lVar = z.a(lVar2, r02, b11.getContext());
                                }
                            } else if (andIncrement < I()) {
                                iVar2.b();
                            }
                        }
                    }
                } else {
                    iVar.b();
                    y7.l<E, r> lVar3 = this.f11382c;
                    if (lVar3 != null) {
                        lVar = z.a(lVar3, r02, b11.getContext());
                    }
                }
                b11.g(r02, lVar);
            }
            Object w9 = b11.w();
            c10 = r7.d.c();
            if (w9 == c10) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return w9;
        } catch (Throwable th) {
            b11.I();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
        r13 = (k8.i) r13.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i0(i<E> iVar) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        y7.l<E, r> lVar = this.f11382c;
        q0 q0Var = null;
        Object b10 = n8.n.b(null, 1, null);
        loop0: do {
            int i10 = k8.c.f11394b - 1;
            while (true) {
                if (-1 >= i10) {
                    break;
                }
                long j10 = (iVar.f12117g * k8.c.f11394b) + i10;
                while (true) {
                    Object w9 = iVar.w(i10);
                    h0Var = k8.c.f11401i;
                    if (w9 == h0Var) {
                        break loop0;
                    } else if (w9 != k8.c.f11396d) {
                        h0Var2 = k8.c.f11397e;
                        if (w9 == h0Var2 || w9 == null) {
                            if (iVar.r(i10, w9, k8.c.z())) {
                                break;
                            }
                        } else if (!(w9 instanceof o2) && !(w9 instanceof p)) {
                            h0Var3 = k8.c.f11399g;
                            if (w9 == h0Var3) {
                                break loop0;
                            }
                            h0Var4 = k8.c.f11398f;
                            if (w9 == h0Var4) {
                                break loop0;
                            }
                            h0Var5 = k8.c.f11399g;
                            if (w9 != h0Var5) {
                                break;
                            }
                        } else if (j10 < G()) {
                            break loop0;
                        } else {
                            o2 o2Var = w9 instanceof p ? ((p) w9).f11425a : (o2) w9;
                            if (iVar.r(i10, w9, k8.c.z())) {
                                if (lVar != null) {
                                    q0Var = z.c(lVar, iVar.v(i10), q0Var);
                                }
                                b10 = n8.n.c(b10, o2Var);
                            }
                        }
                    } else if (j10 < G()) {
                        break loop0;
                    } else if (iVar.r(i10, w9, k8.c.z())) {
                        if (lVar != null) {
                            q0Var = z.c(lVar, iVar.v(i10), q0Var);
                        }
                    }
                }
                iVar.s(i10);
                iVar.p();
                i10--;
            }
        } while (iVar != null);
        if (b10 != null) {
            if (b10 instanceof ArrayList) {
                kotlin.jvm.internal.k.c(b10, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) b10;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    k0((o2) arrayList.get(size));
                }
            } else {
                k0((o2) b10);
            }
        }
        if (q0Var != null) {
            throw q0Var;
        }
    }

    private final void j0(o2 o2Var) {
        l0(o2Var, true);
    }

    private final void k0(o2 o2Var) {
        l0(o2Var, false);
    }

    private final void l0(o2 o2Var, boolean z9) {
        q7.d dVar;
        Object b10;
        if (o2Var instanceof C0174b) {
            dVar = ((C0174b) o2Var).a();
            k.a aVar = o7.k.f12370e;
            b10 = Boolean.FALSE;
        } else if (o2Var instanceof i8.l) {
            dVar = (q7.d) o2Var;
            k.a aVar2 = o7.k.f12370e;
            b10 = o7.l.a(z9 ? F() : H());
        } else if (!(o2Var instanceof m)) {
            if (o2Var instanceof a) {
                ((a) o2Var).j();
                return;
            } else if (o2Var instanceof q8.b) {
                ((q8.b) o2Var).a(this, k8.c.z());
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + o2Var).toString());
            }
        } else {
            dVar = ((m) o2Var).f11424e;
            k.a aVar3 = o7.k.f12370e;
            b10 = g.b(g.f11416b.a(E()));
        }
        dVar.resumeWith(o7.k.a(b10));
    }

    private final boolean m0(long j10) {
        if (S(j10)) {
            return false;
        }
        return !r(j10 & 1152921504606846975L);
    }

    private final boolean n0(Object obj, E e10) {
        boolean B;
        boolean B2;
        if (obj instanceof q8.b) {
            return ((q8.b) obj).a(this, e10);
        }
        if (obj instanceof m) {
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            m mVar = (m) obj;
            i8.m<g<? extends E>> mVar2 = mVar.f11424e;
            g b10 = g.b(g.f11416b.c(e10));
            y7.l<E, r> lVar = this.f11382c;
            B2 = k8.c.B(mVar2, b10, lVar != null ? z.a(lVar, e10, mVar.f11424e.getContext()) : null);
            return B2;
        } else if (obj instanceof a) {
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e10);
        } else if (!(obj instanceof i8.l)) {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        } else {
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            i8.l lVar2 = (i8.l) obj;
            y7.l<E, r> lVar3 = this.f11382c;
            B = k8.c.B(lVar2, e10, lVar3 != null ? z.a(lVar3, e10, lVar2.getContext()) : null);
            return B;
        }
    }

    private final boolean o0(Object obj, i<E> iVar, int i10) {
        i8.l<Boolean> a10;
        Object obj2;
        if (obj instanceof i8.l) {
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            a10 = (i8.l) obj;
            obj2 = r.f12379a;
        } else if (obj instanceof q8.b) {
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            q8.d i11 = ((q8.a) obj).i(this, r.f12379a);
            if (i11 == q8.d.REREGISTER) {
                iVar.s(i10);
            }
            return i11 == q8.d.SUCCESSFUL;
        } else if (!(obj instanceof C0174b)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        } else {
            a10 = ((C0174b) obj).a();
            obj2 = Boolean.TRUE;
        }
        return k8.c.C(a10, obj2, null, 2, null);
    }

    private final boolean p0(i<E> iVar, int i10, long j10) {
        h0 h0Var;
        h0 h0Var2;
        Object w9 = iVar.w(i10);
        if ((w9 instanceof o2) && j10 >= f11373f.get(this)) {
            h0Var = k8.c.f11399g;
            if (iVar.r(i10, w9, h0Var)) {
                if (o0(w9, iVar, i10)) {
                    iVar.A(i10, k8.c.f11396d);
                    return true;
                }
                h0Var2 = k8.c.f11402j;
                iVar.A(i10, h0Var2);
                iVar.x(i10, false);
                return false;
            }
        }
        return q0(iVar, i10, j10);
    }

    private final boolean q0(i<E> iVar, int i10, long j10) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        h0 h0Var6;
        h0 h0Var7;
        h0 h0Var8;
        while (true) {
            Object w9 = iVar.w(i10);
            if (!(w9 instanceof o2)) {
                h0Var3 = k8.c.f11402j;
                if (w9 != h0Var3) {
                    if (w9 != null) {
                        if (w9 != k8.c.f11396d) {
                            h0Var5 = k8.c.f11400h;
                            if (w9 == h0Var5) {
                                break;
                            }
                            h0Var6 = k8.c.f11401i;
                            if (w9 == h0Var6) {
                                break;
                            }
                            h0Var7 = k8.c.f11403k;
                            if (w9 == h0Var7 || w9 == k8.c.z()) {
                                return true;
                            }
                            h0Var8 = k8.c.f11398f;
                            if (w9 != h0Var8) {
                                throw new IllegalStateException(("Unexpected cell state: " + w9).toString());
                            }
                        } else {
                            return true;
                        }
                    } else {
                        h0Var4 = k8.c.f11397e;
                        if (iVar.r(i10, w9, h0Var4)) {
                            return true;
                        }
                    }
                } else {
                    return false;
                }
            } else if (j10 >= f11373f.get(this)) {
                h0Var = k8.c.f11399g;
                if (iVar.r(i10, w9, h0Var)) {
                    if (o0(w9, iVar, i10)) {
                        iVar.A(i10, k8.c.f11396d);
                        return true;
                    }
                    h0Var2 = k8.c.f11402j;
                    iVar.A(i10, h0Var2);
                    iVar.x(i10, false);
                    return false;
                }
            } else if (iVar.r(i10, w9, new p((o2) w9))) {
                return true;
            }
        }
    }

    private final boolean r(long j10) {
        return j10 < D() || j10 < G() + ((long) this.f11381b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r0(i<E> iVar, int i10, long j10, Object obj) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        Object w9 = iVar.w(i10);
        if (w9 == null) {
            if (j10 >= (f11372e.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    h0Var3 = k8.c.f11406n;
                    return h0Var3;
                } else if (iVar.r(i10, w9, obj)) {
                    z();
                    h0Var2 = k8.c.f11405m;
                    return h0Var2;
                }
            }
        } else if (w9 == k8.c.f11396d) {
            h0Var = k8.c.f11401i;
            if (iVar.r(i10, w9, h0Var)) {
                z();
                return iVar.y(i10);
            }
        }
        return s0(iVar, i10, j10, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        r0 = n8.n.c(r0, r4);
        r9.x(r3, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void s(i<E> iVar, long j10) {
        h0 h0Var;
        Object b10 = n8.n.b(null, 1, null);
        loop0: while (iVar != null) {
            int i10 = k8.c.f11394b - 1;
            while (-1 < i10) {
                if ((iVar.f12117g * k8.c.f11394b) + i10 < j10) {
                    break loop0;
                }
                while (true) {
                    Object w9 = iVar.w(i10);
                    if (w9 != null) {
                        h0Var = k8.c.f11397e;
                        if (w9 != h0Var) {
                            if (w9 instanceof p) {
                                if (iVar.r(i10, w9, k8.c.z())) {
                                    w9 = ((p) w9).f11425a;
                                    break;
                                }
                            } else if (!(w9 instanceof o2)) {
                                break;
                            } else if (iVar.r(i10, w9, k8.c.z())) {
                                break;
                            }
                        }
                    }
                    if (iVar.r(i10, w9, k8.c.z())) {
                        iVar.p();
                        break;
                    }
                }
                i10--;
            }
            iVar = (i) iVar.g();
        }
        if (b10 != null) {
            if (!(b10 instanceof ArrayList)) {
                j0((o2) b10);
                return;
            }
            kotlin.jvm.internal.k.c(b10, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) b10;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                j0((o2) arrayList.get(size));
            }
        }
    }

    private final Object s0(i<E> iVar, int i10, long j10, Object obj) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        h0 h0Var6;
        h0 h0Var7;
        h0 h0Var8;
        h0 h0Var9;
        h0 h0Var10;
        h0 h0Var11;
        h0 h0Var12;
        h0 h0Var13;
        h0 h0Var14;
        h0 h0Var15;
        h0 h0Var16;
        while (true) {
            Object w9 = iVar.w(i10);
            if (w9 != null) {
                h0Var5 = k8.c.f11397e;
                if (w9 != h0Var5) {
                    if (w9 == k8.c.f11396d) {
                        h0Var6 = k8.c.f11401i;
                        if (iVar.r(i10, w9, h0Var6)) {
                            z();
                            return iVar.y(i10);
                        }
                    } else {
                        h0Var7 = k8.c.f11402j;
                        if (w9 == h0Var7) {
                            h0Var8 = k8.c.f11407o;
                            return h0Var8;
                        }
                        h0Var9 = k8.c.f11400h;
                        if (w9 == h0Var9) {
                            h0Var10 = k8.c.f11407o;
                            return h0Var10;
                        } else if (w9 == k8.c.z()) {
                            z();
                            h0Var11 = k8.c.f11407o;
                            return h0Var11;
                        } else {
                            h0Var12 = k8.c.f11399g;
                            if (w9 != h0Var12) {
                                h0Var13 = k8.c.f11398f;
                                if (iVar.r(i10, w9, h0Var13)) {
                                    boolean z9 = w9 instanceof p;
                                    if (z9) {
                                        w9 = ((p) w9).f11425a;
                                    }
                                    if (o0(w9, iVar, i10)) {
                                        h0Var16 = k8.c.f11401i;
                                        iVar.A(i10, h0Var16);
                                        z();
                                        return iVar.y(i10);
                                    }
                                    h0Var14 = k8.c.f11402j;
                                    iVar.A(i10, h0Var14);
                                    iVar.x(i10, false);
                                    if (z9) {
                                        z();
                                    }
                                    h0Var15 = k8.c.f11407o;
                                    return h0Var15;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            if (j10 < (f11372e.get(this) & 1152921504606846975L)) {
                h0Var = k8.c.f11400h;
                if (iVar.r(i10, w9, h0Var)) {
                    z();
                    h0Var2 = k8.c.f11407o;
                    return h0Var2;
                }
            } else if (obj == null) {
                h0Var3 = k8.c.f11406n;
                return h0Var3;
            } else if (iVar.r(i10, w9, obj)) {
                z();
                h0Var4 = k8.c.f11405m;
                return h0Var4;
            }
        }
    }

    private final i<E> t() {
        i iVar = f11378k.get(this);
        i iVar2 = (i) f11376i.get(this);
        if (iVar2.f12117g > ((i) iVar).f12117g) {
            iVar = iVar2;
        }
        i iVar3 = (i) f11377j.get(this);
        if (iVar3.f12117g > ((i) iVar).f12117g) {
            iVar = iVar3;
        }
        return (i) n8.d.b((n8.e) iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int t0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z9) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        iVar.B(i10, e10);
        if (z9) {
            return u0(iVar, i10, e10, j10, obj, z9);
        }
        Object w9 = iVar.w(i10);
        if (w9 == null) {
            if (r(j10)) {
                if (iVar.r(i10, null, k8.c.f11396d)) {
                    return 1;
                }
            } else if (obj == null) {
                return 3;
            } else {
                if (iVar.r(i10, null, obj)) {
                    return 2;
                }
            }
        } else if (w9 instanceof o2) {
            iVar.s(i10);
            if (n0(w9, e10)) {
                h0Var3 = k8.c.f11401i;
                iVar.A(i10, h0Var3);
                c0();
                return 0;
            }
            h0Var = k8.c.f11403k;
            Object t9 = iVar.t(i10, h0Var);
            h0Var2 = k8.c.f11403k;
            if (t9 != h0Var2) {
                iVar.x(i10, true);
            }
            return 5;
        }
        return u0(iVar, i10, e10, j10, obj, z9);
    }

    private final int u0(i<E> iVar, int i10, E e10, long j10, Object obj, boolean z9) {
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        h0 h0Var6;
        h0 h0Var7;
        while (true) {
            Object w9 = iVar.w(i10);
            if (w9 != null) {
                h0Var2 = k8.c.f11397e;
                if (w9 != h0Var2) {
                    h0Var3 = k8.c.f11403k;
                    if (w9 == h0Var3) {
                        iVar.s(i10);
                        return 5;
                    }
                    h0Var4 = k8.c.f11400h;
                    if (w9 == h0Var4) {
                        iVar.s(i10);
                        return 5;
                    }
                    h0 z10 = k8.c.z();
                    iVar.s(i10);
                    if (w9 == z10) {
                        x();
                        return 4;
                    }
                    if (w9 instanceof p) {
                        w9 = ((p) w9).f11425a;
                    }
                    if (n0(w9, e10)) {
                        h0Var7 = k8.c.f11401i;
                        iVar.A(i10, h0Var7);
                        c0();
                        return 0;
                    }
                    h0Var5 = k8.c.f11403k;
                    Object t9 = iVar.t(i10, h0Var5);
                    h0Var6 = k8.c.f11403k;
                    if (t9 != h0Var6) {
                        iVar.x(i10, true);
                    }
                    return 5;
                } else if (iVar.r(i10, w9, k8.c.f11396d)) {
                    return 1;
                }
            } else if (!r(j10) || z9) {
                if (z9) {
                    h0Var = k8.c.f11402j;
                    if (iVar.r(i10, null, h0Var)) {
                        iVar.x(i10, false);
                        return 4;
                    }
                } else if (obj == null) {
                    return 3;
                } else {
                    if (iVar.r(i10, null, obj)) {
                        return 2;
                    }
                }
            } else if (iVar.r(i10, null, k8.c.f11396d)) {
                return 1;
            }
        }
    }

    private final void v(long j10) {
        i0(w(j10));
    }

    private final void v0(long j10) {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11373f;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
        } while (!f11373f.compareAndSet(this, j11, j10));
    }

    private final i<E> w(long j10) {
        i<E> t9 = t();
        if (T()) {
            long V = V(t9);
            if (V != -1) {
                y(V);
            }
        }
        s(t9, j10);
        return t9;
    }

    private final void w0(long j10) {
        long j11;
        long w9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11372e;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            long j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
            w9 = k8.c.w(j12, (int) (j11 >> 60));
        } while (!f11372e.compareAndSet(this, j11, w9));
    }

    private final void x() {
        R();
    }

    private final void z() {
        if (U()) {
            return;
        }
        i<E> iVar = (i) f11378k.get(this);
        while (true) {
            long andIncrement = f11374g.getAndIncrement(this);
            int i10 = k8.c.f11394b;
            long j10 = andIncrement / i10;
            int i11 = (I() > andIncrement ? 1 : (I() == andIncrement ? 0 : -1));
            long j11 = iVar.f12117g;
            if (i11 <= 0) {
                if (j11 < j10 && iVar.e() != 0) {
                    Z(j10, iVar);
                }
                L(this, 0L, 1, null);
                return;
            }
            if (j11 != j10) {
                i<E> A = A(j10, iVar, andIncrement);
                if (A == null) {
                    continue;
                } else {
                    iVar = A;
                }
            }
            boolean p02 = p0(iVar, (int) (andIncrement % i10), andIncrement);
            L(this, 0L, 1, null);
            if (p02) {
                return;
            }
        }
    }

    protected final Throwable E() {
        return (Throwable) f11379l.get(this);
    }

    public final long G() {
        return f11373f.get(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Throwable H() {
        Throwable E = E();
        return E == null ? new k("Channel was closed") : E;
    }

    public final long I() {
        return f11372e.get(this) & 1152921504606846975L;
    }

    public final boolean J() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11377j;
            i<E> iVar = (i) atomicReferenceFieldUpdater.get(this);
            long G = G();
            if (I() <= G) {
                return false;
            }
            int i10 = k8.c.f11394b;
            long j10 = G / i10;
            if (iVar.f12117g == j10 || (iVar = B(j10, iVar)) != null) {
                iVar.b();
                if (N(iVar, (int) (G % i10), G)) {
                    return true;
                }
                f11373f.compareAndSet(this, G, G + 1);
            } else if (((i) atomicReferenceFieldUpdater.get(this)).f12117g < j10) {
                return false;
            }
        }
    }

    public boolean P() {
        return Q(f11372e.get(this));
    }

    public boolean R() {
        return S(f11372e.get(this));
    }

    protected boolean T() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k8.n
    public Object a() {
        h0 h0Var;
        i iVar;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        long j10 = f11373f.get(this);
        long j11 = f11372e.get(this);
        if (Q(j11)) {
            return g.f11416b.a(E());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return g.f11416b.b();
        }
        h0Var = k8.c.f11403k;
        i iVar2 = (i) f11377j.get(this);
        while (!P()) {
            long andIncrement = f11373f.getAndIncrement(this);
            int i10 = k8.c.f11394b;
            long j12 = andIncrement / i10;
            int i11 = (int) (andIncrement % i10);
            if (iVar2.f12117g != j12) {
                i B = B(j12, iVar2);
                if (B == null) {
                    continue;
                } else {
                    iVar = B;
                }
            } else {
                iVar = iVar2;
            }
            Object r02 = r0(iVar, i11, andIncrement, h0Var);
            h0Var2 = k8.c.f11405m;
            if (r02 == h0Var2) {
                o2 o2Var = h0Var instanceof o2 ? (o2) h0Var : null;
                if (o2Var != null) {
                    e0(o2Var, iVar, i11);
                }
                x0(andIncrement);
                iVar.p();
                return g.f11416b.b();
            }
            h0Var3 = k8.c.f11407o;
            if (r02 != h0Var3) {
                h0Var4 = k8.c.f11406n;
                if (r02 != h0Var4) {
                    iVar.b();
                    return g.f11416b.c(r02);
                }
                throw new IllegalStateException("unexpected".toString());
            }
            if (andIncrement < I()) {
                iVar.b();
            }
            iVar2 = iVar;
        }
        return g.f11416b.a(E());
    }

    protected void a0() {
    }

    @Override // k8.o
    public boolean b(Throwable th) {
        return u(th, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
        return k8.g.f11416b.c(o7.r.f12379a);
     */
    @Override // k8.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(E e10) {
        h0 h0Var;
        i iVar;
        if (m0(f11372e.get(this))) {
            return g.f11416b.b();
        }
        h0Var = k8.c.f11402j;
        i iVar2 = (i) f11376i.get(this);
        while (true) {
            long andIncrement = f11372e.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean S = S(andIncrement);
            int i10 = k8.c.f11394b;
            long j11 = j10 / i10;
            int i11 = (int) (j10 % i10);
            if (iVar2.f12117g != j11) {
                i C = C(j11, iVar2);
                if (C != null) {
                    iVar = C;
                } else if (S) {
                    break;
                }
            } else {
                iVar = iVar2;
            }
            int t02 = t0(iVar, i11, e10, j10, h0Var, S);
            if (t02 == 0) {
                iVar.b();
                break;
            } else if (t02 == 1) {
                break;
            } else if (t02 != 2) {
                if (t02 == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (t02 != 4) {
                    if (t02 == 5) {
                        iVar.b();
                    }
                    iVar2 = iVar;
                } else if (j10 < G()) {
                    iVar.b();
                }
            } else if (!S) {
                o2 o2Var = h0Var instanceof o2 ? (o2) h0Var : null;
                if (o2Var != null) {
                    f0(o2Var, iVar, i11);
                }
                iVar.p();
                return g.f11416b.b();
            } else {
                iVar.p();
            }
        }
        return g.f11416b.a(H());
    }

    protected void c0() {
    }

    @Override // k8.n
    public Object d(q7.d<? super E> dVar) {
        return g0(this, dVar);
    }

    protected void d0() {
    }

    @Override // k8.n
    public e<E> iterator() {
        return new a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x01da, code lost:
        r3 = (k8.i) r3.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e1, code lost:
        if (r3 != null) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01da A[EDGE_INSN: B:114:0x01da->B:96:0x01da ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        List f10;
        Iterator it;
        int i10;
        int i11;
        char d02;
        h0 h0Var;
        h0 h0Var2;
        boolean a10;
        h0 h0Var3;
        boolean a11;
        h0 h0Var4;
        boolean a12;
        h0 h0Var5;
        boolean a13;
        h0 h0Var6;
        boolean a14;
        h0 h0Var7;
        boolean a15;
        String obj;
        i iVar;
        String str;
        StringBuilder sb = new StringBuilder();
        int i12 = (int) (f11372e.get(this) >> 60);
        if (i12 != 2) {
            str = i12 == 3 ? "cancelled," : "closed,";
            sb.append("capacity=" + this.f11381b + ',');
            sb.append("data=[");
            f10 = p7.n.f(f11377j.get(this), f11376i.get(this), f11378k.get(this));
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : f10) {
                i iVar2 = (i) obj2;
                iVar = k8.c.f11393a;
                if (iVar2 != iVar) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
            if (it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                long j10 = ((i) next).f12117g;
                do {
                    Object next2 = it.next();
                    long j11 = ((i) next2).f12117g;
                    if (j10 > j11) {
                        next = next2;
                        j10 = j11;
                    }
                } while (it.hasNext());
                i iVar3 = (i) next;
                long G = G();
                long I = I();
                loop2: while (true) {
                    i10 = k8.c.f11394b;
                    i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                        }
                        i11++;
                    }
                }
                d02 = h8.q.d0(sb);
                if (d02 == ',') {
                }
                sb.append("]");
                return sb.toString();
            }
            i iVar32 = (i) next;
            long G2 = G();
            long I2 = I();
            loop2: while (true) {
                i10 = k8.c.f11394b;
                i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        break;
                    }
                    long j12 = (iVar32.f12117g * k8.c.f11394b) + i11;
                    int i13 = (j12 > I2 ? 1 : (j12 == I2 ? 0 : -1));
                    if (i13 >= 0 && j12 >= G2) {
                        break loop2;
                    }
                    Object w9 = iVar32.w(i11);
                    Object v9 = iVar32.v(i11);
                    if (w9 instanceof i8.l) {
                        int i14 = (j12 > G2 ? 1 : (j12 == G2 ? 0 : -1));
                        obj = (i14 >= 0 || i13 < 0) ? (i13 >= 0 || i14 < 0) ? "cont" : "send" : "receive";
                    } else if (w9 instanceof q8.b) {
                        int i15 = (j12 > G2 ? 1 : (j12 == G2 ? 0 : -1));
                        obj = (i15 >= 0 || i13 < 0) ? (i13 >= 0 || i15 < 0) ? "select" : "onSend" : "onReceive";
                    } else if (w9 instanceof m) {
                        obj = "receiveCatching";
                    } else if (w9 instanceof C0174b) {
                        obj = "sendBroadcast";
                    } else if (w9 instanceof p) {
                        obj = "EB(" + w9 + ')';
                    } else {
                        h0Var = k8.c.f11398f;
                        if (kotlin.jvm.internal.k.a(w9, h0Var)) {
                            a10 = true;
                        } else {
                            h0Var2 = k8.c.f11399g;
                            a10 = kotlin.jvm.internal.k.a(w9, h0Var2);
                        }
                        if (a10) {
                            obj = "resuming_sender";
                        } else {
                            if (w9 == null) {
                                a11 = true;
                            } else {
                                h0Var3 = k8.c.f11397e;
                                a11 = kotlin.jvm.internal.k.a(w9, h0Var3);
                            }
                            if (a11) {
                                a12 = true;
                            } else {
                                h0Var4 = k8.c.f11401i;
                                a12 = kotlin.jvm.internal.k.a(w9, h0Var4);
                            }
                            if (a12) {
                                a13 = true;
                            } else {
                                h0Var5 = k8.c.f11400h;
                                a13 = kotlin.jvm.internal.k.a(w9, h0Var5);
                            }
                            if (a13) {
                                a14 = true;
                            } else {
                                h0Var6 = k8.c.f11403k;
                                a14 = kotlin.jvm.internal.k.a(w9, h0Var6);
                            }
                            if (a14) {
                                a15 = true;
                            } else {
                                h0Var7 = k8.c.f11402j;
                                a15 = kotlin.jvm.internal.k.a(w9, h0Var7);
                            }
                            if (a15 ? true : kotlin.jvm.internal.k.a(w9, k8.c.z())) {
                                i11++;
                            } else {
                                obj = w9.toString();
                            }
                        }
                    }
                    sb.append(v9 != null ? '(' + obj + ',' + v9 + ")," : obj + ',');
                    i11++;
                }
            }
            d02 = h8.q.d0(sb);
            if (d02 == ',') {
                kotlin.jvm.internal.k.d(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
            }
            sb.append("]");
            return sb.toString();
        }
        sb.append(str);
        sb.append("capacity=" + this.f11381b + ',');
        sb.append("data=[");
        f10 = p7.n.f(f11377j.get(this), f11376i.get(this), f11378k.get(this));
        ArrayList arrayList2 = new ArrayList();
        while (r2.hasNext()) {
        }
        it = arrayList2.iterator();
        if (it.hasNext()) {
        }
    }

    protected boolean u(Throwable th, boolean z9) {
        h0 h0Var;
        if (z9) {
            W();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11379l;
        h0Var = k8.c.f11411s;
        boolean a10 = androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, h0Var, th);
        if (z9) {
            X();
        } else {
            Y();
        }
        x();
        a0();
        if (a10) {
            M();
        }
        return a10;
    }

    public final void x0(long j10) {
        int i10;
        long j11;
        long v9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long v10;
        long j12;
        long v11;
        if (U()) {
            return;
        }
        do {
        } while (D() <= j10);
        i10 = k8.c.f11395c;
        for (int i11 = 0; i11 < i10; i11++) {
            long D = D();
            if (D == (f11375h.get(this) & 4611686018427387903L) && D == D()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11375h;
        do {
            j11 = atomicLongFieldUpdater2.get(this);
            v9 = k8.c.v(j11 & 4611686018427387903L, true);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j11, v9));
        while (true) {
            long D2 = D();
            atomicLongFieldUpdater = f11375h;
            long j13 = atomicLongFieldUpdater.get(this);
            long j14 = j13 & 4611686018427387903L;
            boolean z9 = (4611686018427387904L & j13) != 0;
            if (D2 == j14 && D2 == D()) {
                break;
            } else if (!z9) {
                v10 = k8.c.v(j14, true);
                atomicLongFieldUpdater.compareAndSet(this, j13, v10);
            }
        }
        do {
            j12 = atomicLongFieldUpdater.get(this);
            v11 = k8.c.v(j12 & 4611686018427387903L, false);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j12, v11));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void y(long j10) {
        h0 h0Var;
        q0 d10;
        i<E> iVar = (i) f11377j.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11373f;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(this.f11381b + j11, D())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, j11 + 1)) {
                int i10 = k8.c.f11394b;
                long j12 = j11 / i10;
                int i11 = (int) (j11 % i10);
                if (iVar.f12117g != j12) {
                    i<E> B = B(j12, iVar);
                    if (B == null) {
                        continue;
                    } else {
                        iVar = B;
                    }
                }
                Object r02 = r0(iVar, i11, j11, null);
                h0Var = k8.c.f11407o;
                if (r02 != h0Var) {
                    iVar.b();
                    y7.l<E, r> lVar = this.f11382c;
                    if (lVar != null && (d10 = z.d(lVar, r02, null, 2, null)) != null) {
                        throw d10;
                    }
                } else if (j11 < I()) {
                    iVar.b();
                }
            }
        }
    }
}
