package defpackage;

import j$.util.DesugarCollections;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: nyu  reason: default package */
/* loaded from: classes.dex */
public final class nyu implements npn, nyd, nzd {
    private static final Map G;
    public static final Logger a;
    public long A;
    public final Runnable B;
    public final int C;
    public final nxx D;
    final nhg E;
    int F;
    private final nho H;
    private int I;
    private final nwi J;
    private final ScheduledExecutorService K;
    private final int L;
    private boolean M;
    private boolean N;
    private final nro O;
    public final InetSocketAddress b;
    public final String c;
    public final String d;
    public final Random e = new Random();
    public final int f;
    public nts g;
    public nye h;
    public nzf i;
    public final Object j;
    public final Map k;
    public final Executor l;
    public int m;
    public nyt n;
    public nfs o;
    public nkf p;
    public nrn q;
    public boolean r;
    public final SocketFactory s;
    public SSLSocketFactory t;
    public int u;
    public final Deque v;
    public final nzj w;
    public nsi x;
    public boolean y;
    public long z;

    static {
        EnumMap enumMap = new EnumMap(nzw.class);
        enumMap.put((EnumMap) nzw.NO_ERROR, (nzw) nkf.j.f("No error: A GRPC status of OK should have been sent"));
        enumMap.put((EnumMap) nzw.PROTOCOL_ERROR, (nzw) nkf.j.f("Protocol error"));
        enumMap.put((EnumMap) nzw.INTERNAL_ERROR, (nzw) nkf.j.f("Internal error"));
        enumMap.put((EnumMap) nzw.FLOW_CONTROL_ERROR, (nzw) nkf.j.f("Flow control error"));
        enumMap.put((EnumMap) nzw.STREAM_CLOSED, (nzw) nkf.j.f("Stream closed"));
        enumMap.put((EnumMap) nzw.FRAME_TOO_LARGE, (nzw) nkf.j.f("Frame too large"));
        enumMap.put((EnumMap) nzw.REFUSED_STREAM, (nzw) nkf.k.f("Refused stream"));
        enumMap.put((EnumMap) nzw.CANCEL, (nzw) nkf.c.f("Cancelled"));
        enumMap.put((EnumMap) nzw.COMPRESSION_ERROR, (nzw) nkf.j.f("Compression error"));
        enumMap.put((EnumMap) nzw.CONNECT_ERROR, (nzw) nkf.j.f("Connect error"));
        enumMap.put((EnumMap) nzw.ENHANCE_YOUR_CALM, (nzw) nkf.g.f("Enhance your calm"));
        enumMap.put((EnumMap) nzw.INADEQUATE_SECURITY, (nzw) nkf.f.f("Inadequate security"));
        G = DesugarCollections.unmodifiableMap(enumMap);
        a = Logger.getLogger(nyu.class.getName());
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, nxv] */
    public nyu(nyl nylVar, InetSocketAddress inetSocketAddress, String str, nfs nfsVar, lab labVar, nhg nhgVar, Runnable runnable) {
        Object obj = new Object();
        this.j = obj;
        this.k = new HashMap();
        this.u = 0;
        this.v = new LinkedList();
        this.O = new nyo(this);
        this.F = 30000;
        a.x(inetSocketAddress, "address");
        this.b = inetSocketAddress;
        this.c = str;
        this.L = nylVar.e;
        this.f = 65535;
        Executor executor = nylVar.a;
        a.x(executor, "executor");
        this.l = executor;
        this.J = new nwi(nylVar.a);
        ScheduledExecutorService scheduledExecutorService = nylVar.b;
        a.x(scheduledExecutorService, "scheduledExecutorService");
        this.K = scheduledExecutorService;
        this.I = 3;
        this.s = SocketFactory.getDefault();
        this.t = nylVar.c;
        nzj nzjVar = nylVar.d;
        a.x(nzjVar, "connectionSpec");
        this.w = nzjVar;
        a.x(labVar, "stopwatchFactory");
        this.d = nrh.j("okhttp");
        this.E = nhgVar;
        this.B = runnable;
        this.C = Integer.MAX_VALUE;
        this.D = new nxx(nylVar.f.a);
        this.H = nho.a(getClass(), inetSocketAddress.toString());
        nfs nfsVar2 = nfs.a;
        nfq nfqVar = new nfq(nfs.a);
        nfqVar.b(nra.b, nfsVar);
        this.o = nfqVar.a();
        synchronized (obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static nkf e(nzw nzwVar) {
        nkf nkfVar = (nkf) G.get(nzwVar);
        if (nkfVar != null) {
            return nkfVar;
        }
        nkf nkfVar2 = nkf.d;
        int i = nzwVar.s;
        return nkfVar2.f("Unknown http2 error code: " + i);
    }

    public static String f(ozi oziVar) {
        oyj oyjVar = new oyj();
        while (oziVar.b(oyjVar, 1L) != -1) {
            if (oyjVar.c(oyjVar.b - 1) == 10) {
                long h = oyjVar.h((byte) 10, 0L, Long.MAX_VALUE);
                if (h != -1) {
                    return ozl.a(oyjVar, h);
                }
                oyj oyjVar2 = new oyj();
                oyjVar.D(oyjVar2, 0L, Math.min(32L, oyjVar.b));
                long min = Math.min(oyjVar.b, Long.MAX_VALUE);
                String d = oyjVar2.p().d();
                throw new EOFException("\\n not found: limit=" + min + " content=" + d + "…");
            }
        }
        throw new EOFException("\\n not found: ".concat(oyjVar.p().d()));
    }

    private final void s() {
        if (this.p != null && this.k.isEmpty() && this.v.isEmpty() && !this.r) {
            this.r = true;
            nsi nsiVar = this.x;
            if (nsiVar != null) {
                nsiVar.e();
            }
            nrn nrnVar = this.q;
            if (nrnVar != null) {
                Throwable g = g();
                synchronized (nrnVar) {
                    if (!nrnVar.d) {
                        nrnVar.d = true;
                        nrnVar.e = g;
                        Map map = nrnVar.c;
                        nrnVar.c = null;
                        for (Map.Entry entry : map.entrySet()) {
                            nrn.b((pac) entry.getKey(), (Executor) entry.getValue());
                        }
                    }
                }
                this.q = null;
            }
            if (!this.M) {
                this.M = true;
                this.h.g(nzw.NO_ERROR, new byte[0]);
            }
            this.h.close();
        }
    }

    @Override // defpackage.nyd
    public final void a(Throwable th) {
        l(0, nzw.INTERNAL_ERROR, nkf.k.e(th));
    }

    @Override // defpackage.npe
    public final /* synthetic */ npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        nyn nynVar;
        a.x(njcVar, "method");
        a.x(niyVar, "headers");
        Object obj = this.j;
        nxr b = nxr.b(ngcVarArr);
        synchronized (obj) {
            nynVar = new nyn(njcVar, niyVar, this.h, this, this.i, this.j, this.L, this.f, this.c, this.d, b, this.D, nfwVar);
        }
        return nynVar;
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.H;
    }

    @Override // defpackage.ntt
    public final Runnable d(nts ntsVar) {
        this.g = ntsVar;
        if (this.y) {
            nsi nsiVar = new nsi(new nzl(this, (byte[]) null), this.K, this.z, this.A);
            this.x = nsiVar;
            nsiVar.d();
        }
        nyc nycVar = new nyc(this.J, this);
        nyf nyfVar = new nyf(nycVar, new oaf(obr.br(nycVar)));
        synchronized (this.j) {
            this.h = new nye(this, nyfVar);
            this.i = new nzf(this, this.h);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.J.execute(new nyq(this, countDownLatch, cyclicBarrier, nycVar, countDownLatch2));
        this.l.execute(new nyr(cyclicBarrier, countDownLatch2));
        try {
            synchronized (this.j) {
                nye nyeVar = this.h;
                try {
                    ((nyf) nyeVar.b).a.a();
                } catch (IOException e) {
                    nyeVar.a.a(e);
                }
                out outVar = new out();
                outVar.f(7, this.f);
                nye nyeVar2 = this.h;
                nyeVar2.c.g(2, outVar);
                try {
                    ((nyf) nyeVar2.b).a.j(outVar);
                } catch (IOException e2) {
                    nyeVar2.a.a(e2);
                }
            }
            countDownLatch.countDown();
            this.J.execute(new nys(this));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public final Throwable g() {
        synchronized (this.j) {
            nkf nkfVar = this.p;
            if (nkfVar != null) {
                return new nkg(nkfVar);
            }
            return new nkg(nkf.k.f("Connection closed"));
        }
    }

    public final void h(int i, nkf nkfVar, npc npcVar, boolean z, nzw nzwVar, niy niyVar) {
        synchronized (this.j) {
            nyn nynVar = (nyn) this.k.remove(Integer.valueOf(i));
            if (nynVar != null) {
                if (nzwVar != null) {
                    this.h.e(i, nzw.CANCEL);
                }
                if (nkfVar != null) {
                    nrk nrkVar = nynVar.j;
                    if (niyVar == null) {
                        niyVar = new niy();
                    }
                    nrkVar.g(nkfVar, npcVar, z, niyVar);
                }
                if (!q()) {
                    s();
                }
                i(nynVar);
            }
        }
    }

    public final void i(nyn nynVar) {
        if (this.N && this.v.isEmpty() && this.k.isEmpty()) {
            this.N = false;
            nsi nsiVar = this.x;
            if (nsiVar != null) {
                nsiVar.c();
            }
        }
        if (nynVar.c) {
            this.O.c(nynVar, false);
        }
    }

    public final void j(nzw nzwVar, String str) {
        l(0, nzwVar, e(nzwVar).b(str));
    }

    public final void k(nyn nynVar) {
        if (!this.N) {
            this.N = true;
            nsi nsiVar = this.x;
            if (nsiVar != null) {
                nsiVar.b();
            }
        }
        if (nynVar.c) {
            this.O.c(nynVar, true);
        }
    }

    public final void l(int i, nzw nzwVar, nkf nkfVar) {
        synchronized (this.j) {
            if (this.p == null) {
                this.p = nkfVar;
                this.g.c(nkfVar);
            }
            if (nzwVar != null && !this.M) {
                this.M = true;
                this.h.g(nzwVar, new byte[0]);
            }
            Iterator it = this.k.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Integer) entry.getKey()).intValue() > i) {
                    it.remove();
                    ((nyn) entry.getValue()).j.g(nkfVar, npc.REFUSED, false, new niy());
                    i((nyn) entry.getValue());
                }
            }
            for (nyn nynVar : this.v) {
                nynVar.j.g(nkfVar, npc.MISCARRIED, true, new niy());
                i(nynVar);
            }
            this.v.clear();
            s();
        }
    }

    public final void m(nyn nynVar) {
        boolean z;
        boolean z2 = true;
        if (nynVar.j.J == -1) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "StreamId already assigned");
        this.k.put(Integer.valueOf(this.I), nynVar);
        k(nynVar);
        int i = this.I;
        nrk nrkVar = nynVar.j;
        if (nrkVar.J != -1) {
            z2 = false;
        }
        hgz.ao(z2, "the stream has been started with id %s", i);
        nrkVar.J = i;
        nzf nzfVar = nrkVar.E;
        int i2 = nzfVar.a;
        if (nrkVar != null) {
            nrkVar.I = new nzc(nzfVar, i, i2, nrkVar);
            nrkVar.K.j.o();
            if (nrkVar.G) {
                nye nyeVar = nrkVar.D;
                try {
                    ((nyf) nyeVar.b).a.h(nrkVar.J, nrkVar.w);
                } catch (IOException e) {
                    nyeVar.a.a(e);
                }
                nxr.d(nrkVar.K.g);
                nrkVar.w = null;
                oyj oyjVar = nrkVar.x;
                if (oyjVar.b > 0) {
                    nrkVar.E.a(nrkVar.y, nrkVar.I, oyjVar, nrkVar.z);
                }
                nrkVar.G = false;
            }
            if (nynVar.u() != njb.UNARY && nynVar.u() != njb.SERVER_STREAMING) {
                this.h.c();
            } else {
                boolean z3 = nynVar.i;
            }
            int i3 = this.I;
            if (i3 >= 2147483645) {
                this.I = Integer.MAX_VALUE;
                l(Integer.MAX_VALUE, nzw.NO_ERROR, nkf.k.f("Stream ids exhausted"));
                return;
            }
            this.I = i3 + 2;
            return;
        }
        throw new NullPointerException("stream");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean n(int i) {
        boolean z;
        synchronized (this.j) {
            z = false;
            if (i < this.I && (i & 1) == 1) {
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.ntt
    public final void o(nkf nkfVar) {
        synchronized (this.j) {
            if (this.p != null) {
                return;
            }
            this.p = nkfVar;
            this.g.c(nkfVar);
            s();
        }
    }

    @Override // defpackage.ntt
    public final void p(nkf nkfVar) {
        o(nkfVar);
        synchronized (this.j) {
            Iterator it = this.k.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                it.remove();
                ((nyn) entry.getValue()).j.f(nkfVar, false, new niy());
                i((nyn) entry.getValue());
            }
            for (nyn nynVar : this.v) {
                nynVar.j.g(nkfVar, npc.MISCARRIED, true, new niy());
                i(nynVar);
            }
            this.v.clear();
            s();
        }
    }

    public final boolean q() {
        boolean z = false;
        while (!this.v.isEmpty() && this.k.size() < this.u) {
            m((nyn) this.v.poll());
            z = true;
        }
        return z;
    }

    @Override // defpackage.nzd
    public final nzc[] r() {
        nzc[] nzcVarArr;
        synchronized (this.j) {
            nzcVarArr = new nzc[this.k.size()];
            int i = 0;
            for (nyn nynVar : this.k.values()) {
                nzcVarArr[i] = nynVar.j.k();
                i++;
            }
        }
        return nzcVarArr;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("logId", this.H.a);
        aA.b("address", this.b);
        return aA.toString();
    }
}
