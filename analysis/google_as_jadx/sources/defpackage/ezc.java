package defpackage;
/* compiled from: PG */
/* renamed from: ezc  reason: default package */
/* loaded from: classes.dex */
final class ezc extends ofb implements ofx {
    int a;
    final /* synthetic */ ezt b;
    final /* synthetic */ long c;
    final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezc(ezt eztVar, long j, long j2, oei oeiVar) {
        super(2, oeiVar);
        this.b = eztVar;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ezc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ezt eztVar = this.b;
            long j = this.c;
            long j2 = this.d;
            this.a = 1;
            if (eztVar.b.d(j, j2, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new ezc(this.b, this.c, this.d, oeiVar);
    }
}
