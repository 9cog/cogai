package defpackage;
/* compiled from: PG */
/* renamed from: jcl  reason: default package */
/* loaded from: classes.dex */
public final class jcl extends ofb implements ofx {
    int a;
    final /* synthetic */ jcm b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcl(jcm jcmVar, oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jcmVar;
        this.c = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jcl) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jdb jdbVar = new jdb(((jdc) this.b).a.j());
            jck jckVar = new jck(this.c);
            this.a = 1;
            if (jdbVar.bU(jckVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jcl(this.b, this.c, oeiVar);
    }
}
