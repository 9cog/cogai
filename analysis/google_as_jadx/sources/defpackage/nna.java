package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nna  reason: default package */
/* loaded from: classes.dex */
final class nna implements nxf {
    private final nlz a;
    private final nmo b;
    private final nfs c;
    private niy d;
    private InputStream e;

    public nna(nlz nlzVar, nmo nmoVar, nfs nfsVar) {
        this.a = nlzVar;
        this.b = nmoVar;
        this.c = nfsVar;
    }

    @Override // defpackage.nxf
    public final nfs a() {
        return this.c;
    }

    @Override // defpackage.nxf
    public final nxr b() {
        return this.b.f;
    }

    @Override // defpackage.nxf
    public final void c(nkf nkfVar) {
        synchronized (this.a) {
            this.a.i(nkfVar);
        }
    }

    @Override // defpackage.nxf
    public final void e(nkf nkfVar, niy niyVar) {
        boolean z;
        try {
            synchronized (this.b) {
                nmo nmoVar = this.b;
                niy niyVar2 = this.d;
                InputStream inputStream = this.e;
                if (nmoVar.b == null) {
                    if (niyVar2 != null) {
                        nmoVar.a = niyVar2;
                    }
                    nmoVar.e();
                    if (inputStream != null) {
                        nmoVar.d(inputStream);
                    }
                    if (nmoVar.c == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hgz.am(z);
                    nmoVar.b = nkfVar;
                    nmoVar.c = niyVar;
                    nmoVar.f();
                    nmoVar.g();
                }
            }
            synchronized (this.a) {
                this.a.f();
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
            this.a.n(2);
        }
    }

    @Override // defpackage.nxf
    public final void i(nxg nxgVar) {
        synchronized (this.a) {
            this.a.l(this.b, nxgVar);
        }
    }

    @Override // defpackage.nxf
    public final void l(niy niyVar) {
        this.d = niyVar;
    }

    @Override // defpackage.nxf
    public final void m() {
        String str = (String) this.c.a(nlp.g);
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        if (this.e != null) {
            synchronized (this.a) {
                this.a.h(nkf.j.f("too many messages"));
            }
            return;
        }
        this.e = inputStream;
    }

    @Override // defpackage.nxs
    public final boolean o() {
        throw null;
    }

    public final String toString() {
        nmo nmoVar = this.b;
        String obj = this.a.toString();
        String obj2 = nmoVar.toString();
        return "SingleMessageServerStream[" + obj + "/" + obj2 + "]";
    }

    @Override // defpackage.nxs
    public final void d() {
    }

    @Override // defpackage.nxs
    public final void f() {
    }

    @Override // defpackage.nxf
    public final void j() {
    }

    @Override // defpackage.nxf
    public final void k() {
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
    }
}
