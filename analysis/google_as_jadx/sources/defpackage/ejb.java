package defpackage;
/* compiled from: PG */
/* renamed from: ejb  reason: default package */
/* loaded from: classes.dex */
final class ejb implements men {
    final /* synthetic */ ejc a;

    public ejb(ejc ejcVar) {
        this.a = ejcVar;
    }

    @Override // defpackage.men
    public final void a(meu meuVar, Exception exc) {
        this.a.b.ifPresent(new eja(1));
    }

    @Override // defpackage.men
    public final void c(lwl lwlVar) {
        this.a.a.a(lwlVar);
    }

    @Override // defpackage.men
    public final void d(meu meuVar) {
        this.a.b.ifPresent(new eja(0));
    }

    @Override // defpackage.men
    public final void b(int i) {
    }
}
