package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aho  reason: default package */
/* loaded from: classes.dex */
public final class aho extends ofb implements ofx {
    int a;
    final /* synthetic */ aht b;
    final /* synthetic */ ofi c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aho(aht ahtVar, ofi ofiVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ahtVar;
        this.c = ofiVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aho) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            aht ahtVar = this.b;
            this.a = 1;
            if (ahtVar.b(this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new aho(this.b, this.c, oeiVar);
    }
}
