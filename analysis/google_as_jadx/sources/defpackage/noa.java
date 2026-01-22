package defpackage;
/* compiled from: PG */
/* renamed from: noa  reason: default package */
/* loaded from: classes.dex */
public abstract class noa implements ntu {
    public final Object a = new Object();
    public final nxx b;
    public final ntx c;
    public int d;
    public boolean e;
    public boolean f;
    public final int g;
    public final nxr h;
    public npd i;
    public ngx j;
    public boolean k;
    public Runnable l;
    public volatile boolean m;
    public boolean n;
    public boolean o;
    public ntx p;
    private boolean q;

    /* JADX INFO: Access modifiers changed from: protected */
    public noa(int i, nxr nxrVar, nxx nxxVar) {
        this.b = nxxVar;
        ntx ntxVar = new ntx(this, ngd.a, i, nxrVar, nxxVar);
        this.c = ntxVar;
        this.p = ntxVar;
        this.g = 32768;
        this.j = ngx.b;
        this.k = false;
        this.h = nxrVar;
    }

    @Override // defpackage.ntu
    public final void a(nxt nxtVar) {
        this.i.d(nxtVar);
    }

    public final void b() {
        boolean c;
        synchronized (this.a) {
            c = c();
        }
        if (c) {
            this.i.e();
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.e && this.d < this.g && !this.f) {
                z = true;
            }
        }
        return z;
    }

    public final void d(nkf nkfVar, npc npcVar, niy niyVar) {
        if (!this.q) {
            this.q = true;
            this.h.c();
            nxx nxxVar = this.b;
            if (nkfVar.h()) {
                nxxVar.c++;
            } else {
                nxxVar.d++;
            }
            this.i.a(nkfVar, npcVar, niyVar);
        }
    }

    @Override // defpackage.ntu
    public void e(boolean z) {
        throw null;
    }

    public final void f(nkf nkfVar, boolean z, niy niyVar) {
        g(nkfVar, npc.PROCESSED, z, niyVar);
    }

    public final void g(nkf nkfVar, npc npcVar, boolean z, niy niyVar) {
        a.x(nkfVar, "status");
        a.x(niyVar, "trailers");
        if (this.n) {
            if (z) {
                z = true;
            } else {
                return;
            }
        }
        this.n = true;
        this.o = nkfVar.h();
        synchronized (this.a) {
            this.f = true;
        }
        if (this.k) {
            this.l = null;
            d(nkfVar, npcVar, niyVar);
            return;
        }
        this.l = new nnw(this, nkfVar, npcVar, niyVar);
        if (z) {
            this.p.close();
            return;
        }
        ntx ntxVar = this.p;
        if (ntxVar.b()) {
            return;
        }
        if (ntxVar.c()) {
            ntxVar.close();
        } else {
            ntxVar.f = true;
        }
    }
}
