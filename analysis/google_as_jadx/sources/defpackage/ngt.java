package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: ngt  reason: default package */
/* loaded from: classes.dex */
public class ngt {
    static final Logger c = Logger.getLogger(ngt.class.getName());
    public static final ngt d = new ngt();
    final ngm e;
    public final njq f;
    public final int g;

    private ngt() {
        this.e = null;
        this.f = null;
        this.g = 0;
        e(0);
    }

    private static void e(int i) {
        if (i == 1000) {
            c.logp(Level.SEVERE, "io.grpc.Context", "validateGeneration", "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public static ngt k() {
        ngt a = ngr.a.a();
        if (a == null) {
            return d;
        }
        return a;
    }

    public ngt a() {
        ngt b = ngr.a.b(this);
        if (b == null) {
            return d;
        }
        return b;
    }

    public ngu b() {
        ngm ngmVar = this.e;
        if (ngmVar == null) {
            return null;
        }
        return ngmVar.a;
    }

    public Throwable c() {
        ngm ngmVar = this.e;
        if (ngmVar == null) {
            return null;
        }
        return ngmVar.c();
    }

    public void d(ngn ngnVar, Executor executor) {
        a.x(executor, "executor");
        ngm ngmVar = this.e;
        if (ngmVar == null) {
            return;
        }
        ngmVar.e(new ngp(executor, ngnVar, this));
    }

    public void f(ngt ngtVar) {
        a.x(ngtVar, "toAttach");
        ngr.a.c(this, ngtVar);
    }

    public void g(ngn ngnVar) {
        ngm ngmVar = this.e;
        if (ngmVar == null) {
            return;
        }
        ngmVar.h(ngnVar, this);
    }

    public boolean i() {
        ngm ngmVar = this.e;
        if (ngmVar == null) {
            return false;
        }
        return ngmVar.i();
    }

    public ngt(ngt ngtVar, njq njqVar) {
        this.e = ngtVar instanceof ngm ? (ngm) ngtVar : ngtVar.e;
        this.f = njqVar;
        int i = ngtVar.g + 1;
        this.g = i;
        e(i);
    }

    public ngt(njq njqVar, int i) {
        this.e = null;
        this.f = njqVar;
        this.g = i;
        e(i);
    }
}
