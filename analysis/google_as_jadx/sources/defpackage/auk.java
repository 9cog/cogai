package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: auk  reason: default package */
/* loaded from: classes.dex */
public final class auk extends ofb implements ofx {
    int a;
    final /* synthetic */ awp b;
    final /* synthetic */ aue c;
    final /* synthetic */ bdx d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auk(bdx bdxVar, awp awpVar, aue aueVar, oei oeiVar) {
        super(2, oeiVar);
        this.d = bdxVar;
        this.b = awpVar;
        this.c = aueVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((auk) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            bdx bdxVar = this.d;
            awp awpVar = this.b;
            aue aueVar = this.c;
            ooa f = bdxVar.f(awpVar);
            auj aujVar = new auj(aueVar, awpVar);
            this.a = 1;
            if (f.bU(aujVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new auk(this.d, this.b, this.c, oeiVar);
    }
}
