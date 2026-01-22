package defpackage;
/* compiled from: PG */
/* renamed from: inh  reason: default package */
/* loaded from: classes.dex */
public abstract class inh {
    public static final inh c = new ind(ikz.a, 0, 0, 0, 0, 0);

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract ikz f();

    public final boolean g(boolean z) {
        int a = a();
        if (a == 1) {
            return true;
        }
        if (a != 2) {
            return z;
        }
        return false;
    }

    public final boolean h(boolean z) {
        int b = b();
        if (b == 1) {
            return true;
        }
        if (b != 2) {
            return z;
        }
        return false;
    }

    public final boolean i(boolean z) {
        int d = d();
        if (d == 1) {
            return true;
        }
        if (d != 2) {
            return z;
        }
        return false;
    }

    public final boolean j(boolean z) {
        int c2 = c();
        if (c2 == 1) {
            return true;
        }
        if (c2 != 2) {
            return z;
        }
        return false;
    }

    public String toString() {
        String b = ina.b(c(), b(), d(), a());
        String m = ina.m(e());
        String obj = f().toString();
        return "{" + b + ", " + m + ", p " + obj + "}";
    }
}
