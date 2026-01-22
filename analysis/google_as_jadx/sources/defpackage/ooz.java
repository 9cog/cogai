package defpackage;

import java.util.Arrays;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: ooz  reason: default package */
/* loaded from: classes.dex */
public final class ooz extends opk implements oot, ooa, opy {
    public Object[] a;
    public long b;
    public long c;
    private int f;
    private int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[Catch: all -> 0x011e, TRY_ENTER, TryCatch #2 {all -> 0x003b, blocks: (B:14:0x0037, B:31:0x007f, B:32:0x0081, B:41:0x00ae, B:42:0x00af, B:44:0x00b3, B:46:0x00b7, B:47:0x00bc, B:48:0x00bf, B:50:0x00c3, B:51:0x00d9, B:56:0x00ea, B:57:0x00eb, B:59:0x00f3, B:60:0x00f6, B:62:0x00fa, B:70:0x0106, B:71:0x0109, B:52:0x00da, B:54:0x00e2, B:55:0x00e5, B:33:0x0082, B:35:0x008c, B:36:0x008f, B:38:0x009e, B:39:0x00a2), top: B:84:0x0037 }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [oob, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object d(ooz oozVar, oob oobVar, oei oeiVar) {
        ooy ooyVar;
        int i;
        opb opbVar;
        ooz oozVar2;
        opb opbVar2;
        ?? r5;
        olm olmVar;
        Object obj;
        char c;
        Object obj2;
        olm olmVar2;
        ooz oozVar3 = oozVar;
        Object obj3 = oobVar;
        if (oeiVar instanceof ooy) {
            ooyVar = (ooy) oeiVar;
            int i2 = ooyVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ooyVar.e = i2 - Integer.MIN_VALUE;
                Object obj4 = ooyVar.c;
                oeq oeqVar = oeq.a;
                i = ooyVar.e;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ?? r0 = ooyVar.b;
                                opbVar2 = ooyVar.g;
                                Object obj5 = ooyVar.a;
                                oozVar2 = ooyVar.f;
                                olmVar2 = r0;
                                obj2 = obj5;
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ?? r02 = ooyVar.b;
                            opbVar2 = ooyVar.g;
                            Object obj6 = ooyVar.a;
                            oozVar2 = ooyVar.f;
                            olmVar2 = r02;
                            obj2 = obj6;
                        }
                        try {
                            obr.k(obj4);
                            olmVar = olmVar2;
                            r5 = obj2;
                            while (true) {
                                oei[] oeiVarArr = opl.a;
                                synchronized (oozVar2) {
                                    long m = oozVar2.m(opbVar2);
                                    if (m < 0) {
                                        obj = opa.a;
                                    } else {
                                        long j = opbVar2.a;
                                        Object[] objArr = oozVar2.a;
                                        ogo.b(objArr);
                                        Object a = opa.a(objArr, m);
                                        if (a instanceof oox) {
                                            a = ((oox) a).c;
                                        }
                                        opbVar2.a = m + 1;
                                        obj = a;
                                        oeiVarArr = oozVar2.g(j);
                                    }
                                }
                                for (oei oeiVar2 : oeiVarArr) {
                                    if (oeiVar2 != null) {
                                        oeiVar2.bN(ocn.a);
                                    }
                                }
                                if (obj == opa.a) {
                                    ooyVar.f = oozVar2;
                                    ooyVar.a = r5;
                                    ooyVar.g = opbVar2;
                                    ooyVar.b = olmVar;
                                    ooyVar.e = 2;
                                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(ooyVar), 1);
                                    cancellableContinuationImpl.q();
                                    synchronized (oozVar2) {
                                        if (oozVar2.m(opbVar2) < 0) {
                                            opbVar2.b = cancellableContinuationImpl;
                                        } else {
                                            cancellableContinuationImpl.bN(ocn.a);
                                        }
                                    }
                                    Object a2 = cancellableContinuationImpl.a();
                                    if (a2 == oeq.a) {
                                        ogl.F(ooyVar);
                                    }
                                    if (a2 != oeq.a) {
                                        a2 = ocn.a;
                                    }
                                    if (a2 == oeqVar) {
                                        break;
                                    }
                                    c = 3;
                                } else {
                                    if (olmVar != null) {
                                        okl.m(olmVar);
                                    }
                                    ooyVar.f = oozVar2;
                                    ooyVar.a = r5;
                                    ooyVar.g = opbVar2;
                                    ooyVar.b = olmVar;
                                    c = 3;
                                    ooyVar.e = 3;
                                    if (r5.a(obj, ooyVar) == oeqVar) {
                                        break;
                                    }
                                }
                            }
                            return oeqVar;
                        } catch (Throwable th) {
                            th = th;
                            oozVar2.j(opbVar2);
                            throw th;
                        }
                    }
                    opbVar2 = ooyVar.g;
                    obj3 = ooyVar.a;
                    ooz oozVar4 = ooyVar.f;
                    try {
                        obr.k(obj4);
                        opbVar = opbVar2;
                        oozVar3 = oozVar4;
                    } catch (Throwable th2) {
                        th = th2;
                        oozVar2 = oozVar4;
                        oozVar2.j(opbVar2);
                        throw th;
                    }
                } else {
                    obr.k(obj4);
                    opbVar = (opb) oozVar.i();
                    try {
                        if (obj3 instanceof oph) {
                            oph ophVar = (oph) obj3;
                            ooyVar.f = oozVar3;
                            ooyVar.a = obj3;
                            ooyVar.g = opbVar;
                            ooyVar.e = 1;
                            throw null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        oozVar2 = oozVar3;
                        opbVar2 = opbVar;
                        oozVar2.j(opbVar2);
                        throw th;
                    }
                }
                oozVar2 = oozVar3;
                opbVar2 = opbVar;
                r5 = obj3;
                olmVar = (olm) ooyVar.e().get(olm.c);
                while (true) {
                    oei[] oeiVarArr2 = opl.a;
                    synchronized (oozVar2) {
                    }
                }
                return oeqVar;
            }
        }
        ooyVar = new ooy(oozVar3, oeiVar);
        Object obj42 = ooyVar.c;
        oeq oeqVar2 = oeq.a;
        i = ooyVar.e;
        if (i == 0) {
        }
        oozVar2 = oozVar3;
        opbVar2 = opbVar;
        r5 = obj3;
        olmVar = (olm) ooyVar.e().get(olm.c);
        while (true) {
            oei[] oeiVarArr22 = opl.a;
            synchronized (oozVar2) {
            }
        }
        return oeqVar2;
    }

    private final int k() {
        return this.f + this.g;
    }

    private final long l() {
        return c() + this.f;
    }

    private final long m(opb opbVar) {
        long j = opbVar.a;
        if (j < l()) {
            return j;
        }
        if (j > c() || this.g == 0) {
            return -1L;
        }
        return j;
    }

    private final void n(Object obj) {
        int k = k();
        Object[] objArr = this.a;
        if (objArr == null) {
            objArr = q(null, 0, 2);
        } else {
            int length = objArr.length;
            if (k >= length) {
                objArr = q(objArr, k, length + length);
            }
        }
        opa.b(objArr, c() + k, obj);
    }

    private final void o(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        boolean z = okk.a;
        for (long c = c(); c < min; c++) {
            Object[] objArr = this.a;
            ogo.b(objArr);
            opa.b(objArr, c, null);
        }
        this.b = j;
        this.c = j2;
        this.f = (int) (j3 - min);
        this.g = (int) (j4 - j3);
    }

    private final boolean p(Object obj) {
        opm[] opmVarArr;
        if (this.e == 0) {
            boolean z = okk.a;
            return true;
        }
        if (this.f >= 0 && this.c <= this.b) {
            return false;
        }
        n(obj);
        int i = this.f + 1;
        this.f = i;
        if (i > 0) {
            Object[] objArr = this.a;
            ogo.b(objArr);
            opa.b(objArr, c(), null);
            this.f--;
            long c = c() + 1;
            if (this.b < c) {
                this.b = c;
            }
            if (this.c < c) {
                if (this.e != 0 && (opmVarArr = this.d) != null) {
                    for (opm opmVar : opmVarArr) {
                        if (opmVar != null) {
                            opb opbVar = (opb) opmVar;
                            long j = opbVar.a;
                            if (j >= 0 && j < c) {
                                opbVar.a = c;
                            }
                        }
                    }
                }
                this.c = c;
            }
            boolean z2 = okk.a;
        }
        long c2 = c() + this.f;
        long j2 = this.b;
        if (((int) (c2 - j2)) > 0) {
            o(j2 + 1, this.c, l(), c() + this.f + this.g);
        }
        return true;
    }

    private final Object[] q(Object[] objArr, int i, int i2) {
        if (i2 > 0) {
            Object[] objArr2 = new Object[i2];
            this.a = objArr2;
            if (objArr != null) {
                long c = c();
                for (int i3 = 0; i3 < i; i3++) {
                    long j = i3 + c;
                    opa.b(objArr2, j, opa.a(objArr, j));
                }
            }
            return objArr2;
        }
        throw new IllegalStateException("Buffer size overflow");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object[], java.lang.Object] */
    private final oei[] r(oei[] oeiVarArr) {
        opm[] opmVarArr;
        opb opbVar;
        oei oeiVar;
        if (this.e != 0 && (opmVarArr = this.d) != null) {
            int length = oeiVarArr.length;
            int i = 0;
            oeiVarArr = oeiVarArr;
            while (i < opmVarArr.length) {
                opm opmVar = opmVarArr[i];
                if (opmVar != null && (oeiVar = (opbVar = (opb) opmVar).b) != null && m(opbVar) >= 0) {
                    int length2 = oeiVarArr.length;
                    oeiVarArr = oeiVarArr;
                    if (length >= length2) {
                        ?? copyOf = Arrays.copyOf(oeiVarArr, Math.max(2, length2 + length2));
                        ogo.d(copyOf, "copyOf(...)");
                        oeiVarArr = copyOf;
                    }
                    oeiVarArr[length] = oeiVar;
                    opbVar.b = null;
                    length++;
                }
                i++;
                oeiVarArr = oeiVarArr;
            }
        }
        return oeiVarArr;
    }

    @Override // defpackage.oot, defpackage.oob
    public final Object a(Object obj, oei oeiVar) {
        int i;
        boolean z;
        oei[] r;
        oox ooxVar;
        oei[] oeiVarArr = opl.a;
        synchronized (this) {
            if (p(obj)) {
                oeiVarArr = r(oeiVarArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (oei oeiVar2 : oeiVarArr) {
            if (oeiVar2 != null) {
                oeiVar2.bN(ocn.a);
            }
        }
        if (z) {
            return ocn.a;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(oeiVar), 1);
        cancellableContinuationImpl.q();
        oei[] oeiVarArr2 = opl.a;
        synchronized (this) {
            if (p(obj)) {
                cancellableContinuationImpl.bN(ocn.a);
                r = r(oeiVarArr2);
                ooxVar = null;
            } else {
                oox ooxVar2 = new oox(this, k() + c(), obj, cancellableContinuationImpl);
                n(ooxVar2);
                this.g++;
                r = r(oeiVarArr2);
                ooxVar = ooxVar2;
            }
        }
        if (ooxVar != null) {
            ogo.s(cancellableContinuationImpl, ooxVar);
        }
        for (oei oeiVar3 : r) {
            if (oeiVar3 != null) {
                oeiVar3.bN(ocn.a);
            }
        }
        Object a = cancellableContinuationImpl.a();
        if (a == oeq.a) {
            ogl.F(oeiVar);
        }
        oeq oeqVar = oeq.a;
        if (a != oeqVar) {
            a = ocn.a;
        }
        if (a != oeqVar) {
            return ocn.a;
        }
        return a;
    }

    @Override // defpackage.opy
    public final ooa bT(oeo oeoVar) {
        return new opq(this, oeoVar, 0, 2);
    }

    @Override // defpackage.oow, defpackage.ooa
    public final Object bU(oob oobVar, oei oeiVar) {
        return d(this, oobVar, oeiVar);
    }

    public final long c() {
        return Math.min(this.c, this.b);
    }

    @Override // defpackage.opk
    public final /* synthetic */ opm e() {
        return new opb();
    }

    public final void f() {
        if (this.g > 1) {
            Object[] objArr = this.a;
            ogo.b(objArr);
            while (this.g > 0 && opa.a(objArr, (c() + k()) - 1) == opa.a) {
                this.g--;
                opa.b(objArr, c() + k(), null);
            }
        }
    }

    public final oei[] g(long j) {
        int i;
        long j2;
        long j3;
        long j4;
        long j5;
        opm[] opmVarArr;
        boolean z = okk.a;
        if (j <= this.c) {
            long c = c();
            long j6 = this.f + c;
            if (this.g > 0) {
                j6++;
            }
            if (this.e != 0 && (opmVarArr = this.d) != null) {
                for (opm opmVar : opmVarArr) {
                    if (opmVar != null) {
                        long j7 = ((opb) opmVar).a;
                        if (j7 >= 0 && j7 < j6) {
                            j6 = j7;
                        }
                    }
                }
            }
            if (j6 > this.c) {
                long l = l();
                if (this.e > 0) {
                    i = Math.min(this.g, -((int) (l - j6)));
                } else {
                    i = this.g;
                }
                oei[] oeiVarArr = opl.a;
                long j8 = this.g + l;
                if (i > 0) {
                    oeiVarArr = new oei[i];
                    Object[] objArr = this.a;
                    ogo.b(objArr);
                    j3 = l;
                    int i2 = 0;
                    while (true) {
                        if (l < j8) {
                            Object a = opa.a(objArr, l);
                            j2 = j6;
                            if (a != opa.a) {
                                ogo.c(a, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                                oox ooxVar = (oox) a;
                                int i3 = i2 + 1;
                                oeiVarArr[i2] = ooxVar.d;
                                opa.b(objArr, l, opa.a);
                                opa.b(objArr, j3, ooxVar.c);
                                j5 = 1;
                                j3++;
                                if (i3 >= i) {
                                    break;
                                }
                                i2 = i3;
                            } else {
                                j5 = 1;
                            }
                            l += j5;
                            j6 = j2;
                        } else {
                            j2 = j6;
                            break;
                        }
                    }
                } else {
                    j2 = j6;
                    j3 = l;
                }
                oei[] oeiVarArr2 = oeiVarArr;
                long j9 = j3 - c;
                if (this.e == 0) {
                    j4 = j3;
                } else {
                    j4 = j2;
                }
                long max = Math.max(this.b, j3 - Math.min(0, (int) j9));
                if (max < j8) {
                    Object[] objArr2 = this.a;
                    ogo.b(objArr2);
                    if (ogo.i(opa.a(objArr2, max), opa.a)) {
                        j3++;
                        max++;
                    }
                }
                o(max, j4, j3, j8);
                f();
                if (oeiVarArr2.length == 0) {
                    return oeiVarArr2;
                }
                return r(oeiVarArr2);
            }
        }
        return opl.a;
    }

    @Override // defpackage.opk
    public final /* bridge */ /* synthetic */ opm[] h() {
        return new opb[2];
    }
}
