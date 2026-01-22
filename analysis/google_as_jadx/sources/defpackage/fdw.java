package defpackage;
/* compiled from: PG */
/* renamed from: fdw  reason: default package */
/* loaded from: classes.dex */
final class fdw extends ofb implements ofx {
    final /* synthetic */ boolean a;
    final /* synthetic */ fdx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdw(boolean z, fdx fdxVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = z;
        this.b = fdxVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fdw) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        if (this.a) {
            fdx fdxVar = this.b;
            fdxVar.a.f(ews.APP_TARGET, fdxVar);
        } else {
            fdx fdxVar2 = this.b;
            fdxVar2.a.j(ews.APP_TARGET, fdxVar2);
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fdw(this.a, this.b, oeiVar);
    }
}
