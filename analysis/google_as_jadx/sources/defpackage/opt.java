package defpackage;

import kotlinx.coroutines.internal.DispatchedContinuation;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: opt  reason: default package */
/* loaded from: classes.dex */
public final class opt implements oob {
    final /* synthetic */ ond a;
    final /* synthetic */ int b;

    public opt(ond ondVar, int i) {
        this.a = ondVar;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        if (r7.f(r2, r0) != r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d2, code lost:
        if (r5 != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        ops opsVar;
        int i;
        oei I;
        DispatchedContinuation dispatchedContinuation;
        Object obj2;
        if (oeiVar instanceof ops) {
            opsVar = (ops) oeiVar;
            int i2 = opsVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                opsVar.c = i2 - Integer.MIN_VALUE;
                Object obj3 = opsVar.a;
                Object obj4 = oeq.a;
                i = opsVar.c;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            obr.k(obj3);
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obr.k(obj3);
                } else {
                    obr.k(obj3);
                    ond ondVar = this.a;
                    odg odgVar = new odg(this.b, obj);
                    opsVar.c = 1;
                }
                opsVar.c = 2;
                oeo e = opsVar.e();
                okl.l(e);
                I = ogl.I(opsVar);
                if (!(I instanceof DispatchedContinuation)) {
                    dispatchedContinuation = (DispatchedContinuation) I;
                } else {
                    dispatchedContinuation = null;
                }
                if (dispatchedContinuation != null) {
                    obj2 = ocn.a;
                } else {
                    if (dispatchedContinuation.a.b(e)) {
                        dispatchedContinuation.a(e, ocn.a);
                    } else {
                        omo omoVar = new omo();
                        dispatchedContinuation.a(e.plus(omoVar), ocn.a);
                        if (omoVar.b) {
                            ocn ocnVar = ocn.a;
                            boolean z = okk.a;
                            ThreadLocal threadLocal = omh.a;
                            oky a = omh.a();
                            if (!a.p()) {
                                if (a.o()) {
                                    dispatchedContinuation.c = ocnVar;
                                    dispatchedContinuation.e = 1;
                                    a.m(dispatchedContinuation);
                                    obj2 = oeq.a;
                                } else {
                                    a.n(true);
                                    try {
                                        dispatchedContinuation.run();
                                        do {
                                        } while (a.q());
                                    } finally {
                                        try {
                                        } finally {
                                        }
                                    }
                                }
                            }
                            obj2 = ocn.a;
                        }
                    }
                    obj2 = oeq.a;
                }
                if (obj2 == oeq.a) {
                    ogl.F(opsVar);
                }
                if (obj2 != oeq.a) {
                    obj2 = ocn.a;
                }
            }
        }
        opsVar = new ops(this, oeiVar);
        Object obj32 = opsVar.a;
        Object obj42 = oeq.a;
        i = opsVar.c;
        if (i == 0) {
        }
        opsVar.c = 2;
        oeo e2 = opsVar.e();
        okl.l(e2);
        I = ogl.I(opsVar);
        if (!(I instanceof DispatchedContinuation)) {
        }
        if (dispatchedContinuation != null) {
        }
        if (obj2 == oeq.a) {
        }
        if (obj2 != oeq.a) {
        }
    }
}
