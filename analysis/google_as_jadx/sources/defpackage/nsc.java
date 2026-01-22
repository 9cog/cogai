package defpackage;

import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nsc  reason: default package */
/* loaded from: classes.dex */
public final class nsc implements nts {
    final npn a;
    boolean b = false;
    final /* synthetic */ nse c;

    public nsc(nse nseVar, npn npnVar) {
        this.c = nseVar;
        this.a = npnVar;
    }

    @Override // defpackage.nts
    public final void a(boolean z) {
        this.c.g(this.a, z);
    }

    @Override // defpackage.nts
    public final void b() {
        this.c.d.a(2, "READY");
        this.c.g.execute(new nru(this, 4));
    }

    @Override // defpackage.nts
    public final void c(nkf nkfVar) {
        this.c.d.b(2, "{0} SHUTDOWN with {1}", this.a.c(), nse.k(nkfVar));
        this.b = true;
        this.c.g.execute(new nrv(this, nkfVar, 2));
    }

    @Override // defpackage.nts
    public final void d() {
        hgz.an(this.b, "transportShutdown() must be called before transportTerminated().");
        this.c.d.b(2, "{0} Terminated", this.a.c());
        nhl.c(this.c.c.f, this.a);
        this.c.g(this.a, false);
        Iterator it = this.c.f.iterator();
        if (!it.hasNext()) {
            nse nseVar = this.c;
            nseVar.g.execute(new nru(this, 5));
            return;
        }
        ogl oglVar = (ogl) it.next();
        throw null;
    }

    @Override // defpackage.nts
    public final void e() {
        Iterator it = this.c.f.iterator();
        if (!it.hasNext()) {
            return;
        }
        ogl oglVar = (ogl) it.next();
        throw null;
    }
}
