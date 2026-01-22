package defpackage;
/* compiled from: PG */
/* renamed from: nv  reason: default package */
/* loaded from: classes.dex */
final class nv implements my {
    final /* synthetic */ nx a;
    private final nq b;

    public nv(nx nxVar, nq nqVar) {
        ogo.e(nqVar, "onBackPressedCallback");
        this.a = nxVar;
        this.b = nqVar;
    }

    @Override // defpackage.my
    public final void b() {
        this.a.a.remove(this.b);
        if (ogo.i(this.a.b, this.b)) {
            this.b.a();
            this.a.b = null;
        }
        this.b.f(this);
        ofi ofiVar = this.b.d;
        if (ofiVar != null) {
            ofiVar.a();
        }
        this.b.d = null;
    }
}
