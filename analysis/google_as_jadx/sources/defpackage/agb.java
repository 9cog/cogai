package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: agb  reason: default package */
/* loaded from: classes.dex */
public final class agb extends ofb implements ofx {
    int a;
    final /* synthetic */ agc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agb(agc agcVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = agcVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agb) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            agc agcVar = this.b;
            this.a = 1;
            if (agcVar.a(this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new agb(this.b, oeiVar);
    }
}
