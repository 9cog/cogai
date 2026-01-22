package defpackage;
/* compiled from: PG */
/* renamed from: bxo  reason: default package */
/* loaded from: classes.dex */
final class bxo extends ofb implements ofx {
    final /* synthetic */ fww a;
    final /* synthetic */ bxq b;
    final /* synthetic */ bxv c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxo(fww fwwVar, bxq bxqVar, bxv bxvVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = fwwVar;
        this.b = bxqVar;
        this.c = bxvVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxo) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        bxq.a.m().v("[ConversationListener] ConversationFragment received at %s.", this.a.i);
        fww fwwVar = this.a;
        if (fwwVar.f == fvc.c && !fwwVar.d) {
            this.c.c(fwwVar);
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new bxo(this.a, this.b, this.c, oeiVar);
    }
}
