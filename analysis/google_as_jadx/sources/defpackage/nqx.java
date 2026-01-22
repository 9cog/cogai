package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqx  reason: default package */
/* loaded from: classes.dex */
public abstract class nqx implements npn {
    protected abstract npn a();

    @Override // defpackage.npe
    public npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        throw null;
    }

    @Override // defpackage.nht
    public final nho c() {
        return a().c();
    }

    @Override // defpackage.ntt
    public final Runnable d(nts ntsVar) {
        return a().d(ntsVar);
    }

    @Override // defpackage.ntt
    public void o(nkf nkfVar) {
        a().o(nkfVar);
    }

    @Override // defpackage.ntt
    public final void p(nkf nkfVar) {
        throw null;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", a());
        return aA.toString();
    }
}
