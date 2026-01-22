package defpackage;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nnq  reason: default package */
/* loaded from: classes.dex */
public final class nnq implements npb {
    final nxr a;
    final nfw b;
    public nxg c;
    public final nkl d;
    public int e;
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;
    public boolean h;
    final /* synthetic */ nnt i;
    private int j;

    public nnq(nnt nntVar, nfw nfwVar, nxr nxrVar) {
        this.i = nntVar;
        this.d = new nkl(nntVar.f.l);
        this.b = nfwVar;
        this.a = nxrVar;
    }

    @Override // defpackage.npb
    public final nfs a() {
        throw null;
    }

    @Override // defpackage.npb
    public final void c(nkf nkfVar) {
        if (!q(nnv.e(nkfVar, this.i.f.d))) {
            return;
        }
        this.i.b.q(nkfVar);
        this.i.a();
    }

    @Override // defpackage.npb
    public final void e() {
        synchronized (this) {
            if (this.h) {
                return;
            }
            if (this.f.isEmpty()) {
                this.d.b(new nnp(this, 0));
            } else {
                this.g = true;
            }
            this.d.a();
        }
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        nns nnsVar = this.i.b;
        synchronized (nnsVar) {
            if (nnsVar.h) {
                return;
            }
            int i2 = nnsVar.d;
            nnsVar.d = i + i2;
            while (nnsVar.d > 0 && !nnsVar.e.isEmpty()) {
                nnsVar.d--;
                nnsVar.c.b(new nno((Object) nnsVar, (nxt) nnsVar.e.poll(), 4));
            }
            if (nnsVar.e.isEmpty() && nnsVar.f != null) {
                nnsVar.h = true;
                nxr.d(nnsVar.i.a.a);
                nnsVar.i.a.a.c();
                nnsVar.c.b(new nnr(nnsVar, nnsVar.f, nnsVar.g, 1));
            }
            int i3 = nnsVar.d;
            nnsVar.c.a();
            if (i2 <= 0 && i3 > 0) {
                synchronized (this) {
                    if (!this.h) {
                        this.d.b(new nnp(this, 1));
                    }
                }
                this.d.a();
            }
        }
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        this.i.c.d(nrh.b);
        long max = Math.max(0L, nguVar.b(TimeUnit.NANOSECONDS));
        this.i.c.f(nrh.b, Long.valueOf(max));
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        this.i.b.p(npdVar);
        synchronized (this.i.f) {
            nxr.d(this.a);
            nnt nntVar = this.i;
            nntVar.f.j.add(nntVar);
            if (nrh.h(this.b)) {
                nnt nntVar2 = this.i;
                nntVar2.f.m.c(nntVar2, true);
            }
            nnt nntVar3 = this.i;
            nntVar3.f.e.a(nntVar3.b, nntVar3.d.b, nntVar3.c);
        }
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
            nxr.e(this.i.b.a);
            nxr.e(this.i.b.a);
            if (nnv.b) {
                nxr.e(this.a);
                this.a.a(j);
                nxr.e(this.i.b.a);
                nxr.e(this.i.b.a);
            }
            this.j++;
            nnu nnuVar = new nnu(inputStream);
            int i = this.e;
            if (i > 0) {
                this.e = i - 1;
                this.d.b(new nno((Object) this, (nxt) nnuVar, 0));
            } else {
                this.f.add(nnuVar);
            }
            this.d.a();
        }
    }

    @Override // defpackage.nxs
    public final synchronized boolean o() {
        if (this.h) {
            return false;
        }
        if (this.e <= 0) {
            return false;
        }
        return true;
    }

    public final synchronized void p(nxg nxgVar) {
        this.c = nxgVar;
    }

    public final boolean q(nkf nkfVar) {
        synchronized (this) {
            if (this.h) {
                return false;
            }
            this.h = true;
            while (true) {
                nxt nxtVar = (nxt) this.f.poll();
                if (nxtVar == null) {
                    this.i.b.a.c();
                    this.d.b(new nno(this, nkfVar, 2));
                    this.d.a();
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
