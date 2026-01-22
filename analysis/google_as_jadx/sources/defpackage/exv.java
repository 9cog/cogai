package defpackage;
/* compiled from: PG */
/* renamed from: exv  reason: default package */
/* loaded from: classes.dex */
final class exv extends ofb implements ofx {
    int a;
    final /* synthetic */ eya b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exv(eya eyaVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = eyaVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((exv) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            eya eyaVar = this.b;
            this.a = 1;
            if (eyaVar.b(this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new exv(this.b, oeiVar);
    }
}
