package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: hbm  reason: default package */
/* loaded from: classes.dex */
public final class hbm implements edk {
    public static final hbm a = new hbm();

    private static lhz b(String str) {
        Iterator it = mjx.f(",").d().a(str).iterator();
        if (!it.hasNext()) {
            return lmi.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return new lmy(next);
        }
        lhx lhxVar = new lhx();
        lhxVar.c(next);
        hgz.at(it);
        while (it.hasNext()) {
            lhxVar.c(it.next());
        }
        return lhxVar.f();
    }

    @Override // defpackage.edk
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        nfo nfoVar = (nfo) obj2;
        boolean z = false;
        if (((hds) obj).a && nfoVar.d) {
            z = true;
        }
        boolean z2 = z;
        boolean z3 = nfoVar.k;
        lgq i = lgq.i(mjx.f(",").d().a(nfoVar.c));
        if (i != null) {
            lhz b = b(nfoVar.b);
            if (b != null) {
                boolean z4 = nfoVar.e;
                long j = nfoVar.m;
                boolean z5 = nfoVar.l;
                boolean z6 = nfoVar.f;
                boolean z7 = nfoVar.a;
                boolean z8 = nfoVar.g;
                lhz b2 = b(nfoVar.i);
                if (b2 != null) {
                    lhz b3 = b(nfoVar.h);
                    if (b3 != null) {
                        return new haz(z2, z3, i, b, z4, z5, j, z6, z7, z8, b2, b3);
                    }
                    throw new NullPointerException("Null enabledPackagesForLatencyImprovement");
                }
                throw new NullPointerException("Null enabledPackagesForVcV2");
            }
            throw new NullPointerException("Null disabledFeatures");
        }
        throw new NullPointerException("Null disabledPackages");
    }
}
