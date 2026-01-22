package defpackage;
/* compiled from: PG */
/* renamed from: ipx  reason: default package */
/* loaded from: classes.dex */
public abstract class ipx {
    public static ipw g() {
        ipw ipwVar = new ipw();
        ipwVar.e(0L);
        ipwVar.b(0);
        ipwVar.d(1);
        ipwVar.a = ikz.a;
        return ipwVar;
    }

    public abstract int a();

    public abstract int b();

    public abstract long c();

    public abstract ikz d();

    public abstract ily e();

    public int f() {
        throw null;
    }

    public String toString() {
        String obj = e().toString();
        long c = c();
        return "{" + obj + ": " + c + " bytes}";
    }
}
