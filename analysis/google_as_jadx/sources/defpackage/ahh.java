package defpackage;
/* compiled from: PG */
/* renamed from: ahh  reason: default package */
/* loaded from: classes.dex */
final class ahh extends ofb implements ofx {
    int a;
    final /* synthetic */ aht b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahh(aht ahtVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ahtVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahh) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            aht ahtVar = this.b;
            this.a = 1;
            if (ahtVar.e(this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ahh(this.b, oeiVar);
    }
}
