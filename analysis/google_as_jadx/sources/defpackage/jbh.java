package defpackage;
/* compiled from: PG */
/* renamed from: jbh  reason: default package */
/* loaded from: classes.dex */
public final class jbh {
    private final String a;

    public jbh(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jbh) && ogo.i(this.a, ((jbh) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
