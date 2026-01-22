package defpackage;
/* compiled from: PG */
/* renamed from: dqh  reason: default package */
/* loaded from: classes.dex */
final class dqh extends ofb implements ofx {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dqm d;
    final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqh(dqm dqmVar, String str, oei oeiVar) {
        super(2, oeiVar);
        this.d = dqmVar;
        this.e = str;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dqh) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        Object obj2;
        lnq lnqVar;
        oeq oeqVar = oeq.a;
        if (this.c != 0) {
            Object obj3 = this.b;
            obj2 = this.a;
            obr.k(obj);
            lnqVar = obj3;
        } else {
            obr.k(obj);
            dqm dqmVar = this.d;
            lph lphVar = dqm.a;
            obj2 = this.e;
            lnqVar = ((lmi) dqmVar.e).iterator();
        }
        while (lnqVar.hasNext()) {
            this.a = obj2;
            this.b = lnqVar;
            this.c = 1;
            if (((dqf) lnqVar.next()).a() == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new dqh(this.d, this.e, oeiVar);
    }
}
