package kotlinx.coroutines;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.DispatchedContinuation;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CancellableContinuationImpl extends DispatchedTask implements oey, omm, oei {
    public final oei a;
    public final oeo b;
    public final oja c;
    public final ojc d;
    private final ojc f;

    public CancellableContinuationImpl(oei oeiVar, int i) {
        super(i);
        this.a = oeiVar;
        boolean z = okk.a;
        this.b = oeiVar.e();
        this.c = new oja(536870911, ojd.a);
        this.d = new ojc(ojf.a, ojd.a);
        this.f = new ojc(null, ojd.a);
    }

    private final oku G() {
        olm olmVar = (olm) this.b.get(olm.c);
        if (olmVar == null) {
            return null;
        }
        oku n = okl.n(olmVar, new ojq(this));
        this.f.d(null, n);
        return n;
    }

    private final void H(int i) {
        int i2;
        boolean z;
        do {
            i2 = this.c.b;
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 == 1) {
                    boolean z2 = okk.a;
                    oei l = l();
                    if (i == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && (l instanceof DispatchedContinuation) && okl.i(i) == okl.i(this.e)) {
                        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) l;
                        okd okdVar = dispatchedContinuation.a;
                        oeo e = dispatchedContinuation.e();
                        if (!okdVar.b(e)) {
                            ThreadLocal threadLocal = omh.a;
                            oky a = omh.a();
                            if (a.o()) {
                                a.m(this);
                                return;
                            }
                            a.n(true);
                            try {
                                okl.h(this, l(), true);
                                do {
                                } while (a.q());
                                return;
                            } catch (Throwable th) {
                                try {
                                    F(th);
                                    return;
                                } finally {
                                    a.l(true);
                                }
                            }
                        }
                        okdVar.a(e, this);
                        return;
                    }
                    okl.h(this, l, z);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!this.c.c(i2, (536870911 & i2) + 1073741824));
    }

    private static final void I(Object obj, Object obj2) {
        throw new IllegalStateException(a.ao(obj2, obj, "It's prohibited to register multiple handlers, tried to register ", ", already has "));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
        r5.p(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
        if (r1 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005c, code lost:
        r4 = r5.o().a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0062, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void J(oqs oqsVar) {
        boolean z;
        orr orrVar;
        int i = this.c.b & 536870911;
        if (i != 536870911) {
            try {
                if (i >= onb.a) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i -= onb.a;
                }
                oqsVar.l(i);
                while (true) {
                    Object m = oqsVar.m(i);
                    if (!(m instanceof omm) && !(m instanceof onr)) {
                        if (m == onb.i || m == onb.j) {
                            break;
                        } else if (m != onb.f && m != onb.e) {
                            if (m != onb.h && m != onb.c && m != onb.k) {
                                Objects.toString(m);
                                throw new IllegalStateException("unexpected state: ".concat(String.valueOf(m)));
                            }
                            return;
                        }
                    }
                    if (z) {
                        orrVar = onb.i;
                    } else {
                        orrVar = onb.j;
                    }
                    if (oqsVar.t(i, m, orrVar)) {
                        oqsVar.p(i);
                        oqsVar.q(i, !z);
                        if (z) {
                            oft oftVar = oqsVar.o().a;
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                oeo oeoVar = this.b;
                toString();
                ogy.Y(oeoVar, new ojw("Exception in invokeOnCancellation handler for ".concat(toString()), th));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
    }

    private static final Object K(oma omaVar, Object obj, int i) {
        if (obj instanceof ojv) {
            boolean z = okk.a;
        } else if (okl.i(i) && (omaVar instanceof ojn)) {
            return new oju(obj, (ojn) omaVar, null, 16);
        }
        return obj;
    }

    public final void A(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this.d.a;
            if (!(obj instanceof oma)) {
                return;
            }
            z = true;
            if (!(obj instanceof ojn) && !(obj instanceof oqs)) {
                z = false;
            }
        } while (!this.d.d(obj, new ojp(this, th, z)));
        oma omaVar = (oma) obj;
        if (omaVar instanceof ojn) {
            n((ojn) obj, th);
        } else if (omaVar instanceof oqs) {
            J((oqs) obj);
        }
        p();
        H(this.e);
    }

    public final void B() {
        boolean z = okk.a;
        H(this.e);
    }

    public final void C(Object obj) {
        D(obj, this.e);
    }

    public final void D(Object obj, int i) {
        Object obj2;
        do {
            obj2 = this.d.a;
            if (obj2 instanceof oma) {
            } else if ((obj2 instanceof ojp) && ((ojp) obj2).a.a(false, true)) {
                return;
            } else {
                Objects.toString(obj);
                throw new IllegalStateException("Already resumed, but proposed with update ".concat(String.valueOf(obj)));
            }
        } while (!this.d.d(obj2, K((oma) obj2, obj, i)));
        p();
        H(i);
    }

    public final orr E(Object obj) {
        Object obj2;
        do {
            obj2 = this.d.a;
            if (obj2 instanceof oma) {
            } else {
                return null;
            }
        } while (!this.d.d(obj2, K((oma) obj2, obj, this.e)));
        p();
        return ojo.a;
    }

    public final Object a() {
        int i;
        olm olmVar;
        boolean w = w();
        do {
            i = this.c.b;
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    if (w) {
                        t();
                    }
                    Object b = b();
                    if (b instanceof ojv) {
                        Throwable th = ((ojv) b).b;
                        if (okk.b) {
                            throw orq.a(th, this);
                        }
                        throw th;
                    } else if (okl.i(this.e) && (olmVar = (olm) this.b.get(olm.c)) != null && !olmVar.t()) {
                        CancellationException p = olmVar.p();
                        y(p);
                        if (okk.b) {
                            throw orq.a(p, this);
                        }
                        throw p;
                    } else {
                        return c(b);
                    }
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!this.c.c(i, (536870911 & i) + 536870912));
        if (m() == null) {
            G();
        }
        if (w) {
            t();
        }
        return oeq.a;
    }

    public final Object b() {
        return this.d.a;
    }

    @Override // defpackage.oei
    public final void bN(Object obj) {
        Throwable a = ocd.a(obj);
        if (a != null) {
            if (okk.b) {
                a = orq.a(a, this);
            }
            obj = new ojv(a);
        }
        D(obj, this.e);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object c(Object obj) {
        if (obj instanceof oju) {
            return ((oju) obj).a;
        }
        return obj;
    }

    @Override // defpackage.oey
    public final oey d() {
        oei oeiVar = this.a;
        if (oeiVar instanceof oey) {
            return (oey) oeiVar;
        }
        return null;
    }

    @Override // defpackage.oei
    public final oeo e() {
        return this.b;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object g() {
        return b();
    }

    protected String i() {
        return "CancellableContinuation";
    }

    public Throwable j(olm olmVar) {
        return olmVar.p();
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Throwable k(Object obj) {
        Throwable k = super.k(obj);
        if (k != null) {
            oei oeiVar = this.a;
            if (okk.b && (oeiVar instanceof oey)) {
                return orq.a(k, (oey) oeiVar);
            }
            return k;
        }
        return null;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final oei l() {
        return this.a;
    }

    public final oku m() {
        return (oku) this.f.a;
    }

    public final void n(ojn ojnVar, Throwable th) {
        try {
            ojnVar.b(th);
        } catch (Throwable th2) {
            oeo oeoVar = this.b;
            toString();
            ogy.Y(oeoVar, new ojw("Exception in invokeOnCancellation handler for ".concat(toString()), th2));
        }
    }

    public final void o() {
        oku m = m();
        if (m == null) {
            return;
        }
        m.bC();
        this.f.c(olz.a);
    }

    public final void p() {
        if (!w()) {
            o();
        }
    }

    public final void q() {
        oku G = G();
        if (G != null && v()) {
            G.bC();
            this.f.c(olz.a);
        }
    }

    public final void r(oft oftVar) {
        s(new ojm(oftVar));
    }

    public final void s(Object obj) {
        boolean z = okk.a;
        while (true) {
            Object obj2 = this.d.a;
            if (obj2 instanceof ojf) {
                if (this.d.d(obj2, obj)) {
                    return;
                }
            } else if (!(obj2 instanceof ojn) && !(obj2 instanceof oqs)) {
                Throwable th = null;
                if (obj2 instanceof ojv) {
                    ojv ojvVar = (ojv) obj2;
                    if (!ojvVar.a()) {
                        I(obj, obj2);
                    }
                    if (obj2 instanceof ojp) {
                        if (ojvVar != null) {
                            th = ojvVar.b;
                        }
                        if (obj instanceof ojn) {
                            n((ojn) obj, th);
                            return;
                        }
                        ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        J((oqs) obj);
                        return;
                    }
                    return;
                } else if (obj2 instanceof oju) {
                    oju ojuVar = (oju) obj2;
                    if (ojuVar.b != null) {
                        I(obj, obj2);
                    }
                    if (!(obj instanceof oqs)) {
                        ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        ojn ojnVar = (ojn) obj;
                        if (ojuVar.a()) {
                            n(ojnVar, ojuVar.e);
                            return;
                        }
                        if (this.d.d(obj2, oju.b(ojuVar, ojnVar, null, 29))) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (!(obj instanceof oqs)) {
                    ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (this.d.d(obj2, new oju(obj2, (ojn) obj, null, 28))) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                I(obj, obj2);
            }
        }
    }

    public final void t() {
        DispatchedContinuation dispatchedContinuation;
        oei oeiVar = this.a;
        Throwable th = null;
        if (oeiVar instanceof DispatchedContinuation) {
            dispatchedContinuation = (DispatchedContinuation) oeiVar;
        } else {
            dispatchedContinuation = null;
        }
        if (dispatchedContinuation != null) {
            while (true) {
                Object obj = dispatchedContinuation.f.a;
                orr orrVar = oqx.b;
                if (obj == orrVar) {
                    if (dispatchedContinuation.f.d(orrVar, this)) {
                        break;
                    }
                } else if (obj instanceof Throwable) {
                    if (dispatchedContinuation.f.d(obj, null)) {
                        th = (Throwable) obj;
                    } else {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else {
                    Objects.toString(obj);
                    throw new IllegalStateException("Inconsistent state ".concat(String.valueOf(obj)));
                }
            }
            if (th != null) {
                o();
                A(th);
            }
        }
    }

    public final String toString() {
        String str;
        String c = okl.c(this.a);
        Object b = b();
        if (b instanceof oma) {
            str = "Active";
        } else if (b instanceof ojp) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        String i = i();
        String b2 = okl.b(this);
        return i + "(" + c + "){" + str + "}@" + b2;
    }

    public final void u(okd okdVar, Object obj) {
        DispatchedContinuation dispatchedContinuation;
        int i;
        oei oeiVar = this.a;
        okd okdVar2 = null;
        if (oeiVar instanceof DispatchedContinuation) {
            dispatchedContinuation = (DispatchedContinuation) oeiVar;
        } else {
            dispatchedContinuation = null;
        }
        if (dispatchedContinuation != null) {
            okdVar2 = dispatchedContinuation.a;
        }
        if (okdVar2 == okdVar) {
            i = 4;
        } else {
            i = this.e;
        }
        D(obj, i);
    }

    public final boolean v() {
        if (!(b() instanceof oma)) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        if (this.e == 2) {
            oei oeiVar = this.a;
            ogo.c(oeiVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((DispatchedContinuation) oeiVar).f.a != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.omm
    public final void x(oqs oqsVar, int i) {
        oja ojaVar;
        int i2;
        do {
            ojaVar = this.c;
            i2 = ojaVar.b;
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!ojaVar.c(i2, ((i2 >> 29) << 29) + i));
        s(oqsVar);
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final void y(Throwable th) {
        while (true) {
            Object obj = this.d.a;
            if (!(obj instanceof oma)) {
                if (!(obj instanceof ojv)) {
                    if (obj instanceof oju) {
                        oju ojuVar = (oju) obj;
                        if (!ojuVar.a()) {
                            if (this.d.d(obj, oju.b(ojuVar, null, th, 15))) {
                                ojn ojnVar = ojuVar.b;
                                if (ojnVar != null) {
                                    n(ojnVar, th);
                                }
                                ofy ofyVar = ojuVar.c;
                                return;
                            }
                        } else {
                            throw new IllegalStateException("Must be called at most once");
                        }
                    } else if (this.d.d(obj, new oju(obj, null, th, 14))) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed");
            }
        }
    }

    @Override // defpackage.oey
    public final void bI() {
    }
}
