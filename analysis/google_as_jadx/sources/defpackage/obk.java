package defpackage;
/* compiled from: PG */
/* renamed from: obk  reason: default package */
/* loaded from: classes.dex */
final class obk extends obg {
    final /* synthetic */ obl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obk(obl oblVar) {
        super(oblVar);
        this.b = oblVar;
    }

    @Override // defpackage.obg, defpackage.obf, defpackage.nia
    public final void f(ngi ngiVar, nig nigVar) {
        super.f(ngiVar, nigVar);
        obl oblVar = this.b;
        if (!oblVar.f.i && ngiVar == ngi.IDLE) {
            oblVar.b.d();
        }
    }
}
