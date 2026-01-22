package defpackage;
/* compiled from: PG */
/* renamed from: aim  reason: default package */
/* loaded from: classes.dex */
public final class aim extends ofb implements oft {
    int a;
    final /* synthetic */ agp b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aim(agp agpVar, oft oftVar, oei oeiVar) {
        super(1, oeiVar);
        this.b = agpVar;
        this.c = oftVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return new aim(this.b, this.c, (oei) obj).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            agp agpVar = this.b;
            aio aioVar = new aio(agpVar, null, this.c, 1, null);
            this.a = 1;
            obj = agpVar.x(aioVar, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }
}
