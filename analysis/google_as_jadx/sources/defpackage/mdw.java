package defpackage;
/* compiled from: PG */
/* renamed from: mdw  reason: default package */
/* loaded from: classes.dex */
final class mdw extends mds {
    final /* synthetic */ mei e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdw(mei meiVar, nim nimVar, obe obeVar) {
        super(meiVar, nimVar, obeVar);
        this.e = meiVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* bridge */ /* synthetic */ mdl a() {
        super.j();
        this.d.b();
        this.c.d();
        return new meg(this.e);
    }

    @Override // defpackage.mdl
    public final String c() {
        return "Disconnecting";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.DISCONNECTING;
    }
}
