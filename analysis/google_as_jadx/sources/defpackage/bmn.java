package defpackage;
/* compiled from: PG */
/* renamed from: bmn  reason: default package */
/* loaded from: classes.dex */
final class bmn extends ofb implements ofx {
    int a;
    final /* synthetic */ bmo b;
    final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmn(bmo bmoVar, long j, oei oeiVar) {
        super(2, oeiVar);
        this.b = bmoVar;
        this.c = j;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bmn) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            man e = this.b.e(0, 0L, this.c);
            this.a = 1;
            if (ogy.ah(e, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new bmn(this.b, this.c, oeiVar);
    }
}
