package defpackage;
/* compiled from: PG */
/* renamed from: dkb  reason: default package */
/* loaded from: classes.dex */
public final class dkb {
    public static final dkb a = new dkb(0);
    public final int b;

    public dkb(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dkb) && this.b == ((dkb) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        String obj = super.toString();
        return "Size: " + this.b + ", " + obj;
    }
}
