package defpackage;
/* compiled from: PG */
/* renamed from: eqr  reason: default package */
/* loaded from: classes.dex */
public final class eqr implements brj {
    private final eqq a;
    private final dyt[] b;
    private final brm c;

    private eqr(brm brmVar, eqq eqqVar, dyt[] dytVarArr) {
        this.c = brmVar;
        this.a = eqqVar;
        this.b = dytVarArr;
    }

    public static brj c(brm brmVar, bqk bqkVar, dyt... dytVarArr) {
        return new eqr(brmVar, new eqq(dytVarArr, bqkVar), dytVarArr);
    }

    public static brj d(brm brmVar, dyt dytVar, bqk bqkVar) {
        return c(brmVar, bqkVar, dytVar);
    }

    @Override // defpackage.brj
    public final bri a() {
        nqj a = bri.a();
        nqj nqjVar = new nqj();
        nqjVar.r(this.a);
        nqjVar.b = bql.a(this.b);
        nqjVar.s(brf.a);
        a.p(lgq.m(nqjVar.q()));
        return a.n();
    }

    @Override // defpackage.brj
    public final brm b() {
        return this.c;
    }
}
