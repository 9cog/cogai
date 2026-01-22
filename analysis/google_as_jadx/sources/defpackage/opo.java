package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: opo  reason: default package */
/* loaded from: classes.dex */
public final class opo extends ofb implements ofx {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ opp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opo(opp oppVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = oppVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((opo) c((onn) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            opp oppVar = this.c;
            this.a = 1;
            if (oppVar.b((onn) this.b, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        opo opoVar = new opo(this.c, oeiVar);
        opoVar.b = obj;
        return opoVar;
    }
}
