package defpackage;
/* compiled from: PG */
/* renamed from: nxy  reason: default package */
/* loaded from: classes.dex */
final class nxy extends nyb {
    final /* synthetic */ nyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nxy(nyc nycVar) {
        super(nycVar);
        this.a = nycVar;
        int i = obq.a;
    }

    @Override // defpackage.nyb
    public final void a() {
        int i;
        oyj oyjVar = new oyj();
        int i2 = obq.a;
        synchronized (this.a.a) {
            oyj oyjVar2 = this.a.b;
            oyjVar.bV(oyjVar2, oyjVar2.g());
            nyc nycVar = this.a;
            nycVar.d = false;
            i = nycVar.i;
        }
        this.a.f.bV(oyjVar, oyjVar.b);
        synchronized (this.a.a) {
            this.a.i -= i;
        }
    }
}
