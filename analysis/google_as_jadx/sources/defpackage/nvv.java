package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nvv  reason: default package */
/* loaded from: classes.dex */
final class nvv implements npd {
    final nvw a;
    final /* synthetic */ nvy b;

    public nvv(nvy nvyVar, nvw nvwVar) {
        this.b = nvyVar;
        this.a = nvwVar;
    }

    private static final Integer b(niy niyVar) {
        String str = (String) niyVar.b(nvy.b);
        if (str != null) {
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return -1;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x025d  */
    @Override // defpackage.npd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(nkf nkfVar, npc npcVar, niy niyVar) {
        boolean z;
        boolean z2;
        nvy nvyVar;
        boolean z3;
        nvp nvpVar;
        boolean z4;
        synchronized (this.b.l) {
            nvy nvyVar2 = this.b;
            nvs nvsVar = nvyVar2.q;
            nvw nvwVar = this.a;
            z = true;
            nvwVar.b = true;
            if (nvsVar.c.contains(nvwVar)) {
                ArrayList arrayList = new ArrayList(nvsVar.c);
                arrayList.remove(nvwVar);
                nvsVar = new nvs(nvsVar.b, DesugarCollections.unmodifiableCollection(arrayList), nvsVar.d, nvsVar.f, nvsVar.g, nvsVar.a, nvsVar.h, nvsVar.e);
            }
            nvyVar2.q = nvsVar;
            this.b.p.a(nkfVar.n);
        }
        if (this.b.t.decrementAndGet() == Integer.MIN_VALUE) {
            this.b.g.execute(new nvl(this, 2));
            return;
        }
        nvw nvwVar2 = this.a;
        if (nvwVar2.c) {
            this.b.r(nvwVar2);
            if (this.b.q.f == this.a) {
                this.b.v(nkfVar, npcVar, niyVar);
            }
        } else if (npcVar == npc.MISCARRIED && this.b.s.incrementAndGet() > 1000) {
            this.b.r(this.a);
            if (this.b.q.f == this.a) {
                this.b.v(nkf.j.f("Too many transparent retries. Might be a bug in gRPC").e(new nki(nkfVar)), npcVar, niyVar);
            }
        } else {
            if (this.b.q.f == null) {
                if (npcVar != npc.MISCARRIED && (npcVar != npc.REFUSED || !this.b.r.compareAndSet(false, true))) {
                    if (npcVar == npc.DROPPED) {
                        nvy nvyVar3 = this.b;
                        if (nvyVar3.k) {
                            nvyVar3.u();
                        }
                    } else {
                        this.b.r.set(true);
                        nvy nvyVar4 = this.b;
                        if (nvyVar4.k) {
                            Integer b = b(niyVar);
                            boolean contains = this.b.j.c.contains(nkfVar.n);
                            if (this.b.o != null && (contains || (b != null && b.intValue() < 0))) {
                                z4 = !this.b.o.b();
                            } else {
                                z4 = false;
                            }
                            if (contains && !z4 && !nkfVar.h() && b != null && b.intValue() > 0) {
                                b = 0;
                            }
                            if (!contains || z4) {
                                z = false;
                            }
                            if (z) {
                                nvy nvyVar5 = this.b;
                                if (b != null) {
                                    if (b.intValue() < 0) {
                                        nvyVar5.u();
                                    } else {
                                        synchronized (nvyVar5.l) {
                                            nvp nvpVar2 = nvyVar5.x;
                                            if (nvpVar2 != null) {
                                                Future a = nvpVar2.a();
                                                nvp nvpVar3 = new nvp(nvyVar5.l);
                                                nvyVar5.x = nvpVar3;
                                                if (a != null) {
                                                    a.cancel(false);
                                                }
                                                nvpVar3.b(nvyVar5.h.schedule(new nvq(nvyVar5, nvpVar3), b.intValue(), TimeUnit.MILLISECONDS));
                                            }
                                        }
                                    }
                                }
                            }
                            synchronized (this.b.l) {
                                nvy nvyVar6 = this.b;
                                nvs nvsVar2 = nvyVar6.q;
                                nvw nvwVar3 = this.a;
                                ArrayList arrayList2 = new ArrayList(nvsVar2.d);
                                arrayList2.remove(nvwVar3);
                                nvyVar6.q = new nvs(nvsVar2.b, nvsVar2.c, DesugarCollections.unmodifiableCollection(arrayList2), nvsVar2.f, nvsVar2.g, nvsVar2.a, nvsVar2.h, nvsVar2.e);
                                if (z) {
                                    nvy nvyVar7 = this.b;
                                    if (nvyVar7.w(nvyVar7.q) || !this.b.q.d.isEmpty()) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            nvz nvzVar = nvyVar4.i;
                            long j = 0;
                            if (nvzVar != null) {
                                boolean contains2 = nvzVar.f.contains(nkfVar.n);
                                Integer b2 = b(niyVar);
                                if (this.b.o != null && (contains2 || (b2 != null && b2.intValue() < 0))) {
                                    z2 = !this.b.o.b();
                                } else {
                                    z2 = false;
                                }
                                if (this.b.i.a > this.a.d + 1 && !z2) {
                                    if (b2 == null) {
                                        if (contains2) {
                                            double nextDouble = nvyVar.y * nvy.d.nextDouble();
                                            nvy nvyVar8 = this.b;
                                            nvz nvzVar2 = nvyVar8.i;
                                            nvyVar8.y = Math.min((long) (nvyVar8.y * nvzVar2.d), nvzVar2.c);
                                            j = (long) nextDouble;
                                            z3 = true;
                                        }
                                    } else if (b2.intValue() >= 0) {
                                        j = TimeUnit.MILLISECONDS.toNanos(b2.intValue());
                                        nvy nvyVar9 = this.b;
                                        nvyVar9.y = nvyVar9.i.b;
                                        z3 = true;
                                    }
                                    if (z3) {
                                        nvw p = this.b.p(this.a.d + 1, false);
                                        if (p != null) {
                                            synchronized (this.b.l) {
                                                nvy nvyVar10 = this.b;
                                                nvpVar = new nvp(nvyVar10.l);
                                                nvyVar10.w = nvpVar;
                                            }
                                            nvpVar.b(this.b.h.schedule(new nvu(this, nvpVar, p), j, TimeUnit.NANOSECONDS));
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            z3 = false;
                            if (z3) {
                            }
                        }
                    }
                } else {
                    nvw p2 = this.b.p(this.a.d, true);
                    if (p2 != null) {
                        nvy nvyVar11 = this.b;
                        if (nvyVar11.k) {
                            synchronized (nvyVar11.l) {
                                nvy nvyVar12 = this.b;
                                nvs nvsVar3 = nvyVar12.q;
                                nvw nvwVar4 = this.a;
                                ArrayList arrayList3 = new ArrayList(nvsVar3.d);
                                arrayList3.remove(nvwVar4);
                                arrayList3.add(p2);
                                nvyVar12.q = new nvs(nvsVar3.b, nvsVar3.c, DesugarCollections.unmodifiableCollection(arrayList3), nvsVar3.f, nvsVar3.g, nvsVar3.a, nvsVar3.h, nvsVar3.e);
                            }
                        }
                        this.b.f.execute(new nvt(this, p2, 3));
                        return;
                    }
                    return;
                }
            }
            this.b.r(this.a);
            if (this.b.q.f == this.a) {
                this.b.v(nkfVar, npcVar, niyVar);
            }
        }
    }

    @Override // defpackage.npd
    public final void c(niy niyVar) {
        int i;
        int i2;
        if (this.a.d > 0) {
            niyVar.d(nvy.a);
            niyVar.f(nvy.a, String.valueOf(this.a.d));
        }
        this.b.r(this.a);
        if (this.b.q.f == this.a) {
            nvx nvxVar = this.b.o;
            if (nvxVar != null) {
                do {
                    i = nvxVar.d.get();
                    i2 = nvxVar.a;
                    if (i == i2) {
                        break;
                    }
                } while (!nvxVar.d.compareAndSet(i, Math.min(nvxVar.c + i, i2)));
            }
            nvy nvyVar = this.b;
            nvyVar.g.execute(new nvt(this, niyVar, 0));
        }
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        boolean z;
        nvs nvsVar = this.b.q;
        if (nvsVar.f != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Headers should be received prior to messages.");
        if (nvsVar.f != this.a) {
            nrh.f(nxtVar);
            return;
        }
        nvy nvyVar = this.b;
        nvyVar.g.execute(new nvt(this, nxtVar, 4));
    }

    @Override // defpackage.nxu
    public final void e() {
        if (!this.b.o()) {
            return;
        }
        nvy nvyVar = this.b;
        nvyVar.g.execute(new nvl(this, 3));
    }
}
