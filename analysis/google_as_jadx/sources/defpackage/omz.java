package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: omz  reason: default package */
/* loaded from: classes.dex */
public class omz implements ond {
    public final oft a = null;
    public final ojb b;
    public final ojb c;
    public final ojc d;
    public final ojc e;
    private final int f;
    private final ojb g;
    private final ojb h;
    private final ojc i;
    private final ojc j;
    private final ojc k;

    public omz(int i) {
        this.f = i;
        if (i >= 0) {
            long j = 0;
            this.b = new ojb(0L, ojd.a);
            this.c = new ojb(0L, ojd.a);
            int i2 = onb.a;
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    j = i;
                } else {
                    j = Long.MAX_VALUE;
                }
            }
            this.g = new ojb(j, ojd.a);
            this.h = new ojb(D(), ojd.a);
            oqs oqsVar = new oqs(0L, null, this, 3);
            this.d = new ojc(oqsVar, ojd.a);
            this.e = new ojc(oqsVar, ojd.a);
            if (M()) {
                oqsVar = onb.s;
                ogo.c(oqsVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            ojd ojdVar = ojd.a;
            this.i = new ojc(oqsVar, ojdVar);
            this.j = new ojc(onb.r, ojdVar);
            this.k = new ojc(null, ojdVar);
            return;
        }
        throw new IllegalArgumentException(a.ar(i, "Invalid channel capacity: ", ", should be >=0"));
    }

    public static final void C(omm ommVar, oqs oqsVar, int i) {
        ommVar.x(oqsVar, i);
    }

    private final long D() {
        return this.g.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x000d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void E() {
        Object a;
        oqs b;
        if (M()) {
            return;
        }
        oqs oqsVar = (oqs) this.i.a;
        loop0: while (true) {
            long b2 = this.g.b();
            long j = b2 / onb.a;
            if (b() <= b2) {
                if (oqsVar.b < j && oqsVar.b() != null) {
                    P(j, oqsVar);
                }
                F(1L);
                return;
            }
            if (oqsVar.b != j) {
                ojc ojcVar = this.i;
                ona onaVar = ona.a;
                while (true) {
                    a = oqr.a(oqsVar, j, onaVar);
                    if (!orp.a(a)) {
                        oqs b3 = orp.b(a);
                        while (true) {
                            oqs oqsVar2 = (oqs) ojcVar.a;
                            if (oqsVar2.b >= b3.b) {
                                break;
                            } else if (b3.j()) {
                                if (ojcVar.d(oqsVar2, b3)) {
                                    if (oqsVar2.h()) {
                                        oqsVar2.e();
                                    }
                                } else if (b3.h()) {
                                    b3.e();
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
                if (orp.a(a)) {
                    r();
                    P(j, oqsVar);
                    F(1L);
                } else {
                    b = orp.b(a);
                    long j2 = b.b;
                    if (j2 > j) {
                        if (!this.g.c(1 + b2, j2 * onb.a)) {
                            F(1L);
                        } else {
                            F((b.b * onb.a) - b2);
                        }
                    } else {
                        boolean z = okk.a;
                        if (b == null) {
                            oqsVar = b;
                        } else {
                            continue;
                        }
                    }
                }
                b = null;
                if (b == null) {
                }
            }
            int i = (int) (b2 % onb.a);
            Object m = oqsVar.m(i);
            if (!(m instanceof omm) || b2 < this.c.b || !oqsVar.t(i, m, onb.f)) {
                while (true) {
                    Object m2 = oqsVar.m(i);
                    if (m2 instanceof omm) {
                        if (b2 < this.c.b) {
                            if (oqsVar.t(i, m2, new onr((omm) m2))) {
                                break loop0;
                            }
                        } else if (oqsVar.t(i, m2, onb.f)) {
                            if (R(m2)) {
                                oqsVar.s(i, onb.c);
                                break;
                            } else {
                                oqsVar.s(i, onb.i);
                                oqsVar.q(i, false);
                            }
                        }
                    } else if (m2 != onb.i) {
                        if (m2 == null) {
                            if (oqsVar.t(i, null, onb.d)) {
                                break loop0;
                            }
                        } else if (m2 == onb.c || m2 == onb.g || m2 == onb.h || m2 == onb.j || m2 == onb.k) {
                            break loop0;
                        } else if (m2 != onb.e) {
                            Objects.toString(m2);
                            throw new IllegalStateException("Unexpected cell state: ".concat(m2.toString()));
                        }
                    } else {
                        break;
                    }
                }
            } else if (R(m)) {
                oqsVar.s(i, onb.c);
                break;
            } else {
                oqsVar.s(i, onb.i);
                oqsVar.q(i, false);
                F(1L);
            }
        }
        F(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(long j) {
        if ((this.h.a(j) & 4611686018427387904L) != 0) {
            do {
            } while ((this.h.b & 4611686018427387904L) != 0);
        }
    }

    private final void G(omm ommVar) {
        I(ommVar, true);
    }

    private final void H(omm ommVar) {
        I(ommVar, false);
    }

    private final void I(omm ommVar, boolean z) {
        Throwable k;
        if (!(ommVar instanceof omw)) {
            if (ommVar instanceof CancellableContinuationImpl) {
                oei oeiVar = (oei) ommVar;
                if (z) {
                    k = j();
                } else {
                    k = k();
                }
                oeiVar.bN(obr.j(k));
                return;
            } else if (ommVar instanceof ono) {
                ((ono) ommVar).a.bN(new onh(new onf(i())));
                return;
            } else if (ommVar instanceof omv) {
                omv omvVar = (omv) ommVar;
                CancellableContinuationImpl cancellableContinuationImpl = omvVar.b;
                ogo.b(cancellableContinuationImpl);
                omvVar.b = null;
                omvVar.a = onb.k;
                Throwable i = omvVar.c.i();
                if (i == null) {
                    cancellableContinuationImpl.bN(false);
                    return;
                }
                if (okk.b && (cancellableContinuationImpl instanceof oey)) {
                    i = orq.a(i, cancellableContinuationImpl);
                }
                cancellableContinuationImpl.bN(obr.j(i));
                return;
            } else if (ommVar instanceof osi) {
                osi osiVar = (osi) ommVar;
                int i2 = onb.a;
                throw null;
            } else {
                Objects.toString(ommVar);
                throw new IllegalStateException("Unexpected waiter: ".concat(String.valueOf(ommVar)));
            }
        }
        omw omwVar = (omw) ommVar;
        throw null;
    }

    private final boolean J(long j) {
        if (j >= D() && j >= a() + this.f) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x009d, code lost:
        r9 = r9.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0106, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean K(long j, boolean z) {
        omm ommVar;
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        if (i != 2) {
            if (i == 3) {
                oqs O = O(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i2 = onb.a;
                    while (true) {
                        i2--;
                        if (i2 < 0) {
                            break;
                        }
                        long j2 = O.b * onb.a;
                        while (true) {
                            Object m = O.m(i2);
                            if (m == onb.h) {
                                break loop0;
                            }
                            long j3 = i2 + j2;
                            if (m == onb.c) {
                                if (j3 < a()) {
                                    break loop0;
                                } else if (O.t(i2, m, onb.k)) {
                                    O.p(i2);
                                    O.g();
                                    break;
                                }
                            } else if (m != onb.d && m != null) {
                                if (!(m instanceof omm) && !(m instanceof onr)) {
                                    orr orrVar = onb.f;
                                    if (m == orrVar || m == onb.e) {
                                        break loop0;
                                    } else if (m != orrVar) {
                                        break;
                                    }
                                } else if (j3 < a()) {
                                    break loop0;
                                } else {
                                    if (m instanceof onr) {
                                        ommVar = ((onr) m).a;
                                    } else {
                                        ommVar = (omm) m;
                                    }
                                    if (O.t(i2, m, onb.k)) {
                                        obj = ord.a(obj, ommVar);
                                        O.p(i2);
                                        O.g();
                                        break;
                                    }
                                }
                            } else if (O.t(i2, m, onb.k)) {
                                O.g();
                                break;
                            }
                        }
                    }
                } while (O != null);
                if (obj != null) {
                    if (!(obj instanceof ArrayList)) {
                        H((omm) obj);
                    } else {
                        ArrayList arrayList = (ArrayList) obj;
                        int size = arrayList.size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            }
                            H((omm) arrayList.get(size));
                        }
                    }
                }
                return true;
            }
            throw new IllegalStateException(a.ak(i, "unexpected close status: "));
        }
        O(j & 1152921504606846975L);
        if (!z) {
            return true;
        }
        while (true) {
            oqs oqsVar = (oqs) this.e.a;
            long a = a();
            if (b() <= a) {
                break;
            }
            long j4 = a / onb.a;
            if (oqsVar.b != j4 && (oqsVar = z(j4, oqsVar)) == null) {
                if (((oqs) this.e.a).b < j4) {
                    break;
                }
            } else {
                oqsVar.d();
                int i3 = (int) (a % onb.a);
                while (true) {
                    Object m2 = oqsVar.m(i3);
                    if (m2 != null && m2 != onb.d) {
                        if (m2 == onb.c) {
                            return false;
                        }
                        if (m2 != onb.i && m2 != onb.k && m2 != onb.h && m2 != onb.g) {
                            if (m2 == onb.f) {
                                return false;
                            }
                            if (m2 != onb.e && a == a()) {
                                return false;
                            }
                        }
                    } else if (oqsVar.t(i3, m2, onb.g)) {
                        E();
                        break;
                    }
                }
                this.c.c(a, 1 + a);
            }
        }
    }

    private final boolean L(long j) {
        return K(j, true);
    }

    private final boolean M() {
        long D = D();
        if (D != 0 && D != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0000 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int N(oqs oqsVar, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object m = oqsVar.m(i);
            if (m == null) {
                if (J(j)) {
                    if (!z) {
                        if (oqsVar.t(i, null, onb.c)) {
                            return 1;
                        }
                    } else if (!oqsVar.t(i, null, onb.i)) {
                        oqsVar.q(i, false);
                        return 4;
                    }
                } else if (!z) {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (oqsVar.t(i, null, obj2)) {
                        return 2;
                    }
                } else if (!oqsVar.t(i, null, onb.i)) {
                }
            } else if (m == onb.d) {
                if (oqsVar.t(i, m, onb.c)) {
                    return 1;
                }
            } else if (m != onb.j) {
                if (m != onb.g) {
                    if (m == onb.k) {
                        oqsVar.p(i);
                        r();
                        return 4;
                    }
                    boolean z2 = okk.a;
                    oqsVar.p(i);
                    if (m instanceof onr) {
                        m = ((onr) m).a;
                    }
                    if (U(m, obj)) {
                        oqsVar.s(i, onb.h);
                        return 0;
                    } else if (oqsVar.k(i, onb.j) == onb.j) {
                        return 5;
                    } else {
                        oqsVar.q(i, true);
                        return 5;
                    }
                }
                oqsVar.p(i);
                return 5;
            } else {
                oqsVar.p(i);
                return 5;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
        r1 = r1.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e2, code lost:
        r1 = r1.c();
        r3 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final oqs O(long j) {
        ArrayList arrayList;
        long j2;
        Object obj = this.i.a;
        oqs oqsVar = (oqs) this.d.a;
        if (oqsVar.b > ((oqs) obj).b) {
            obj = oqsVar;
        }
        oqs oqsVar2 = (oqs) this.e.a;
        int i = (oqsVar2.b > ((oqs) obj).b ? 1 : (oqsVar2.b == ((oqs) obj).b ? 0 : -1));
        oqs oqsVar3 = obj;
        if (i > 0) {
            oqsVar3 = oqsVar2;
        }
        oqs oqsVar4 = (oqs) oqsVar3;
        while (true) {
            Object a = oqsVar4.a();
            orr orrVar = oqr.a;
            arrayList = 0;
            if (a == orrVar) {
                break;
            }
            oqs oqsVar5 = (oqs) a;
            if (oqsVar5 == null) {
                if (oqsVar4.a.d(null, orrVar)) {
                    break;
                }
            } else {
                oqsVar4 = oqsVar5;
            }
        }
        if (u()) {
            oqs oqsVar6 = oqsVar4;
            loop1: do {
                int i2 = onb.a;
                while (true) {
                    i2--;
                    if (i2 < 0) {
                        break;
                    }
                    j2 = (oqsVar6.b * onb.a) + i2;
                    if (j2 < a()) {
                        break loop1;
                    }
                    while (true) {
                        Object m = oqsVar6.m(i2);
                        if (m != null && m != onb.d) {
                            if (m == onb.c) {
                                break loop1;
                            }
                        } else if (oqsVar6.t(i2, m, onb.k)) {
                            oqsVar6.g();
                            break;
                        }
                    }
                }
            } while (oqsVar6 != null);
            j2 = -1;
            if (j2 != -1) {
                l(j2);
            }
        }
        oqs oqsVar7 = oqsVar4;
        loop4: while (oqsVar7 != null) {
            int i3 = onb.a;
            while (true) {
                i3--;
                if (i3 >= 0) {
                    if ((oqsVar7.b * onb.a) + i3 < j) {
                        break loop4;
                    }
                    while (true) {
                        Object m2 = oqsVar7.m(i3);
                        if (m2 != null && m2 != onb.d) {
                            if (m2 instanceof onr) {
                                if (oqsVar7.t(i3, m2, onb.k)) {
                                    arrayList = ord.a(arrayList, ((onr) m2).a);
                                    oqsVar7.q(i3, true);
                                    break;
                                }
                            } else if (!(m2 instanceof omm)) {
                                break;
                            } else if (oqsVar7.t(i3, m2, onb.k)) {
                                arrayList = ord.a(arrayList, m2);
                                oqsVar7.q(i3, true);
                                break;
                            }
                        } else if (oqsVar7.t(i3, m2, onb.k)) {
                            oqsVar7.g();
                            break;
                        }
                    }
                }
            }
        }
        if (arrayList != null) {
            if (!(arrayList instanceof ArrayList)) {
                G((omm) arrayList);
            } else {
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    G((omm) arrayList2.get(size));
                }
            }
        }
        return oqsVar4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x000f, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void P(long j, oqs oqsVar) {
        oqs b;
        oqs b2;
        while (oqsVar.b < j && (b2 = oqsVar.b()) != null) {
            oqsVar = b2;
        }
        while (true) {
            if (oqsVar.i() && (b = oqsVar.b()) != null) {
                oqsVar = b;
            } else {
                ojc ojcVar = this.i;
                while (true) {
                    oqs oqsVar2 = (oqs) ojcVar.a;
                    if (oqsVar2.b < oqsVar.b) {
                        if (oqsVar.j()) {
                            if (ojcVar.d(oqsVar2, oqsVar)) {
                                if (oqsVar2.h()) {
                                    oqsVar2.e();
                                    return;
                                }
                                return;
                            } else if (oqsVar.h()) {
                                oqsVar.e();
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private static final void Q(omm ommVar, oqs oqsVar, int i) {
        ommVar.x(oqsVar, i + onb.a);
    }

    private static final boolean R(Object obj) {
        if (obj instanceof CancellableContinuationImpl) {
            ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return onb.c((CancellableContinuationImpl) obj, ocn.a);
        } else if (!(obj instanceof osi)) {
            if (obj instanceof omw) {
                omw omwVar = (omw) obj;
                throw null;
            }
            Objects.toString(obj);
            throw new IllegalStateException("Unexpected waiter: ".concat(String.valueOf(obj)));
        } else {
            ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            osi osiVar = (osi) obj;
            throw null;
        }
    }

    private final Object S(oei oeiVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
        cancellableContinuationImpl.q();
        Throwable k = k();
        if (okk.b) {
            k = orq.a(k, cancellableContinuationImpl);
        }
        cancellableContinuationImpl.bN(obr.j(k));
        Object a = cancellableContinuationImpl.a();
        if (a == oeq.a) {
            ogl.F(oeiVar);
        }
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    private final void T(CancellableContinuationImpl cancellableContinuationImpl) {
        Throwable k = k();
        if (okk.b) {
            k = orq.a(k, cancellableContinuationImpl);
        }
        cancellableContinuationImpl.bN(obr.j(k));
    }

    private static final boolean U(Object obj, Object obj2) {
        if (!(obj instanceof osi)) {
            if (obj instanceof ono) {
                ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
                return onb.c(((ono) obj).a, new onh(obj2));
            } else if (obj instanceof omv) {
                ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
                omv omvVar = (omv) obj;
                CancellableContinuationImpl cancellableContinuationImpl = omvVar.b;
                ogo.b(cancellableContinuationImpl);
                omvVar.b = null;
                omvVar.a = obj2;
                omz omzVar = omvVar.c;
                return onb.c(cancellableContinuationImpl, true);
            } else if (obj instanceof CancellableContinuationImpl) {
                ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return onb.c((CancellableContinuationImpl) obj, obj2);
            } else {
                Objects.toString(obj);
                throw new IllegalStateException("Unexpected receiver type: ".concat(String.valueOf(obj)));
            }
        }
        osi osiVar = (osi) obj;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object e(omz omzVar, oei oeiVar) {
        omx omxVar;
        int i;
        if (oeiVar instanceof omx) {
            omxVar = (omx) oeiVar;
            int i2 = omxVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                omxVar.c = i2 - Integer.MIN_VALUE;
                omx omxVar2 = omxVar;
                Object obj = omxVar2.a;
                Object obj2 = oeq.a;
                i = omxVar2.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                        return ((onh) obj).b;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obr.k(obj);
                oqs oqsVar = (oqs) omzVar.e.a;
                while (!omzVar.q()) {
                    long b = omzVar.c.b();
                    long j = b / onb.a;
                    int i3 = (int) (b % onb.a);
                    if (oqsVar.b != j) {
                        oqs z = omzVar.z(j, oqsVar);
                        if (z != null) {
                            oqsVar = z;
                        } else {
                            continue;
                        }
                    }
                    Object y = omzVar.y(oqsVar, i3, b, null);
                    if (y != onb.l) {
                        if (y == onb.n) {
                            if (b < omzVar.b()) {
                                oqsVar.d();
                            }
                        } else if (y == onb.m) {
                            omxVar2.c = 1;
                            Object x = omzVar.x(oqsVar, i3, b, omxVar2);
                            if (x == obj2) {
                                return obj2;
                            }
                            return x;
                        } else {
                            oqsVar.d();
                            return y;
                        }
                    } else {
                        throw new IllegalStateException("unexpected");
                    }
                }
                return new onf(omzVar.i());
            }
        }
        omxVar = new omx(omzVar, oeiVar);
        omx omxVar22 = omxVar;
        Object obj3 = omxVar22.a;
        Object obj22 = oeq.a;
        i = omxVar22.c;
        if (i == 0) {
        }
    }

    public final oqs A(long j, oqs oqsVar) {
        Object a;
        long j2;
        long j3;
        int i = onb.a;
        ona onaVar = ona.a;
        loop0: while (true) {
            a = oqr.a(oqsVar, j, onaVar);
            if (!orp.a(a)) {
                oqs b = orp.b(a);
                while (true) {
                    ojc ojcVar = this.d;
                    oqs oqsVar2 = (oqs) ojcVar.a;
                    if (oqsVar2.b >= b.b) {
                        break loop0;
                    } else if (b.j()) {
                        if (ojcVar.d(oqsVar2, b)) {
                            if (oqsVar2.h()) {
                                oqsVar2.e();
                            }
                        } else if (b.h()) {
                            b.e();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (orp.a(a)) {
            r();
            if (oqsVar.b * onb.a >= a()) {
                return null;
            }
            oqsVar.d();
            return null;
        }
        oqs b2 = orp.b(a);
        long j4 = b2.b;
        if (j4 > j) {
            long j5 = onb.a;
            ojb ojbVar = this.b;
            do {
                j2 = ojbVar.b;
                j3 = 1152921504606846975L & j2;
                if (j3 >= j4 * j5) {
                    break;
                }
            } while (!this.b.c(j2, onb.b(j3, (int) (j2 >> 60))));
            if (b2.b * onb.a >= a()) {
                return null;
            }
            b2.d();
            return null;
        }
        boolean z = okk.a;
        return b2;
    }

    public final long a() {
        return this.c.b;
    }

    public final long b() {
        return this.b.b & 1152921504606846975L;
    }

    @Override // defpackage.onp
    public final Object c(oei oeiVar) {
        oqs oqsVar = (oqs) this.e.a;
        while (!q()) {
            long b = this.c.b();
            long j = b / onb.a;
            int i = (int) (b % onb.a);
            if (oqsVar.b != j) {
                oqs z = z(j, oqsVar);
                if (z != null) {
                    oqsVar = z;
                } else {
                    continue;
                }
            }
            Object y = y(oqsVar, i, b, null);
            if (y != onb.l) {
                if (y == onb.n) {
                    if (b < b()) {
                        oqsVar.d();
                    }
                } else {
                    if (y == onb.m) {
                        CancellableContinuationImpl r = ogo.r(ogl.I(oeiVar));
                        try {
                            Object y2 = y(oqsVar, i, b, r);
                            if (y2 == onb.l) {
                                C(r, oqsVar, i);
                            } else {
                                if (y2 == onb.n) {
                                    if (b < b()) {
                                        oqsVar.d();
                                    }
                                    oqs oqsVar2 = (oqs) this.e.a;
                                    while (true) {
                                        if (q()) {
                                            r.bN(obr.j(j()));
                                            break;
                                        }
                                        long b2 = this.c.b();
                                        long j2 = onb.a;
                                        long j3 = b2 / j2;
                                        int i2 = (int) (b2 % j2);
                                        if (oqsVar2.b != j3) {
                                            oqs z2 = z(j3, oqsVar2);
                                            if (z2 != null) {
                                                oqsVar2 = z2;
                                            } else {
                                                continue;
                                            }
                                        }
                                        y2 = y(oqsVar2, i2, b2, r);
                                        if (y2 == onb.l) {
                                            C(r, oqsVar2, i2);
                                            break;
                                        } else if (y2 == onb.n) {
                                            if (b2 < b()) {
                                                oqsVar2.d();
                                            }
                                        } else if (y2 != onb.m) {
                                            oqsVar2.d();
                                        } else {
                                            throw new IllegalStateException("unexpected");
                                        }
                                    }
                                } else {
                                    oqsVar.d();
                                }
                                r.C(y2);
                            }
                            y = r.a();
                            if (y == oeq.a) {
                                ogl.F(oeiVar);
                                return y;
                            }
                        } catch (Throwable th) {
                            r.t();
                            throw th;
                        }
                    } else {
                        oqsVar.d();
                    }
                    return y;
                }
            } else {
                throw new IllegalStateException("unexpected");
            }
        }
        throw orq.b(j());
    }

    @Override // defpackage.onp
    public final Object d(oei oeiVar) {
        return e(this, oeiVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x019f, code lost:
        if (r0 == defpackage.oeq.a) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ac, code lost:
        return defpackage.ocn.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
        if (r0 == defpackage.oeq.a) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d5, code lost:
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d7, code lost:
        T(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e6, code lost:
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0115, code lost:
        if (r19 >= a()) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0117, code lost:
        r17.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011a, code lost:
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0186, code lost:
        if (r0 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018e, code lost:
        r1.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0191, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
        if (r0 == defpackage.oeq.a) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0184  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [kotlinx.coroutines.CancellableContinuationImpl] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v38 */
    @Override // defpackage.onq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(Object obj, oei oeiVar) {
        oqs oqsVar;
        Object obj2;
        ?? r1;
        CancellableContinuationImpl cancellableContinuationImpl;
        ocn ocnVar;
        oeq oeqVar;
        CancellableContinuationImpl cancellableContinuationImpl2;
        oqs oqsVar2;
        oqs oqsVar3 = (oqs) this.d.a;
        while (true) {
            long b = this.b.b();
            long j = b & 1152921504606846975L;
            boolean t = t(b);
            long j2 = j / onb.a;
            int i = (int) (j % onb.a);
            if (oqsVar3.b != j2) {
                oqs A = A(j2, oqsVar3);
                if (A == null) {
                    if (t) {
                        obj2 = S(oeiVar);
                    }
                } else {
                    oqsVar = A;
                }
            } else {
                oqsVar = oqsVar3;
            }
            oqs oqsVar4 = oqsVar;
            int w = w(oqsVar, i, obj, j, null, t);
            if (w != 0) {
                if (w == 1) {
                    break;
                } else if (w != 2) {
                    if (w != 3) {
                        if (w != 4) {
                            oqsVar4.d();
                            oqsVar3 = oqsVar4;
                        } else {
                            if (j < a()) {
                                oqsVar4.d();
                            }
                            obj2 = S(oeiVar);
                        }
                    } else {
                        CancellableContinuationImpl r = ogo.r(ogl.I(oeiVar));
                        try {
                            r1 = w(oqsVar4, i, obj, j, r, false);
                            try {
                                if (r1 != 0) {
                                    if (r1 != 1) {
                                        if (r1 != 2) {
                                            if (r1 != 4) {
                                                if (r1 == 5) {
                                                    oqsVar4.d();
                                                    oqs oqsVar5 = (oqs) this.d.a;
                                                    while (true) {
                                                        long b2 = this.b.b();
                                                        long j3 = b2 & 1152921504606846975L;
                                                        boolean t2 = t(b2);
                                                        long j4 = onb.a;
                                                        long j5 = j3 / j4;
                                                        int i2 = (int) (j3 % j4);
                                                        if (oqsVar5.b != j5) {
                                                            try {
                                                                oqs A2 = A(j5, oqsVar5);
                                                                if (A2 == null) {
                                                                    if (t2) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    cancellableContinuationImpl2 = r;
                                                                    oqsVar2 = A2;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                CancellableContinuationImpl cancellableContinuationImpl3 = r;
                                                            }
                                                        } else {
                                                            cancellableContinuationImpl2 = r;
                                                            oqsVar2 = oqsVar5;
                                                        }
                                                        oqs oqsVar6 = oqsVar2;
                                                        r = cancellableContinuationImpl2;
                                                        int w2 = w(oqsVar2, i2, obj, j3, cancellableContinuationImpl2, t2);
                                                        if (w2 != 0) {
                                                            if (w2 != 1) {
                                                                if (w2 != 2) {
                                                                    if (w2 != 3) {
                                                                        if (w2 == 4) {
                                                                            break;
                                                                        }
                                                                        oqsVar6.d();
                                                                        oqsVar5 = oqsVar6;
                                                                    } else {
                                                                        throw new IllegalStateException("unexpected");
                                                                    }
                                                                } else {
                                                                    cancellableContinuationImpl = r;
                                                                    if (t2) {
                                                                        oqsVar6.g();
                                                                    } else {
                                                                        Q(cancellableContinuationImpl, oqsVar6, i2);
                                                                    }
                                                                }
                                                            } else {
                                                                cancellableContinuationImpl = r;
                                                                ocnVar = ocn.a;
                                                                break;
                                                            }
                                                        } else {
                                                            cancellableContinuationImpl = r;
                                                            oqsVar6.d();
                                                            ocnVar = ocn.a;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                            } else {
                                                cancellableContinuationImpl = r;
                                                if (j < a()) {
                                                    oqsVar4.d();
                                                }
                                            }
                                            T(cancellableContinuationImpl);
                                        } else {
                                            cancellableContinuationImpl = r;
                                            Q(cancellableContinuationImpl, oqsVar4, i);
                                        }
                                        obj2 = cancellableContinuationImpl.a();
                                        if (obj2 == oeq.a) {
                                            ogl.F(oeiVar);
                                        }
                                        oeqVar = oeq.a;
                                        if (obj2 != oeqVar) {
                                            obj2 = ocn.a;
                                        }
                                    } else {
                                        cancellableContinuationImpl = r;
                                        ocnVar = ocn.a;
                                    }
                                } else {
                                    cancellableContinuationImpl = r;
                                    oqsVar4.d();
                                    ocnVar = ocn.a;
                                }
                                cancellableContinuationImpl.bN(ocnVar);
                                obj2 = cancellableContinuationImpl.a();
                                if (obj2 == oeq.a) {
                                }
                                oeqVar = oeq.a;
                                if (obj2 != oeqVar) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = r;
                        }
                    }
                } else if (t) {
                    oqsVar4.g();
                    obj2 = S(oeiVar);
                } else {
                    boolean z = okk.a;
                }
            } else {
                oqsVar4.d();
                break;
            }
        }
        return obj2;
    }

    @Override // defpackage.onp
    public final Object g() {
        long j = this.c.b;
        long j2 = this.b.b;
        if (L(j2)) {
            return new onf(i());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return onh.a;
        }
        ojc ojcVar = this.e;
        orr orrVar = onb.j;
        oqs oqsVar = (oqs) ojcVar.a;
        while (!q()) {
            long b = this.c.b();
            long j3 = onb.a;
            long j4 = b / j3;
            int i = (int) (b % j3);
            if (oqsVar.b != j4) {
                oqs z = z(j4, oqsVar);
                if (z != null) {
                    oqsVar = z;
                } else {
                    continue;
                }
            }
            Object y = y(oqsVar, i, b, orrVar);
            if (y == onb.l) {
                n(b);
                oqsVar.g();
                return onh.a;
            } else if (y == onb.n) {
                if (b < b()) {
                    oqsVar.d();
                }
            } else if (y != onb.m) {
                oqsVar.d();
                return y;
            } else {
                throw new IllegalStateException("unexpected");
            }
        }
        return new onf(i());
    }

    @Override // defpackage.onq
    public Object h(Object obj) {
        oqs oqsVar;
        long j = this.b.b;
        if (!t(j) && !J(j & 1152921504606846975L)) {
            return onh.a;
        }
        ojc ojcVar = this.d;
        orr orrVar = onb.i;
        oqs oqsVar2 = (oqs) ojcVar.a;
        while (true) {
            long b = this.b.b();
            long j2 = b & 1152921504606846975L;
            boolean t = t(b);
            long j3 = onb.a;
            long j4 = j2 / j3;
            int i = (int) (j2 % j3);
            if (oqsVar2.b != j4) {
                oqs A = A(j4, oqsVar2);
                if (A == null) {
                    if (t) {
                        return new onf(k());
                    }
                } else {
                    oqsVar = A;
                }
            } else {
                oqsVar = oqsVar2;
            }
            int w = w(oqsVar, i, obj, j2, orrVar, t);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            if (w != 4) {
                                oqsVar.d();
                                oqsVar2 = oqsVar;
                            } else {
                                if (j2 < a()) {
                                    oqsVar.d();
                                }
                                return new onf(k());
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    } else if (t) {
                        oqsVar.g();
                        return new onf(k());
                    } else {
                        oqsVar.g();
                        return onh.a;
                    }
                } else {
                    return ocn.a;
                }
            } else {
                oqsVar.d();
                return ocn.a;
            }
        }
    }

    public final Throwable i() {
        return (Throwable) this.j.a;
    }

    public final Throwable j() {
        Throwable i = i();
        if (i == null) {
            return new oni();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Throwable k() {
        Throwable i = i();
        if (i == null) {
            return new onj();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void l(long j) {
        boolean z = okk.a;
        oqs oqsVar = (oqs) this.e.a;
        while (true) {
            ojb ojbVar = this.c;
            int i = this.f;
            long j2 = ojbVar.b;
            if (j < Math.max(i + j2, D())) {
                return;
            }
            if (this.c.c(j2, 1 + j2)) {
                long j3 = j2 / onb.a;
                int i2 = (int) (j2 % onb.a);
                if (oqsVar.b != j3) {
                    oqs z2 = z(j3, oqsVar);
                    if (z2 != null) {
                        oqsVar = z2;
                    }
                }
                if (y(oqsVar, i2, j2, null) == onb.n) {
                    if (j2 < b()) {
                        oqsVar.d();
                    }
                } else {
                    oqsVar.d();
                }
            }
        }
    }

    @Override // defpackage.onq
    public final void m(oft oftVar) {
        if (this.k.d(null, oftVar)) {
            return;
        }
        ojc ojcVar = this.k;
        do {
            Object obj = ojcVar.a;
            if (obj != onb.p) {
                if (obj == onb.q) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                Objects.toString(obj);
                throw new IllegalStateException("Another handler is already registered: ".concat(String.valueOf(obj)));
            }
        } while (!this.k.d(onb.p, onb.q));
        oftVar.a(i());
    }

    public final void n(long j) {
        long j2;
        long j3;
        if (!M()) {
            do {
            } while (D() <= j);
            int i = onb.b;
            for (int i2 = 0; i2 < i; i2++) {
                long D = D();
                if (D == (4611686018427387903L & this.h.b) && D == D()) {
                    return;
                }
            }
            ojb ojbVar = this.h;
            do {
                j2 = ojbVar.b;
            } while (!ojbVar.c(j2, onb.a(j2 & 4611686018427387903L, true)));
            while (true) {
                long D2 = D();
                long j4 = this.h.b;
                long j5 = j4 & 4611686018427387903L;
                long j6 = 4611686018427387904L & j4;
                if (D2 == j5 && D2 == D()) {
                    break;
                } else if (j6 == 0) {
                    this.h.c(j4, onb.a(j5, true));
                }
            }
            ojb ojbVar2 = this.h;
            do {
                j3 = ojbVar2.b;
            } while (!ojbVar2.c(j3, onb.a(j3 & 4611686018427387903L, false)));
        }
    }

    @Override // defpackage.onq
    public final boolean o(Throwable th) {
        return p(th, false);
    }

    protected final boolean p(Throwable th, boolean z) {
        long j;
        long b;
        Object obj;
        orr orrVar;
        long j2;
        long j3;
        if (z) {
            ojb ojbVar = this.b;
            do {
                j3 = ojbVar.b;
                if (((int) (j3 >> 60)) != 0) {
                    break;
                }
            } while (!ojbVar.c(j3, onb.b(j3 & 1152921504606846975L, 1)));
        }
        boolean d = this.j.d(onb.r, th);
        if (z) {
            ojb ojbVar2 = this.b;
            do {
                j2 = ojbVar2.b;
            } while (!ojbVar2.c(j2, onb.b(j2 & 1152921504606846975L, 3)));
        } else {
            ojb ojbVar3 = this.b;
            do {
                j = ojbVar3.b;
                int i = (int) (j >> 60);
                if (i != 0) {
                    if (i != 1) {
                        break;
                    }
                    b = onb.b(j & 1152921504606846975L, 3);
                } else {
                    b = onb.b(j & 1152921504606846975L, 2);
                }
            } while (!ojbVar3.c(j, b));
        }
        r();
        if (d) {
            ojc ojcVar = this.k;
            do {
                obj = ojcVar.a;
                if (obj == null) {
                    orrVar = onb.p;
                } else {
                    orrVar = onb.q;
                }
            } while (!ojcVar.d(obj, orrVar));
            if (obj != null) {
                ogy.c(obj, 1);
                ((oft) obj).a(i());
                return true;
            }
        }
        return d;
    }

    public final boolean q() {
        return L(this.b.b);
    }

    @Override // defpackage.onq
    public final boolean r() {
        return t(this.b.b);
    }

    @Override // defpackage.onp
    public final void s(CancellationException cancellationException) {
        p(cancellationException, true);
    }

    public final boolean t(long j) {
        return K(j, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0197, code lost:
        r3 = r3.b();
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0197 A[EDGE_INSN: B:107:0x0197->B:86:0x0197 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        oqs oqsVar;
        int i;
        int i2;
        String str;
        StringBuilder sb = new StringBuilder();
        int i3 = (int) (this.b.b >> 60);
        if (i3 != 2) {
            if (i3 == 3) {
                sb.append("cancelled,");
            }
        } else {
            sb.append("closed,");
        }
        sb.append("capacity=" + this.f + ",");
        sb.append("data=[");
        List P = obr.P((oqs) this.e.a, (oqs) this.d.a, (oqs) this.i.a);
        ArrayList arrayList = new ArrayList();
        for (Object obj : P) {
            if (((oqs) obj) != onb.s) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long j = ((oqs) next).b;
                do {
                    Object next2 = it.next();
                    long j2 = ((oqs) next2).b;
                    int i4 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i4 > 0) {
                        j = j2;
                    }
                    if (i4 > 0) {
                        next = next2;
                    }
                } while (it.hasNext());
                oqsVar = (oqs) next;
                long a = a();
                long b = b();
                loop2: do {
                    i = onb.a;
                    i2 = 0;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        long j3 = (oqsVar.b * onb.a) + i2;
                        int i5 = (j3 > b ? 1 : (j3 == b ? 0 : -1));
                        if (i5 >= 0 && j3 >= a) {
                            break loop2;
                        }
                        Object m = oqsVar.m(i2);
                        Object l = oqsVar.l(i2);
                        if (m instanceof CancellableContinuationImpl) {
                            int i6 = (j3 > a ? 1 : (j3 == a ? 0 : -1));
                            if (i6 < 0 && i5 >= 0) {
                                str = "receive";
                            } else if (i5 < 0 && i6 >= 0) {
                                str = "send";
                            } else {
                                str = "cont";
                            }
                        } else if (m instanceof osi) {
                            int i7 = (j3 > a ? 1 : (j3 == a ? 0 : -1));
                            if (i7 < 0 && i5 >= 0) {
                                str = "onReceive";
                            } else if (i5 < 0 && i7 >= 0) {
                                str = "onSend";
                            } else {
                                str = "select";
                            }
                        } else if (m instanceof ono) {
                            str = "receiveCatching";
                        } else if (m instanceof omw) {
                            str = "sendBroadcast";
                        } else if (m instanceof onr) {
                            str = a.al(m, "EB(", ")");
                        } else if (!ogo.i(m, onb.e) && !ogo.i(m, onb.f)) {
                            if (m != null && !ogo.i(m, onb.d) && !ogo.i(m, onb.h) && !ogo.i(m, onb.g) && !ogo.i(m, onb.j) && !ogo.i(m, onb.i) && !ogo.i(m, onb.k)) {
                                str = m.toString();
                            }
                            i2++;
                        } else {
                            str = "resuming_sender";
                        }
                        if (l != null) {
                            sb.append("(" + str + "," + l + "),");
                        } else {
                            sb.append(String.valueOf(str).concat(","));
                        }
                        i2++;
                    }
                } while (oqsVar != null);
                if (sb.length() == 0) {
                    if (sb.charAt(ogy.o(sb)) == ',') {
                        ogo.d(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
                    }
                    sb.append("]");
                    return sb.toString();
                }
                throw new NoSuchElementException("Char sequence is empty.");
            }
            oqsVar = (oqs) next;
            long a2 = a();
            long b2 = b();
            loop2: do {
                i = onb.a;
                i2 = 0;
                while (true) {
                    if (i2 >= i) {
                    }
                    i2++;
                }
            } while (oqsVar != null);
            if (sb.length() == 0) {
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    protected boolean u() {
        return false;
    }

    @Override // defpackage.onp
    public final omv v() {
        return new omv(this);
    }

    public final int w(oqs oqsVar, int i, Object obj, long j, Object obj2, boolean z) {
        oqsVar.r(i, obj);
        if (z) {
            return N(oqsVar, i, obj, j, obj2, true);
        }
        Object m = oqsVar.m(i);
        if (m == null) {
            if (J(j)) {
                if (oqsVar.t(i, null, onb.c)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (oqsVar.t(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (m instanceof omm) {
            oqsVar.p(i);
            if (U(m, obj)) {
                oqsVar.s(i, onb.h);
                return 0;
            } else if (oqsVar.k(i, onb.j) == onb.j) {
                return 5;
            } else {
                oqsVar.q(i, true);
                return 5;
            }
        }
        return N(oqsVar, i, obj, j, obj2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(oqs oqsVar, int i, long j, oei oeiVar) {
        omy omyVar;
        int i2;
        onh onhVar;
        if (oeiVar instanceof omy) {
            omyVar = (omy) oeiVar;
            int i3 = omyVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                omyVar.c = i3 - Integer.MIN_VALUE;
                Object obj = omyVar.a;
                oeq oeqVar = oeq.a;
                i2 = omyVar.c;
                if (i2 == 0) {
                    if (i2 == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    omyVar.c = 1;
                    CancellableContinuationImpl r = ogo.r(ogl.I(omyVar));
                    try {
                        ono onoVar = new ono(r);
                        Object y = y(oqsVar, i, j, onoVar);
                        if (y == onb.l) {
                            C(onoVar, oqsVar, i);
                        } else {
                            if (y == onb.n) {
                                if (j < b()) {
                                    oqsVar.d();
                                }
                                oqs oqsVar2 = (oqs) this.e.a;
                                while (true) {
                                    if (q()) {
                                        r.bN(new onh(new onf(i())));
                                        break;
                                    }
                                    long b = this.c.b();
                                    long j2 = onb.a;
                                    long j3 = b / j2;
                                    int i4 = (int) (b % j2);
                                    if (oqsVar2.b != j3) {
                                        oqs z = z(j3, oqsVar2);
                                        if (z != null) {
                                            oqsVar2 = z;
                                        } else {
                                            continue;
                                        }
                                    }
                                    Object y2 = y(oqsVar2, i4, b, onoVar);
                                    if (y2 == onb.l) {
                                        C(onoVar, oqsVar2, i4);
                                        break;
                                    } else if (y2 == onb.n) {
                                        if (b < b()) {
                                            oqsVar2.d();
                                        }
                                    } else if (y2 != onb.m) {
                                        oqsVar2.d();
                                        onhVar = new onh(y2);
                                    } else {
                                        throw new IllegalStateException("unexpected");
                                    }
                                }
                            } else {
                                oqsVar.d();
                                onhVar = new onh(y);
                            }
                            r.C(onhVar);
                        }
                        obj = r.a();
                        if (obj == oeq.a) {
                            ogl.F(omyVar);
                        }
                        if (obj == oeqVar) {
                            return oeqVar;
                        }
                    } catch (Throwable th) {
                        r.t();
                        throw th;
                    }
                }
                return ((onh) obj).b;
            }
        }
        omyVar = new omy(this, oeiVar);
        Object obj2 = omyVar.a;
        oeq oeqVar2 = oeq.a;
        i2 = omyVar.c;
        if (i2 == 0) {
        }
        return ((onh) obj2).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:?, code lost:
        return defpackage.onb.n;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(oqs oqsVar, int i, long j, Object obj) {
        Object m = oqsVar.m(i);
        if (m == null) {
            if (j >= (this.b.b & 1152921504606846975L)) {
                if (obj == null) {
                    return onb.m;
                }
                if (oqsVar.t(i, null, obj)) {
                    E();
                    return onb.l;
                }
            }
        } else if (m == onb.c && oqsVar.t(i, m, onb.h)) {
            E();
            return oqsVar.n(i);
        }
        while (true) {
            Object m2 = oqsVar.m(i);
            if (m2 != null && m2 != onb.d) {
                if (m2 == onb.c) {
                    if (oqsVar.t(i, m2, onb.h)) {
                        E();
                        return oqsVar.n(i);
                    }
                } else if (m2 != onb.i && m2 != onb.g) {
                    if (m2 == onb.k) {
                        E();
                        return onb.n;
                    } else if (m2 != onb.f && oqsVar.t(i, m2, onb.e)) {
                        boolean z = m2 instanceof onr;
                        if (z) {
                            m2 = ((onr) m2).a;
                        }
                        if (R(m2)) {
                            oqsVar.s(i, onb.h);
                            E();
                            return oqsVar.n(i);
                        }
                        oqsVar.s(i, onb.i);
                        oqsVar.q(i, false);
                        if (z) {
                            E();
                        }
                        return onb.n;
                    }
                }
            } else if (j < (this.b.b & 1152921504606846975L)) {
                if (oqsVar.t(i, m2, onb.g)) {
                    E();
                    return onb.n;
                }
            } else if (obj == null) {
                return onb.m;
            } else {
                if (oqsVar.t(i, m2, obj)) {
                    E();
                    return onb.l;
                }
            }
        }
    }

    public final oqs z(long j, oqs oqsVar) {
        Object a;
        long j2;
        long j3;
        int i = onb.a;
        ona onaVar = ona.a;
        loop0: while (true) {
            a = oqr.a(oqsVar, j, onaVar);
            if (!orp.a(a)) {
                oqs b = orp.b(a);
                while (true) {
                    ojc ojcVar = this.e;
                    oqs oqsVar2 = (oqs) ojcVar.a;
                    if (oqsVar2.b >= b.b) {
                        break loop0;
                    } else if (b.j()) {
                        if (ojcVar.d(oqsVar2, b)) {
                            if (oqsVar2.h()) {
                                oqsVar2.e();
                            }
                        } else if (b.h()) {
                            b.e();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (orp.a(a)) {
            r();
            if (oqsVar.b * onb.a >= b()) {
                return null;
            }
            oqsVar.d();
            return null;
        }
        oqs b2 = orp.b(a);
        if (!M() && j <= D() / onb.a) {
            ojc ojcVar2 = this.i;
            while (true) {
                oqs oqsVar3 = (oqs) ojcVar2.a;
                if (oqsVar3.b >= b2.b || !b2.j()) {
                    break;
                } else if (ojcVar2.d(oqsVar3, b2)) {
                    if (oqsVar3.h()) {
                        oqsVar3.e();
                    }
                } else if (b2.h()) {
                    b2.e();
                }
            }
        }
        long j4 = b2.b;
        if (j4 > j) {
            long j5 = onb.a;
            ojb ojbVar = this.c;
            do {
                j2 = j4 * j5;
                j3 = ojbVar.b;
                if (j3 >= j2) {
                    break;
                }
            } while (!this.c.c(j3, j2));
            if (b2.b * onb.a >= b()) {
                return null;
            }
            b2.d();
            return null;
        }
        boolean z = okk.a;
        return b2;
    }
}
