package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: non  reason: default package */
/* loaded from: classes.dex */
final class non extends nqx {
    private final npn a;
    private final AtomicInteger b = new AtomicInteger(-2147483647);
    private volatile nkf c;

    public non(npn npnVar, String str) {
        this.a = npnVar;
        a.x(str, "authority");
    }

    @Override // defpackage.nqx
    protected final npn a() {
        return this.a;
    }

    @Override // defpackage.nqx, defpackage.npe
    public final npb b(njc njcVar, niy niyVar, nfw nfwVar, ngc[] ngcVarArr) {
        if (this.b.get() >= 0) {
            return new nqs(this.c, ngcVarArr);
        }
        return this.a.b(njcVar, niyVar, nfwVar, ngcVarArr);
    }

    @Override // defpackage.nqx, defpackage.ntt
    public final void o(nkf nkfVar) {
        a.x(nkfVar, "status");
        synchronized (this) {
            if (this.b.get() < 0) {
                this.c = nkfVar;
                this.b.addAndGet(Integer.MAX_VALUE);
                if (this.b.get() != 0) {
                    return;
                }
                super.o(nkfVar);
            }
        }
    }
}
