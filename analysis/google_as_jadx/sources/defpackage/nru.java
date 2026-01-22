package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nru  reason: default package */
/* loaded from: classes.dex */
public final class nru implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nru(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [nhn, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            nsc nscVar = (nsc) this.a;
                            nscVar.c.l.remove(nscVar.a);
                            if (((nsc) this.a).c.p.a == ngi.SHUTDOWN && ((nsc) this.a).c.l.isEmpty()) {
                                ((nsc) this.a).c.f();
                                return;
                            }
                            return;
                        }
                        nsc nscVar2 = (nsc) this.a;
                        nse nseVar = nscVar2.c;
                        nseVar.s = null;
                        if (nseVar.q != null) {
                            if (nseVar.o != null) {
                                z = false;
                            }
                            hgz.an(z, "Unexpected non-null activeTransport");
                            nsc nscVar3 = (nsc) this.a;
                            nscVar3.a.o(nscVar3.c.q);
                            return;
                        }
                        npn npnVar = nseVar.n;
                        npn npnVar2 = nscVar2.a;
                        if (npnVar == npnVar2) {
                            nseVar.o = npnVar2;
                            ((nsc) this.a).c.n = null;
                            nse nseVar2 = ((nsc) this.a).c;
                            nseVar2.r = nseVar2.h.a();
                            Object obj = this.a;
                            ((nsc) obj).c.d(ngi.READY);
                            return;
                        }
                        return;
                    }
                    ((nse) this.a).d.a(2, "Terminated");
                    ?? r5 = this.a;
                    nsa nsaVar = ((nse) r5).a;
                    ((noc) nsaVar.b).i.u.remove(r5);
                    nhl.c(((noc) nsaVar.b).i.G.e, r5);
                    ((noc) nsaVar.b).i.h();
                    return;
                }
                nse nseVar3 = (nse) ((nrv) this.a).a;
                ntt nttVar = nseVar3.k;
                nseVar3.u = null;
                nseVar3.k = null;
                nttVar.o(nkf.k.f("InternalSubchannel closed transport due to address change"));
                return;
            }
            nse nseVar4 = (nse) this.a;
            nseVar4.t = null;
            nseVar4.d.a(2, "CONNECTING after backoff");
            ((nse) this.a).d(ngi.CONNECTING);
            ((nse) this.a).i();
        } else if (((nse) this.a).p.a == ngi.IDLE) {
            ((nse) this.a).d.a(2, "CONNECTING as requested");
            ((nse) this.a).d(ngi.CONNECTING);
            ((nse) this.a).i();
        }
    }
}
