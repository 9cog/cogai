package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nvt  reason: default package */
/* loaded from: classes.dex */
final class nvt implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public nvt(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj2;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object, nxt] */
    @Override // java.lang.Runnable
    public final void run() {
        nvp nvpVar;
        nvx nvxVar;
        int i = this.c;
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ((nvv) this.a).b.v.d(this.b);
                        return;
                    } else {
                        ((nvv) this.a).b.t((nvw) this.b);
                        return;
                    }
                }
                ((nvu) this.a).c.b.t((nvw) this.b);
                return;
            }
            synchronized (((nvq) this.a).b.l) {
                Object obj = this.a;
                nvpVar = null;
                if (!((nvq) obj).a.b) {
                    nvy nvyVar = ((nvq) obj).b;
                    nvyVar.q = nvyVar.q.a((nvw) this.b);
                    nvy nvyVar2 = ((nvq) this.a).b;
                    if (nvyVar2.w(nvyVar2.q) && ((nvxVar = ((nvq) this.a).b.o) == null || nvxVar.a())) {
                        nvy nvyVar3 = ((nvq) this.a).b;
                        nvpVar = new nvp(nvyVar3.l);
                        nvyVar3.x = nvpVar;
                    } else {
                        nvy nvyVar4 = ((nvq) this.a).b;
                        nvyVar4.q = nvyVar4.q.b();
                        ((nvq) this.a).b.x = null;
                    }
                    z = false;
                }
            }
            if (z) {
                nvw nvwVar = (nvw) this.b;
                nvwVar.a.m(new nvv(((nvq) this.a).b, nvwVar));
                ((nvw) this.b).a.c(nkf.c.f("Unneeded hedging"));
                return;
            }
            if (nvpVar != null) {
                nvy nvyVar5 = ((nvq) this.a).b;
                nvpVar.b(nvyVar5.h.schedule(new nvq(nvyVar5, nvpVar), nvyVar5.j.b, TimeUnit.NANOSECONDS));
            }
            ((nvq) this.a).b.t((nvw) this.b);
            return;
        }
        ((nvv) this.b).b.v.c((niy) this.a);
    }

    public nvt(nvv nvvVar, niy niyVar, int i) {
        this.c = i;
        this.a = niyVar;
        this.b = nvvVar;
    }
}
