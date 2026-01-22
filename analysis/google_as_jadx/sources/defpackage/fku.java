package defpackage;
/* compiled from: PG */
/* renamed from: fku  reason: default package */
/* loaded from: classes.dex */
public final class fku {
    public final boolean a;

    public fku(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fku) && this.a == ((fku) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a.g(this.a);
    }

    public final String toString() {
        return "LegibilityConfig(enableLegibility=" + this.a + ")";
    }
}
