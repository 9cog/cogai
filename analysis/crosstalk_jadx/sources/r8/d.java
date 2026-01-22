package r8;

import i8.o2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.h;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import n8.e0;
import n8.f0;
import n8.h0;
import o7.r;
import y7.l;
import y7.p;
/* loaded from: classes.dex */
public class d {

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15179c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "head");

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f15180d = AtomicLongFieldUpdater.newUpdater(d.class, "deqIdx");

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15181e = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "tail");

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f15182f = AtomicLongFieldUpdater.newUpdater(d.class, "enqIdx");

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f15183g = AtomicIntegerFieldUpdater.newUpdater(d.class, "_availablePermits");
    private volatile int _availablePermits;

    /* renamed from: a  reason: collision with root package name */
    private final int f15184a;

    /* renamed from: b  reason: collision with root package name */
    private final l<Throwable, r> f15185b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public /* synthetic */ class a extends j implements p<Long, f, f> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f15186e = new a();

        a() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final f d(long j10, f fVar) {
            f h10;
            h10 = e.h(j10, fVar);
            return h10;
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ f invoke(Long l10, f fVar) {
            return d(l10.longValue(), fVar);
        }
    }

    /* loaded from: classes.dex */
    static final class b extends kotlin.jvm.internal.l implements l<Throwable, r> {
        b() {
            super(1);
        }

        public final void a(Throwable th) {
            d.this.h();
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ r invoke(Throwable th) {
            a(th);
            return r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public /* synthetic */ class c extends j implements p<Long, f, f> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f15188e = new c();

        c() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final f d(long j10, f fVar) {
            f h10;
            h10 = e.h(j10, fVar);
            return h10;
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ f invoke(Long l10, f fVar) {
            return d(l10.longValue(), fVar);
        }
    }

    public d(int i10, int i11) {
        this.f15184a = i10;
        boolean z9 = true;
        if (!(i10 > 0)) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (!((i11 < 0 || i11 > i10) ? false : false)) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        f fVar = new f(0L, null, 2);
        this.head = fVar;
        this.tail = fVar;
        this._availablePermits = i10 - i11;
        this.f15185b = new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0051, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
        r10 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean d(o2 o2Var) {
        int i10;
        Object c10;
        int i11;
        h0 h0Var;
        h0 h0Var2;
        boolean z9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15181e;
        f fVar = (f) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f15182f.getAndIncrement(this);
        a aVar = a.f15186e;
        i10 = e.f15194f;
        long j10 = andIncrement / i10;
        do {
            c10 = n8.d.c(fVar, j10, aVar);
            if (!f0.c(c10)) {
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
            } else {
                break;
            }
        } while (!z9);
        f fVar2 = (f) f0.b(c10);
        i11 = e.f15194f;
        int i12 = (int) (andIncrement % i11);
        if (h.a(fVar2.r(), i12, null, o2Var)) {
            o2Var.e(fVar2, i12);
            return true;
        }
        h0Var = e.f15190b;
        h0Var2 = e.f15191c;
        if (h.a(fVar2.r(), i12, h0Var, h0Var2)) {
            if (o2Var instanceof i8.l) {
                k.c(o2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                ((i8.l) o2Var).g(r.f12379a, this.f15185b);
                return true;
            } else if (o2Var instanceof q8.b) {
                ((q8.b) o2Var).d(r.f12379a);
                return true;
            } else {
                throw new IllegalStateException(("unexpected: " + o2Var).toString());
            }
        }
        return false;
    }

    private final void e() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        int i11;
        do {
            atomicIntegerFieldUpdater = f15183g;
            i10 = atomicIntegerFieldUpdater.get(this);
            i11 = this.f15184a;
            if (i10 <= i11) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
    }

    private final int f() {
        int andDecrement;
        do {
            andDecrement = f15183g.getAndDecrement(this);
        } while (andDecrement > this.f15184a);
        return andDecrement;
    }

    private final boolean j(Object obj) {
        if (!(obj instanceof i8.l)) {
            if (obj instanceof q8.b) {
                return ((q8.b) obj).a(this, r.f12379a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        i8.l lVar = (i8.l) obj;
        Object d10 = lVar.d(r.f12379a, null, this.f15185b);
        if (d10 != null) {
            lVar.k(d10);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x004f, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean k() {
        int i10;
        Object c10;
        int i11;
        h0 h0Var;
        h0 h0Var2;
        int i12;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        boolean z9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15179c;
        f fVar = (f) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f15180d.getAndIncrement(this);
        i10 = e.f15194f;
        long j10 = andIncrement / i10;
        c cVar = c.f15188e;
        do {
            c10 = n8.d.c(fVar, j10, cVar);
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
        } while (!z9);
        f fVar2 = (f) f0.b(c10);
        fVar2.b();
        if (fVar2.f12117g > j10) {
            return false;
        }
        i11 = e.f15194f;
        int i13 = (int) (andIncrement % i11);
        h0Var = e.f15190b;
        Object andSet = fVar2.r().getAndSet(i13, h0Var);
        if (andSet != null) {
            h0Var2 = e.f15193e;
            if (andSet == h0Var2) {
                return false;
            }
            return j(andSet);
        }
        i12 = e.f15189a;
        for (int i14 = 0; i14 < i12; i14++) {
            Object obj = fVar2.r().get(i13);
            h0Var5 = e.f15191c;
            if (obj == h0Var5) {
                return true;
            }
        }
        h0Var3 = e.f15190b;
        h0Var4 = e.f15192d;
        return !h.a(fVar2.r(), i13, h0Var3, h0Var4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c(i8.l<? super r> lVar) {
        while (f() <= 0) {
            k.c(lVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (d((o2) lVar)) {
                return;
            }
        }
        lVar.g(r.f12379a, this.f15185b);
    }

    public int g() {
        return Math.max(f15183g.get(this), 0);
    }

    public void h() {
        do {
            int andIncrement = f15183g.getAndIncrement(this);
            if (andIncrement >= this.f15184a) {
                e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f15184a).toString());
            } else if (andIncrement >= 0) {
                return;
            }
        } while (!k());
    }

    public boolean i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15183g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > this.f15184a) {
                e();
            } else if (i10 <= 0) {
                return false;
            } else {
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
