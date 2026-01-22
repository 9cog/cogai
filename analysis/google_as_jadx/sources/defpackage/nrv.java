package defpackage;

import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nrv  reason: default package */
/* loaded from: classes.dex */
public final class nrv implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public nrv(Object obj, nkf nkfVar, int i) {
        this.c = i;
        this.a = nkfVar;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.List, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        ntt nttVar;
        boolean z;
        int i = this.c;
        if (i != 0) {
            int i2 = 0;
            boolean z2 = false;
            if (i != 1) {
                if (((nsc) this.b).c.p.a != ngi.SHUTDOWN) {
                    nsc nscVar = (nsc) this.b;
                    npn npnVar = nscVar.a;
                    if (nscVar.c.o == npnVar) {
                        nscVar.c.o = null;
                        ((nsc) this.b).c.h.c();
                        ((nsc) this.b).c.d(ngi.IDLE);
                        return;
                    }
                    nse nseVar = nscVar.c;
                    if (nseVar.n == npnVar) {
                        if (nseVar.p.a == ngi.CONNECTING) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hgz.aq(z, "Expected state is CONNECTING, actual state is %s", ((nsc) this.b).c.p.a);
                        nsb nsbVar = ((nsc) this.b).c.h;
                        int i3 = nsbVar.c + 1;
                        nsbVar.c = i3;
                        if (i3 >= ((ngy) nsbVar.a.get(nsbVar.b)).b.size()) {
                            nsbVar.b++;
                            nsbVar.c = 0;
                        }
                        nsb nsbVar2 = ((nsc) this.b).c.h;
                        if (nsbVar2.b >= nsbVar2.a.size()) {
                            ((nsc) this.b).c.n = null;
                            ((nsc) this.b).c.h.c();
                            Object obj = this.b;
                            Object obj2 = this.a;
                            nse nseVar2 = ((nsc) obj).c;
                            nseVar2.g.c();
                            nkf nkfVar = (nkf) obj2;
                            hgz.ab(!nkfVar.h(), "The error status must not be OK");
                            nseVar2.e(new ngj(ngi.TRANSIENT_FAILURE, nkfVar));
                            if (!nseVar2.e) {
                                if (nseVar2.s == null) {
                                    nseVar2.s = new nqr();
                                }
                                long a = nseVar2.s.a() - nseVar2.j.a(TimeUnit.NANOSECONDS);
                                nseVar2.d.b(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", nse.k(nkfVar), Long.valueOf(a));
                                if (nseVar2.t == null) {
                                    z2 = true;
                                }
                                hgz.an(z2, "previous reconnectTask is not done");
                                nseVar2.t = nseVar2.g.d(new nru(nseVar2, 1), a, TimeUnit.NANOSECONDS, nseVar2.b);
                                return;
                            }
                            return;
                        }
                        ((nsc) this.b).c.i();
                        return;
                    }
                    return;
                }
                return;
            }
            ?? r0 = this.b;
            nsb nsbVar3 = ((nse) this.a).h;
            SocketAddress b = nsbVar3.b();
            nsbVar3.a = r0;
            nsbVar3.c();
            ((nse) this.a).i = this.b;
            if (((nse) this.a).p.a == ngi.READY || ((nse) this.a).p.a == ngi.CONNECTING) {
                Object obj3 = this.a;
                while (true) {
                    nsb nsbVar4 = ((nse) obj3).h;
                    if (i2 < nsbVar4.a.size()) {
                        int indexOf = ((ngy) nsbVar4.a.get(i2)).b.indexOf(b);
                        if (indexOf == -1) {
                            i2++;
                        } else {
                            nsbVar4.b = i2;
                            nsbVar4.c = indexOf;
                            break;
                        }
                    } else if (((nse) this.a).p.a == ngi.READY) {
                        nse nseVar3 = (nse) this.a;
                        nttVar = nseVar3.o;
                        nseVar3.o = null;
                        ((nse) this.a).h.c();
                        ((nse) this.a).d(ngi.IDLE);
                    } else {
                        ((nse) this.a).n.o(nkf.k.f("InternalSubchannel closed pending transport due to address change"));
                        ((nse) this.a).n = null;
                        ((nse) this.a).h.c();
                        ((nse) this.a).i();
                    }
                }
            }
            nttVar = null;
            if (nttVar != null) {
                nse nseVar4 = (nse) this.a;
                if (nseVar4.u != null) {
                    nseVar4.k.o(nkf.k.f("InternalSubchannel closed transport early due to address change"));
                    ((nse) this.a).u.h();
                    nse nseVar5 = (nse) this.a;
                    nseVar5.u = null;
                    nseVar5.k = null;
                }
                nse nseVar6 = (nse) this.a;
                nseVar6.k = nttVar;
                nseVar6.u = nseVar6.g.d(new nru(this, 2), 5L, TimeUnit.SECONDS, nseVar6.b);
            }
        } else if (((nse) this.b).p.a != ngi.SHUTDOWN) {
            nse nseVar7 = (nse) this.b;
            nseVar7.q = (nkf) this.a;
            ntt nttVar2 = nseVar7.o;
            npn npnVar2 = nseVar7.n;
            nseVar7.o = null;
            ((nse) this.b).n = null;
            ((nse) this.b).d(ngi.SHUTDOWN);
            ((nse) this.b).h.c();
            if (((nse) this.b).l.isEmpty()) {
                ((nse) this.b).f();
            }
            nse nseVar8 = (nse) this.b;
            nseVar8.g.c();
            par parVar = nseVar8.t;
            if (parVar != null) {
                parVar.h();
                nseVar8.t = null;
                nseVar8.s = null;
            }
            par parVar2 = ((nse) this.b).u;
            if (parVar2 != null) {
                parVar2.h();
                ((nse) this.b).k.o((nkf) this.a);
                nse nseVar9 = (nse) this.b;
                nseVar9.u = null;
                nseVar9.k = null;
            }
            if (nttVar2 != null) {
                nttVar2.o((nkf) this.a);
            }
            if (npnVar2 != null) {
                npnVar2.o((nkf) this.a);
            }
        }
    }

    public nrv(nse nseVar, List list, int i) {
        this.c = i;
        this.b = list;
        this.a = nseVar;
    }
}
