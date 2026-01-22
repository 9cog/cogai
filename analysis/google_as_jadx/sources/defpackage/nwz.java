package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nwz  reason: default package */
/* loaded from: classes.dex */
public final class nwz implements nxi {
    public final nxh a;
    public Future b;
    final /* synthetic */ nxa c;

    public nwz(nxa nxaVar, nxh nxhVar) {
        this.c = nxaVar;
        this.a = nxhVar;
    }

    @Override // defpackage.nxi
    public final void a(nxf nxfVar, String str, niy niyVar) {
        Executor nweVar;
        njq c;
        ngm ngmVar;
        nxfVar.k();
        int i = obq.a;
        if (this.c.d != lzj.a) {
            nweVar = new nwi(this.c.d);
        } else {
            nweVar = new nwe();
            nxfVar.f();
        }
        Executor executor = nweVar;
        niu niuVar = nrh.c;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= niyVar.d) {
                break;
            } else if (Arrays.equals(niuVar.b, niyVar.g(i2))) {
                String str2 = (String) niyVar.b(nrh.c);
                if (this.c.o.a(str2) == null) {
                    nxfVar.i(nxa.c);
                    nxfVar.e(nkf.i.f(String.format("Can't find decompressor for %s", str2)), new niy());
                    return;
                }
                nxfVar.j();
            } else {
                i2++;
            }
        }
        nxr b = nxfVar.b();
        a.x(b, "statsTraceCtx not present from stream");
        Long l = (Long) niyVar.b(nrh.b);
        ngt ngtVar = this.c.n;
        nxl[] nxlVarArr = b.b;
        if (nxlVarArr.length <= 0) {
            ngq ngqVar = nhr.a;
            nxa nxaVar = this.c;
            njq njqVar = ngtVar.f;
            if (njqVar == null) {
                c = new njp(ngqVar, nxaVar, 0);
            } else {
                c = njqVar.c(ngqVar, nxaVar, ngqVar.hashCode(), 0);
            }
            ngt ngtVar2 = new ngt(ngtVar, c);
            if (l == null) {
                ngmVar = new ngm(ngtVar2);
            } else {
                ngu f = ngu.f(l.longValue(), TimeUnit.NANOSECONDS, this.c.s);
                ScheduledExecutorService r = this.a.r();
                a.x(r, "scheduler");
                ngu b2 = ngtVar2.b();
                if (b2 != null && b2.compareTo(f) <= 0) {
                    f = b2;
                } else {
                    z = true;
                }
                ngm ngmVar2 = new ngm(ngtVar2, f);
                if (z) {
                    if (!f.e()) {
                        synchronized (ngmVar2) {
                            ngl nglVar = new ngl(ngmVar2);
                            a.x(r, "scheduler");
                            ngmVar2.b = r.schedule(nglVar, f.a - System.nanoTime(), TimeUnit.NANOSECONDS);
                        }
                    } else {
                        ngmVar2.j(new TimeoutException("context timed out"));
                    }
                }
                ngmVar = ngmVar2;
            }
            nwr nwrVar = new nwr(executor, this.c.d, nxfVar, ngmVar);
            nxfVar.i(nwrVar);
            mbc mbcVar = new mbc();
            executor.execute(new nwx(this, ngmVar, str, nxfVar, nwrVar, mbcVar, b, niyVar));
            executor.execute(new nww(ngmVar, mbcVar, niyVar, nxfVar, nwrVar));
            return;
        }
        nxl nxlVar = nxlVarArr[0];
        throw null;
    }

    @Override // defpackage.nxi
    public final void b() {
        Future future = this.b;
        if (future != null) {
            future.cancel(false);
            this.b = null;
        }
        Iterator it = this.c.g.iterator();
        if (!it.hasNext()) {
            nxa nxaVar = this.c;
            nxh nxhVar = this.a;
            synchronized (nxaVar.k) {
                if (nxaVar.m.remove(nxhVar)) {
                    nhl.c((nhk) nxaVar.p.g.get(Long.valueOf(nhl.a(nxaVar))), nxhVar);
                    nxaVar.b();
                } else {
                    throw new AssertionError("Transport already removed");
                }
            }
            return;
        }
        nxl nxlVar = (nxl) it.next();
        throw null;
    }

    @Override // defpackage.nxi
    public final void c() {
        this.b.cancel(false);
        this.b = null;
        Iterator it = this.c.g.iterator();
        if (!it.hasNext()) {
            return;
        }
        nxl nxlVar = (nxl) it.next();
        throw null;
    }
}
