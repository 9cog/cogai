package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ioo  reason: default package */
/* loaded from: classes.dex */
public abstract class ioo {
    private static final long a = TimeUnit.DAYS.toMillis(1);

    public static ion n() {
        ion ionVar = new ion();
        int i = lgq.d;
        ionVar.l(lmc.a);
        ionVar.d(0);
        ionVar.j(System.currentTimeMillis());
        ionVar.h(true);
        ionVar.f(false);
        ionVar.g(false);
        ionVar.e(false);
        ionVar.k(a);
        ionVar.i(2);
        return ionVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract long d();

    public abstract inc e();

    public abstract lgq f();

    public abstract String g();

    public abstract String h();

    public abstract boolean i();

    public abstract boolean j();

    public abstract boolean k();

    public abstract boolean l();

    public String m() {
        throw null;
    }

    public String toString() {
        String e;
        kzh kzhVar = new kzh("");
        kzhVar.d();
        kzhVar.b("id", h());
        kzhVar.b("params", m());
        kzhVar.b("urls", f());
        kzhVar.e("prio", a());
        if (d() == 0) {
            e = "never";
        } else {
            e = ina.e(c() + d());
        }
        kzhVar.b("ttl", e);
        return kzhVar.toString();
    }
}
