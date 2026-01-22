package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: iwl  reason: default package */
/* loaded from: classes.dex */
public final class iwl extends ofb implements ofx {
    Object a;
    int b;
    final /* synthetic */ iwp c;
    final /* synthetic */ iwi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwl(iwp iwpVar, iwi iwiVar, oei oeiVar) {
        super(2, oeiVar);
        this.c = iwpVar;
        this.d = iwiVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((iwl) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        Object obj2;
        oeq oeqVar = oeq.a;
        if (this.b != 0) {
            obj2 = this.a;
            obr.k(obj);
        } else {
            obr.k(obj);
            iwp iwpVar = this.c;
            this.a = iwpVar;
            this.b = 1;
            Object l = iwpVar.b.l(this);
            if (l != oeqVar) {
                obj2 = iwpVar;
                obj = l;
            } else {
                return oeqVar;
            }
        }
        iwi iwiVar = this.d;
        lph lphVar = iwp.a;
        ((iwp) obj2).e((iwa) obj, iwiVar);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new iwl(this.c, this.d, oeiVar);
    }
}
