package defpackage;

import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nsh  reason: default package */
/* loaded from: classes.dex */
public final class nsh implements Runnable {
    final /* synthetic */ nsi a;
    private final /* synthetic */ int b;

    public nsh(nsi nsiVar, int i) {
        this.b = i;
        this.a = nsiVar;
    }

    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.Object, npn] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        long nextLong;
        Runnable nrlVar;
        boolean z3 = true;
        if (this.b != 0) {
            synchronized (this.a) {
                nsi nsiVar = this.a;
                if (nsiVar.j != 6) {
                    nsiVar.j = 6;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                this.a.k.a.p(nkf.k.f("Keepalive failed. The connection is likely gone"));
                return;
            }
            return;
        }
        synchronized (this.a) {
            nsi nsiVar2 = this.a;
            nsiVar2.e = null;
            int i = nsiVar2.j;
            if (i == 2) {
                nsiVar2.j = 4;
                nsiVar2.d = nsiVar2.b.schedule(nsiVar2.f, nsiVar2.i, TimeUnit.NANOSECONDS);
                z = true;
            } else {
                if (i == 3) {
                    nsiVar2.e = nsiVar2.b.schedule(nsiVar2.g, nsiVar2.h - nsiVar2.c.a(TimeUnit.NANOSECONDS), TimeUnit.NANOSECONDS);
                    this.a.j = 2;
                }
                z = false;
            }
        }
        if (z) {
            nzl nzlVar = this.a.k;
            Object obj = nzlVar.a;
            pac pacVar = new pac(nzlVar, null);
            Object obj2 = ((nyu) obj).j;
            lzj lzjVar = lzj.a;
            synchronized (obj2) {
                if (((nyu) obj).h != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hgz.am(z2);
                if (((nyu) obj).r) {
                    ((nyu) obj).g();
                    nrn.b(pacVar, lzjVar);
                    return;
                }
                nrn nrnVar = ((nyu) obj).q;
                if (nrnVar != null) {
                    nextLong = 0;
                    z3 = false;
                } else {
                    nextLong = ((nyu) obj).e.nextLong();
                    kzz kzzVar = new kzz();
                    kzzVar.d();
                    nrn nrnVar2 = new nrn(nextLong, kzzVar);
                    ((nyu) obj).q = nrnVar2;
                    ((nyu) obj).D.e++;
                    nrnVar = nrnVar2;
                }
                if (z3) {
                    ((nyu) obj).h.d(false, (int) (nextLong >>> 32), (int) nextLong);
                }
                synchronized (nrnVar) {
                    if (!nrnVar.d) {
                        nrnVar.c.put(pacVar, lzjVar);
                        return;
                    }
                    if (nrnVar.e != null) {
                        nrlVar = new nrm(pacVar);
                    } else {
                        nrlVar = new nrl();
                    }
                    nrn.a(lzjVar, nrlVar);
                }
            }
        }
    }
}
