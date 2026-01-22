package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: atz  reason: default package */
/* loaded from: classes.dex */
public final class atz extends ofb implements ofx {
    int a;
    final /* synthetic */ auc b;
    final /* synthetic */ onn c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atz(auc aucVar, onn onnVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = aucVar;
        this.c = onnVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atz) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            auc aucVar = this.b;
            this.a = 1;
            if (okl.e(aucVar.b, this) == oeqVar) {
                return oeqVar;
            }
        }
        apt.b();
        long j = aul.a;
        this.c.h(new atx(7));
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new atz(this.b, this.c, oeiVar);
    }
}
