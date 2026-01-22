package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: gwr  reason: default package */
/* loaded from: classes.dex */
public final class gwr implements brj {
    private static final lph a = flh.a;
    private final gzc b;
    private final lhz c;
    private final lhz d;
    private final hdy e;
    private final bdy f;

    public gwr(edg edgVar, Set set, Set set2, bdy bdyVar, hdy hdyVar) {
        this.b = new gzc(edgVar);
        this.c = lhz.G(set);
        this.d = lhz.G(set2);
        this.f = bdyVar;
        this.e = hdyVar;
    }

    @Override // defpackage.brj
    public final bri a() {
        final lbo lboVar;
        bre gxrVar;
        int i = lgq.d;
        lgq lgqVar = lmc.a;
        ecm ecmVar = ecm.a;
        ((lpe) gzc.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/common/ModelReaderWrapper", "refreshCache", 77, "ModelReaderWrapper.java")).s("Force refresh ViewSemantics rules cache");
        final gzc gzcVar = this.b;
        lco lcoVar = ((lbp) gzcVar.c).a;
        final int a2 = lcoVar.a(gzcVar);
        final lbu b = lcoVar.b(a2);
        pac pacVar = lcoVar.w;
        b.lock();
        try {
            b.t(b.a.q.a());
            AtomicReferenceArray atomicReferenceArray = b.f;
            int length = (atomicReferenceArray.length() - 1) & a2;
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                if (lcpVar2 != null) {
                    Object j = lcpVar2.j();
                    if (lcpVar2.a() == a2 && j != null && b.a.h.d(gzcVar, j)) {
                        lcd d = lcpVar2.d();
                        if (!d.g()) {
                            b.d++;
                            lbo lboVar2 = new lbo(d);
                            lcpVar2.p(lboVar2);
                            b.unlock();
                            b.u();
                            lboVar = lboVar2;
                        } else {
                            b.unlock();
                            b.u();
                            lboVar = null;
                        }
                    } else {
                        lcpVar2 = lcpVar2.e();
                    }
                } else {
                    b.d++;
                    lbo lboVar3 = new lbo();
                    lcp d2 = b.d(gzcVar, a2, lcpVar);
                    d2.p(lboVar3);
                    atomicReferenceArray.set(length, d2);
                    b.unlock();
                    b.u();
                    lboVar = lboVar3;
                    break;
                }
            }
            if (lboVar != null) {
                final man k = lboVar.k(gzcVar, pacVar);
                k.c(new Runnable() { // from class: lbt
                    @Override // java.lang.Runnable
                    public final void run() {
                        lbu lbuVar = lbu.this;
                        Object obj = gzcVar;
                        int i2 = a2;
                        lbo lboVar4 = lboVar;
                        try {
                            lbuVar.g(obj, i2, lboVar4, k);
                        } catch (Throwable th) {
                            lco.a.logp(Level.WARNING, "com.google.common.cache.LocalCache$Segment", "loadAsync", "Exception thrown during refresh", th);
                            lboVar4.i(th);
                        }
                    }
                }, lzj.a);
                if (k.isDone()) {
                    try {
                        a.i(k);
                    } catch (Throwable unused) {
                    }
                }
            }
            lhz lhzVar = ((gvx) this.b.b.b()).b;
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/AnnotatorPipelineSetup", "getPackages", 159, "AnnotatorPipelineSetup.java")).v("Loading conversation support for the following packages: %s", lhzVar);
            if (!lhzVar.isEmpty()) {
                ecmVar = ecm.a(lhzVar);
                lgl lglVar = new lgl();
                lnq it = lhzVar.iterator();
                while (it.hasNext()) {
                    lglVar.h(boq.d((String) it.next()));
                }
                eqv eqvVar = new eqv("view_semantics", lglVar.f());
                nqj nqjVar = new nqj();
                nqjVar.r(eqvVar);
                nqjVar.b = bql.a(eqp.a);
                nqjVar.s(brf.a(eqvVar.a));
                brg q = nqjVar.q();
                nqj nqjVar2 = new nqj();
                nqjVar2.r(new gzv(this.b));
                nqjVar2.b = bql.a(eqvVar.a);
                nqjVar2.s(brf.a(gzv.a, gza.a));
                brg q2 = nqjVar2.q();
                nqj nqjVar3 = new nqj();
                nqjVar3.r(new gyy(this.d, this.b));
                nqjVar3.b = bql.a(gza.a);
                nqjVar3.s(brf.a);
                brg q3 = nqjVar3.q();
                nqj nqjVar4 = new nqj();
                nqjVar4.r(new gzx(this.f, this.b, ((gvy) this.e.f()).d));
                nqjVar4.b = bql.a(gzv.a);
                nqjVar4.s(brf.a(gzx.a));
                brg q4 = nqjVar4.q();
                nqj nqjVar5 = new nqj();
                if (((gvy) this.e.f()).c) {
                    gxrVar = new gyb(this.b, this.e);
                } else {
                    gxrVar = new gxr(this.b, this.e);
                }
                nqjVar5.r(gxrVar);
                nqjVar5.b = bql.a(gzx.a);
                nqjVar5.s(brf.a(gvt.e, gvt.a, gvt.b, gvt.c, gvt.d));
                brg q5 = nqjVar5.q();
                nqj nqjVar6 = new nqj();
                nqjVar6.r(new gyz(this.c, this.b));
                nqjVar6.b = bql.a(gvt.a, gvt.d);
                nqjVar6.s(brf.a);
                lgqVar = lgq.r(q, q2, q3, q4, q5, nqjVar6.q());
            }
            nqj a3 = bri.a();
            a3.p(lgqVar);
            a3.o(ecmVar);
            return a3.n();
        } catch (Throwable th) {
            b.unlock();
            b.u();
            throw th;
        }
    }

    @Override // defpackage.brj
    public final brm b() {
        return brm.PIPELINE_SETUP_VIEW_SEMANTICS_CONVERSATION_RECONSTRUCTION_ANNOTATOR;
    }
}
