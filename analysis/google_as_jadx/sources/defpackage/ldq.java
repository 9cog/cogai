package defpackage;
/* compiled from: PG */
/* renamed from: ldq  reason: default package */
/* loaded from: classes.dex */
abstract class ldq implements llv {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof llv) {
            return a().equals(((llv) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
