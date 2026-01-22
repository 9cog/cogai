package defpackage;
/* compiled from: PG */
/* renamed from: dqi  reason: default package */
/* loaded from: classes.dex */
final class dqi extends ofb implements ofx {
    final /* synthetic */ dqm a;
    final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqi(dqm dqmVar, String str, oei oeiVar) {
        super(2, oeiVar);
        this.a = dqmVar;
        this.b = str;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dqi) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        dqm dqmVar = this.a;
        for (Class cls : dqmVar.f) {
            dqmVar.d.d(cls);
        }
        dqm.a.l().G("[%s] Completed removeAllByEntityIdAsync [entityId: %s]", dqm.b, this.b);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new dqi(this.a, this.b, oeiVar);
    }
}
