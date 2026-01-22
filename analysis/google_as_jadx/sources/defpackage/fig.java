package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fig  reason: default package */
/* loaded from: classes.dex */
public final class fig extends ofb implements ofx {
    final /* synthetic */ fil a;
    private /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fig(fil filVar, oei oeiVar) {
        super(2, oeiVar);
        this.a = filVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fig) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        ogl.s((okh) this.b, null, null, new fif(this.a, null), 3);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        fig figVar = new fig(this.a, oeiVar);
        figVar.b = obj;
        return figVar;
    }
}
