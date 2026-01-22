package defpackage;
/* compiled from: PG */
/* renamed from: jcc  reason: default package */
/* loaded from: classes.dex */
public final class jcc extends ofb implements ofx {
    int a;
    final /* synthetic */ jcd b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcc(jcd jcdVar, oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jcdVar;
        this.c = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jcc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jcw jcwVar = new jcw(((jcx) this.b).a.j());
            jcb jcbVar = new jcb(this.c);
            this.a = 1;
            if (jcwVar.bU(jcbVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new jcc(this.b, this.c, oeiVar);
    }
}
