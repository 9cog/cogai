package defpackage;
/* compiled from: PG */
/* renamed from: oau  reason: default package */
/* loaded from: classes.dex */
public final class oau extends oat {
    private final obe a;
    private final oar b;

    public oau(obe obeVar, oar oarVar) {
        this.a = obeVar;
        this.b = oarVar;
        if (obeVar instanceof oay) {
            ((oay) obeVar).a(oarVar);
        }
    }

    @Override // defpackage.ogl
    public final void ad(nkf nkfVar, niy niyVar) {
        if (nkfVar.h()) {
            this.a.b();
        } else {
            this.a.c(new nki(nkfVar, niyVar));
        }
    }

    @Override // defpackage.ogl
    public final void af(Object obj) {
        this.a.d(obj);
        oar oarVar = this.b;
        if (oarVar.b) {
            oarVar.e();
        }
    }

    @Override // defpackage.oat
    public final void f() {
        oar oarVar = this.b;
        if (oarVar.a > 0) {
            oarVar.e();
        }
    }

    @Override // defpackage.ogl
    public final void ag() {
    }

    @Override // defpackage.ogl
    public final void ae(niy niyVar) {
    }
}
