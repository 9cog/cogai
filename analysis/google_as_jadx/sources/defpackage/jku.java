package defpackage;
/* compiled from: PG */
/* renamed from: jku  reason: default package */
/* loaded from: classes.dex */
public final class jku {
    public final String a;

    public jku() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jku) {
            return this.a.equals(((jku) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ReadOnlyParams{filepath=" + this.a + "}";
    }

    public jku(String str) {
        if (str == null) {
            throw new NullPointerException("Null filepath");
        }
        this.a = str;
    }
}
