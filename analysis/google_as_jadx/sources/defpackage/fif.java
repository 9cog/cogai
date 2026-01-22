package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fif  reason: default package */
/* loaded from: classes.dex */
public final class fif extends ofb implements ofx {
    int a;
    final /* synthetic */ fil b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fif(fil filVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = filVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fif) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ooa a = ooi.a(new onv(new fik(this.b, null)));
            fie fieVar = new fie(this.b);
            this.a = 1;
            if (a.bU(fieVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fif(this.b, oeiVar);
    }
}
