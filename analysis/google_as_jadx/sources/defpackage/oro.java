package defpackage;
/* compiled from: PG */
/* renamed from: oro  reason: default package */
/* loaded from: classes.dex */
public class oro extends oje implements oey {
    public final oei e;

    public oro(oeo oeoVar, oei oeiVar) {
        super(oeoVar, true);
        this.e = oeiVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oje
    public void bL(Object obj) {
        oei oeiVar = this.e;
        oeiVar.bN(ogy.Z(obj, oeiVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.olt
    public void bR(Object obj) {
        oei oeiVar = this.e;
        oqx.a(ogl.I(oeiVar), ogy.Z(obj, oeiVar));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [oei, oey] */
    @Override // defpackage.oey
    public final oey d() {
        ?? r1 = this.e;
        if (r1 instanceof oey) {
            return r1;
        }
        return null;
    }

    @Override // defpackage.olt
    protected final boolean n() {
        return true;
    }

    @Override // defpackage.oey
    public final void bI() {
    }
}
