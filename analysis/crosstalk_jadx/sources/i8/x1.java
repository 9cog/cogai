package i8;

import i8.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n8.s;
import q7.g;
/* loaded from: classes.dex */
public class x1 implements q1, t, e2 {

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9769e = AtomicReferenceFieldUpdater.newUpdater(x1.class, Object.class, "_state");

    /* renamed from: f  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9770f = AtomicReferenceFieldUpdater.newUpdater(x1.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a<T> extends m<T> {

        /* renamed from: m  reason: collision with root package name */
        private final x1 f9771m;

        public a(q7.d<? super T> dVar, x1 x1Var) {
            super(dVar, 1);
            this.f9771m = x1Var;
        }

        @Override // i8.m
        protected String G() {
            return "AwaitContinuation";
        }

        @Override // i8.m
        public Throwable u(q1 q1Var) {
            Throwable f10;
            Object a02 = this.f9771m.a0();
            return (!(a02 instanceof c) || (f10 = ((c) a02).f()) == null) ? a02 instanceof z ? ((z) a02).f9796a : q1Var.n() : f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends w1 {

        /* renamed from: i  reason: collision with root package name */
        private final x1 f9772i;

        /* renamed from: j  reason: collision with root package name */
        private final c f9773j;

        /* renamed from: k  reason: collision with root package name */
        private final s f9774k;

        /* renamed from: l  reason: collision with root package name */
        private final Object f9775l;

        public b(x1 x1Var, c cVar, s sVar, Object obj) {
            this.f9772i = x1Var;
            this.f9773j = cVar;
            this.f9774k = sVar;
            this.f9775l = obj;
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
            u(th);
            return o7.r.f12379a;
        }

        @Override // i8.b0
        public void u(Throwable th) {
            this.f9772i.Q(this.f9773j, this.f9774k, this.f9775l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c implements l1 {

        /* renamed from: f  reason: collision with root package name */
        private static final AtomicIntegerFieldUpdater f9776f = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");

        /* renamed from: g  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f9777g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");

        /* renamed from: h  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f9778h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* renamed from: e  reason: collision with root package name */
        private final b2 f9779e;

        public c(b2 b2Var, boolean z9, Throwable th) {
            this.f9779e = b2Var;
            this._isCompleting = z9 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object e() {
            return f9778h.get(this);
        }

        private final void l(Object obj) {
            f9778h.set(this, obj);
        }

        @Override // i8.l1
        public boolean a() {
            return f() == null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(Throwable th) {
            Throwable f10 = f();
            if (f10 == null) {
                m(th);
            } else if (th == f10) {
            } else {
                Object e10 = e();
                if (e10 == null) {
                    l(th);
                } else if (e10 instanceof Throwable) {
                    if (th == e10) {
                        return;
                    }
                    ArrayList<Throwable> c10 = c();
                    c10.add(e10);
                    c10.add(th);
                    l(c10);
                } else if (e10 instanceof ArrayList) {
                    ((ArrayList) e10).add(th);
                } else {
                    throw new IllegalStateException(("State is " + e10).toString());
                }
            }
        }

        @Override // i8.l1
        public b2 d() {
            return this.f9779e;
        }

        public final Throwable f() {
            return (Throwable) f9777g.get(this);
        }

        public final boolean g() {
            return f() != null;
        }

        public final boolean h() {
            return f9776f.get(this) != 0;
        }

        public final boolean i() {
            n8.h0 h0Var;
            Object e10 = e();
            h0Var = y1.f9792e;
            return e10 == h0Var;
        }

        public final List<Throwable> j(Throwable th) {
            ArrayList<Throwable> arrayList;
            n8.h0 h0Var;
            Object e10 = e();
            if (e10 == null) {
                arrayList = c();
            } else if (e10 instanceof Throwable) {
                ArrayList<Throwable> c10 = c();
                c10.add(e10);
                arrayList = c10;
            } else if (!(e10 instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + e10).toString());
            } else {
                arrayList = (ArrayList) e10;
            }
            Throwable f10 = f();
            if (f10 != null) {
                arrayList.add(0, f10);
            }
            if (th != null && !kotlin.jvm.internal.k.a(th, f10)) {
                arrayList.add(th);
            }
            h0Var = y1.f9792e;
            l(h0Var);
            return arrayList;
        }

        public final void k(boolean z9) {
            f9776f.set(this, z9 ? 1 : 0);
        }

        public final void m(Throwable th) {
            f9777g.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + d() + ']';
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends s.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ x1 f9780d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f9781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n8.s sVar, x1 x1Var, Object obj) {
            super(sVar);
            this.f9780d = x1Var;
            this.f9781e = obj;
        }

        @Override // n8.b
        /* renamed from: f */
        public Object d(n8.s sVar) {
            if (this.f9780d.a0() == this.f9781e) {
                return null;
            }
            return n8.r.a();
        }
    }

    public x1(boolean z9) {
        this._state = z9 ? y1.f9794g : y1.f9793f;
    }

    private final boolean A0(l1 l1Var, Object obj) {
        if (androidx.concurrent.futures.b.a(f9769e, this, l1Var, y1.g(obj))) {
            o0(null);
            p0(obj);
            P(l1Var, obj);
            return true;
        }
        return false;
    }

    private final boolean B0(l1 l1Var, Throwable th) {
        b2 Y = Y(l1Var);
        if (Y == null) {
            return false;
        }
        if (androidx.concurrent.futures.b.a(f9769e, this, l1Var, new c(Y, false, th))) {
            m0(Y, th);
            return true;
        }
        return false;
    }

    private final Object C0(Object obj, Object obj2) {
        n8.h0 h0Var;
        n8.h0 h0Var2;
        if (!(obj instanceof l1)) {
            h0Var2 = y1.f9788a;
            return h0Var2;
        } else if ((!(obj instanceof z0) && !(obj instanceof w1)) || (obj instanceof s) || (obj2 instanceof z)) {
            return D0((l1) obj, obj2);
        } else {
            if (A0((l1) obj, obj2)) {
                return obj2;
            }
            h0Var = y1.f9790c;
            return h0Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, T] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object D0(l1 l1Var, Object obj) {
        n8.h0 h0Var;
        n8.h0 h0Var2;
        n8.h0 h0Var3;
        b2 Y = Y(l1Var);
        if (Y == null) {
            h0Var3 = y1.f9790c;
            return h0Var3;
        }
        c cVar = l1Var instanceof c ? (c) l1Var : null;
        if (cVar == null) {
            cVar = new c(Y, false, null);
        }
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        synchronized (cVar) {
            if (cVar.h()) {
                h0Var2 = y1.f9788a;
                return h0Var2;
            }
            cVar.k(true);
            if (cVar != l1Var && !androidx.concurrent.futures.b.a(f9769e, this, l1Var, cVar)) {
                h0Var = y1.f9790c;
                return h0Var;
            }
            boolean g10 = cVar.g();
            z zVar = obj instanceof z ? (z) obj : null;
            if (zVar != null) {
                cVar.b(zVar.f9796a);
            }
            ?? f10 = Boolean.valueOf(g10 ? false : true).booleanValue() ? cVar.f() : 0;
            tVar.f11466e = f10;
            o7.r rVar = o7.r.f12379a;
            if (f10 != 0) {
                m0(Y, f10);
            }
            s T = T(l1Var);
            return (T == null || !E0(cVar, T, obj)) ? S(cVar, obj) : y1.f9789b;
        }
    }

    private final Object E(Object obj) {
        n8.h0 h0Var;
        Object C0;
        n8.h0 h0Var2;
        do {
            Object a02 = a0();
            if (!(a02 instanceof l1) || ((a02 instanceof c) && ((c) a02).h())) {
                h0Var = y1.f9788a;
                return h0Var;
            }
            C0 = C0(a02, new z(R(obj), false, 2, null));
            h0Var2 = y1.f9790c;
        } while (C0 == h0Var2);
        return C0;
    }

    private final boolean E0(c cVar, s sVar, Object obj) {
        while (q1.a.d(sVar.f9759i, false, false, new b(this, cVar, sVar, obj), 1, null) == c2.f9710e) {
            sVar = l0(sVar);
            if (sVar == null) {
                return false;
            }
        }
        return true;
    }

    private final boolean H(Throwable th) {
        if (f0()) {
            return true;
        }
        boolean z9 = th instanceof CancellationException;
        r Z = Z();
        return (Z == null || Z == c2.f9710e) ? z9 : Z.i(th) || z9;
    }

    private final void P(l1 l1Var, Object obj) {
        r Z = Z();
        if (Z != null) {
            Z.dispose();
            u0(c2.f9710e);
        }
        z zVar = obj instanceof z ? (z) obj : null;
        Throwable th = zVar != null ? zVar.f9796a : null;
        if (!(l1Var instanceof w1)) {
            b2 d10 = l1Var.d();
            if (d10 != null) {
                n0(d10, th);
                return;
            }
            return;
        }
        try {
            ((w1) l1Var).u(th);
        } catch (Throwable th2) {
            c0(new c0("Exception in completion handler " + l1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(c cVar, s sVar, Object obj) {
        s l02 = l0(sVar);
        if (l02 == null || !E0(cVar, l02, obj)) {
            s(S(cVar, obj));
        }
    }

    private final Throwable R(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new r1(L(), null, this) : th;
        }
        kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((e2) obj).J();
    }

    private final Object S(c cVar, Object obj) {
        boolean g10;
        Throwable V;
        z zVar = obj instanceof z ? (z) obj : null;
        Throwable th = zVar != null ? zVar.f9796a : null;
        synchronized (cVar) {
            g10 = cVar.g();
            List<Throwable> j10 = cVar.j(th);
            V = V(cVar, j10);
            if (V != null) {
                q(V, j10);
            }
        }
        boolean z9 = false;
        if (V != null && V != th) {
            obj = new z(V, false, 2, null);
        }
        if (V != null) {
            if ((H(V) || b0(V)) ? true : true) {
                kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                ((z) obj).b();
            }
        }
        if (!g10) {
            o0(V);
        }
        p0(obj);
        androidx.concurrent.futures.b.a(f9769e, this, cVar, y1.g(obj));
        P(cVar, obj);
        return obj;
    }

    private final s T(l1 l1Var) {
        s sVar = l1Var instanceof s ? (s) l1Var : null;
        if (sVar == null) {
            b2 d10 = l1Var.d();
            if (d10 != null) {
                return l0(d10);
            }
            return null;
        }
        return sVar;
    }

    private final Throwable U(Object obj) {
        z zVar = obj instanceof z ? (z) obj : null;
        if (zVar != null) {
            return zVar.f9796a;
        }
        return null;
    }

    private final Throwable V(c cVar, List<? extends Throwable> list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.g()) {
                return new r1(L(), null, this);
            }
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                obj = next;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : list.get(0);
    }

    private final b2 Y(l1 l1Var) {
        b2 d10 = l1Var.d();
        if (d10 == null) {
            if (l1Var instanceof z0) {
                return new b2();
            }
            if (l1Var instanceof w1) {
                s0((w1) l1Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + l1Var).toString());
        }
        return d10;
    }

    private final Object g0(Object obj) {
        n8.h0 h0Var;
        n8.h0 h0Var2;
        n8.h0 h0Var3;
        n8.h0 h0Var4;
        n8.h0 h0Var5;
        n8.h0 h0Var6;
        Throwable th = null;
        while (true) {
            Object a02 = a0();
            if (a02 instanceof c) {
                synchronized (a02) {
                    if (((c) a02).i()) {
                        h0Var2 = y1.f9791d;
                        return h0Var2;
                    }
                    boolean g10 = ((c) a02).g();
                    if (obj != null || !g10) {
                        if (th == null) {
                            th = R(obj);
                        }
                        ((c) a02).b(th);
                    }
                    Throwable f10 = g10 ^ true ? ((c) a02).f() : null;
                    if (f10 != null) {
                        m0(((c) a02).d(), f10);
                    }
                    h0Var = y1.f9788a;
                    return h0Var;
                }
            } else if (!(a02 instanceof l1)) {
                h0Var3 = y1.f9791d;
                return h0Var3;
            } else {
                if (th == null) {
                    th = R(obj);
                }
                l1 l1Var = (l1) a02;
                if (!l1Var.a()) {
                    Object C0 = C0(a02, new z(th, false, 2, null));
                    h0Var5 = y1.f9788a;
                    if (C0 == h0Var5) {
                        throw new IllegalStateException(("Cannot happen in " + a02).toString());
                    }
                    h0Var6 = y1.f9790c;
                    if (C0 != h0Var6) {
                        return C0;
                    }
                } else if (B0(l1Var, th)) {
                    h0Var4 = y1.f9788a;
                    return h0Var4;
                }
            }
        }
    }

    private final w1 j0(y7.l<? super Throwable, o7.r> lVar, boolean z9) {
        w1 w1Var;
        if (z9) {
            w1Var = lVar instanceof s1 ? (s1) lVar : null;
            if (w1Var == null) {
                w1Var = new o1(lVar);
            }
        } else {
            w1Var = lVar instanceof w1 ? (w1) lVar : null;
            if (w1Var == null) {
                w1Var = new p1(lVar);
            }
        }
        w1Var.w(this);
        return w1Var;
    }

    private final s l0(n8.s sVar) {
        while (sVar.p()) {
            sVar = sVar.o();
        }
        while (true) {
            sVar = sVar.n();
            if (!sVar.p()) {
                if (sVar instanceof s) {
                    return (s) sVar;
                }
                if (sVar instanceof b2) {
                    return null;
                }
            }
        }
    }

    private final void m0(b2 b2Var, Throwable th) {
        o0(th);
        Object m10 = b2Var.m();
        kotlin.jvm.internal.k.c(m10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c0 c0Var = null;
        for (n8.s sVar = (n8.s) m10; !kotlin.jvm.internal.k.a(sVar, b2Var); sVar = sVar.n()) {
            if (sVar instanceof s1) {
                w1 w1Var = (w1) sVar;
                try {
                    w1Var.u(th);
                } catch (Throwable th2) {
                    if (c0Var != null) {
                        o7.b.a(c0Var, th2);
                    } else {
                        c0Var = new c0("Exception in completion handler " + w1Var + " for " + this, th2);
                        o7.r rVar = o7.r.f12379a;
                    }
                }
            }
        }
        if (c0Var != null) {
            c0(c0Var);
        }
        H(th);
    }

    private final void n0(b2 b2Var, Throwable th) {
        Object m10 = b2Var.m();
        kotlin.jvm.internal.k.c(m10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        c0 c0Var = null;
        for (n8.s sVar = (n8.s) m10; !kotlin.jvm.internal.k.a(sVar, b2Var); sVar = sVar.n()) {
            if (sVar instanceof w1) {
                w1 w1Var = (w1) sVar;
                try {
                    w1Var.u(th);
                } catch (Throwable th2) {
                    if (c0Var != null) {
                        o7.b.a(c0Var, th2);
                    } else {
                        c0Var = new c0("Exception in completion handler " + w1Var + " for " + this, th2);
                        o7.r rVar = o7.r.f12379a;
                    }
                }
            }
        }
        if (c0Var != null) {
            c0(c0Var);
        }
    }

    private final boolean o(Object obj, b2 b2Var, w1 w1Var) {
        int t9;
        d dVar = new d(w1Var, this, obj);
        do {
            t9 = b2Var.o().t(w1Var, b2Var, dVar);
            if (t9 == 1) {
                return true;
            }
        } while (t9 != 2);
        return false;
    }

    private final void q(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                o7.b.a(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [i8.k1] */
    private final void r0(z0 z0Var) {
        b2 b2Var = new b2();
        if (!z0Var.a()) {
            b2Var = new k1(b2Var);
        }
        androidx.concurrent.futures.b.a(f9769e, this, z0Var, b2Var);
    }

    private final void s0(w1 w1Var) {
        w1Var.h(new b2());
        androidx.concurrent.futures.b.a(f9769e, this, w1Var, w1Var.n());
    }

    private final int v0(Object obj) {
        z0 z0Var;
        if (!(obj instanceof z0)) {
            if (obj instanceof k1) {
                if (androidx.concurrent.futures.b.a(f9769e, this, obj, ((k1) obj).d())) {
                    q0();
                    return 1;
                }
                return -1;
            }
            return 0;
        } else if (((z0) obj).a()) {
            return 0;
        } else {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9769e;
            z0Var = y1.f9794g;
            if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, z0Var)) {
                q0();
                return 1;
            }
            return -1;
        }
    }

    private final String w0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof l1 ? ((l1) obj).a() ? "Active" : "New" : obj instanceof z ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.g() ? "Cancelling" : cVar.h() ? "Completing" : "Active";
    }

    private final Object x(q7.d<Object> dVar) {
        a aVar = new a(r7.b.b(dVar), this);
        aVar.z();
        o.a(aVar, h(new f2(aVar)));
        Object w9 = aVar.w();
        if (w9 == r7.b.c()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return w9;
    }

    public static /* synthetic */ CancellationException y0(x1 x1Var, Throwable th, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return x1Var.x0(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    public final boolean A(Object obj) {
        Object obj2;
        n8.h0 h0Var;
        n8.h0 h0Var2;
        n8.h0 h0Var3;
        obj2 = y1.f9788a;
        if (X() && (obj2 = E(obj)) == y1.f9789b) {
            return true;
        }
        h0Var = y1.f9788a;
        if (obj2 == h0Var) {
            obj2 = g0(obj);
        }
        h0Var2 = y1.f9788a;
        if (obj2 == h0Var2 || obj2 == y1.f9789b) {
            return true;
        }
        h0Var3 = y1.f9791d;
        if (obj2 == h0Var3) {
            return false;
        }
        s(obj2);
        return true;
    }

    public void C(Throwable th) {
        A(th);
    }

    @Override // i8.q1
    public final r F(t tVar) {
        x0 d10 = q1.a.d(this, true, false, new s(tVar), 2, null);
        kotlin.jvm.internal.k.c(d10, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (r) d10;
    }

    @Override // i8.q1
    public final x0 I(boolean z9, boolean z10, y7.l<? super Throwable, o7.r> lVar) {
        w1 j02 = j0(lVar, z9);
        while (true) {
            Object a02 = a0();
            if (a02 instanceof z0) {
                z0 z0Var = (z0) a02;
                if (!z0Var.a()) {
                    r0(z0Var);
                } else if (androidx.concurrent.futures.b.a(f9769e, this, a02, j02)) {
                    return j02;
                }
            } else {
                if (!(a02 instanceof l1)) {
                    if (z10) {
                        z zVar = a02 instanceof z ? (z) a02 : null;
                        lVar.invoke(zVar != null ? zVar.f9796a : null);
                    }
                    return c2.f9710e;
                }
                b2 d10 = ((l1) a02).d();
                if (d10 == null) {
                    kotlin.jvm.internal.k.c(a02, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    s0((w1) a02);
                } else {
                    x0 x0Var = c2.f9710e;
                    if (z9 && (a02 instanceof c)) {
                        synchronized (a02) {
                            r3 = ((c) a02).f();
                            if (r3 == null || ((lVar instanceof s) && !((c) a02).h())) {
                                if (o(a02, d10, j02)) {
                                    if (r3 == null) {
                                        return j02;
                                    }
                                    x0Var = j02;
                                }
                            }
                            o7.r rVar = o7.r.f12379a;
                        }
                    }
                    if (r3 != null) {
                        if (z10) {
                            lVar.invoke(r3);
                        }
                        return x0Var;
                    } else if (o(a02, d10, j02)) {
                        return j02;
                    }
                }
            }
        }
    }

    @Override // i8.e2
    public CancellationException J() {
        Throwable th;
        Object a02 = a0();
        if (a02 instanceof c) {
            th = ((c) a02).f();
        } else if (a02 instanceof z) {
            th = ((z) a02).f9796a;
        } else if (a02 instanceof l1) {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + a02).toString());
        } else {
            th = null;
        }
        CancellationException cancellationException = th instanceof CancellationException ? th : null;
        if (cancellationException == null) {
            return new r1("Parent job is " + w0(a02), th, this);
        }
        return cancellationException;
    }

    @Override // i8.q1
    public void K(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new r1(L(), null, this);
        }
        C(cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String L() {
        return "Job was cancelled";
    }

    public boolean M(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && W();
    }

    public boolean W() {
        return true;
    }

    public boolean X() {
        return false;
    }

    public final r Z() {
        return (r) f9770f.get(this);
    }

    @Override // i8.q1
    public boolean a() {
        Object a02 = a0();
        return (a02 instanceof l1) && ((l1) a02).a();
    }

    public final Object a0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9769e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof n8.a0)) {
                return obj;
            }
            ((n8.a0) obj).a(this);
        }
    }

    @Override // q7.g.b, q7.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) q1.a.c(this, cVar);
    }

    protected boolean b0(Throwable th) {
        return false;
    }

    @Override // i8.t
    public final void c(e2 e2Var) {
        A(e2Var);
    }

    public void c0(Throwable th) {
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d0(q1 q1Var) {
        if (q1Var == null) {
            u0(c2.f9710e);
            return;
        }
        q1Var.start();
        r F = q1Var.F(this);
        u0(F);
        if (e0()) {
            F.dispose();
            u0(c2.f9710e);
        }
    }

    public final boolean e0() {
        return !(a0() instanceof l1);
    }

    protected boolean f0() {
        return false;
    }

    @Override // q7.g.b
    public final g.c<?> getKey() {
        return q1.f9756b;
    }

    @Override // i8.q1
    public q1 getParent() {
        r Z = Z();
        if (Z != null) {
            return Z.getParent();
        }
        return null;
    }

    @Override // i8.q1
    public final x0 h(y7.l<? super Throwable, o7.r> lVar) {
        return I(false, true, lVar);
    }

    public final boolean h0(Object obj) {
        Object C0;
        n8.h0 h0Var;
        n8.h0 h0Var2;
        do {
            C0 = C0(a0(), obj);
            h0Var = y1.f9788a;
            if (C0 == h0Var) {
                return false;
            }
            if (C0 == y1.f9789b) {
                return true;
            }
            h0Var2 = y1.f9790c;
        } while (C0 == h0Var2);
        s(C0);
        return true;
    }

    @Override // q7.g
    public q7.g i(g.c<?> cVar) {
        return q1.a.e(this, cVar);
    }

    public final Object i0(Object obj) {
        Object C0;
        n8.h0 h0Var;
        n8.h0 h0Var2;
        do {
            C0 = C0(a0(), obj);
            h0Var = y1.f9788a;
            if (C0 == h0Var) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, U(obj));
            }
            h0Var2 = y1.f9790c;
        } while (C0 == h0Var2);
        return C0;
    }

    public String k0() {
        return n0.a(this);
    }

    @Override // q7.g
    public q7.g l(q7.g gVar) {
        return q1.a.f(this, gVar);
    }

    @Override // i8.q1
    public final CancellationException n() {
        Object a02 = a0();
        if (!(a02 instanceof c)) {
            if (a02 instanceof l1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            } else if (a02 instanceof z) {
                return y0(this, ((z) a02).f9796a, null, 1, null);
            } else {
                return new r1(n0.a(this) + " has completed normally", null, this);
            }
        }
        Throwable f10 = ((c) a02).f();
        if (f10 != null) {
            CancellationException x02 = x0(f10, n0.a(this) + " is cancelling");
            if (x02 != null) {
                return x02;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected void o0(Throwable th) {
    }

    protected void p0(Object obj) {
    }

    protected void q0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s(Object obj) {
    }

    @Override // i8.q1
    public final boolean start() {
        int v02;
        do {
            v02 = v0(a0());
            if (v02 == 0) {
                return false;
            }
        } while (v02 != 1);
        return true;
    }

    public final void t0(w1 w1Var) {
        Object a02;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        z0 z0Var;
        do {
            a02 = a0();
            if (!(a02 instanceof w1)) {
                if (!(a02 instanceof l1) || ((l1) a02).d() == null) {
                    return;
                }
                w1Var.q();
                return;
            } else if (a02 != w1Var) {
                return;
            } else {
                atomicReferenceFieldUpdater = f9769e;
                z0Var = y1.f9794g;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a02, z0Var));
    }

    public String toString() {
        return z0() + '@' + n0.b(this);
    }

    @Override // q7.g
    public <R> R u(R r9, y7.p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) q1.a.b(this, r9, pVar);
    }

    public final void u0(r rVar) {
        f9770f.set(this, rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Object w(q7.d<Object> dVar) {
        Object a02;
        do {
            a02 = a0();
            if (!(a02 instanceof l1)) {
                if (a02 instanceof z) {
                    throw ((z) a02).f9796a;
                }
                return y1.h(a02);
            }
        } while (v0(a02) < 0);
        return x(dVar);
    }

    protected final CancellationException x0(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            if (str == null) {
                str = L();
            }
            cancellationException = new r1(str, th, this);
        }
        return cancellationException;
    }

    public final boolean z(Throwable th) {
        return A(th);
    }

    public final String z0() {
        return k0() + '{' + w0(a0()) + '}';
    }
}
