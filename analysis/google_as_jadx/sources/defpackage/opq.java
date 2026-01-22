package defpackage;
/* compiled from: PG */
/* renamed from: opq  reason: default package */
/* loaded from: classes.dex */
public final class opq extends opp {
    protected final ooa d;

    public opq(ooa ooaVar, oeo oeoVar, int i, int i2) {
        super(oeoVar, 0, 2);
        this.d = ooaVar;
    }

    @Override // defpackage.opp
    protected final Object b(onn onnVar, oei oeiVar) {
        Object bU = this.d.bU(new oqh(onnVar), oeiVar);
        oeq oeqVar = oeq.a;
        if (bU != oeqVar) {
            bU = ocn.a;
        }
        if (bU == oeqVar) {
            return bU;
        }
        return ocn.a;
    }

    @Override // defpackage.opp, defpackage.ooa
    public final Object bU(oob oobVar, oei oeiVar) {
        Object e = opp.e(this, oobVar, oeiVar);
        if (e == oeq.a) {
            return e;
        }
        return ocn.a;
    }

    @Override // defpackage.opp
    protected final opp c(oeo oeoVar, int i, int i2) {
        return new opq(this.d, oeoVar, 0, 2);
    }

    @Override // defpackage.opp
    public final String toString() {
        String oppVar = super.toString();
        return this.d + " -> " + oppVar;
    }
}
