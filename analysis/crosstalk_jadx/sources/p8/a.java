package p8;

import i8.n0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.t;
import n8.c0;
import n8.h0;
import o7.r;
/* loaded from: classes.dex */
public final class a implements Executor, Closeable {

    /* renamed from: l  reason: collision with root package name */
    public static final C0195a f12652l = new C0195a(null);

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f12653m = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: n  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f12654n = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: o  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f12655o = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: p  reason: collision with root package name */
    public static final h0 f12656p = new h0("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;

    /* renamed from: e  reason: collision with root package name */
    public final int f12657e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12658f;

    /* renamed from: g  reason: collision with root package name */
    public final long f12659g;

    /* renamed from: h  reason: collision with root package name */
    public final String f12660h;

    /* renamed from: i  reason: collision with root package name */
    public final p8.d f12661i;

    /* renamed from: j  reason: collision with root package name */
    public final p8.d f12662j;

    /* renamed from: k  reason: collision with root package name */
    public final c0<c> f12663k;
    private volatile long parkedWorkersStack;

    /* renamed from: p8.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0195a {
        private C0195a() {
        }

        public /* synthetic */ C0195a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12664a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f12664a = iArr;
        }
    }

    /* loaded from: classes.dex */
    public final class c extends Thread {

        /* renamed from: m  reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f12665m = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* renamed from: e  reason: collision with root package name */
        public final n f12666e;

        /* renamed from: f  reason: collision with root package name */
        private final t<h> f12667f;

        /* renamed from: g  reason: collision with root package name */
        public d f12668g;

        /* renamed from: h  reason: collision with root package name */
        private long f12669h;

        /* renamed from: i  reason: collision with root package name */
        private long f12670i;
        private volatile int indexInArray;

        /* renamed from: j  reason: collision with root package name */
        private int f12671j;

        /* renamed from: k  reason: collision with root package name */
        public boolean f12672k;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        private c() {
            setDaemon(true);
            this.f12666e = new n();
            this.f12667f = new t<>();
            this.f12668g = d.DORMANT;
            this.nextParkedWorker = a.f12656p;
            this.f12671j = c8.c.f5914e.b();
        }

        public c(a aVar, int i10) {
            this();
            q(i10);
        }

        private final void b(int i10) {
            if (i10 == 0) {
                return;
            }
            a.f12654n.addAndGet(a.this, -2097152L);
            if (this.f12668g != d.TERMINATED) {
                this.f12668g = d.DORMANT;
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && u(d.BLOCKING)) {
                a.this.D();
            }
        }

        private final void d(h hVar) {
            int b10 = hVar.f12684f.b();
            k(b10);
            c(b10);
            a.this.v(hVar);
            b(b10);
        }

        private final h e(boolean z9) {
            h o10;
            h o11;
            if (z9) {
                boolean z10 = m(a.this.f12657e * 2) == 0;
                if (z10 && (o11 = o()) != null) {
                    return o11;
                }
                h g10 = this.f12666e.g();
                if (g10 != null) {
                    return g10;
                }
                if (!z10 && (o10 = o()) != null) {
                    return o10;
                }
            } else {
                h o12 = o();
                if (o12 != null) {
                    return o12;
                }
            }
            return v(3);
        }

        private final h f() {
            h h10 = this.f12666e.h();
            if (h10 == null) {
                h d10 = a.this.f12662j.d();
                return d10 == null ? v(1) : d10;
            }
            return h10;
        }

        public static final AtomicIntegerFieldUpdater j() {
            return f12665m;
        }

        private final void k(int i10) {
            this.f12669h = 0L;
            if (this.f12668g == d.PARKING) {
                this.f12668g = d.BLOCKING;
            }
        }

        private final boolean l() {
            return this.nextParkedWorker != a.f12656p;
        }

        private final void n() {
            if (this.f12669h == 0) {
                this.f12669h = System.nanoTime() + a.this.f12659g;
            }
            LockSupport.parkNanos(a.this.f12659g);
            if (System.nanoTime() - this.f12669h >= 0) {
                this.f12669h = 0L;
                w();
            }
        }

        private final h o() {
            p8.d dVar;
            if (m(2) == 0) {
                h d10 = a.this.f12661i.d();
                if (d10 != null) {
                    return d10;
                }
                dVar = a.this.f12662j;
            } else {
                h d11 = a.this.f12662j.d();
                if (d11 != null) {
                    return d11;
                }
                dVar = a.this.f12661i;
            }
            return dVar.d();
        }

        private final void p() {
            loop0: while (true) {
                boolean z9 = false;
                while (!a.this.isTerminated() && this.f12668g != d.TERMINATED) {
                    h g10 = g(this.f12672k);
                    if (g10 != null) {
                        this.f12670i = 0L;
                        d(g10);
                    } else {
                        this.f12672k = false;
                        if (this.f12670i == 0) {
                            t();
                        } else if (z9) {
                            u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f12670i);
                            this.f12670i = 0L;
                        } else {
                            z9 = true;
                        }
                    }
                }
            }
            u(d.TERMINATED);
        }

        private final boolean s() {
            boolean z9;
            if (this.f12668g != d.CPU_ACQUIRED) {
                a aVar = a.this;
                AtomicLongFieldUpdater atomicLongFieldUpdater = a.f12654n;
                while (true) {
                    long j10 = atomicLongFieldUpdater.get(aVar);
                    if (((int) ((9223367638808264704L & j10) >> 42)) != 0) {
                        if (a.f12654n.compareAndSet(aVar, j10, j10 - 4398046511104L)) {
                            z9 = true;
                            break;
                        }
                    } else {
                        z9 = false;
                        break;
                    }
                }
                if (!z9) {
                    return false;
                }
                this.f12668g = d.CPU_ACQUIRED;
            }
            return true;
        }

        private final void t() {
            if (!l()) {
                a.this.t(this);
                return;
            }
            f12665m.set(this, -1);
            while (l() && f12665m.get(this) == -1 && !a.this.isTerminated() && this.f12668g != d.TERMINATED) {
                u(d.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final h v(int i10) {
            int i11 = (int) (a.f12654n.get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int m10 = m(i11);
            a aVar = a.this;
            long j10 = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                m10++;
                if (m10 > i11) {
                    m10 = 1;
                }
                c b10 = aVar.f12663k.b(m10);
                if (b10 != null && b10 != this) {
                    long n10 = b10.f12666e.n(i10, this.f12667f);
                    if (n10 == -1) {
                        t<h> tVar = this.f12667f;
                        h hVar = tVar.f11466e;
                        tVar.f11466e = null;
                        return hVar;
                    } else if (n10 > 0) {
                        j10 = Math.min(j10, n10);
                    }
                }
            }
            if (j10 == Long.MAX_VALUE) {
                j10 = 0;
            }
            this.f12670i = j10;
            return null;
        }

        private final void w() {
            a aVar = a.this;
            synchronized (aVar.f12663k) {
                if (aVar.isTerminated()) {
                    return;
                }
                if (((int) (a.f12654n.get(aVar) & 2097151)) <= aVar.f12657e) {
                    return;
                }
                if (f12665m.compareAndSet(this, -1, 1)) {
                    int i10 = this.indexInArray;
                    q(0);
                    aVar.u(this, i10, 0);
                    int andDecrement = (int) (a.f12654n.getAndDecrement(aVar) & 2097151);
                    if (andDecrement != i10) {
                        c b10 = aVar.f12663k.b(andDecrement);
                        kotlin.jvm.internal.k.b(b10);
                        c cVar = b10;
                        aVar.f12663k.c(i10, cVar);
                        cVar.q(i10);
                        aVar.u(cVar, andDecrement, i10);
                    }
                    aVar.f12663k.c(andDecrement, null);
                    r rVar = r.f12379a;
                    this.f12668g = d.TERMINATED;
                }
            }
        }

        public final h g(boolean z9) {
            return s() ? e(z9) : f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i10) {
            int i11 = this.f12671j;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f12671j = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        public final void q(int i10) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f12660h);
            sb.append("-worker-");
            sb.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb.toString());
            this.indexInArray = i10;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(d dVar) {
            d dVar2 = this.f12668g;
            boolean z9 = dVar2 == d.CPU_ACQUIRED;
            if (z9) {
                a.f12654n.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f12668g = dVar;
            }
            return z9;
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i10, int i11, long j10, String str) {
        this.f12657e = i10;
        this.f12658f = i11;
        this.f12659g = j10;
        this.f12660h = str;
        if (!(i10 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (!(i11 >= i10)) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (!(i11 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j10 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f12661i = new p8.d();
        this.f12662j = new p8.d();
        this.f12663k = new c0<>((i10 + 1) * 2);
        this.controlState = i10 << 42;
        this._isTerminated = 0;
    }

    private final void B(long j10, boolean z9) {
        if (z9 || J() || G(j10)) {
            return;
        }
        J();
    }

    private final h F(c cVar, h hVar, boolean z9) {
        if (cVar == null || cVar.f12668g == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f12684f.b() == 0 && cVar.f12668g == d.BLOCKING) {
            return hVar;
        }
        cVar.f12672k = true;
        return cVar.f12666e.a(hVar, z9);
    }

    private final boolean G(long j10) {
        int a10;
        a10 = e8.f.a(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0);
        if (a10 < this.f12657e) {
            int c10 = c();
            if (c10 == 1 && this.f12657e > 1) {
                c();
            }
            if (c10 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean I(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f12654n.get(aVar);
        }
        return aVar.G(j10);
    }

    private final boolean J() {
        c r9;
        do {
            r9 = r();
            if (r9 == null) {
                return false;
            }
        } while (!c.j().compareAndSet(r9, -1, 0));
        LockSupport.unpark(r9);
        return true;
    }

    private final boolean b(h hVar) {
        return (hVar.f12684f.b() == 1 ? this.f12662j : this.f12661i).a(hVar);
    }

    private final int c() {
        int a10;
        synchronized (this.f12663k) {
            if (isTerminated()) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12654n;
            long j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 & 2097151);
            a10 = e8.f.a(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
            if (a10 >= this.f12657e) {
                return 0;
            }
            if (i10 >= this.f12658f) {
                return 0;
            }
            int i11 = ((int) (f12654n.get(this) & 2097151)) + 1;
            if (i11 > 0 && this.f12663k.b(i11) == null) {
                c cVar = new c(this, i11);
                this.f12663k.c(i11, cVar);
                if (i11 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    int i12 = a10 + 1;
                    cVar.start();
                    return i12;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private final c i() {
        Thread currentThread = Thread.currentThread();
        c cVar = currentThread instanceof c ? (c) currentThread : null;
        if (cVar == null || !kotlin.jvm.internal.k.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void n(a aVar, Runnable runnable, i iVar, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = l.f12693g;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        aVar.l(runnable, iVar, z9);
    }

    private final int p(c cVar) {
        int h10;
        do {
            Object i10 = cVar.i();
            if (i10 == f12656p) {
                return -1;
            }
            if (i10 == null) {
                return 0;
            }
            cVar = (c) i10;
            h10 = cVar.h();
        } while (h10 == 0);
        return h10;
    }

    private final c r() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12653m;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c b10 = this.f12663k.b((int) (2097151 & j10));
            if (b10 == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int p10 = p(b10);
            if (p10 >= 0 && f12653m.compareAndSet(this, j10, p10 | j11)) {
                b10.r(f12656p);
                return b10;
            }
        }
    }

    public final void D() {
        if (J() || I(this, 0L, 1, null)) {
            return;
        }
        J();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        n(this, runnable, null, false, 6, null);
    }

    public final h h(Runnable runnable, i iVar) {
        long a10 = l.f12692f.a();
        if (runnable instanceof h) {
            h hVar = (h) runnable;
            hVar.f12683e = a10;
            hVar.f12684f = iVar;
            return hVar;
        }
        return new k(runnable, a10, iVar);
    }

    public final boolean isTerminated() {
        return f12655o.get(this) != 0;
    }

    public final void l(Runnable runnable, i iVar, boolean z9) {
        i8.c.a();
        h h10 = h(runnable, iVar);
        boolean z10 = false;
        boolean z11 = h10.f12684f.b() == 1;
        long addAndGet = z11 ? f12654n.addAndGet(this, 2097152L) : 0L;
        c i10 = i();
        h F = F(i10, h10, z9);
        if (F != null && !b(F)) {
            throw new RejectedExecutionException(this.f12660h + " was terminated");
        }
        if (z9 && i10 != null) {
            z10 = true;
        }
        if (z11) {
            B(addAndGet, z10);
        } else if (z10) {
        } else {
            D();
        }
    }

    public final boolean t(c cVar) {
        long j10;
        int h10;
        if (cVar.i() != f12656p) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12653m;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            h10 = cVar.h();
            cVar.r(this.f12663k.b((int) (2097151 & j10)));
        } while (!f12653m.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | h10));
        return true;
    }

    public String toString() {
        StringBuilder sb;
        char c10;
        ArrayList arrayList = new ArrayList();
        int a10 = this.f12663k.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < a10; i15++) {
            c b10 = this.f12663k.b(i15);
            if (b10 != null) {
                int e10 = b10.f12666e.e();
                int i16 = b.f12664a[b10.f12668g.ordinal()];
                if (i16 != 1) {
                    if (i16 == 2) {
                        i11++;
                        sb = new StringBuilder();
                        sb.append(e10);
                        c10 = 'b';
                    } else if (i16 == 3) {
                        i10++;
                        sb = new StringBuilder();
                        sb.append(e10);
                        c10 = 'c';
                    } else if (i16 == 4) {
                        i13++;
                        if (e10 > 0) {
                            sb = new StringBuilder();
                            sb.append(e10);
                            c10 = 'd';
                        }
                    } else if (i16 == 5) {
                        i14++;
                    }
                    sb.append(c10);
                    arrayList.add(sb.toString());
                } else {
                    i12++;
                }
            }
        }
        long j10 = f12654n.get(this);
        return this.f12660h + '@' + n0.b(this) + "[Pool Size {core = " + this.f12657e + ", max = " + this.f12658f + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f12661i.c() + ", global blocking queue size = " + this.f12662j.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f12657e - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final void u(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12653m;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                i12 = i11 == 0 ? p(cVar) : i11;
            }
            if (i12 >= 0 && f12653m.compareAndSet(this, j10, j11 | i12)) {
                return;
            }
        }
    }

    public final void v(h hVar) {
        try {
            hVar.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void y(long j10) {
        int i10;
        h d10;
        if (f12655o.compareAndSet(this, 0, 1)) {
            c i11 = i();
            synchronized (this.f12663k) {
                i10 = (int) (f12654n.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i12 = 1;
                while (true) {
                    c b10 = this.f12663k.b(i12);
                    kotlin.jvm.internal.k.b(b10);
                    c cVar = b10;
                    if (cVar != i11) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f12666e.f(this.f12662j);
                    }
                    if (i12 == i10) {
                        break;
                    }
                    i12++;
                }
            }
            this.f12662j.b();
            this.f12661i.b();
            while (true) {
                if (i11 != null) {
                    d10 = i11.g(true);
                    if (d10 != null) {
                        continue;
                        v(d10);
                    }
                }
                d10 = this.f12661i.d();
                if (d10 == null && (d10 = this.f12662j.d()) == null) {
                    break;
                }
                v(d10);
            }
            if (i11 != null) {
                i11.u(d.TERMINATED);
            }
            f12653m.set(this, 0L);
            f12654n.set(this, 0L);
        }
    }
}
