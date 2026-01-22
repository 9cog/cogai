package n8;

import i8.a1;
import i8.k2;
import i8.t0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class j<T> extends t0<T> implements kotlin.coroutines.jvm.internal.e, q7.d<T> {

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f12125l = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* renamed from: h  reason: collision with root package name */
    public final i8.g0 f12126h;

    /* renamed from: i  reason: collision with root package name */
    public final q7.d<T> f12127i;

    /* renamed from: j  reason: collision with root package name */
    public Object f12128j;

    /* renamed from: k  reason: collision with root package name */
    public final Object f12129k;

    /* JADX WARN: Multi-variable type inference failed */
    public j(i8.g0 g0Var, q7.d<? super T> dVar) {
        super(-1);
        this.f12126h = g0Var;
        this.f12127i = dVar;
        this.f12128j = k.a();
        this.f12129k = l0.b(getContext());
    }

    private final i8.m<?> n() {
        Object obj = f12125l.get(this);
        if (obj instanceof i8.m) {
            return (i8.m) obj;
        }
        return null;
    }

    @Override // i8.t0
    public void a(Object obj, Throwable th) {
        if (obj instanceof i8.a0) {
            ((i8.a0) obj).f9700b.invoke(th);
        }
    }

    @Override // i8.t0
    public q7.d<T> b() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        q7.d<T> dVar = this.f12127i;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // q7.d
    public q7.g getContext() {
        return this.f12127i.getContext();
    }

    @Override // i8.t0
    public Object i() {
        Object obj = this.f12128j;
        this.f12128j = k.a();
        return obj;
    }

    public final void l() {
        do {
        } while (f12125l.get(this) == k.f12132b);
    }

    public final i8.m<T> m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12125l;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f12125l.set(this, k.f12132b);
                return null;
            } else if (obj instanceof i8.m) {
                if (androidx.concurrent.futures.b.a(f12125l, this, obj, k.f12132b)) {
                    return (i8.m) obj;
                }
            } else if (obj != k.f12132b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean o() {
        return f12125l.get(this) != null;
    }

    public final boolean p(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12125l;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            h0 h0Var = k.f12132b;
            if (kotlin.jvm.internal.k.a(obj, h0Var)) {
                if (androidx.concurrent.futures.b.a(f12125l, this, h0Var, th)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (androidx.concurrent.futures.b.a(f12125l, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void q() {
        l();
        i8.m<?> n10 = n();
        if (n10 != null) {
            n10.r();
        }
    }

    public final Throwable r(i8.l<?> lVar) {
        h0 h0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12125l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            h0Var = k.f12132b;
            if (obj != h0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f12125l, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f12125l, this, h0Var, lVar));
        return null;
    }

    @Override // q7.d
    public void resumeWith(Object obj) {
        q7.g context = this.f12127i.getContext();
        Object d10 = i8.d0.d(obj, null, 1, null);
        if (this.f12126h.Q(context)) {
            this.f12128j = d10;
            this.f9761g = 0;
            this.f12126h.P(context, this);
            return;
        }
        a1 b10 = k2.f9731a.b();
        if (b10.Z()) {
            this.f12128j = d10;
            this.f9761g = 0;
            b10.V(this);
            return;
        }
        b10.X(true);
        try {
            q7.g context2 = getContext();
            Object c10 = l0.c(context2, this.f12129k);
            this.f12127i.resumeWith(obj);
            o7.r rVar = o7.r.f12379a;
            l0.a(context2, c10);
            do {
            } while (b10.c0());
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f12126h + ", " + i8.n0.c(this.f12127i) + ']';
    }
}
