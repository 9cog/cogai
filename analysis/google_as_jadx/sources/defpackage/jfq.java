package defpackage;
/* compiled from: PG */
/* renamed from: jfq  reason: default package */
/* loaded from: classes.dex */
public final class jfq extends ofb implements ofx {
    int a;
    final /* synthetic */ ico b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfq(ico icoVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = icoVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jfq) c((oob) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [oow, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            oou oouVar = new oou(this.b.a);
            jfp jfpVar = new jfp((oob) this.c);
            this.a = 1;
            if (oouVar.bU(jfpVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        jfq jfqVar = new jfq(this.b, oeiVar);
        jfqVar.c = obj;
        return jfqVar;
    }
}
