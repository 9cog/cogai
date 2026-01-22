package defpackage;

import java.lang.reflect.Method;
/* compiled from: PG */
/* renamed from: aid  reason: default package */
/* loaded from: classes.dex */
public final class aid implements ahy, agh {
    public final bdx a;
    private ahd b;

    public aid(bdx bdxVar) {
        this.a = bdxVar;
    }

    @Override // defpackage.agh
    public final Object a(String str, oft oftVar, oei oeiVar) {
        aih l = this.a.l(str);
        try {
            return oftVar.a(l);
        } finally {
            l.j();
        }
    }

    @Override // defpackage.ahy
    public final bdx b() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Type inference failed for: r10v3, types: [ajm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ahd ahdVar, ofx ofxVar, oei oeiVar) {
        aic aicVar;
        int i;
        Throwable th;
        aid aidVar;
        ajx ajxVar;
        if (oeiVar instanceof aic) {
            aicVar = (aic) oeiVar;
            int i2 = aicVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aicVar.c = i2 - Integer.MIN_VALUE;
                Object obj = aicVar.a;
                Object obj2 = oeq.a;
                i = aicVar.c;
                if (i == 0) {
                    if (i == 1) {
                        ajxVar = aicVar.e;
                        aidVar = aicVar.d;
                        try {
                            try {
                                obr.k(obj);
                            } catch (ahu unused) {
                                throw null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ajxVar.f();
                            if (!ajxVar.i()) {
                                aidVar.b = null;
                            }
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ?? r10 = this.a.a;
                    if (!r10.i()) {
                        this.b = ahdVar;
                    }
                    int ordinal = ahdVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal == 2) {
                                r10.d();
                            }
                        } else {
                            r10.e();
                        }
                    } else if (wq.g() != null && wq.h() != null) {
                        Method g = wq.g();
                        ogo.b(g);
                        Method h = wq.h();
                        ogo.b(h);
                        Object invoke = h.invoke(((ajx) r10).d, null);
                        if (invoke != null) {
                            g.invoke(invoke, 0, null, 0, null);
                        } else {
                            throw new IllegalStateException("Required value was null.");
                        }
                    } else {
                        ((ajx) r10).d();
                    }
                    try {
                        Object aibVar = new aib(this);
                        aicVar.d = this;
                        aicVar.e = (ajx) r10;
                        aicVar.c = 1;
                        Object a = ofxVar.a(aibVar, aicVar);
                        if (a != obj2) {
                            aidVar = this;
                            ajxVar = r10;
                            obj = a;
                        } else {
                            return obj2;
                        }
                    } catch (ahu unused2) {
                        aidVar = this;
                        ajxVar = r10;
                        throw null;
                    } catch (Throwable th3) {
                        th = th3;
                        aidVar = this;
                        ajxVar = r10;
                        ajxVar.f();
                        if (!ajxVar.i()) {
                        }
                        throw th;
                    }
                }
                ajxVar.h();
                ajxVar.f();
                if (!ajxVar.i()) {
                    aidVar.b = null;
                }
                return obj;
            }
        }
        aicVar = new aic(this, oeiVar);
        Object obj3 = aicVar.a;
        Object obj22 = oeq.a;
        i = aicVar.c;
        if (i == 0) {
        }
        ajxVar.h();
        ajxVar.f();
        if (!ajxVar.i()) {
        }
        return obj3;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [ajm, java.lang.Object] */
    public final Object d() {
        return Boolean.valueOf(this.a.a.i());
    }
}
