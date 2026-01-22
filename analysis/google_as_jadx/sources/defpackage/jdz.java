package defpackage;
/* compiled from: PG */
/* renamed from: jdz  reason: default package */
/* loaded from: classes.dex */
public final class jdz extends ofb implements ofx {
    int a;
    final /* synthetic */ jea b;
    final /* synthetic */ jdy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdz(jea jeaVar, jdy jdyVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jeaVar;
        this.c = jdyVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jdz) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jea jeaVar = this.b;
            jdy jdyVar = this.c;
            this.a = 1;
            mns createBuilder = jbm.a.createBuilder();
            jeg jegVar = (jeg) jeaVar;
            mqg s = hjl.s(jegVar.a.a());
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            ico icoVar = jegVar.b;
            jbm jbmVar = (jbm) createBuilder.b;
            s.getClass();
            jbmVar.c = s;
            jbmVar.b = 1 | jbmVar.b;
            mnz m = createBuilder.m();
            ogo.d(m, "build(...)");
            Object i2 = icoVar.i(obr.N(new jbn((jbm) m, jdyVar)), this);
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
        return new jdz(this.b, this.c, oeiVar);
    }
}
