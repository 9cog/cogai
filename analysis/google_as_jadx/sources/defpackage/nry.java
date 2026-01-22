package defpackage;
/* compiled from: PG */
/* renamed from: nry  reason: default package */
/* loaded from: classes.dex */
final class nry extends nqv {
    final /* synthetic */ npb a;
    final /* synthetic */ nrz b;

    public nry(nrz nrzVar, npb npbVar) {
        this.a = npbVar;
        this.b = nrzVar;
    }

    @Override // defpackage.nqv, defpackage.npb
    public final void m(npd npdVar) {
        this.b.a.b();
        this.a.m(new nrx(this, npdVar));
    }

    @Override // defpackage.nqv
    protected final npb p() {
        return this.a;
    }
}
