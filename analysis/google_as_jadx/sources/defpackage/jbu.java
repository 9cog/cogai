package defpackage;
/* compiled from: PG */
/* renamed from: jbu  reason: default package */
/* loaded from: classes.dex */
public final class jbu extends ofb implements ofx {
    int a;
    final /* synthetic */ jbv b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbu(jbv jbvVar, oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jbvVar;
        this.c = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jbu) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jcr jcrVar = new jcr(((jcs) this.b).a.j());
            jbt jbtVar = new jbt(this.c);
            this.a = 1;
            if (jcrVar.bU(jbtVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jbu(this.b, this.c, oeiVar);
    }
}
