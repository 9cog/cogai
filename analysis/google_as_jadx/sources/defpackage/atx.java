package defpackage;
/* compiled from: PG */
/* renamed from: atx  reason: default package */
/* loaded from: classes.dex */
public final class atx extends wn {
    public final int a;

    public atx(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof atx) && this.a == ((atx) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "ConstraintsNotMet(reason=" + this.a + ')';
    }
}
