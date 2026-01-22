package defpackage;
/* compiled from: PG */
/* renamed from: ezl  reason: default package */
/* loaded from: classes.dex */
final class ezl extends ofb implements ofx {
    int a;
    final /* synthetic */ ezt b;
    final /* synthetic */ String c;
    final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezl(ezt eztVar, String str, int i, oei oeiVar) {
        super(2, oeiVar);
        this.b = eztVar;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezl) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ezt eztVar = this.b;
            ezk ezkVar = new ezk(eztVar, this.c, this.d);
            this.a = 1;
            if (eztVar.b.b(ezkVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ezl(this.b, this.c, this.d, oeiVar);
    }
}
