package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: dql  reason: default package */
/* loaded from: classes.dex */
final class dql extends ofb implements ofx {
    final /* synthetic */ dqm a;
    final /* synthetic */ Instant b;
    final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dql(dqm dqmVar, Class cls, Instant instant, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.a = dqmVar;
        this.c = cls;
        this.b = instant;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.d != 0) {
            return ((dql) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((dql) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.d != 0) {
            obr.k(obj);
            this.a.d.c((Class) this.c);
            dqm.a.l().K("[%s] Completed removeAllByLabelTypeAsync [labelClass: %s] [requestTimestamp: %s]", dqm.b, ((Class) this.c).getName(), this.b);
            return ocn.a;
        }
        obr.k(obj);
        dqm dqmVar = this.a;
        for (Class cls : dqmVar.f) {
            dqmVar.d.c(cls);
        }
        dqm.a.l().K("[%s] Completed removeAllByPackageAsync [packageName: %s] [requestTimestamp: %s]", dqm.b, this.c, this.b);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.d != 0) {
            return new dql(this.a, (Class) this.c, this.b, oeiVar, 1);
        }
        return new dql(this.a, (String) this.c, this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dql(dqm dqmVar, String str, Instant instant, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.a = dqmVar;
        this.c = str;
        this.b = instant;
    }
}
