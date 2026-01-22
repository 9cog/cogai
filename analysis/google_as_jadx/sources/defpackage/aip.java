package defpackage;
/* compiled from: PG */
/* renamed from: aip  reason: default package */
/* loaded from: classes.dex */
public final class aip extends ofb implements ofx {
    int a;
    final /* synthetic */ agp b;
    final /* synthetic */ oft c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aip(agp agpVar, oft oftVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = agpVar;
        this.c = oftVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aip) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            agp agpVar = this.b;
            aio aioVar = new aio(agpVar, null, this.c, 0);
            this.a = 1;
            obj = agpVar.x(aioVar, this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        return obj;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new aip(this.b, this.c, oeiVar);
    }
}
