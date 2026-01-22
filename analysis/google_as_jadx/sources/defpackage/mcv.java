package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mcv  reason: default package */
/* loaded from: classes.dex */
public final class mcv extends mgb {
    static final mcv a = new mcv();

    private mcv() {
        super(null, null);
    }

    public final void a(mcy mcyVar, mcg mcgVar) {
        boolean parseBoolean;
        if (mcgVar != null && !(mcgVar instanceof mch)) {
            if (mcgVar instanceof mck) {
                mck mckVar = (mck) mcgVar;
                if (mckVar.g()) {
                    mcyVar.k(mckVar.b());
                    return;
                } else if (mckVar.f()) {
                    if (mckVar.f()) {
                        parseBoolean = ((Boolean) mckVar.a).booleanValue();
                    } else {
                        parseBoolean = Boolean.parseBoolean(mckVar.c());
                    }
                    mcyVar.m(parseBoolean);
                    return;
                } else {
                    mcyVar.l(mckVar.c());
                    return;
                }
            } else if (mcgVar instanceof mcf) {
                mcyVar.d();
                Iterator it = ((mcf) mcgVar).iterator();
                while (it.hasNext()) {
                    a(mcyVar, (mcg) it.next());
                }
                mcyVar.f();
                return;
            } else if (mcgVar instanceof mci) {
                mcyVar.e();
                mco mcoVar = new mco((mcp) ((mci) mcgVar).a.entrySet());
                while (mcoVar.hasNext()) {
                    mct a2 = mcoVar.a();
                    mcyVar.h((String) a2.f);
                    a(mcyVar, (mcg) a2.h);
                }
                mcyVar.g();
                return;
            } else {
                throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(String.valueOf(mcgVar.getClass()))));
            }
        }
        mcyVar.i();
    }
}
