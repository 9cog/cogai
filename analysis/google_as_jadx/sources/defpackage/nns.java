package defpackage;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nns  reason: default package */
/* loaded from: classes.dex */
public final class nns implements nxf {
    final nxr a;
    public npd b;
    public final nkl c;
    public int d;
    public final ArrayDeque e = new ArrayDeque();
    public nkf f;
    public niy g;
    public boolean h;
    final /* synthetic */ nnt i;
    private int j;

    public nns(nnt nntVar, njc njcVar) {
        this.i = nntVar;
        this.c = new nkl(nntVar.f.l);
        List list = nntVar.f.k;
        String str = njcVar.b;
        this.a = nxr.f(list);
    }

    private final void r(nkf nkfVar, niy niyVar) {
        nkf e = nnv.e(nkfVar, this.i.f.d);
        synchronized (this) {
            if (this.h) {
                return;
            }
            if (this.e.isEmpty()) {
                this.h = true;
                nxr.d(this.i.a.a);
                this.i.a.a.c();
                this.c.b(new nnr(this, e, niyVar, 0));
            } else {
                this.f = e;
                this.g = niyVar;
            }
            this.c.a();
            this.i.a();
        }
    }

    @Override // defpackage.nxf
    public final nfs a() {
        return this.i.f.f;
    }

    @Override // defpackage.nxf
    public final nxr b() {
        return this.a;
    }

    @Override // defpackage.nxf
    public final void c(nkf nkfVar) {
        if (!q(nkf.c.f("server cancelled stream"))) {
            return;
        }
        this.i.a.q(nkfVar);
        this.i.a();
    }

    @Override // defpackage.nxf
    public final void e(nkf nkfVar, niy niyVar) {
        int length;
        this.i.a.q(nkf.b);
        if (this.i.f.c != Integer.MAX_VALUE) {
            String str = nkfVar.o;
            if (str == null) {
                length = 0;
            } else {
                length = str.length();
            }
            int a = nnv.a(niyVar) + length;
            if (a > this.i.f.c) {
                nkfVar = nkf.g.f(String.format(Locale.US, "Response header metadata larger than %d: %d", Integer.valueOf(this.i.f.c), Integer.valueOf(a)));
                niyVar = new niy();
            }
        }
        r(nkfVar, niyVar);
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        nnq nnqVar = this.i.a;
        synchronized (nnqVar) {
            if (!nnqVar.h) {
                int i2 = nnqVar.e;
                nnqVar.e = i2 + 2;
                while (nnqVar.e > 0 && !nnqVar.f.isEmpty()) {
                    nnqVar.e--;
                    nnqVar.d.b(new nno((Object) nnqVar, (nxt) nnqVar.f.poll(), 3));
                }
                if (nnqVar.f.isEmpty() && nnqVar.g) {
                    nnqVar.g = false;
                    nnqVar.d.b(new nnp(nnqVar, 2));
                }
                int i3 = nnqVar.e;
                nnqVar.d.a();
                if (i2 <= 0 && i3 > 0) {
                    synchronized (this) {
                        if (!this.h) {
                            this.c.b(new nnp(this, 3));
                        }
                    }
                }
            }
        }
        this.c.a();
    }

    @Override // defpackage.nxf
    public final void i(nxg nxgVar) {
        this.i.a.p(nxgVar);
    }

    @Override // defpackage.nxf
    public final void l(niy niyVar) {
        int a;
        if (this.i.f.c != Integer.MAX_VALUE && (a = nnv.a(niyVar)) > this.i.f.c) {
            this.i.a.q(nkf.c.f("Client cancelled the RPC"));
            r(nkf.g.f(String.format(Locale.US, "Response header metadata larger than %d: %d", Integer.valueOf(this.i.f.c), Integer.valueOf(a))), new niy());
            return;
        }
        synchronized (this) {
            if (this.h) {
                return;
            }
            nxr.d(this.i.a.a);
            this.c.b(new nno(this, niyVar, 6));
            this.c.a();
        }
    }

    @Override // defpackage.nxf
    public final void m() {
        String str = this.i.e;
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        long j;
        if (nnv.b) {
            try {
                j = this.i.f.h;
                if (j == -1) {
                    j = inputStream.available();
                }
            } catch (Exception e) {
                throw new RuntimeException("Error processing the message length", e);
            }
        } else {
            j = 0;
        }
        synchronized (this) {
            if (this.h) {
                return;
            }
            nxr.e(this.a);
            nxr.e(this.a);
            nxr.e(this.i.a.a);
            nxr.e(this.i.a.a);
            if (nnv.b) {
                nxr.e(this.a);
                this.a.a(j);
                nxr.e(this.i.a.a);
                nxr.e(this.i.a.a);
            }
            this.j++;
            nnu nnuVar = new nnu(inputStream);
            int i = this.d;
            if (i > 0) {
                this.d = i - 1;
                this.c.b(new nno((Object) this, (nxt) nnuVar, 7));
            } else {
                this.e.add(nnuVar);
            }
            this.c.a();
        }
    }

    @Override // defpackage.nxs
    public final synchronized boolean o() {
        throw null;
    }

    public final synchronized void p(npd npdVar) {
        this.b = npdVar;
    }

    public final boolean q(nkf nkfVar) {
        synchronized (this) {
            if (this.h) {
                return false;
            }
            this.h = true;
            while (true) {
                nxt nxtVar = (nxt) this.e.poll();
                if (nxtVar == null) {
                    this.i.a.a.c();
                    this.c.b(new nno(this, nkfVar, 5));
                    this.c.a();
                    return true;
                }
                while (true) {
                    InputStream g = nxtVar.g();
                    if (g != null) {
                        g.close();
                    }
                }
            }
        }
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
