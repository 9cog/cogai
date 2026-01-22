package defpackage;
/* compiled from: PG */
/* renamed from: aui  reason: default package */
/* loaded from: classes.dex */
public final class aui implements ooa {
    final /* synthetic */ ooa[] a;

    public aui(ooa[] ooaVarArr) {
        this.a = ooaVarArr;
    }

    @Override // defpackage.ooa
    public final Object bU(oob oobVar, oei oeiVar) {
        ooa[] ooaVarArr = this.a;
        opv opvVar = new opv(ooaVarArr, new aug(ooaVarArr), new auh(null), oobVar, null);
        opx opxVar = new opx(oeiVar.e(), oeiVar);
        Object v = okl.v(opxVar, opxVar, opvVar);
        if (v == oeq.a) {
            ogl.F(oeiVar);
        }
        oeq oeqVar = oeq.a;
        if (v != oeqVar) {
            v = ocn.a;
        }
        if (v == oeqVar) {
            return v;
        }
        return ocn.a;
    }
}
