package i8;

import i8.q1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public class m<T> extends t0<T> implements l<T>, kotlin.coroutines.jvm.internal.e, o2 {

    /* renamed from: j  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f9735j = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decisionAndIndex");

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9736k = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state");

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9737l = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: h  reason: collision with root package name */
    private final q7.d<T> f9738h;

    /* renamed from: i  reason: collision with root package name */
    private final q7.g f9739i;

    /* JADX WARN: Multi-variable type inference failed */
    public m(q7.d<? super T> dVar, int i10) {
        super(i10);
        this.f9738h = dVar;
        this.f9739i = dVar.getContext();
        this._decisionAndIndex = 536870911;
        this._state = d.f9711e;
    }

    private final x0 A() {
        q1 q1Var = (q1) getContext().b(q1.f9756b);
        if (q1Var == null) {
            return null;
        }
        x0 d10 = q1.a.d(q1Var, true, false, new q(this), 2, null);
        androidx.concurrent.futures.b.a(f9737l, this, null, d10);
        return d10;
    }

    private final void B(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof d)) {
                if (obj2 instanceof j ? true : obj2 instanceof n8.e0) {
                    F(obj, obj2);
                } else {
                    boolean z9 = obj2 instanceof z;
                    if (z9) {
                        z zVar = (z) obj2;
                        if (!zVar.b()) {
                            F(obj, obj2);
                        }
                        if (obj2 instanceof p) {
                            if (!z9) {
                                zVar = null;
                            }
                            Throwable th = zVar != null ? zVar.f9796a : null;
                            if (obj instanceof j) {
                                m((j) obj, th);
                                return;
                            }
                            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            o((n8.e0) obj, th);
                            return;
                        }
                        return;
                    } else if (obj2 instanceof y) {
                        y yVar = (y) obj2;
                        if (yVar.f9783b != null) {
                            F(obj, obj2);
                        }
                        if (obj instanceof n8.e0) {
                            return;
                        }
                        kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        j jVar = (j) obj;
                        if (yVar.c()) {
                            m(jVar, yVar.f9786e);
                            return;
                        } else {
                            if (androidx.concurrent.futures.b.a(f9736k, this, obj2, y.b(yVar, null, jVar, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else if (obj instanceof n8.e0) {
                        return;
                    } else {
                        kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (androidx.concurrent.futures.b.a(f9736k, this, obj2, new y(obj2, (j) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (androidx.concurrent.futures.b.a(f9736k, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean D() {
        if (u0.c(this.f9761g)) {
            q7.d<T> dVar = this.f9738h;
            kotlin.jvm.internal.k.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((n8.j) dVar).o()) {
                return true;
            }
        }
        return false;
    }

    private final j E(y7.l<? super Throwable, o7.r> lVar) {
        return lVar instanceof j ? (j) lVar : new n1(lVar);
    }

    private final void F(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void K(Object obj, int i10, y7.l<? super Throwable, o7.r> lVar) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof d2)) {
                if (obj2 instanceof p) {
                    p pVar = (p) obj2;
                    if (pVar.c()) {
                        if (lVar != null) {
                            n(lVar, pVar.f9796a);
                            return;
                        }
                        return;
                    }
                }
                l(obj);
                throw new o7.d();
            }
        } while (!androidx.concurrent.futures.b.a(f9736k, this, obj2, M((d2) obj2, obj, i10, lVar, null)));
        s();
        t(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void L(m mVar, Object obj, int i10, y7.l lVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        mVar.K(obj, i10, lVar);
    }

    private final Object M(d2 d2Var, Object obj, int i10, y7.l<? super Throwable, o7.r> lVar, Object obj2) {
        if (obj instanceof z) {
            return obj;
        }
        if (u0.b(i10) || obj2 != null) {
            if (lVar == null && !(d2Var instanceof j) && obj2 == null) {
                return obj;
            }
            return new y(obj, d2Var instanceof j ? (j) d2Var : null, lVar, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean N() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9735j;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f9735j.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final n8.h0 O(Object obj, Object obj2, y7.l<? super Throwable, o7.r> lVar) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof d2)) {
                if ((obj3 instanceof y) && obj2 != null && ((y) obj3).f9785d == obj2) {
                    return n.f9742a;
                }
                return null;
            }
        } while (!androidx.concurrent.futures.b.a(f9736k, this, obj3, M((d2) obj3, obj, this.f9761g, lVar, obj2)));
        s();
        return n.f9742a;
    }

    private final boolean P() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9735j;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f9735j.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void l(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void o(n8.e0<?> e0Var, Throwable th) {
        int i10 = f9735j.get(this) & 536870911;
        if (!(i10 != 536870911)) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
        try {
            e0Var.o(i10, th, getContext());
        } catch (Throwable th2) {
            q7.g context = getContext();
            i0.a(context, new c0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean q(Throwable th) {
        if (D()) {
            q7.d<T> dVar = this.f9738h;
            kotlin.jvm.internal.k.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            return ((n8.j) dVar).p(th);
        }
        return false;
    }

    private final void s() {
        if (D()) {
            return;
        }
        r();
    }

    private final void t(int i10) {
        if (N()) {
            return;
        }
        u0.a(this, i10);
    }

    private final x0 v() {
        return (x0) f9737l.get(this);
    }

    private final String y() {
        Object x9 = x();
        return x9 instanceof d2 ? "Active" : x9 instanceof p ? "Cancelled" : "Completed";
    }

    public boolean C() {
        return !(x() instanceof d2);
    }

    protected String G() {
        return "CancellableContinuation";
    }

    public final void H(Throwable th) {
        if (q(th)) {
            return;
        }
        p(th);
        s();
    }

    public final void I() {
        Throwable r9;
        q7.d<T> dVar = this.f9738h;
        n8.j jVar = dVar instanceof n8.j ? (n8.j) dVar : null;
        if (jVar == null || (r9 = jVar.r(this)) == null) {
            return;
        }
        r();
        p(r9);
    }

    public final boolean J() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof y) && ((y) obj).f9785d != null) {
            r();
            return false;
        }
        f9735j.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, d.f9711e);
        return true;
    }

    @Override // i8.t0
    public void a(Object obj, Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof z) {
                return;
            }
            if (obj2 instanceof y) {
                y yVar = (y) obj2;
                if (!(!yVar.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.concurrent.futures.b.a(f9736k, this, obj2, y.b(yVar, null, null, null, null, th, 15, null))) {
                    yVar.d(this, th);
                    return;
                }
            } else if (androidx.concurrent.futures.b.a(f9736k, this, obj2, new y(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // i8.t0
    public final q7.d<T> b() {
        return this.f9738h;
    }

    @Override // i8.t0
    public Throwable c(Object obj) {
        Throwable c10 = super.c(obj);
        if (c10 != null) {
            return c10;
        }
        return null;
    }

    @Override // i8.l
    public Object d(T t9, Object obj, y7.l<? super Throwable, o7.r> lVar) {
        return O(t9, obj, lVar);
    }

    @Override // i8.o2
    public void e(n8.e0<?> e0Var, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f9735j;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (!((i11 & 536870911) == 536870911)) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        B(e0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i8.t0
    public <T> T f(Object obj) {
        return obj instanceof y ? (T) ((y) obj).f9782a : obj;
    }

    @Override // i8.l
    public void g(T t9, y7.l<? super Throwable, o7.r> lVar) {
        K(t9, this.f9761g, lVar);
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        q7.d<T> dVar = this.f9738h;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // q7.d
    public q7.g getContext() {
        return this.f9739i;
    }

    @Override // i8.t0
    public Object i() {
        return x();
    }

    @Override // i8.l
    public void j(y7.l<? super Throwable, o7.r> lVar) {
        B(E(lVar));
    }

    @Override // i8.l
    public void k(Object obj) {
        t(this.f9761g);
    }

    public final void m(j jVar, Throwable th) {
        try {
            jVar.g(th);
        } catch (Throwable th2) {
            q7.g context = getContext();
            i0.a(context, new c0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(y7.l<? super Throwable, o7.r> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            q7.g context = getContext();
            i0.a(context, new c0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public boolean p(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9736k;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            boolean z9 = false;
            if (!(obj instanceof d2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f9736k, this, obj, new p(this, th, ((obj instanceof j) || (obj instanceof n8.e0)) ? true : true)));
        d2 d2Var = (d2) obj;
        if (d2Var instanceof j) {
            m((j) obj, th);
        } else if (d2Var instanceof n8.e0) {
            o((n8.e0) obj, th);
        }
        s();
        t(this.f9761g);
        return true;
    }

    public final void r() {
        x0 v9 = v();
        if (v9 == null) {
            return;
        }
        v9.dispose();
        f9737l.set(this, c2.f9710e);
    }

    @Override // q7.d
    public void resumeWith(Object obj) {
        L(this, d0.b(obj, this), this.f9761g, null, 4, null);
    }

    public String toString() {
        return G() + '(' + n0.c(this.f9738h) + "){" + y() + "}@" + n0.b(this);
    }

    public Throwable u(q1 q1Var) {
        return q1Var.n();
    }

    public final Object w() {
        q1 q1Var;
        Object c10;
        boolean D = D();
        if (P()) {
            if (v() == null) {
                A();
            }
            if (D) {
                I();
            }
            c10 = r7.d.c();
            return c10;
        }
        if (D) {
            I();
        }
        Object x9 = x();
        if (x9 instanceof z) {
            throw ((z) x9).f9796a;
        }
        if (!u0.b(this.f9761g) || (q1Var = (q1) getContext().b(q1.f9756b)) == null || q1Var.a()) {
            return f(x9);
        }
        CancellationException n10 = q1Var.n();
        a(x9, n10);
        throw n10;
    }

    public final Object x() {
        return f9736k.get(this);
    }

    public void z() {
        x0 A = A();
        if (A != null && C()) {
            A.dispose();
            f9737l.set(this, c2.f9710e);
        }
    }
}
