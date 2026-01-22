package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nmh  reason: default package */
/* loaded from: classes.dex */
final class nmh implements npb {
    private final nly a;
    private final nmn b;

    public nmh(nly nlyVar, nmn nmnVar) {
        this.a = nlyVar;
        this.b = nmnVar;
    }

    @Override // defpackage.npb
    public final nfs a() {
        throw null;
    }

    @Override // defpackage.npb
    public final void c(nkf nkfVar) {
        synchronized (this.a) {
            this.a.i(nkfVar);
        }
    }

    @Override // defpackage.npb
    public final void e() {
        try {
            synchronized (this.b) {
                nmn nmnVar = this.b;
                nmnVar.f();
                nmnVar.g();
            }
        } catch (nkg e) {
            synchronized (this.a) {
                this.a.h(e.a);
            }
        }
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        synchronized (this.a) {
            this.a.n(i);
        }
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        synchronized (this.b) {
            this.b.c(nguVar);
        }
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        synchronized (this.a) {
            this.a.l(this.b, npdVar);
        }
        if (this.b.h()) {
            npdVar.e();
        }
        try {
            synchronized (this.b) {
                this.b.e();
                this.b.g();
            }
        } catch (nkg e) {
            synchronized (this.a) {
                this.a.h(e.a);
            }
        }
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        try {
            synchronized (this.b) {
                this.b.d(inputStream);
                this.b.g();
            }
        } catch (nkg e) {
            synchronized (this.a) {
                this.a.h(e.a);
            }
        }
    }

    @Override // defpackage.nxs
    public final boolean o() {
        return this.b.h();
    }

    public final String toString() {
        nmn nmnVar = this.b;
        String obj = this.a.toString();
        String obj2 = nmnVar.toString();
        return "MultiMessageClientStream[" + obj + "/" + obj2 + "]";
    }

    @Override // defpackage.nxs
    public final void d() {
    }

    @Override // defpackage.nxs
    public final void f() {
    }

    @Override // defpackage.npb
    public final void b(nrp nrpVar) {
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
    }

    @Override // defpackage.npb
    public final void j(ngx ngxVar) {
    }

    @Override // defpackage.npb
    public final void k(int i) {
    }

    @Override // defpackage.npb
    public final void l(int i) {
    }
}
