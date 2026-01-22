package defpackage;
/* compiled from: PG */
/* renamed from: bzo  reason: default package */
/* loaded from: classes.dex */
public final class bzo implements brj {
    private final hdy b;
    private final edg c;
    private final efw d;
    public final hmg a = new hmg((Object) false);
    private int e = 0;

    public bzo(hdy hdyVar, edg edgVar, efw efwVar) {
        this.b = hdyVar;
        this.c = edgVar;
        this.d = efwVar;
    }

    private final synchronized void d() {
        int i = this.e + 1;
        this.e = i;
        if (i == 1) {
            this.a.f(true);
        }
    }

    @Override // defpackage.brj
    public final bri a() {
        if (bvc.a((bvh) this.b.f(), ((bvq) this.c.b()).b, this.d.b())) {
            d();
            nqj nqjVar = new nqj();
            nqjVar.r(new bzh());
            nqjVar.b = bql.a(bzi.a);
            nqjVar.s(brf.a(bzm.a, bzm.b));
            brg q = nqjVar.q();
            nqj nqjVar2 = new nqj();
            nqjVar2.r(new bzj());
            nqjVar2.b = bql.a(eqp.a);
            nqjVar2.s(brf.a(bzm.b, bzm.c));
            lgq n = lgq.n(q, nqjVar2.q());
            nqj a = bri.a();
            a.p(n);
            a.o(((bvq) this.c.b()).a);
            a.a = new AutoCloseable() { // from class: bzn
                @Override // java.lang.AutoCloseable
                public final void close() {
                    bzo.this.c();
                }
            };
            return a.n();
        }
        return bri.a().n();
    }

    @Override // defpackage.brj
    public final brm b() {
        return brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CONTEXT;
    }

    public final synchronized void c() {
        int i = this.e - 1;
        this.e = i;
        if (i == 0) {
            this.a.f(false);
        }
    }
}
