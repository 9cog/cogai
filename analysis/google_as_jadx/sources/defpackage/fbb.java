package defpackage;
/* compiled from: PG */
/* renamed from: fbb  reason: default package */
/* loaded from: classes.dex */
final class fbb extends ofb implements ofx {
    int a;
    final /* synthetic */ fbc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbb(fbc fbcVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = fbcVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fbb) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            fbc fbcVar = this.b;
            fba fbaVar = fba.c;
            this.a = 1;
            if (esc.l(fbcVar.e, fbaVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fbb(this.b, oeiVar);
    }
}
