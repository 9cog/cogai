package defpackage;
/* compiled from: PG */
/* renamed from: duh  reason: default package */
/* loaded from: classes.dex */
final class duh extends ofb implements ofx {
    int a;
    final /* synthetic */ jes b;
    final /* synthetic */ long c;
    final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public duh(jes jesVar, long j, long j2, oei oeiVar) {
        super(2, oeiVar);
        this.b = jesVar;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((duh) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            jes jesVar = this.b;
            long j = this.c;
            long j2 = this.d;
            this.a = 1;
            obj = jesVar.b(j, j2, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new duh(this.b, this.c, this.d, oeiVar);
    }
}
