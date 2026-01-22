package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqi  reason: default package */
/* loaded from: classes.dex */
public class nqi implements npb {
    private nkf a;
    private nqh b;
    public volatile boolean c;
    public npd d;
    public npb e;
    private long g;
    private long h;
    public List f = new ArrayList();
    private List i = new ArrayList();

    private final void p(Runnable runnable) {
        boolean z;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        synchronized (this) {
            if (!this.c) {
                this.f.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // defpackage.npb
    public final nfs a() {
        throw null;
    }

    @Override // defpackage.npb
    public void b(nrp nrpVar) {
        synchronized (this) {
            if (this.d == null) {
                return;
            }
            if (this.e != null) {
                nrpVar.b("buffered_nanos", Long.valueOf(this.h - this.g));
                this.e.b(nrpVar);
            } else {
                nrpVar.b("buffered_nanos", Long.valueOf(System.nanoTime() - this.g));
                nrpVar.a("waiting_for_connection");
            }
        }
    }

    @Override // defpackage.npb
    public void c(nkf nkfVar) {
        boolean z;
        boolean z2 = true;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        a.x(nkfVar, "reason");
        synchronized (this) {
            if (this.e == null) {
                t(nuc.c);
                this.a = nkfVar;
                z2 = false;
            }
        }
        if (z2) {
            p(new nqd(this, nkfVar, 4));
            return;
        }
        r();
        q();
        this.d.a(nkfVar, npc.PROCESSED, new niy());
    }

    @Override // defpackage.nxs
    public final void d() {
        boolean z;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        if (this.c) {
            this.e.d();
        } else {
            p(new nqf(this, 2));
        }
    }

    @Override // defpackage.npb
    public final void e() {
        boolean z;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        p(new nqf(this, 3));
    }

    @Override // defpackage.nxs
    public final void f() {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        this.i.add(new nqf(this, 1));
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        boolean z;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        if (this.c) {
            this.e.g(i);
        } else {
            p(new nqe(this, i, 1));
        }
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        this.i.add(new nqd(this, ngfVar, 1));
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        this.i.add(new nqd(this, nguVar, 2));
    }

    @Override // defpackage.npb
    public final void j(ngx ngxVar) {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        a.x(ngxVar, "decompressorRegistry");
        this.i.add(new nqd(this, ngxVar, 0));
    }

    @Override // defpackage.npb
    public final void k(int i) {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        this.i.add(new nqe(this, i, 0));
    }

    @Override // defpackage.npb
    public final void l(int i) {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called before start");
        this.i.add(new nqe(this, i, 2));
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        boolean z;
        nkf nkfVar;
        boolean z2;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "already started");
        synchronized (this) {
            nkfVar = this.a;
            z2 = this.c;
            if (!z2) {
                nqh nqhVar = new nqh(npdVar);
                this.b = nqhVar;
                npdVar = nqhVar;
            }
            this.d = npdVar;
            this.g = System.nanoTime();
        }
        if (nkfVar != null) {
            npdVar.a(nkfVar, npc.PROCESSED, new niy());
        } else if (z2) {
            s(npdVar);
        }
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        boolean z;
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "May only be called after start");
        if (this.c) {
            this.e.n(inputStream);
        } else {
            p(new nqd(this, inputStream, 3, null));
        }
    }

    @Override // defpackage.nxs
    public final boolean o() {
        if (this.c) {
            return this.e.o();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        nqh nqhVar;
        List<Runnable> list;
        List list2;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f.isEmpty()) {
                    break;
                }
                list2 = this.f;
                this.f = arrayList;
            }
            if (nqhVar == null) {
                List arrayList2 = new ArrayList();
                while (true) {
                    synchronized (nqhVar) {
                        if (nqhVar.c.isEmpty()) {
                            nqhVar.c = null;
                            nqhVar.b = true;
                            return;
                        }
                        list = nqhVar.c;
                        nqhVar.c = arrayList2;
                    }
                    for (Runnable runnable : list) {
                        runnable.run();
                    }
                    list.clear();
                    arrayList2 = list;
                }
            } else {
                return;
            }
            list2.clear();
            arrayList = list2;
        }
        this.f = null;
        this.c = true;
        nqhVar = this.b;
        if (nqhVar == null) {
        }
    }

    public final void s(npd npdVar) {
        for (Runnable runnable : this.i) {
            runnable.run();
        }
        this.i = null;
        this.e.m(npdVar);
    }

    public final void t(npb npbVar) {
        boolean z;
        npb npbVar2 = this.e;
        if (npbVar2 == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "realStream already set to %s", npbVar2);
        this.e = npbVar;
        this.h = System.nanoTime();
    }

    protected void q() {
    }
}
