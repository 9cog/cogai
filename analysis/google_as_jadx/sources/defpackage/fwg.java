package defpackage;
/* compiled from: PG */
/* renamed from: fwg  reason: default package */
/* loaded from: classes.dex */
final class fwg extends ofb implements ofx {
    int a;
    final /* synthetic */ fwi b;
    final /* synthetic */ fvg c;
    final /* synthetic */ fww d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwg(fwi fwiVar, fvg fvgVar, fww fwwVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = fwiVar;
        this.c = fvgVar;
        this.d = fwwVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fwg) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            fwi fwiVar = this.b;
            fvg fvgVar = this.c;
            fww fwwVar = this.d;
            this.a = 1;
            if (fwiVar.b(fvgVar, fwwVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fwg(this.b, this.c, this.d, oeiVar);
    }
}
