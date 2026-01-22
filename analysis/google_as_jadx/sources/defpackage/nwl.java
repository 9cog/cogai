package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nwl  reason: default package */
/* loaded from: classes.dex */
public final class nwl extends njv {
    private static final Logger j = Logger.getLogger(nwl.class.getName());
    public final nxf a;
    public final njc b;
    public final ngm c;
    public final byte[] d;
    public final ngx e;
    public volatile boolean f;
    public boolean g;
    public boolean h;
    public ngf i;
    private final noq k;
    private boolean l;

    public nwl(nxf nxfVar, njc njcVar, niy niyVar, ngm ngmVar, ngx ngxVar, noq noqVar) {
        this.a = nxfVar;
        this.b = njcVar;
        this.c = ngmVar;
        this.d = (byte[]) niyVar.b(nrh.d);
        this.e = ngxVar;
        this.k = noqVar;
        noqVar.b();
    }

    private final void d(Throwable th) {
        nkf f;
        j.logp(Level.WARNING, "io.grpc.internal.ServerCallImpl", "handleInternalError", "Cancelling the stream because of internal error", th);
        if (th instanceof nki) {
            f = ((nki) th).a;
        } else {
            f = nkf.j.e(th).f("Internal error so cancelling stream.");
        }
        this.a.c(f);
        this.k.a(false);
    }

    @Override // defpackage.njv
    public final void a(nkf nkfVar, niy niyVar) {
        int i = obq.a;
        hgz.an(!this.h, "call already closed");
        try {
            this.h = true;
            if (nkfVar.h() && this.b.a.b() && !this.l) {
                d(new nki(nkf.j.f("Completed without a response")));
            } else {
                this.a.e(nkfVar, niyVar);
            }
        } finally {
            this.k.a(nkfVar.h());
        }
    }

    public final void b(Object obj) {
        hgz.an(this.g, "sendHeaders has not been called");
        hgz.an(!this.h, "call is closed");
        njc njcVar = this.b;
        if (njcVar.a.b() && this.l) {
            d(new nki(nkf.j.f("Too many responses")));
            return;
        }
        this.l = true;
        try {
            this.a.n(njcVar.e.a(obj));
            if (!this.b.a.b()) {
                this.a.d();
            }
        } catch (Error e) {
            a(nkf.c.f("Server sendMessage() failed with Error"), new niy());
            throw e;
        } catch (RuntimeException e2) {
            d(e2);
        }
    }
}
