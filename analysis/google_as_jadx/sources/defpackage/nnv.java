package defpackage;

import java.lang.Thread;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nnv  reason: default package */
/* loaded from: classes.dex */
public final class nnv implements nxh, npn {
    public static final Logger a = Logger.getLogger(nnv.class.getName());
    static final boolean b = nrh.i("GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES");
    public final boolean d;
    public nxi e;
    public nfs f;
    public nts g;
    public final long h;
    public boolean i;
    public List k;
    private final nho n;
    private final SocketAddress o;
    private final String p;
    private int r;
    private nud s;
    private ScheduledExecutorService t;
    private boolean u;
    private nkf v;
    private nfs w;
    public final Set j = Collections.newSetFromMap(new IdentityHashMap());
    public final Thread.UncaughtExceptionHandler l = new nnl();
    public final nro m = new nnm(this);
    public final int c = Integer.MAX_VALUE;
    private final String q = nrh.j("inprocess");

    public nnv(SocketAddress socketAddress, String str, nfs nfsVar, boolean z) {
        this.o = socketAddress;
        this.p = str;
        a.x(nfsVar, "eagAttrs");
        nfs nfsVar2 = nfs.a;
        nfq nfqVar = new nfq(nfs.a);
        nfqVar.b(nra.a, njt.PRIVACY_AND_INTEGRITY);
        nfqVar.b(nra.b, nfsVar);
        nfqVar.b(nhe.a, socketAddress);
        nfqVar.b(nhe.b, socketAddress);
        this.w = nfqVar.a();
        this.n = nho.a(getClass(), socketAddress.toString());
        this.d = z;
        this.h = -1L;
    }

    public static int a(niy niyVar) {
        Charset charset = nhq.a;
        byte[][] i = niyVar.i();
        long j = 0;
        for (int i2 = 0; i2 < i.length; i2 += 2) {
            j += i[i2].length + 32 + i[i2 + 1].length;
        }
        return (int) Math.min(j, 2147483647L);
    }

    public static nkf e(nkf nkfVar, boolean z) {
        if (nkfVar == null) {
            return null;
        }
        nkf f = nkf.c(nkfVar.n.r).f(nkfVar.o);
        if (z) {
            return f.e(nkfVar.p);
        }
        return f;
    }

    @Override // defpackage.npe
    public final synchronized npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        int a2;
        nxr b2 = nxr.b(ngcVarArr);
        nkf nkfVar = this.v;
        if (nkfVar != null) {
            return new nnn(b2, nkfVar);
        }
        niyVar.f(nrh.j, this.q);
        if (this.r != Integer.MAX_VALUE && (a2 = a(niyVar)) > this.r) {
            return new nnn(b2, nkf.g.f(String.format(Locale.US, "Request metadata larger than %d: %d", Integer.valueOf(this.r), Integer.valueOf(a2))));
        }
        return new nnt(this, njcVar, niyVar, nfwVar, this.p, b2).a;
    }

    @Override // defpackage.nht
    public final nho c() {
        return this.n;
    }

    @Override // defpackage.ntt
    public final synchronized Runnable d(nts ntsVar) {
        nnh nnhVar;
        this.g = ntsVar;
        int i = nnh.c;
        SocketAddress socketAddress = this.o;
        if (socketAddress instanceof nnd) {
            nnhVar = ((nnd) socketAddress).a();
        } else if (!(socketAddress instanceof nnk)) {
            nnhVar = null;
        } else {
            nnk nnkVar = (nnk) socketAddress;
            throw null;
        }
        if (nnhVar != null) {
            this.r = Integer.MAX_VALUE;
            nud nudVar = nnhVar.b;
            this.s = nudVar;
            this.t = (ScheduledExecutorService) nudVar.a();
            this.k = nnhVar.a;
            this.e = nnhVar.a(this);
        }
        if (this.e == null) {
            nkf f = nkf.k.f("Could not find server: ".concat(String.valueOf(String.valueOf(this.o))));
            this.v = f;
            return new nno(this, f, 1);
        }
        nfs nfsVar = nfs.a;
        nfq nfqVar = new nfq(nfs.a);
        nfqVar.b(nhe.a, this.o);
        nfqVar.b(nhe.b, this.o);
        nfs a2 = nfqVar.a();
        this.e.c();
        this.f = a2;
        nts ntsVar2 = this.g;
        nfs nfsVar2 = this.w;
        ntsVar2.e();
        this.w = nfsVar2;
        this.g.b();
        return null;
    }

    @Override // defpackage.nxh
    public final synchronized void f() {
        o(nkf.k.f("InProcessTransport shutdown by the server-side"));
    }

    public final synchronized void g(nkf nkfVar) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.g.c(nkfVar);
    }

    public final synchronized void h() {
        if (!this.u) {
            this.u = true;
            ScheduledExecutorService scheduledExecutorService = this.t;
            if (scheduledExecutorService != null) {
                this.s.b(scheduledExecutorService);
                this.t = null;
            }
            this.g.d();
            nxi nxiVar = this.e;
            if (nxiVar != null) {
                nxiVar.b();
            }
        }
    }

    @Override // defpackage.ntt
    public final synchronized void o(nkf nkfVar) {
        if (!this.i) {
            this.v = nkfVar;
            g(nkfVar);
            if (this.j.isEmpty()) {
                h();
            }
        }
    }

    @Override // defpackage.nxh
    public final void p(nkf nkfVar) {
        synchronized (this) {
            o(nkfVar);
            if (this.u) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.j);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((nnt) arrayList.get(i)).a.c(nkfVar);
            }
        }
    }

    @Override // defpackage.nxh
    public final ScheduledExecutorService r() {
        return this.t;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("logId", this.n.a);
        aA.b("address", this.o);
        return aA.toString();
    }
}
