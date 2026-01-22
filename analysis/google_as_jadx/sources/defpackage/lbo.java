package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: lbo  reason: default package */
/* loaded from: classes.dex */
public final class lbo implements lcd {
    volatile lcd a;
    final mbc b;
    final kzz c;

    public lbo() {
        this(lco.b);
    }

    @Override // defpackage.lcd
    public final int a() {
        return this.a.a();
    }

    @Override // defpackage.lcd
    public final lcp c() {
        return null;
    }

    @Override // defpackage.lcd
    public final Object d() {
        return a.i(this.b);
    }

    @Override // defpackage.lcd
    public final void e(Object obj) {
        if (obj != null) {
            h(obj);
        } else {
            this.a = lco.b;
        }
    }

    @Override // defpackage.lcd
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.lcd
    public final boolean g() {
        return true;
    }

    @Override // defpackage.lcd
    public final Object get() {
        return this.a.get();
    }

    public final boolean h(Object obj) {
        return this.b.d(obj);
    }

    public final boolean i(Throwable th) {
        return this.b.n(th);
    }

    public final void j() {
        this.c.a(TimeUnit.NANOSECONDS);
    }

    public final man k(Object obj, pac pacVar) {
        man H;
        try {
            this.c.d();
            if (this.a.get() == null) {
                Object c = pacVar.c();
                if (h(c)) {
                    return this.b;
                }
                return mgb.I(c);
            }
            hgz.at(obj);
            return lys.g(mgb.I(pacVar.c()), new kza() { // from class: lbn
                @Override // defpackage.kza
                public final Object a(Object obj2) {
                    lbo.this.h(obj2);
                    return obj2;
                }
            }, lzj.a);
        } catch (Throwable th) {
            if (i(th)) {
                H = this.b;
            } else {
                H = mgb.H(th);
            }
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return H;
        }
    }

    public lbo(lcd lcdVar) {
        this.b = new mbc();
        this.c = new kzz();
        this.a = lcdVar;
    }

    @Override // defpackage.lcd
    public final lcd b(ReferenceQueue referenceQueue, Object obj, lcp lcpVar) {
        return this;
    }
}
