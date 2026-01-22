package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqb  reason: default package */
/* loaded from: classes.dex */
public final class nqb extends nqi {
    public final nid a;
    final /* synthetic */ nqc b;
    private final ngt g = ngt.k();
    private final ngc[] h;

    public nqb(nqc nqcVar, nid nidVar, ngc[] ngcVarArr) {
        this.b = nqcVar;
        this.a = nidVar;
        this.h = ngcVarArr;
    }

    @Override // defpackage.nqi, defpackage.npb
    public final void b(nrp nrpVar) {
        if (this.a.a.f()) {
            nrpVar.a("wait_for_ready");
        }
        super.b(nrpVar);
    }

    @Override // defpackage.nqi, defpackage.npb
    public final void c(nkf nkfVar) {
        super.c(nkfVar);
        synchronized (this.b.a) {
            nqc nqcVar = this.b;
            if (nqcVar.e != null) {
                boolean remove = nqcVar.g.remove(this);
                if (!this.b.e() && remove) {
                    nqc nqcVar2 = this.b;
                    nqcVar2.b.b(nqcVar2.d);
                    if (this.b.h.b != null) {
                        nqc nqcVar3 = this.b;
                        nqcVar3.b.b(nqcVar3.e);
                        this.b.e = null;
                    }
                }
            }
        }
        this.b.b.a();
    }

    public final Runnable p(npe npeVar) {
        ngt a = this.g.a();
        try {
            nid nidVar = this.a;
            npb b = npeVar.b(nidVar.c, nidVar.b, nidVar.a, this.h);
            synchronized (this) {
                if (this.e == null) {
                    a.x(b, "stream");
                    super.t(b);
                    npd npdVar = this.d;
                    if (npdVar == null) {
                        this.f = null;
                        this.c = true;
                    }
                    if (npdVar != null) {
                        super.s(npdVar);
                        return new nqf(this, 0);
                    }
                }
            }
            return null;
        } finally {
            this.g.f(a);
        }
    }

    @Override // defpackage.nqi
    protected final void q() {
        int i = 0;
        while (true) {
            ngc[] ngcVarArr = this.h;
            if (i < ngcVarArr.length) {
                ngc ngcVar = ngcVarArr[i];
                i++;
            } else {
                return;
            }
        }
    }
}
