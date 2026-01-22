package defpackage;

import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nwk  reason: default package */
/* loaded from: classes.dex */
public final class nwk implements nxg {
    public final nwl a;
    private final ngm b;
    private final nxl c;

    public nwk(nwl nwlVar, nxl nxlVar, ngm ngmVar) {
        this.a = nwlVar;
        this.c = nxlVar;
        this.b = ngmVar;
        ngmVar.d(new nwj(this), lzj.a);
    }

    @Override // defpackage.nxg
    public final void a(nkf nkfVar) {
        int i = obq.a;
        nki nkiVar = null;
        try {
            if (!nkfVar.h()) {
                this.a.f = true;
                this.c.b();
                nkf f = nkf.c.f("RPC cancelled");
                niu niuVar = nhs.a;
                nkiVar = new nki(f, null, false);
            } else {
                this.c.c();
            }
        } finally {
            this.b.j(null);
        }
    }

    @Override // defpackage.nxg
    public final void b() {
        int i = obq.a;
        if (this.a.f) {
            return;
        }
        this.c.d();
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        int i = obq.a;
        if (this.a.f) {
            nrh.f(nxtVar);
            return;
        }
        while (true) {
            try {
                InputStream g = nxtVar.g();
                if (g != null) {
                    this.c.e(this.a.b.d.b(g));
                    g.close();
                } else {
                    return;
                }
            } catch (Throwable th) {
                nrh.f(nxtVar);
                lag.b(th);
                throw new RuntimeException(th);
            }
        }
    }

    @Override // defpackage.nxu
    public final void e() {
        int i = obq.a;
        if (this.a.f) {
            return;
        }
        this.c.f();
    }
}
