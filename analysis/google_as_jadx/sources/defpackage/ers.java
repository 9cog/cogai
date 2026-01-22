package defpackage;
/* compiled from: PG */
/* renamed from: ers  reason: default package */
/* loaded from: classes.dex */
final class ers extends ofb implements ofx {
    int a;
    final /* synthetic */ esc b;
    final /* synthetic */ String c;
    final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ers(esc escVar, String str, int i, oei oeiVar) {
        super(2, oeiVar);
        this.b = escVar;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ers) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            esc escVar = this.b;
            String str = this.c;
            int i2 = this.d;
            this.a = 1;
            if (escVar.k(str, i2, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ers(this.b, this.c, this.d, oeiVar);
    }
}
