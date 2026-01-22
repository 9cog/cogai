package defpackage;

import j$.util.DesugarCollections;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nvy  reason: default package */
/* loaded from: classes.dex */
public final class nvy implements npb {
    static final niu a;
    static final niu b;
    public static final nkf c;
    public static final Random d;
    final /* synthetic */ njc A;
    final /* synthetic */ nfw B;
    final /* synthetic */ ngt C;
    final /* synthetic */ nsq D;
    public nzn E;
    public final nzl F;
    private final niy G;
    private nkf H;
    public final njc e;
    public final Executor f;
    public final Executor g;
    public final ScheduledExecutorService h;
    public final nvz i;
    public final nri j;
    public final boolean k;
    public final Object l;
    public final long m;
    public final long n;
    public final nvx o;
    public final nrp p;
    public volatile nvs q;
    public final AtomicBoolean r;
    public final AtomicInteger s;
    public final AtomicInteger t;
    public long u;
    public npd v;
    public nvp w;
    public nvp x;
    public long y;
    public boolean z;

    static {
        nir nirVar = niy.b;
        int i = niu.d;
        a = new niq("grpc-previous-rpc-attempts", nirVar);
        b = new niq("grpc-retry-pushback-ms", niy.b);
        c = nkf.c.f("Stream thrown away because RetriableStream committed");
        d = new Random();
    }

    public nvy(nsq nsqVar, njc njcVar, niy niyVar, nfw nfwVar, nvz nvzVar, nri nriVar, ngt ngtVar) {
        boolean z;
        this.A = njcVar;
        this.B = nfwVar;
        this.C = ngtVar;
        this.D = nsqVar;
        ntg ntgVar = nsqVar.b;
        nzl nzlVar = ntgVar.R;
        long j = ntgVar.L;
        long j2 = ntgVar.M;
        Executor e = ntgVar.e(nfwVar);
        ScheduledExecutorService c2 = ntgVar.i.c();
        nvx nvxVar = nsqVar.a;
        this.g = new nkl(new nve());
        this.l = new Object();
        this.p = new nrp();
        this.q = new nvs(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
        this.r = new AtomicBoolean();
        this.s = new AtomicInteger();
        this.t = new AtomicInteger();
        this.e = njcVar;
        this.F = nzlVar;
        this.m = j;
        this.n = j2;
        this.f = e;
        this.h = c2;
        this.G = niyVar;
        this.i = nvzVar;
        if (nvzVar != null) {
            this.y = nvzVar.b;
        }
        this.j = nriVar;
        if (nvzVar != null && nriVar != null) {
            z = false;
        } else {
            z = true;
        }
        hgz.ab(z, "Should not provide both retryPolicy and hedgingPolicy");
        this.k = nriVar != null;
        this.o = nvxVar;
    }

    @Override // defpackage.npb
    public final nfs a() {
        throw null;
    }

    @Override // defpackage.npb
    public final void b(nrp nrpVar) {
        nvs nvsVar;
        synchronized (this.l) {
            nrpVar.b("closed", this.p);
            nvsVar = this.q;
        }
        if (nvsVar.f != null) {
            nrp nrpVar2 = new nrp();
            nvsVar.f.a.b(nrpVar2);
            nrpVar.b("committed", nrpVar2);
            return;
        }
        nrp nrpVar3 = new nrp();
        for (nvw nvwVar : nvsVar.c) {
            nrp nrpVar4 = new nrp();
            nvwVar.a.b(nrpVar4);
            nrpVar3.a(nrpVar4);
        }
        nrpVar.b("open", nrpVar3);
    }

    @Override // defpackage.npb
    public final void c(nkf nkfVar) {
        nvw nvwVar;
        nvw nvwVar2 = new nvw(0);
        nvwVar2.a = new nuc();
        Runnable q = q(nvwVar2);
        if (q != null) {
            synchronized (this.l) {
                this.q = this.q.c(nvwVar2);
            }
            q.run();
            v(nkfVar, npc.PROCESSED, new niy());
            return;
        }
        synchronized (this.l) {
            if (this.q.c.contains(this.q.f)) {
                nvwVar = this.q.f;
            } else {
                this.H = nkfVar;
                nvwVar = null;
            }
            nvs nvsVar = this.q;
            this.q = new nvs(nvsVar.b, nvsVar.c, nvsVar.d, nvsVar.f, true, nvsVar.a, nvsVar.h, nvsVar.e);
        }
        if (nvwVar != null) {
            nvwVar.a.c(nkfVar);
        }
    }

    @Override // defpackage.nxs
    public final void d() {
        nvs nvsVar = this.q;
        if (nvsVar.a) {
            nvsVar.f.a.d();
        } else {
            s(new nvh(1));
        }
    }

    @Override // defpackage.npb
    public final void e() {
        s(new nvh(0));
    }

    @Override // defpackage.nxs
    public final void f() {
        s(new nvh(2));
    }

    @Override // defpackage.nxs
    public final void g(int i) {
        nvs nvsVar = this.q;
        if (nvsVar.a) {
            nvsVar.f.a.g(i);
        } else {
            s(new nvi(i, 2));
        }
    }

    @Override // defpackage.nxs
    public final void h(ngf ngfVar) {
        s(new nvg(ngfVar, 1));
    }

    @Override // defpackage.npb
    public final void i(ngu nguVar) {
        s(new nvg(nguVar, 0));
    }

    @Override // defpackage.npb
    public final void j(ngx ngxVar) {
        s(new nvg(ngxVar, 2));
    }

    @Override // defpackage.npb
    public final void k(int i) {
        s(new nvi(i, 1));
    }

    @Override // defpackage.npb
    public final void l(int i) {
        s(new nvi(i, 0));
    }

    @Override // defpackage.npb
    public final void m(npd npdVar) {
        nkf nkfVar;
        nvp nvpVar;
        nvx nvxVar;
        this.v = npdVar;
        ntf ntfVar = this.D.b.y;
        synchronized (ntfVar.a) {
            nkfVar = ntfVar.c;
            nvpVar = null;
            if (nkfVar == null) {
                ntfVar.b.add(this);
                nkfVar = null;
            }
        }
        if (nkfVar != null) {
            c(nkfVar);
            return;
        }
        synchronized (this.l) {
            this.q.b.add(new nvr(this));
        }
        nvw p = p(0, false);
        if (p == null) {
            return;
        }
        if (this.k) {
            synchronized (this.l) {
                this.q = this.q.a(p);
                if (w(this.q) && ((nvxVar = this.o) == null || nvxVar.a())) {
                    nvpVar = new nvp(this.l);
                    this.x = nvpVar;
                }
            }
            if (nvpVar != null) {
                nvpVar.b(this.h.schedule(new nvq(this, nvpVar), this.j.b, TimeUnit.NANOSECONDS));
            }
        }
        t(p);
    }

    @Override // defpackage.nxs
    public final void n(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // defpackage.nxs
    public final boolean o() {
        for (nvw nvwVar : this.q.c) {
            if (nvwVar.a.o()) {
                return true;
            }
        }
        return false;
    }

    public final nvw p(int i, boolean z) {
        int i2;
        do {
            i2 = this.t.get();
            if (i2 < 0) {
                return null;
            }
        } while (!this.t.compareAndSet(i2, i2 + 1));
        nvw nvwVar = new nvw(i);
        nvk nvkVar = new nvk(new nvo(this, nvwVar));
        niy niyVar = this.G;
        niy niyVar2 = new niy();
        niyVar2.e(niyVar);
        if (i > 0) {
            niyVar2.f(a, String.valueOf(i));
        }
        nfw nfwVar = this.B;
        ArrayList arrayList = new ArrayList(nfwVar.d.size() + 1);
        arrayList.addAll(nfwVar.d);
        arrayList.add(nvkVar);
        nfu a2 = nfw.a(nfwVar);
        a2.d = DesugarCollections.unmodifiableList(arrayList);
        nfw nfwVar2 = new nfw(a2);
        ngc[] l = nrh.l(nfwVar2, i, z);
        ngt a3 = this.C.a();
        try {
            npb b2 = this.D.b.x.b(this.A, niyVar2, nfwVar2, l);
            this.C.f(a3);
            nvwVar.a = b2;
            return nvwVar;
        } catch (Throwable th) {
            this.C.f(a3);
            throw th;
        }
    }

    public final Runnable q(nvw nvwVar) {
        boolean z;
        List list;
        Collection emptyList;
        Future future;
        Future future2;
        synchronized (this.l) {
            if (this.q.f != null) {
                return null;
            }
            Collection collection = this.q.c;
            nvs nvsVar = this.q;
            boolean z2 = true;
            boolean z3 = false;
            if (nvsVar.f == null) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "Already committed");
            List list2 = nvsVar.b;
            if (nvsVar.c.contains(nvwVar)) {
                list = null;
                emptyList = Collections.singleton(nvwVar);
            } else {
                list = list2;
                emptyList = Collections.emptyList();
                z2 = false;
            }
            this.q = new nvs(list, emptyList, nvsVar.d, nvwVar, nvsVar.g, z2, nvsVar.h, nvsVar.e);
            this.F.a(-this.u);
            nvp nvpVar = this.w;
            if (nvpVar != null) {
                z3 = nvpVar.b;
            }
            if (nvpVar != null) {
                Future a2 = nvpVar.a();
                this.w = null;
                future = a2;
            } else {
                future = null;
            }
            nvp nvpVar2 = this.x;
            if (nvpVar2 != null) {
                Future a3 = nvpVar2.a();
                this.x = null;
                future2 = a3;
            } else {
                future2 = null;
            }
            return new nvf(this, collection, nvwVar, future, z3, future2);
        }
    }

    public final void r(nvw nvwVar) {
        Runnable q = q(nvwVar);
        if (q != null) {
            this.f.execute(q);
        }
    }

    public final void s(nvn nvnVar) {
        Collection<nvw> collection;
        synchronized (this.l) {
            if (!this.q.a) {
                this.q.b.add(nvnVar);
            }
            collection = this.q.c;
        }
        for (nvw nvwVar : collection) {
            nvnVar.a(nvwVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0034, code lost:
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
        r9.g.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003c, code lost:
        if (r4 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
        r10.a.m(new defpackage.nvv(r9, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        r0 = r10.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
        if (r9.q.f != r10) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
        r9 = r9.H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        r9 = defpackage.nvy.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
        r0.c(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008b, code lost:
        if (r5 >= r2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
        r6 = (defpackage.nvn) r3.get(r5);
        r6.a(r10);
        r4 = r4 | (r6 instanceof defpackage.nvr);
        r6 = r9.q;
        r8 = r6.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
        if (r8 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
        if (r8 != r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a5, code lost:
        if (r6.g == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(nvw nvwVar) {
        int min;
        nvl nvlVar = null;
        int i = 0;
        boolean z = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.l) {
                nvs nvsVar = this.q;
                nvw nvwVar2 = nvsVar.f;
                if (nvwVar2 == null || nvwVar2 == nvwVar) {
                    if (!nvsVar.g) {
                        if (i == nvsVar.b.size()) {
                            this.q = nvsVar.c(nvwVar);
                            if (!o()) {
                                return;
                            }
                            nvlVar = new nvl(this, 0);
                        } else if (nvwVar.b) {
                            return;
                        } else {
                            min = Math.min(i + 128, nvsVar.b.size());
                            if (arrayList == null) {
                                arrayList = new ArrayList(nvsVar.b.subList(i, min));
                            } else {
                                arrayList.clear();
                                arrayList.addAll(nvsVar.b.subList(i, min));
                            }
                        }
                    }
                }
            }
            i = min;
        }
    }

    public final void u() {
        Future future;
        synchronized (this.l) {
            nvp nvpVar = this.x;
            future = null;
            if (nvpVar != null) {
                Future a2 = nvpVar.a();
                this.x = null;
                future = a2;
            }
            this.q = this.q.b();
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    public final void v(nkf nkfVar, npc npcVar, niy niyVar) {
        this.E = new nzn(nkfVar, npcVar, niyVar, (byte[]) null);
        if (this.t.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.g.execute(new nvm(this, nkfVar, npcVar, niyVar));
        }
    }

    public final boolean w(nvs nvsVar) {
        if (nvsVar.f == null && nvsVar.e < this.j.a && !nvsVar.h) {
            return true;
        }
        return false;
    }
}
