package defpackage;
/* compiled from: PG */
/* renamed from: nwc  reason: default package */
/* loaded from: classes.dex */
final class nwc extends njg {
    final /* synthetic */ nwd a;
    private final njg b;

    public nwc(nwd nwdVar, njg njgVar) {
        this.a = nwdVar;
        this.b = njgVar;
    }

    @Override // defpackage.njg
    public final nkf a(njh njhVar) {
        nkf a = this.b.a(njhVar);
        if (a.h()) {
            this.a.c.a();
        } else {
            nwd nwdVar = this.a;
            nwdVar.c.b(new nwb(nwdVar, 1));
        }
        return a;
    }

    @Override // defpackage.njg
    public final void b(nkf nkfVar) {
        this.b.b(nkfVar);
        this.a.d.execute(new nwb(this, 0));
    }

    @Override // defpackage.njg
    public final void c(njh njhVar) {
        if (njhVar.b.a(nwd.b) == null) {
            njg njgVar = this.b;
            nqj nqjVar = new nqj((byte[]) null);
            nqjVar.b(njhVar.a);
            nqjVar.c = njhVar.b;
            nqjVar.a = njhVar.c;
            nfq nfqVar = new nfq(njhVar.b);
            nfqVar.b(nwd.b, new pac(this.a, null));
            nqjVar.c = nfqVar.a();
            njgVar.c(nqjVar.a());
            return;
        }
        throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
    }
}
