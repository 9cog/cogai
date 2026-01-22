package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kas  reason: default package */
/* loaded from: classes.dex */
public final class kas {
    public final String a;
    public final kat b;
    public final kvd c;
    private final man f;
    private final kvd h = new kvd(new kaq(this), lzj.a);
    public final Object d = new Object();
    public List e = new ArrayList();
    private final lzt g = new lzt();

    public kas(kat katVar, man manVar) {
        this.b = katVar;
        this.f = manVar;
        this.a = katVar.e();
        this.c = new kvd(katVar.a(), lzj.a);
        c(new kao(this, 0));
    }

    public final man a() {
        man manVar;
        kzz.b(kxr.a);
        if (this.h.d.isDone()) {
            manVar = this.b.h();
        } else {
            kwc p = kjt.p("Get ".concat(String.valueOf(this.a)), kxa.a);
            try {
                man h = lys.h(this.h.c(), kwy.c(new kao(this, 2)), lzj.a);
                p.a(h);
                p.close();
                manVar = h;
            } catch (Throwable th) {
                try {
                    p.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        mgb.J(this.f);
        return mgb.J(manVar);
    }

    public final man b(kza kzaVar, final Executor executor) {
        final lzc c = kwy.c(new kao(kzaVar, 1));
        kzz.b(kxr.a);
        kwc p = kjt.p("Update ".concat(String.valueOf(this.a)), kxa.a);
        try {
            final man c2 = this.h.c();
            this.g.a(new lzb() { // from class: kam
                @Override // defpackage.lzb
                public final man a() {
                    return man.this;
                }
            }, lzj.a);
            man a = this.g.a(kwy.b(new lzb() { // from class: kan
                @Override // defpackage.lzb
                public final man a() {
                    return lys.h(c2, kwy.c(new kar(kas.this, c, executor, 1)), lzj.a);
                }
            }), lzj.a);
            hgz.at(a);
            if (!c2.isDone()) {
                if (a.isDone()) {
                    mgb.R(a, c2);
                } else {
                    mad madVar = new mad(a, c2);
                    a.c(madVar, lzj.a);
                    c2.c(madVar, lzj.a);
                }
            }
            mgb.J(this.f);
            man z = hfc.z(a);
            p.a(z);
            p.close();
            return z;
        } catch (Throwable th) {
            try {
                p.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void c(lzc lzcVar) {
        synchronized (this.d) {
            this.e.add(lzcVar);
        }
    }
}
