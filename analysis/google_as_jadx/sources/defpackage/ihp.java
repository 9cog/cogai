package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: ihp  reason: default package */
/* loaded from: classes.dex */
public final class ihp {
    private final String a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final man c;
    private final Executor d;
    private volatile man e;
    private volatile man f;

    public ihp(String str, Executor executor) {
        this.a = str;
        this.d = executor;
        man H = mgb.H(new IllegalStateException(String.valueOf(str).concat(" is not initialized")));
        this.c = H;
        this.f = H;
    }

    public static ihp a(Class cls) {
        return new ihp(cls.getSimpleName(), lzj.a);
    }

    public final synchronized man b(lab labVar) {
        if (this.f.isDone() && !hfc.x(this.f)) {
            final man manVar = (man) labVar.a();
            this.e = manVar;
            this.f = lys.g(this.e, new kza() { // from class: iho
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    ihp.this.e(manVar);
                    return obj;
                }
            }, this.d);
        }
        return this.f;
    }

    public final void c() {
        hgz.aq(f(), "%s is not initialized", this.a);
    }

    public final synchronized void d() {
        this.b.set(false);
        this.f = this.c;
        this.e = null;
    }

    public final synchronized void e(man manVar) {
        if (manVar == this.e) {
            this.b.set(true);
        }
    }

    public final boolean f() {
        return this.b.get();
    }
}
