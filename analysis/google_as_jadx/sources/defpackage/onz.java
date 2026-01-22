package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: onz  reason: default package */
/* loaded from: classes.dex */
public final class onz implements ooa {
    public final oft a;
    public final ofx b;
    private final ooa c;

    public onz(ooa ooaVar, oft oftVar, ofx ofxVar) {
        this.c = ooaVar;
        this.a = oftVar;
        this.b = ofxVar;
    }

    @Override // defpackage.ooa
    public final Object bU(oob oobVar, oei oeiVar) {
        ogw ogwVar = new ogw();
        ogwVar.a = oqb.a;
        Object bU = this.c.bU(new ony(this, ogwVar, oobVar), oeiVar);
        if (bU == oeq.a) {
            return bU;
        }
        return ocn.a;
    }
}
