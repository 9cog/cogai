package defpackage;
/* compiled from: PG */
/* renamed from: ood  reason: default package */
/* loaded from: classes.dex */
public final class ood extends ofb implements ofx {
    int a;
    final /* synthetic */ ooa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ood(ooa ooaVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ooaVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ood) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ooa ooaVar = this.b;
            this.a = 1;
            Object bU = ooaVar.bU(oqa.a, this);
            if (bU != oeq.a) {
                bU = ocn.a;
            }
            if (bU == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ood(this.b, oeiVar);
    }
}
