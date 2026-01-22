package defpackage;
/* compiled from: PG */
/* renamed from: gcf  reason: default package */
/* loaded from: classes.dex */
public final class gcf implements edk {
    public static final gcf a = new gcf();

    private gcf() {
    }

    @Override // defpackage.edk
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        boolean z;
        gcu a2;
        ftj ftjVar = (ftj) obj;
        nex nexVar = (nex) obj2;
        if (ftjVar.a && nexVar.n) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = ftjVar.b;
        boolean z3 = nexVar.g;
        gcu gcuVar = gcu.a;
        boolean z4 = nexVar.x;
        gct a3 = gcu.a();
        a3.d(nexVar.z);
        if (z4) {
            a3.b(true);
            a2 = a3.a();
        } else {
            a3.c(nexVar.i);
            a3.e(nexVar.j);
            a3.f(nexVar.l);
            a2 = a3.a();
        }
        return new ftd(z, z2, z3, a2, nexVar.w, nexVar.h, ftjVar.c, ftjVar.d, ftjVar.e, ftjVar.f, ftjVar.g, ftjVar.h, ftjVar.i, ftjVar.k, ftjVar.l, ftjVar.j, nexVar.d, (float) nexVar.y, nexVar.e, nexVar.f, nexVar.b, nexVar.c);
    }
}
