package i8;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class h {
    public static final <T> T a(q7.g gVar, y7.p<? super j0, ? super q7.d<? super T>, ? extends Object> pVar) {
        a1 a10;
        j1 j1Var;
        Thread currentThread = Thread.currentThread();
        q7.e eVar = (q7.e) gVar.b(q7.e.f14061d);
        if (eVar == null) {
            a10 = k2.f9731a.b();
            j1Var = j1.f9729e;
            gVar = gVar.l(a10);
        } else {
            a1 a1Var = eVar instanceof a1 ? (a1) eVar : null;
            if (a1Var != null) {
                a1 a1Var2 = a1Var.d0() ? a1Var : null;
                if (a1Var2 != null) {
                    a10 = a1Var2;
                    j1Var = j1.f9729e;
                }
            }
            a10 = k2.f9731a.a();
            j1Var = j1.f9729e;
        }
        e eVar2 = new e(f0.d(j1Var, gVar), currentThread, a10);
        eVar2.I0(l0.DEFAULT, eVar2, pVar);
        return (T) eVar2.J0();
    }

    public static /* synthetic */ Object b(q7.g gVar, y7.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = q7.h.f14064e;
        }
        return g.c(gVar, pVar);
    }
}
