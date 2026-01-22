package defpackage;

import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqv  reason: default package */
/* loaded from: classes.dex */
public abstract class nqv implements npb {
    @Override // defpackage.npb
    public final nfs a() {
        throw null;
    }

    @Override // defpackage.npb
    public final void b(nrp nrpVar) {
        p().b(nrpVar);
    }

    @Override // defpackage.npb
    public final void c(nkf nkfVar) {
        p().c(nkfVar);
    }

    @Override // defpackage.nxs
    public final void d() {
        p().d();
    }

    @Override // defpackage.npb
    public final void e() {
        p().e();
    }

    @Override // defpackage.nxs
    public final void f() {
        p().f();
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        p().g(i);
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
        p().h(ngfVar);
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        p().i(nguVar);
    }

    @Override // defpackage.npb
    public final void j(ngx ngxVar) {
        p().j(ngxVar);
    }

    @Override // defpackage.npb
    public final void k(int i) {
        p().k(i);
    }

    @Override // defpackage.npb
    public final void l(int i) {
        p().l(i);
    }

    @Override // defpackage.npb
    public void m(npd npdVar) {
        throw null;
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        p().n(inputStream);
    }

    @Override // defpackage.nxs
    public final boolean o() {
        return p().o();
    }

    protected abstract npb p();

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", p());
        return aA.toString();
    }
}
