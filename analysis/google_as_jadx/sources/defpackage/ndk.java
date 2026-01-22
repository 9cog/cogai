package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ndk  reason: default package */
/* loaded from: classes.dex */
public final class ndk implements acg {
    final /* synthetic */ ac a;

    public ndk(ac acVar) {
        this.a = acVar;
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace a(Class cls) {
        return wo.f(cls);
    }

    @Override // defpackage.acg
    public final ace b(Class cls, aco acoVar) {
        ac acVar = this.a;
        if (acVar.M() instanceof ndy) {
            ((ndl) mic.H(((ndb) ((ndy) acVar.M()).aV()).b.bh(), ndl.class)).b();
            return new ndm(new bka(null));
        }
        throw new IllegalStateException("FragmentRetainedComponent cannot be instantiated without a host");
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
