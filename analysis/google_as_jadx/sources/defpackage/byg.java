package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: byg  reason: default package */
/* loaded from: classes.dex */
public final class byg extends ofb implements ofx {
    int a;
    final /* synthetic */ byl b;
    final /* synthetic */ boc c;
    final /* synthetic */ bor d;
    final /* synthetic */ bon e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byg(byl bylVar, boc bocVar, bor borVar, bon bonVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = bylVar;
        this.c = bocVar;
        this.d = borVar;
        this.e = bonVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((byg) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            byl bylVar = this.b;
            boc bocVar = this.c;
            bor borVar = this.d;
            bon bonVar = this.e;
            this.a = 1;
            obj = bylVar.f(bocVar, borVar, bonVar, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new byg(this.b, this.c, this.d, this.e, oeiVar);
    }
}
