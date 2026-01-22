package defpackage;
/* compiled from: PG */
/* renamed from: noz  reason: default package */
/* loaded from: classes.dex */
final class noz implements npd {
    public nkf a;
    final /* synthetic */ npa b;
    public final ogl c;

    public noz(npa npaVar, ogl oglVar) {
        this.b = npaVar;
        this.c = oglVar;
    }

    @Override // defpackage.npd
    public final void a(nkf nkfVar, npc npcVar, niy niyVar) {
        int i = obq.a;
        ngu f = this.b.f();
        if (nkfVar.n == nkc.CANCELLED && f != null && f.e()) {
            nkfVar = this.b.f.b();
            niyVar = new niy();
        }
        this.b.c.execute(new nox(this, nkfVar, niyVar));
    }

    public final void b(nkf nkfVar) {
        this.a = nkfVar;
        this.b.h.c(nkfVar);
    }

    @Override // defpackage.npd
    public final void c(niy niyVar) {
        int i = obq.a;
        this.b.c.execute(new nov(this, niyVar));
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        int i = obq.a;
        this.b.c.execute(new now(this, nxtVar));
    }

    @Override // defpackage.nxu
    public final void e() {
        if (this.b.b.a.a()) {
            return;
        }
        int i = obq.a;
        this.b.c.execute(new noy(this));
    }
}
