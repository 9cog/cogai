package defpackage;

import java.util.ArrayList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nwt  reason: default package */
/* loaded from: classes.dex */
final class nwt implements nxe {
    final /* synthetic */ nxa a;

    public nwt(nxa nxaVar) {
        this.a = nxaVar;
    }

    @Override // defpackage.nxe
    public final nxi a(nxh nxhVar) {
        synchronized (this.a.k) {
            this.a.m.add(nxhVar);
        }
        nwz nwzVar = new nwz(this.a, nxhVar);
        long j = nwzVar.c.h;
        if (j != Long.MAX_VALUE) {
            nwzVar.b = nwzVar.a.r().schedule(new nwy(nwzVar), j, TimeUnit.MILLISECONDS);
        } else {
            nwzVar.b = new FutureTask(new nwu(), null);
        }
        nxa nxaVar = nwzVar.c;
        nhl.b((nhk) nxaVar.p.g.get(Long.valueOf(nhl.a(nxaVar))), nwzVar.a);
        return nwzVar;
    }

    @Override // defpackage.nxe
    public final void c() {
        synchronized (this.a.k) {
            nxa nxaVar = this.a;
            if (nxaVar.j) {
                return;
            }
            ArrayList arrayList = new ArrayList(nxaVar.m);
            nxa nxaVar2 = this.a;
            nkf nkfVar = nxaVar2.i;
            nxaVar2.j = true;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                nxh nxhVar = (nxh) arrayList.get(i);
                if (nkfVar == null) {
                    nxhVar.f();
                } else {
                    nxhVar.p(nkfVar);
                }
            }
            synchronized (this.a.k) {
                nxa nxaVar3 = this.a;
                nxaVar3.l = true;
                nxaVar3.b();
            }
        }
    }
}
