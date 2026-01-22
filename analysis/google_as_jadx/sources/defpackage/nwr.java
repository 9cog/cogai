package defpackage;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nwr  reason: default package */
/* loaded from: classes.dex */
public final class nwr implements nxg {
    public final ngm a;
    private final Executor b;
    private final Executor c;
    private final nxf d;
    private nxg e;

    public nwr(Executor executor, Executor executor2, nxf nxfVar, ngm ngmVar) {
        this.b = executor;
        this.c = executor2;
        this.d = nxfVar;
        this.a = ngmVar;
    }

    @Override // defpackage.nxg
    public final void a(nkf nkfVar) {
        int i = obq.a;
        if (!nkfVar.h()) {
            Throwable th = nkfVar.p;
            if (th == null) {
                nkf f = nkf.c.f("RPC cancelled");
                niu niuVar = nhs.a;
                th = new nki(f, null, false);
            }
            this.c.execute(new nwm(this.a, th));
        }
        this.b.execute(new nwn(this, nkfVar));
    }

    @Override // defpackage.nxg
    public final void b() {
        int i = obq.a;
        this.b.execute(new nwo(this));
    }

    public final nxg c() {
        nxg nxgVar = this.e;
        if (nxgVar != null) {
            return nxgVar;
        }
        throw new IllegalStateException("listener unset");
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        int i = obq.a;
        this.b.execute(new nwp(this, nxtVar));
    }

    @Override // defpackage.nxu
    public final void e() {
        int i = obq.a;
        this.b.execute(new nwq(this));
    }

    public final void f(Throwable th) {
        this.d.e(nkf.d.f("Application error processing RPC").e(th), new niy());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(nxg nxgVar) {
        boolean z;
        a.x(nxgVar, "listener must not be null");
        if (this.e == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Listener already set");
        this.e = nxgVar;
    }
}
