package defpackage;
/* compiled from: PG */
/* renamed from: jcg  reason: default package */
/* loaded from: classes.dex */
public final class jcg extends ofb implements ofx {
    int a;
    final /* synthetic */ jch b;
    final /* synthetic */ jcf c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcg(jch jchVar, jcf jcfVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jchVar;
        this.c = jcfVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jcg) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jch jchVar = this.b;
            jcf jcfVar = this.c;
            this.a = 1;
            jcn jcnVar = jcfVar.c;
            if (jcnVar == null) {
                jcnVar = jcn.a;
            }
            jcy jcyVar = (jcy) jchVar;
            ico icoVar = jcyVar.b;
            String str = jcnVar.c;
            ogo.d(str, "getPackageName(...)");
            Object i2 = icoVar.i(obr.N(new jbn(hjl.t(str, jcyVar.a.a()), jcfVar)), this);
            if (i2 != oeq.a) {
                i2 = ocn.a;
            }
            if (i2 == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jcg(this.b, this.c, oeiVar);
    }
}
