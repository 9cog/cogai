package defpackage;
/* compiled from: PG */
/* renamed from: iog  reason: default package */
/* loaded from: classes.dex */
public abstract class iog {
    public static iof i() {
        iof iofVar = new iof();
        iofVar.b(0);
        iofVar.c(0L);
        iofVar.e(0);
        iofVar.g(0);
        iofVar.f(0L);
        return iofVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract long d();

    public abstract long e();

    public abstract ily f();

    public abstract inc g();

    public abstract String h();

    public String toString() {
        kzh kzhVar = new kzh("");
        kzhVar.d();
        kzhVar.b("name", f());
        kzhVar.b("state", ina.l(b()));
        kzhVar.f("size", e());
        kzhVar.e("priority", a());
        kzhVar.b("last access", ina.e(d()));
        kzhVar.b("source", h());
        kzhVar.e("validation failure", c());
        return kzhVar.toString();
    }
}
