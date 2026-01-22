package n8;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class u<E> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f12163e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12164f = AtomicReferenceFieldUpdater.newUpdater(u.class, Object.class, "_next");

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicLongFieldUpdater f12165g = AtomicLongFieldUpdater.newUpdater(u.class, "_state");

    /* renamed from: h  reason: collision with root package name */
    public static final h0 f12166h = new h0("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a  reason: collision with root package name */
    private final int f12167a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12168b;

    /* renamed from: c  reason: collision with root package name */
    private final int f12169c;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReferenceArray f12170d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | (i10 << 0);
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (i10 << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f12171a;

        public b(int i10) {
            this.f12171a = i10;
        }
    }

    public u(int i10, boolean z9) {
        this.f12167a = i10;
        this.f12168b = z9;
        int i11 = i10 - 1;
        this.f12169c = i11;
        this.f12170d = new AtomicReferenceArray(i10);
        if (!(i11 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i10 & i11) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final u<E> b(long j10) {
        u<E> uVar = new u<>(this.f12167a * 2, this.f12168b);
        int i10 = (int) ((1073741823 & j10) >> 0);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f12169c;
            if ((i10 & i12) == (i11 & i12)) {
                f12165g.set(uVar, f12163e.d(j10, 1152921504606846976L));
                return uVar;
            }
            Object obj = this.f12170d.get(i12 & i10);
            if (obj == null) {
                obj = new b(i10);
            }
            uVar.f12170d.set(uVar.f12169c & i10, obj);
            i10++;
        }
    }

    private final u<E> c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12164f;
        while (true) {
            u<E> uVar = (u) atomicReferenceFieldUpdater.get(this);
            if (uVar != null) {
                return uVar;
            }
            androidx.concurrent.futures.b.a(f12164f, this, null, b(j10));
        }
    }

    private final u<E> e(int i10, E e10) {
        Object obj = this.f12170d.get(this.f12169c & i10);
        if ((obj instanceof b) && ((b) obj).f12171a == i10) {
            this.f12170d.set(i10 & this.f12169c, e10);
            return this;
        }
        return null;
    }

    private final long h() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12165g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = j10 | 1152921504606846976L;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final u<E> k(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12165g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) ((1073741823 & j10) >> 0);
            if ((1152921504606846976L & j10) != 0) {
                return i();
            }
        } while (!f12165g.compareAndSet(this, j10, f12163e.b(j10, i11)));
        this.f12170d.set(this.f12169c & i12, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(E e10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12165g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f12163e.a(j10);
            }
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f12169c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f12168b && this.f12170d.get(i11 & i12) != null) {
                int i13 = this.f12167a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    break;
                }
            } else if (f12165g.compareAndSet(this, j10, f12163e.c(j10, (i11 + 1) & 1073741823))) {
                this.f12170d.set(i11 & i12, e10);
                u<E> uVar = this;
                while ((f12165g.get(uVar) & 1152921504606846976L) != 0 && (uVar = uVar.i().e(i11, e10)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12165g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j10 = f12165g.get(this);
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j10) >> 0)));
    }

    public final boolean g() {
        long j10 = f12165g.get(this);
        return ((int) ((1073741823 & j10) >> 0)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    public final u<E> i() {
        return c(h());
    }

    public final Object j() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12165g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f12166h;
            }
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f12169c;
            if ((i11 & i12) == (i10 & i12)) {
                return null;
            }
            Object obj = this.f12170d.get(i12 & i10);
            if (obj == null) {
                if (this.f12168b) {
                    return null;
                }
            } else if (obj instanceof b) {
                return null;
            } else {
                int i13 = (i10 + 1) & 1073741823;
                if (f12165g.compareAndSet(this, j10, f12163e.b(j10, i13))) {
                    this.f12170d.set(this.f12169c & i10, null);
                    return obj;
                } else if (this.f12168b) {
                    u<E> uVar = this;
                    do {
                        uVar = uVar.k(i10, i13);
                    } while (uVar != null);
                    return obj;
                }
            }
        }
    }
}
