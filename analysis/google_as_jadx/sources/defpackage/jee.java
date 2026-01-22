package defpackage;
/* compiled from: PG */
/* renamed from: jee  reason: default package */
/* loaded from: classes.dex */
public final class jee extends ofb implements ofx {
    int a;
    final /* synthetic */ jef b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jee(jef jefVar, oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jefVar;
        this.c = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jee) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jej jejVar = new jej(((jek) this.b).a.j());
            jed jedVar = new jed(this.c);
            this.a = 1;
            if (jejVar.bU(jedVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jee(this.b, this.c, oeiVar);
    }
}
