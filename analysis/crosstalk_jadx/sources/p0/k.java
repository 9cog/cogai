package p0;

import p0.e;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    static boolean[] f12510a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(f fVar, o0.d dVar, e eVar) {
        eVar.f12441j = -1;
        eVar.f12443k = -1;
        e.b bVar = fVar.M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.M[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.B.f12418e;
            int P = fVar.P() - eVar.D.f12418e;
            d dVar2 = eVar.B;
            dVar2.f12420g = dVar.q(dVar2);
            d dVar3 = eVar.D;
            dVar3.f12420g = dVar.q(dVar3);
            dVar.f(eVar.B.f12420g, i10);
            dVar.f(eVar.D.f12420g, P);
            eVar.f12441j = 2;
            eVar.k0(i10, P);
        }
        if (fVar.M[1] == bVar2 || eVar.M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.C.f12418e;
        int v9 = fVar.v() - eVar.E.f12418e;
        d dVar4 = eVar.C;
        dVar4.f12420g = dVar.q(dVar4);
        d dVar5 = eVar.E;
        dVar5.f12420g = dVar.q(dVar5);
        dVar.f(eVar.C.f12420g, i11);
        dVar.f(eVar.E.f12420g, v9);
        if (eVar.Y > 0 || eVar.O() == 8) {
            d dVar6 = eVar.F;
            dVar6.f12420g = dVar.q(dVar6);
            dVar.f(eVar.F.f12420g, eVar.Y + i11);
        }
        eVar.f12443k = 2;
        eVar.z0(i11, v9);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
