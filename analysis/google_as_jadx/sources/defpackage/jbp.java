package defpackage;
/* compiled from: PG */
/* renamed from: jbp  reason: default package */
/* loaded from: classes.dex */
public final class jbp extends ofb implements ofx {
    int a;
    final /* synthetic */ jbq b;
    final /* synthetic */ jbo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbp(jbq jbqVar, jbo jboVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jbqVar;
        this.c = jboVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jbp) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jbq jbqVar = this.b;
            jbo jboVar = this.c;
            this.a = 1;
            String str = jboVar.c;
            ogo.d(str, "getPackageName(...)");
            jco jcoVar = (jco) jbqVar;
            Object i2 = jcoVar.b.i(obr.N(new jbn(hjl.t(str, jcoVar.a.a()), jboVar)), this);
            if (i2 != oeq.a) {
                i2 = ocn.a;
            }
            if (i2 == oeqVar) {
                return oeqVar;
            }
            return null;
        }
        return null;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jbp(this.b, this.c, oeiVar);
    }
}
