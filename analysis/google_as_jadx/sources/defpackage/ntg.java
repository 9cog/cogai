package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: ntg  reason: default package */
/* loaded from: classes.dex */
public final class ntg extends nim implements nhn {
    static final Logger a = Logger.getLogger(ntg.class.getName());
    static final nkf b;
    static final nkf c;
    public static final ntr d;
    public static final nhm e;
    public static final nib f;
    public static final nfz g;
    public boolean A;
    public volatile boolean B;
    public final nop C;
    public final noq D;
    public final nos E;
    public final nfy F;
    public final nhl G;
    public final ntd H;
    public ntr I;
    public boolean J;
    public final boolean K;
    public final long L;
    public final long M;
    public final boolean N;
    final nro O;
    public final nsq P;
    public int Q;
    public final nzl R;
    private final String S;
    private final URI T;
    private final njk U;
    private final njd V;
    private final nud W;
    private final nsu X;
    private final nsu Y;
    private final long Z;
    private final nfx aa;
    private volatile nig ab;
    private final Set ac;
    private final CountDownLatch ad;
    private final nts ae;
    private final nvd af;
    private final par ag;
    public final nho h;
    public final npg i;
    public final nte j;
    public final Executor k;
    public final nxv l;
    final nkl m;
    public final ngx n;
    public final npo o;
    public final List p;
    public njj q;
    public boolean r;
    public nsx s;
    public boolean t;
    public final Set u;
    public Collection v;
    public final Object w;
    public final nqc x;
    public final ntf y;
    public final AtomicBoolean z;

    static {
        nkf.k.f("Channel shutdownNow invoked");
        b = nkf.k.f("Channel shutdown invoked");
        c = nkf.k.f("Subchannel shutdown invoked");
        d = new ntr(null, new HashMap(), new HashMap(), null, null, null);
        e = new nsl();
        f = new nue();
        g = new nsp();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    public ntg(ntm ntmVar, npg npgVar, URI uri, njk njkVar, nud nudVar, lab labVar, List list, nxv nxvVar) {
        boolean z;
        nkl nklVar = new nkl(new nso(this));
        this.m = nklVar;
        this.o = new npo();
        this.u = new HashSet(16, 0.75f);
        this.w = new Object();
        this.ac = new HashSet(1, 0.75f);
        this.y = new ntf(this);
        this.z = new AtomicBoolean(false);
        this.ad = new CountDownLatch(1);
        this.Q = 1;
        this.I = d;
        this.J = false;
        this.R = new nzl((byte[]) null);
        ogl oglVar = ngu.c;
        nst nstVar = new nst(this);
        this.ae = nstVar;
        this.O = new nsv(this);
        this.P = new nsq(this);
        String str = ntmVar.k;
        a.x(str, "target");
        this.S = str;
        nho b2 = nho.b("Channel", str);
        this.h = b2;
        a.x(nxvVar, "timeProvider");
        this.l = nxvVar;
        nud nudVar2 = ntmVar.f;
        a.x(nudVar2, "executorPool");
        this.W = nudVar2;
        ?? a2 = nudVar2.a();
        a.x(a2, "executor");
        this.k = a2;
        nud nudVar3 = ntmVar.g;
        a.x(nudVar3, "offloadExecutorPool");
        nsu nsuVar = new nsu(nudVar3);
        this.Y = nsuVar;
        noo nooVar = new noo(npgVar, nsuVar);
        this.i = nooVar;
        new noo(npgVar, nsuVar);
        nte nteVar = new nte(nooVar.c());
        this.j = nteVar;
        nos nosVar = new nos(b2, nxvVar.a(), "Channel for '" + str + "'");
        this.E = nosVar;
        nor norVar = new nor(nosVar, nxvVar);
        this.F = norVar;
        njs njsVar = nrh.l;
        boolean z2 = ntmVar.q;
        this.N = z2;
        par parVar = new par(nil.b());
        this.ag = parVar;
        this.T = uri;
        this.U = njkVar;
        nji njiVar = new nji(z2, parVar);
        hgz.at(njsVar);
        hgz.at(nklVar);
        hgz.at(nteVar);
        hgz.at(norVar);
        njd njdVar = new njd(443, njsVar, nklVar, njiVar, nteVar, norVar, nsuVar);
        this.V = njdVar;
        this.q = l(uri, njkVar, njdVar);
        this.X = new nsu(nudVar);
        nqc nqcVar = new nqc(a2, nklVar);
        this.x = nqcVar;
        nqcVar.f = nstVar;
        nqcVar.c = new nqa(nstVar, 1);
        nqcVar.d = new nqa(nstVar, 0);
        nqcVar.e = new nqa(nstVar, 2);
        this.K = true;
        ntd ntdVar = new ntd(this, this.q.a());
        this.H = ntdVar;
        this.aa = ogl.S(ntdVar, list);
        this.p = new ArrayList(ntmVar.j);
        a.x(labVar, "stopwatchSupplier");
        long j = ntmVar.p;
        if (j == -1) {
            this.Z = -1L;
        } else {
            if (j >= ntm.c) {
                z = true;
            } else {
                z = false;
            }
            hgz.ae(z, "invalid idleTimeoutMillis %s", j);
            this.Z = ntmVar.p;
        }
        this.af = new nvd(new nsn(this, 2), nklVar, nooVar.c(), new kzz());
        ngx ngxVar = ntmVar.n;
        a.x(ngxVar, "decompressorRegistry");
        this.n = ngxVar;
        a.x(ntmVar.o, "compressorRegistry");
        this.M = 16777216L;
        this.L = 1048576L;
        nsm nsmVar = new nsm(nxvVar);
        this.C = nsmVar;
        this.D = nsmVar.a();
        nhl nhlVar = ntmVar.r;
        hgz.at(nhlVar);
        this.G = nhlVar;
        nhl.b(nhlVar.d, this);
        ogl.O();
    }

    static njj l(URI uri, njk njkVar, njd njdVar) {
        njj a2 = njkVar.a(uri, njdVar);
        if (a2 != null) {
            return new nwd(a2, new nom(njdVar.e, njdVar.c), njdVar.c);
        }
        throw new IllegalArgumentException("cannot create a NameResolver for ".concat(String.valueOf(String.valueOf(uri))));
    }

    @Override // defpackage.nfx
    public final nfz a(njc njcVar, nfw nfwVar) {
        return this.aa.a(njcVar, nfwVar);
    }

    @Override // defpackage.nfx
    public final String b() {
        return this.aa.b();
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.h;
    }

    @Override // defpackage.nim
    public final /* bridge */ /* synthetic */ void d() {
        throw null;
    }

    public final Executor e(nfw nfwVar) {
        Executor executor = nfwVar.c;
        if (executor == null) {
            return this.k;
        }
        return executor;
    }

    public final void f(boolean z) {
        ScheduledFuture scheduledFuture;
        nvd nvdVar = this.af;
        nvdVar.e = false;
        if (z && (scheduledFuture = nvdVar.f) != null) {
            scheduledFuture.cancel(false);
            nvdVar.f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        this.m.c();
        if (!this.z.get() && !this.t) {
            if (!this.O.b.isEmpty()) {
                f(false);
            } else {
                i();
            }
            if (this.s == null) {
                this.F.a(2, "Exiting idle mode");
                nsx nsxVar = new nsx(this);
                nsxVar.a = new nog(this.ag, nsxVar);
                this.s = nsxVar;
                this.o.a(ngi.CONNECTING);
                this.q.c(new nsz(this, nsxVar, this.q));
                this.r = true;
            }
        }
    }

    public final void h() {
        if (!this.B && this.z.get() && this.u.isEmpty() && this.ac.isEmpty()) {
            this.F.a(2, "Terminated");
            nhl.c(this.G.d, this);
            this.W.b(this.k);
            this.X.b();
            this.Y.b();
            this.i.close();
            this.B = true;
            this.ad.countDown();
        }
    }

    public final void i() {
        long j = this.Z;
        if (j == -1) {
            return;
        }
        nvd nvdVar = this.af;
        long nanos = TimeUnit.MILLISECONDS.toNanos(j);
        long a2 = nvdVar.a() + nanos;
        nvdVar.e = true;
        if (a2 - nvdVar.d < 0 || nvdVar.f == null) {
            ScheduledFuture scheduledFuture = nvdVar.f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            nvdVar.f = nvdVar.a.schedule(new nvc(nvdVar, 0), nanos, TimeUnit.NANOSECONDS);
        }
        nvdVar.d = a2;
    }

    public final void j(boolean z) {
        boolean z2;
        this.m.c();
        if (z) {
            hgz.an(this.r, "nameResolver is not started");
            if (this.s != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            hgz.an(z2, "lbHelper is null");
        }
        njj njjVar = this.q;
        if (njjVar != null) {
            njjVar.b();
            this.r = false;
            if (z) {
                this.q = l(this.T, this.U, this.V);
            } else {
                this.q = null;
            }
        }
        nsx nsxVar = this.s;
        if (nsxVar != null) {
            nog nogVar = nsxVar.a;
            nogVar.b.e();
            nogVar.b = null;
            this.s = null;
        }
        this.ab = null;
    }

    public final void k(nig nigVar) {
        this.ab = nigVar;
        this.x.a(nigVar);
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("logId", this.h.a);
        aA.b("target", this.S);
        return aA.toString();
    }
}
