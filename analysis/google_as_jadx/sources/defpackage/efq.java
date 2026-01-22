package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: efq  reason: default package */
/* loaded from: classes.dex */
public final class efq extends ofb implements ofx {
    final /* synthetic */ efs a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efq(efs efsVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = efsVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((efq) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        efs efsVar = this.a;
        efsVar.a.a(efsVar);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new efq(this.a, oeiVar);
    }
}
