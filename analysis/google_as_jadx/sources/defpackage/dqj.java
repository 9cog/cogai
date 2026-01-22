package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: dqj  reason: default package */
/* loaded from: classes.dex */
final class dqj extends ofb implements ofx {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ dqm e;
    final /* synthetic */ Class f;
    final /* synthetic */ Instant g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqj(dqm dqmVar, Class cls, Instant instant, oei oeiVar) {
        super(2, oeiVar);
        this.e = dqmVar;
        this.f = cls;
        this.g = instant;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dqj) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        Object obj2;
        Object obj3;
        lnq lnqVar;
        oeq oeqVar = oeq.a;
        if (this.d != 0) {
            Object obj4 = this.c;
            obj3 = this.b;
            obj2 = this.a;
            obr.k(obj);
            lnqVar = obj4;
        } else {
            obr.k(obj);
            dqm dqmVar = this.e;
            lph lphVar = dqm.a;
            obj2 = this.f;
            obj3 = this.g;
            lnqVar = ((lmi) dqmVar.e).iterator();
        }
        while (lnqVar.hasNext()) {
            this.a = obj2;
            this.b = obj3;
            this.c = lnqVar;
            this.d = 1;
            if (((dqf) lnqVar.next()).b() == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new dqj(this.e, this.f, this.g, oeiVar);
    }
}
