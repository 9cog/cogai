package defpackage;
/* compiled from: PG */
/* renamed from: fge  reason: default package */
/* loaded from: classes.dex */
final class fge extends ofb implements ofx {
    final /* synthetic */ fgj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fge(fgj fgjVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = fgjVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fge) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        ews ewsVar = ews.SCREENSHOT;
        fgj fgjVar = this.a;
        eyu eyuVar = fgjVar.a;
        eyuVar.f(ewsVar, fgjVar);
        eyuVar.f(ews.SHARESHEET, fgjVar);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fge(this.a, oeiVar);
    }
}
