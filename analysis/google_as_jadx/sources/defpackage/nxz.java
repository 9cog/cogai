package defpackage;
/* compiled from: PG */
/* renamed from: nxz  reason: default package */
/* loaded from: classes.dex */
final class nxz extends nyb {
    final /* synthetic */ nyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nxz(nyc nycVar) {
        super(nycVar);
        this.a = nycVar;
        int i = obq.a;
    }

    @Override // defpackage.nyb
    public final void a() {
        oyj oyjVar = new oyj();
        int i = obq.a;
        synchronized (this.a.a) {
            oyj oyjVar2 = this.a.b;
            oyjVar.bV(oyjVar2, oyjVar2.b);
            this.a.e = false;
        }
        this.a.f.bV(oyjVar, oyjVar.b);
        this.a.f.flush();
    }
}
