package defpackage;
/* compiled from: PG */
/* renamed from: hxw  reason: default package */
/* loaded from: classes.dex */
public final class hxw {
    public final String a;

    public hxw() {
        throw null;
    }

    public static hxw a(String str) {
        int i = ltd.b;
        ltb c = ltc.a.c();
        c.i(str);
        return new hxw(c.n().toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof hxw) && this.a.equals(((hxw) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        a.J(1);
        return this.a.hashCode() ^ (-722379962);
    }

    public final String toString() {
        return this.a;
    }

    public hxw(String str) {
        this.a = str;
    }
}
