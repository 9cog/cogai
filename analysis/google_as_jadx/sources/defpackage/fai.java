package defpackage;
/* compiled from: PG */
/* renamed from: fai  reason: default package */
/* loaded from: classes.dex */
final class fai extends ofb implements ofx {
    int a;
    final /* synthetic */ faj b;
    final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fai(faj fajVar, int i, oei oeiVar) {
        super(2, oeiVar);
        this.b = fajVar;
        this.c = i;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fai) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            faj fajVar = this.b;
            fah fahVar = new fah(this.c);
            this.a = 1;
            if (fajVar.b.l(fahVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        ((ofi) this.b.a.a()).a();
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fai(this.b, this.c, oeiVar);
    }
}
