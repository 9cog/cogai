package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: onw  reason: default package */
/* loaded from: classes.dex */
public class onw extends opp {
    private final ofx d;

    public onw(ofx ofxVar, oeo oeoVar, int i, int i2) {
        super(oeoVar, i, i2);
        this.d = ofxVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object d(onw onwVar, onn onnVar, oei oeiVar) {
        Object a = onwVar.d.a(onnVar, oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.opp
    public Object b(onn onnVar, oei oeiVar) {
        return d(this, onnVar, oeiVar);
    }

    @Override // defpackage.opp
    protected opp c(oeo oeoVar, int i, int i2) {
        return new onw(this.d, oeoVar, 0, 2);
    }

    @Override // defpackage.opp
    public final String toString() {
        String oppVar = super.toString();
        return "block[" + this.d + "] -> " + oppVar;
    }
}
