package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fyu  reason: default package */
/* loaded from: classes.dex */
final class fyu extends ofb implements ofx {
    int a;
    final /* synthetic */ fyw b;
    final /* synthetic */ fww c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyu(fyw fywVar, fww fwwVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = fywVar;
        this.c = fwwVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fyu) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            fyw fywVar = this.b;
            fww fwwVar = this.c;
            Instant now = Instant.now();
            ogo.d(now, "instant(...)");
            this.a = 1;
            if (fywVar.a(fwwVar, now, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fyu(this.b, this.c, oeiVar);
    }
}
