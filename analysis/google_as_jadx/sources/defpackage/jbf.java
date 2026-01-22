package defpackage;
/* compiled from: PG */
/* renamed from: jbf  reason: default package */
/* loaded from: classes.dex */
public final class jbf {
    public final String a;

    public jbf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jbf) && ogo.i(this.a, ((jbf) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Str(value=" + this.a + ")";
    }

    public jbf(String str) {
        ogo.e(str, "value");
        this.a = str;
    }
}
