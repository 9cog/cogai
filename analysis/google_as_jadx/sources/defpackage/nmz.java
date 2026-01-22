package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nmz  reason: default package */
/* loaded from: classes.dex */
final class nmz implements npb {
    private final nly a;
    private final nmn b;
    private InputStream c;
    private ngu d;

    public nmz(nly nlyVar, nmn nmnVar) {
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
                ngu nguVar = this.d;
                if (nguVar != null) {
                    this.b.c(nguVar);
                }
                this.b.e();
                nmn nmnVar = this.b;
                InputStream inputStream = this.c;
                if (inputStream != null) {
                    nmnVar.d(inputStream);
                }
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
        this.d = nguVar;
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        synchronized (this.a) {
            this.a.l(this.b, npdVar);
        }
        if (this.b.h()) {
            npdVar.e();
        }
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        if (this.c != null) {
            synchronized (this.a) {
                this.a.h(nkf.j.f("too many messages"));
            }
            return;
        }
        this.c = inputStream;
    }

    @Override // defpackage.nxs
    public final boolean o() {
        return this.b.h();
    }

    public final String toString() {
        nmn nmnVar = this.b;
        String obj = this.a.toString();
        String obj2 = nmnVar.toString();
        return "SingleMessageClientStream[" + obj + "/" + obj2 + "]";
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
