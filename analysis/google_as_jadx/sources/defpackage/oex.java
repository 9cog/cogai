package defpackage;
/* compiled from: PG */
/* renamed from: oex  reason: default package */
/* loaded from: classes.dex */
public abstract class oex extends oev {
    private final oeo a;
    public transient oei m;

    public oex(oei oeiVar) {
        this(oeiVar, oeiVar != null ? oeiVar.e() : null);
    }

    @Override // defpackage.oei
    public oeo e() {
        oeo oeoVar = this.a;
        ogo.b(oeoVar);
        return oeoVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oev
    public void g() {
        oei oeiVar = this.m;
        if (oeiVar != null && oeiVar != this) {
            oel oelVar = e().get(oek.b);
            ogo.b(oelVar);
            ((oek) oelVar).d(oeiVar);
        }
        this.m = oew.a;
    }

    public oex(oei oeiVar, oeo oeoVar) {
        super(oeiVar);
        this.a = oeoVar;
    }
}
