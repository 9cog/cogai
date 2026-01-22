package defpackage;
/* compiled from: PG */
/* renamed from: jac  reason: default package */
/* loaded from: classes.dex */
public final class jac {
    private final String a;

    public jac(String str) {
        ogo.e(str, "name");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jac) && ogo.i(this.a, ((jac) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Name(name=" + this.a + ")";
    }
}
