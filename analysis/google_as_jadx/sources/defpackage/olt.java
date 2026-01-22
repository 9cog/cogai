package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: olt  reason: default package */
/* loaded from: classes.dex */
public class olt implements olm {
    private final ojc a;
    public final ojc d;

    public olt(boolean z) {
        okx okxVar;
        if (z) {
            okxVar = olu.g;
        } else {
            okxVar = olu.f;
        }
        this.d = new ojc(okxVar, ojd.a);
        this.a = new ojc(null, ojd.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [olg] */
    private final void R(okx okxVar) {
        oly olyVar = new oly();
        if (!okxVar.a) {
            olyVar = new olg(olyVar);
        }
        this.d.d(okxVar, olyVar);
    }

    private final void S(olq olqVar) {
        oly olyVar = new oly();
        olyVar.f.b(olqVar);
        olyVar.e.b(olqVar);
        while (true) {
            if (olqVar.f() != olqVar) {
                break;
            } else if (olqVar.e.d(olqVar, olyVar)) {
                olyVar.k(olqVar);
                break;
            }
        }
        this.d.d(olqVar, olqVar.h());
    }

    private final boolean T(Throwable th) {
        if (n()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ojr E = E();
        if (E != null && E != olz.a) {
            if (E.d(th) || z) {
                return true;
            }
            return false;
        }
        return z;
    }

    private static final String U(Object obj) {
        if (obj instanceof ols) {
            ols olsVar = (ols) obj;
            if (olsVar.g()) {
                return "Cancelling";
            }
            if (!olsVar.h()) {
                return "Active";
            }
            return "Completing";
        } else if (obj instanceof olh) {
            if (((olh) obj).bD()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof ojv) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    private final int e(Object obj) {
        if (obj instanceof okx) {
            if (((okx) obj).a) {
                return 0;
            }
            if (!this.d.d(obj, olu.g)) {
                return -1;
            }
            J();
            return 1;
        } else if (!(obj instanceof olg)) {
            return 0;
        } else {
            if (!this.d.d(obj, ((olg) obj).a)) {
                return -1;
            }
            J();
            return 1;
        }
    }

    private final Object f(Object obj, Object obj2) {
        ols olsVar;
        ojv ojvVar;
        if (!(obj instanceof olh)) {
            return olu.a;
        }
        if (((obj instanceof okx) || (obj instanceof olq)) && !(obj instanceof ojs) && !(obj2 instanceof ojv)) {
            olh olhVar = (olh) obj;
            boolean z = okk.a;
            if (!this.d.d(olhVar, olu.a(obj2))) {
                return olu.c;
            }
            k(obj2);
            l(olhVar, obj2);
            return obj2;
        }
        olh olhVar2 = (olh) obj;
        oly j = j(olhVar2);
        if (j == null) {
            return olu.c;
        }
        Throwable th = null;
        if (olhVar2 instanceof ols) {
            olsVar = (ols) olhVar2;
        } else {
            olsVar = null;
        }
        if (olsVar == null) {
            olsVar = new ols(j, null);
        }
        ogw ogwVar = new ogw();
        synchronized (olsVar) {
            if (olsVar.h()) {
                return olu.a;
            }
            olsVar.b.a = 1;
            if (olsVar != olhVar2 && !this.d.d(olhVar2, olsVar)) {
                return olu.c;
            }
            boolean z2 = okk.a;
            boolean g = olsVar.g();
            if (obj2 instanceof ojv) {
                ojvVar = (ojv) obj2;
            } else {
                ojvVar = null;
            }
            if (ojvVar != null) {
                olsVar.e(ojvVar.b);
            }
            Throwable d = olsVar.d();
            boolean z3 = !g;
            Boolean.valueOf(z3).getClass();
            if (true == z3) {
                th = d;
            }
            ogwVar.a = th;
            Throwable th2 = (Throwable) ogwVar.a;
            if (th2 != null) {
                m(j, th2);
            }
            ojs F = F(j);
            if (F != null && P(olsVar, F, obj2)) {
                return olu.b;
            }
            j.j(2);
            ojs F2 = F(j);
            if (F2 != null && P(olsVar, F2, obj2)) {
                return olu.b;
            }
            return z(olsVar, obj2);
        }
    }

    private final Throwable i(Object obj) {
        Throwable th;
        CancellationException cancellationException = null;
        if (obj != null && !(obj instanceof Throwable)) {
            olt oltVar = (olt) obj;
            Object B = oltVar.B();
            if (B instanceof ols) {
                th = ((ols) B).d();
            } else if (B instanceof ojv) {
                th = ((ojv) B).b;
            } else if (!(B instanceof olh)) {
                th = null;
            } else {
                Objects.toString(B);
                throw new IllegalStateException("Cannot be cancelling child in this state: ".concat(String.valueOf(B)));
            }
            if (th instanceof CancellationException) {
                cancellationException = th;
            }
            if (cancellationException == null) {
                return new oln("Parent job is ".concat(U(B)), th, oltVar);
            }
            return cancellationException;
        }
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            return th2;
        }
        return new oln(a(), null, this);
    }

    private final oly j(olh olhVar) {
        oly bB = olhVar.bB();
        if (bB == null) {
            if (olhVar instanceof okx) {
                return new oly();
            }
            if (olhVar instanceof olq) {
                S((olq) olhVar);
                return null;
            }
            Objects.toString(olhVar);
            throw new IllegalStateException("State should have list: ".concat(String.valueOf(olhVar)));
        }
        return bB;
    }

    private final void l(olh olhVar, Object obj) {
        ojv ojvVar;
        Throwable th;
        ojr E = E();
        if (E != null) {
            E.bC();
            K(olz.a);
        }
        ojw ojwVar = null;
        if (obj instanceof ojv) {
            ojvVar = (ojv) obj;
        } else {
            ojvVar = null;
        }
        if (ojvVar != null) {
            th = ojvVar.b;
        } else {
            th = null;
        }
        if (olhVar instanceof olq) {
            try {
                ((olq) olhVar).a(th);
                return;
            } catch (Throwable th2) {
                bM(new ojw(a.ao(this, olhVar, "Exception in completion handler ", " for "), th2));
                return;
            }
        }
        oly bB = olhVar.bB();
        if (bB != null) {
            bB.j(1);
            Object f = bB.f();
            ogo.c(f, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (ori oriVar = (ori) f; !ogo.i(oriVar, bB); oriVar = oriVar.h()) {
                if (oriVar instanceof olq) {
                    try {
                        ((olq) oriVar).a(th);
                    } catch (Throwable th3) {
                        if (ojwVar != null) {
                            obr.m(ojwVar, th3);
                        } else {
                            ojwVar = new ojw(a.ao(this, oriVar, "Exception in completion handler ", " for "), th3);
                        }
                    }
                }
            }
            if (ojwVar != null) {
                bM(ojwVar);
            }
        }
    }

    private final void m(oly olyVar, Throwable th) {
        olyVar.j(4);
        Object f = olyVar.f();
        ogo.c(f, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        ojw ojwVar = null;
        for (ori oriVar = (ori) f; !ogo.i(oriVar, olyVar); oriVar = oriVar.h()) {
            if (oriVar instanceof olq) {
                olq olqVar = (olq) oriVar;
                if (olqVar.b()) {
                    try {
                        olqVar.a(th);
                    } catch (Throwable th2) {
                        if (ojwVar != null) {
                            obr.m(ojwVar, th2);
                        } else {
                            ojwVar = new ojw(a.ao(this, oriVar, "Exception in completion handler ", " for "), th2);
                        }
                    }
                }
            }
        }
        if (ojwVar != null) {
            bM(ojwVar);
        }
        T(th);
    }

    public final Object A() {
        Object B = B();
        if (!(B instanceof olh)) {
            if (!(B instanceof ojv)) {
                return olu.b(B);
            }
            throw ((ojv) B).b;
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    public final Object B() {
        return this.d.a;
    }

    public final Object C(Object obj) {
        Object f;
        ojv ojvVar;
        do {
            f = f(B(), obj);
            if (f == olu.a) {
                String ao = a.ao(obj, this, "Job ", " is already complete or completing, but is being completed with ");
                Throwable th = null;
                if (obj instanceof ojv) {
                    ojvVar = (ojv) obj;
                } else {
                    ojvVar = null;
                }
                if (ojvVar != null) {
                    th = ojvVar.b;
                }
                throw new IllegalStateException(ao, th);
            }
        } while (f == olu.c);
        return f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final CancellationException D(Throwable th, String str) {
        CancellationException cancellationException;
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            if (str == null) {
                str = a();
            }
            cancellationException = new oln(str, th, this);
        }
        return cancellationException;
    }

    public final ojr E() {
        return (ojr) this.a.a;
    }

    public final ojs F(ori oriVar) {
        while (oriVar.bF()) {
            oriVar = oriVar.i();
        }
        while (true) {
            oriVar = oriVar.h();
            if (!oriVar.bF()) {
                if (oriVar instanceof ojs) {
                    return (ojs) oriVar;
                }
                if (oriVar instanceof oly) {
                    return null;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oku G(boolean z, olq olqVar) {
        ojv ojvVar;
        boolean l;
        ols olsVar;
        olqVar.d = this;
        while (true) {
            Object B = B();
            if (B instanceof okx) {
                okx okxVar = (okx) B;
                if (okxVar.a) {
                    if (this.d.d(B, olqVar)) {
                        break;
                    }
                } else {
                    R(okxVar);
                }
            } else {
                Throwable th = null;
                if (B instanceof olh) {
                    olh olhVar = (olh) B;
                    oly bB = olhVar.bB();
                    if (bB == null) {
                        ogo.c(B, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        S((olq) B);
                    } else {
                        if (olqVar.b()) {
                            if (olhVar instanceof ols) {
                                olsVar = (ols) olhVar;
                            } else {
                                olsVar = null;
                            }
                            if (olsVar != null) {
                                th = olsVar.d();
                            }
                            if (th == null) {
                                l = bB.l(olqVar, 5);
                            } else if (z) {
                                olqVar.a(th);
                            }
                        } else {
                            l = bB.l(olqVar, 1);
                        }
                        if (l) {
                            break;
                        }
                    }
                } else if (z) {
                    Object B2 = B();
                    if (B2 instanceof ojv) {
                        ojvVar = (ojv) B2;
                    } else {
                        ojvVar = null;
                    }
                    if (ojvVar != null) {
                        th = ojvVar.b;
                    }
                    olqVar.a(th);
                }
            }
        }
        return olz.a;
    }

    public void H(Throwable th) {
        L(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void I(olm olmVar) {
        boolean z = okk.a;
        if (olmVar == null) {
            K(olz.a);
            return;
        }
        olmVar.w();
        ojr x = olmVar.x(this);
        K(x);
        if (bS()) {
            x.bC();
            K(olz.a);
        }
    }

    public final void K(ojr ojrVar) {
        this.a.c(ojrVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
        if (r1 == null) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(Object obj) {
        Object obj2;
        boolean bA = bA();
        orr orrVar = olu.a;
        if (bA) {
            do {
                Object B = B();
                if ((B instanceof olh) && (!(B instanceof ols) || !((ols) B).h())) {
                    obj2 = f(B, new ojv(i(obj)));
                } else {
                    obj2 = olu.a;
                    break;
                }
            } while (obj2 == olu.c);
            orrVar = obj2;
            if (orrVar == olu.b) {
                return true;
            }
        }
        if (orrVar == olu.a) {
            Throwable th = null;
            Throwable th2 = null;
            while (true) {
                Object B2 = B();
                if (B2 instanceof ols) {
                    synchronized (B2) {
                        ols olsVar = (ols) B2;
                        if (olsVar.c() == olu.e) {
                            orrVar = olu.d;
                        } else {
                            boolean g = olsVar.g();
                            if (obj == null) {
                                if (!g) {
                                    if (th2 == null) {
                                        th2 = i(obj);
                                    }
                                    olsVar.e(th2);
                                }
                            }
                            Throwable d = olsVar.d();
                            if (true != g) {
                                th = d;
                            }
                            if (th != null) {
                                m(((ols) B2).a, th);
                            }
                            orrVar = olu.a;
                        }
                    }
                } else if (B2 instanceof olh) {
                    if (th2 == null) {
                        th2 = i(obj);
                    }
                    olh olhVar = (olh) B2;
                    if (olhVar.bD()) {
                        boolean z = okk.a;
                        oly j = j(olhVar);
                        if (j != null) {
                            if (this.d.d(olhVar, new ols(j, th2))) {
                                m(j, th2);
                                orrVar = olu.a;
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        Object f = f(B2, new ojv(th2));
                        if (f != olu.a) {
                            if (f != olu.c) {
                                orrVar = f;
                                break;
                            }
                        } else {
                            Objects.toString(B2);
                            throw new IllegalStateException("Cannot happen in ".concat(String.valueOf(B2)));
                        }
                    }
                } else {
                    orrVar = olu.d;
                    break;
                }
            }
        }
        if (orrVar == olu.a || orrVar == olu.b) {
            return true;
        }
        if (orrVar == olu.d) {
            return false;
        }
        bR(orrVar);
        return true;
    }

    public boolean M(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        if (L(th) && bz()) {
            return true;
        }
        return false;
    }

    protected boolean N(Throwable th) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O(Object obj) {
        while (true) {
            Object f = f(B(), obj);
            if (f == olu.a) {
                return false;
            }
            if (f != olu.b) {
                if (f != olu.c) {
                    bR(f);
                    break;
                }
            } else {
                break;
            }
        }
    }

    public final boolean P(ols olsVar, ojs ojsVar, Object obj) {
        while (okl.j(ojsVar.a, false, new olr(this, olsVar, ojsVar, obj)) == olz.a) {
            ojsVar = F(ojsVar);
            if (ojsVar == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a() {
        return "Job was cancelled";
    }

    public String b() {
        return okl.a(this);
    }

    public boolean bA() {
        return false;
    }

    @Override // defpackage.olm
    public final Object bP(oei oeiVar) {
        Object B;
        oku j;
        do {
            B = B();
            if (!(B instanceof olh)) {
                okl.l(oeiVar.e());
                return ocn.a;
            }
        } while (e(B) < 0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
        cancellableContinuationImpl.q();
        j = okl.j(this, true, new omc(cancellableContinuationImpl));
        ogo.s(cancellableContinuationImpl, j);
        Object a = cancellableContinuationImpl.a();
        if (a == oeq.a) {
            ogl.F(oeiVar);
        }
        oeq oeqVar = oeq.a;
        if (a != oeqVar) {
            a = ocn.a;
        }
        if (a == oeqVar) {
            return a;
        }
        return ocn.a;
    }

    @Override // defpackage.olm
    public final oku bQ(boolean z, boolean z2, oft oftVar) {
        olq olkVar;
        if (z) {
            olkVar = new olj(oftVar);
        } else {
            olkVar = new olk(oftVar);
        }
        return G(z2, olkVar);
    }

    @Override // defpackage.olm
    public final boolean bS() {
        if (!(B() instanceof olh)) {
            return true;
        }
        return false;
    }

    public boolean bz() {
        return true;
    }

    @Override // defpackage.oeo
    public final Object fold(Object obj, ofx ofxVar) {
        return ogl.J(this, obj, ofxVar);
    }

    @Override // defpackage.oel, defpackage.oeo
    public final oel get(oem oemVar) {
        return ogl.K(this, oemVar);
    }

    @Override // defpackage.oel
    public final oem getKey() {
        return olm.c;
    }

    @Override // defpackage.oeo
    public final oeo minusKey(oem oemVar) {
        return ogl.L(this, oemVar);
    }

    protected boolean n() {
        return false;
    }

    @Override // defpackage.olm
    public final CancellationException p() {
        Object B = B();
        if (B instanceof ols) {
            Throwable d = ((ols) B).d();
            if (d != null) {
                return D(d, String.valueOf(okl.a(this)).concat(" is cancelling"));
            }
            toString();
            throw new IllegalStateException("Job is still new or active: ".concat(toString()));
        } else if (!(B instanceof olh)) {
            if (B instanceof ojv) {
                return D(((ojv) B).b, null);
            }
            return new oln(String.valueOf(okl.a(this)).concat(" has completed normally"), null, this);
        } else {
            toString();
            throw new IllegalStateException("Job is still new or active: ".concat(toString()));
        }
    }

    @Override // defpackage.oeo
    public final oeo plus(oeo oeoVar) {
        return ogl.M(this, oeoVar);
    }

    @Override // defpackage.olm
    public final oku q(oft oftVar) {
        return G(true, new olk(oftVar));
    }

    @Override // defpackage.olm
    public void s(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new oln(a(), null, this);
        }
        H(cancellationException);
    }

    @Override // defpackage.olm
    public final boolean t() {
        Object B = B();
        if ((B instanceof olh) && ((olh) B).bD()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return (b() + "{" + U(B()) + "}") + "@" + okl.b(this);
    }

    @Override // defpackage.olm
    public final boolean u() {
        Object B = B();
        if (B instanceof ojv) {
            return true;
        }
        if ((B instanceof ols) && ((ols) B).g()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.olm
    public final boolean w() {
        int e;
        do {
            e = e(B());
            if (e == 0) {
                return false;
            }
        } while (e != 1);
        return true;
    }

    @Override // defpackage.olm
    public final ojr x(olt oltVar) {
        ojv ojvVar;
        ojv ojvVar2;
        ojs ojsVar = new ojs(oltVar);
        ojsVar.d = this;
        while (true) {
            Object B = B();
            if (B instanceof okx) {
                okx okxVar = (okx) B;
                if (okxVar.a) {
                    if (this.d.d(B, ojsVar)) {
                        break;
                    }
                } else {
                    R(okxVar);
                }
            } else {
                Throwable th = null;
                if (B instanceof olh) {
                    oly bB = ((olh) B).bB();
                    if (bB == null) {
                        ogo.c(B, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        S((olq) B);
                    } else if (!bB.l(ojsVar, 7)) {
                        boolean l = bB.l(ojsVar, 3);
                        Object B2 = B();
                        if (B2 instanceof ols) {
                            th = ((ols) B2).d();
                        } else {
                            boolean z = okk.a;
                            if (B2 instanceof ojv) {
                                ojvVar2 = (ojv) B2;
                            } else {
                                ojvVar2 = null;
                            }
                            if (ojvVar2 != null) {
                                th = ojvVar2.b;
                            }
                        }
                        ojsVar.a(th);
                        if (l) {
                            boolean z2 = okk.a;
                        } else {
                            return olz.a;
                        }
                    }
                } else {
                    Object B3 = B();
                    if (B3 instanceof ojv) {
                        ojvVar = (ojv) B3;
                    } else {
                        ojvVar = null;
                    }
                    if (ojvVar != null) {
                        th = ojvVar.b;
                    }
                    ojsVar.a(th);
                    return olz.a;
                }
            }
        }
        return ojsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object y(oei oeiVar) {
        Object B;
        oku j;
        do {
            B = B();
            if (!(B instanceof olh)) {
                if (B instanceof ojv) {
                    Throwable th = ((ojv) B).b;
                    if (!okk.b) {
                        throw th;
                    }
                    throw orq.a(th, oeiVar);
                }
                return olu.b(B);
            }
        } while (e(B) < 0);
        final oei I = ogl.I(oeiVar);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(I, this) { // from class: kotlinx.coroutines.JobSupport$AwaitContinuation
            private final olt f;

            {
                this.f = this;
            }

            @Override // kotlinx.coroutines.CancellableContinuationImpl
            protected final String i() {
                return "AwaitContinuation";
            }

            @Override // kotlinx.coroutines.CancellableContinuationImpl
            public final Throwable j(olm olmVar) {
                Throwable d;
                Object B2 = this.f.B();
                if ((B2 instanceof ols) && (d = ((ols) B2).d()) != null) {
                    return d;
                }
                if (B2 instanceof ojv) {
                    return ((ojv) B2).b;
                }
                return olmVar.p();
            }
        };
        cancellableContinuationImpl.q();
        j = okl.j(this, true, new omb(cancellableContinuationImpl));
        ogo.s(cancellableContinuationImpl, j);
        Object a = cancellableContinuationImpl.a();
        if (a == oeq.a) {
            ogl.F(oeiVar);
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8 A[Catch: all -> 0x013c, TryCatch #0 {, blocks: (B:10:0x0013, B:12:0x001d, B:19:0x0037, B:21:0x003e, B:23:0x0043, B:25:0x0049, B:26:0x004c, B:28:0x0057, B:30:0x005d, B:56:0x00ad, B:59:0x00b5, B:63:0x00cc, B:64:0x00d0, B:66:0x00d6, B:68:0x00e0, B:71:0x00e8, B:73:0x00ec, B:75:0x00f2, B:62:0x00c8, B:32:0x0068, B:33:0x006c, B:35:0x0072, B:39:0x007f, B:41:0x0083, B:43:0x008d, B:44:0x0091, B:46:0x0097, B:48:0x00a0, B:51:0x00a5, B:13:0x0023, B:15:0x0027, B:16:0x0031, B:18:0x0035, B:89:0x0129, B:90:0x013b), top: B:94:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6 A[Catch: all -> 0x013c, TryCatch #0 {, blocks: (B:10:0x0013, B:12:0x001d, B:19:0x0037, B:21:0x003e, B:23:0x0043, B:25:0x0049, B:26:0x004c, B:28:0x0057, B:30:0x005d, B:56:0x00ad, B:59:0x00b5, B:63:0x00cc, B:64:0x00d0, B:66:0x00d6, B:68:0x00e0, B:71:0x00e8, B:73:0x00ec, B:75:0x00f2, B:62:0x00c8, B:32:0x0068, B:33:0x006c, B:35:0x0072, B:39:0x007f, B:41:0x0083, B:43:0x008d, B:44:0x0091, B:46:0x0097, B:48:0x00a0, B:51:0x00a5, B:13:0x0023, B:15:0x0027, B:16:0x0031, B:18:0x0035, B:89:0x0129, B:90:0x013b), top: B:94:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(ols olsVar, Object obj) {
        ojv ojvVar;
        Throwable th;
        ArrayList<Throwable> arrayList;
        Object obj2;
        Throwable th2;
        Throwable c;
        boolean z = okk.a;
        Throwable th3 = null;
        if (obj instanceof ojv) {
            ojvVar = (ojv) obj;
        } else {
            ojvVar = null;
        }
        if (ojvVar != null) {
            th = ojvVar.b;
        } else {
            th = null;
        }
        synchronized (olsVar) {
            olsVar.g();
            Object c2 = olsVar.c();
            if (c2 == null) {
                arrayList = new ArrayList(4);
            } else if (c2 instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(c2);
                arrayList = arrayList2;
            } else if (c2 instanceof ArrayList) {
                arrayList = (ArrayList) c2;
            } else {
                Objects.toString(c2);
                throw new IllegalStateException("State is ".concat(c2.toString()));
            }
            Throwable d = olsVar.d();
            if (d != null) {
                arrayList.add(0, d);
            }
            if (th != null && !ogo.i(th, d)) {
                arrayList.add(th);
            }
            olsVar.f(olu.e);
            if (arrayList.isEmpty()) {
                if (olsVar.g()) {
                    th2 = new oln(a(), null, this);
                    th3 = th2;
                }
                if (th3 != null && arrayList.size() > 1) {
                    Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayList.size()));
                    if (okk.b) {
                        c = th3;
                    } else {
                        c = orq.c(th3);
                    }
                    for (Throwable th4 : arrayList) {
                        if (okk.b) {
                            th4 = orq.c(th4);
                        }
                        if (th4 != th3 && th4 != c && !(th4 instanceof CancellationException) && newSetFromMap.add(th4)) {
                            obr.m(th3, th4);
                        }
                    }
                }
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (!(((Throwable) obj2) instanceof CancellationException)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                Throwable th5 = (Throwable) obj2;
                if (th5 == null) {
                    th2 = (Throwable) arrayList.get(0);
                    if (th2 instanceof omi) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            Throwable th6 = (Throwable) next;
                            if (th6 != th2 && (th6 instanceof omi)) {
                                th3 = next;
                                break;
                            }
                        }
                        th3 = th3;
                        if (th3 == null) {
                        }
                    }
                    th3 = th2;
                } else {
                    th3 = th5;
                }
                if (th3 != null) {
                    Set newSetFromMap2 = Collections.newSetFromMap(new IdentityHashMap(arrayList.size()));
                    if (okk.b) {
                    }
                    while (r2.hasNext()) {
                    }
                }
            }
        }
        if (th3 != null && th3 != th) {
            obj = new ojv(th3);
        }
        if (th3 != null && (T(th3) || N(th3))) {
            ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((ojv) obj).a();
        }
        k(obj);
        this.d.d(olsVar, olu.a(obj));
        l(olsVar, obj);
        return obj;
    }

    protected void J() {
    }

    public void bM(Throwable th) {
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bR(Object obj) {
    }

    protected void k(Object obj) {
    }
}
