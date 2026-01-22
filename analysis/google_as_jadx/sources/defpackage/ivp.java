package defpackage;

import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ivp  reason: default package */
/* loaded from: classes.dex */
public final class ivp {
    public static final Set a = lhz.N(b(false, false, false, false), b(false, false, false, true), b(false, false, true, false), b(false, false, true, true), b(false, true, false, false), b(false, true, false, true), b(false, true, true, false), b(false, true, true, true), b(true, false, false, false), b(true, false, false, true), b(true, false, true, false), b(true, false, true, true), b(true, true, false, false), b(true, true, false, true), b(true, true, true, false), b(true, true, true, true), iun.a);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static imh a(iom iomVar) {
        if (ina.t(iomVar.b())) {
            return iun.a;
        }
        img c = imh.c();
        c.b(false);
        ime e = imf.e();
        e.c(iomVar.o());
        e.e(iomVar.q());
        e.d(iomVar.p());
        e.b(iomVar.n());
        c.a = e.a();
        return c.a();
    }

    private static imh b(boolean z, boolean z2, boolean z3, boolean z4) {
        img c = imh.c();
        ime e = imf.e();
        e.e(z);
        e.c(z2);
        e.d(z3);
        e.b(z4);
        c.a = e.a();
        c.b(false);
        return c.a();
    }
}
