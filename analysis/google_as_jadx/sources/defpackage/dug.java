package defpackage;
/* compiled from: PG */
/* renamed from: dug  reason: default package */
/* loaded from: classes.dex */
final class dug extends ofb implements ofx {
    int a;
    final /* synthetic */ jes b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dug(jes jesVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = jesVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dug) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jes jesVar = this.b;
            this.a = 1;
            obj = jesVar.a(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new dug(this.b, oeiVar);
    }
}
