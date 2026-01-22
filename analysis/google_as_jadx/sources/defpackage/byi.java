package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: byi  reason: default package */
/* loaded from: classes.dex */
public final class byi extends ofb implements ofx {
    int a;
    final /* synthetic */ bon b;
    final /* synthetic */ boc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byi(bon bonVar, boc bocVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = bonVar;
        this.c = bocVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((byi) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            bon bonVar = this.b;
            boc bocVar = this.c;
            this.a = 1;
            obj = bonVar.h(bocVar);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new byi(this.b, this.c, oeiVar);
    }
}
