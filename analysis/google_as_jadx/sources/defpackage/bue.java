package defpackage;
/* compiled from: PG */
/* renamed from: bue  reason: default package */
/* loaded from: classes.dex */
public final class bue implements brj {
    private final nco a;
    private final edg b;
    private final hnd c;

    public bue(nco ncoVar, hnd hndVar, edg edgVar) {
        this.a = ncoVar;
        this.c = hndVar;
        this.b = edgVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Collection, java.lang.Object] */
    @Override // defpackage.brj
    public final bri a() {
        nqj a = bri.a();
        int i = lgq.d;
        edg edgVar = this.b;
        lgq lgqVar = lmc.a;
        ecm ecmVar = ecm.a;
        osh oshVar = ((bvx) edgVar.b()).e;
        if (!((lgq) oshVar.b).isEmpty() || !((lgq) oshVar.a).isEmpty() || !((lhz) oshVar.c).isEmpty()) {
            bvx bvxVar = (bvx) this.b.b();
            osh oshVar2 = bvxVar.e;
            gbi gbiVar = bvxVar.b.e;
            if (gbiVar == null) {
                gbiVar = gbi.a;
            }
            eqv eqvVar = new eqv("autofill", oshVar2.b);
            nqj nqjVar = new nqj();
            nqjVar.r(eqvVar);
            nqjVar.b = bql.a(eqp.a);
            nqjVar.s(brf.a(eqvVar.a));
            brg q = nqjVar.q();
            nqj nqjVar2 = new nqj();
            nqjVar2.r(new buf(oshVar2.d));
            nqjVar2.b = bql.a(eqvVar.a);
            nqjVar2.s(brf.a(eqt.a));
            brg q2 = nqjVar2.q();
            nqj nqjVar3 = new nqj();
            nqjVar3.r(new eqt(gbiVar.c, gbiVar.d, gbiVar.e, gbiVar.f, eqt.b, eqo.a));
            nqjVar3.b = bql.a(eqt.a);
            nqjVar3.s(brf.a(eqt.b));
            brg q3 = nqjVar3.q();
            nqj nqjVar4 = new nqj();
            nqjVar4.r(new equ((bpq) this.a.a(), (lhz) oshVar2.c));
            nqjVar4.b = bql.a(eqt.b, eqp.a);
            nqjVar4.s(brf.a(equ.a));
            brg q4 = nqjVar4.q();
            nqj nqjVar5 = new nqj();
            nqjVar5.r(new bud(oshVar2.c));
            nqjVar5.b = bql.a(equ.a);
            nqjVar5.s(brf.a(ebh.a));
            lgq q5 = lgq.q(q, q2, q3, q4, nqjVar5.q());
            nqj nqjVar6 = new nqj();
            nqjVar6.r(new eqs(bvxVar.d));
            nqjVar6.b = bql.a(eqp.a);
            nqjVar6.s(brf.a(eqk.a));
            lgq m = lgq.m(nqjVar6.q());
            lgl lglVar = new lgl();
            lglVar.i(q5);
            lglVar.i(m);
            lgqVar = lglVar.f();
            osh oshVar3 = ((bvx) this.b.b()).e;
            lhx lhxVar = new lhx();
            lhxVar.i(dor.g(oshVar3.a));
            lhxVar.i(dor.g(oshVar3.b));
            ecmVar = ecm.a(lhxVar.f());
        }
        a.p(lgqVar);
        a.o(ecmVar);
        return a.n();
    }

    @Override // defpackage.brj
    public final brm b() {
        return brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CANDIDATES;
    }
}
