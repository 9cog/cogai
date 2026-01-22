package defpackage;

import android.content.Context;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nha  reason: default package */
/* loaded from: classes.dex */
public final class nha extends ngz {
    public final ntm a;
    public final nld b;

    protected nha() {
        throw null;
    }

    public static nha c(nko nkoVar, Context context) {
        return new nha(nkoVar, context, new ogl(null));
    }

    @Override // defpackage.ngz, defpackage.nio
    public final nim a() {
        nud nudVar = this.a.g;
        a.x(nudVar, "offloadExecutorPool");
        this.b.b = nudVar;
        return super.a();
    }

    @Override // defpackage.ngz
    public final nio b() {
        return this.a;
    }

    public final void d(long j, TimeUnit timeUnit) {
        boolean z = true;
        hgz.an(true, "Idle timeouts are not supported when strict lifecycle management is enabled");
        if (j <= 0) {
            z = false;
        }
        hgz.ae(z, "idle timeout is %s, but must be positive", j);
        long days = timeUnit.toDays(j);
        ntm ntmVar = this.a;
        if (days >= 30) {
            ntmVar.p = -1L;
        } else {
            ntmVar.p = Math.max(timeUnit.toMillis(j), ntm.c);
        }
    }

    public final void e(nkv nkvVar) {
        a.x(nkvVar, "inboundParcelablePolicy");
        this.b.g = nkvVar;
    }

    public final void f(nkz nkzVar) {
        this.b.e = nkzVar;
    }

    public final void g(ngg nggVar) {
        this.a.o = nggVar;
    }

    public final void h(ngx ngxVar) {
        this.a.n = ngxVar;
    }

    public nha(nko nkoVar, Context context, ogl oglVar) {
        nld nldVar = new nld();
        hgz.at(context);
        nldVar.a = context;
        nldVar.i = oglVar;
        this.b = nldVar;
        this.a = new ntm(nkoVar, nkoVar.d(), nldVar);
        d(60L, TimeUnit.SECONDS);
    }
}
