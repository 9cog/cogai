package defpackage;
/* compiled from: PG */
/* renamed from: jas  reason: default package */
/* loaded from: classes.dex */
public final class jas {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public jas(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jas)) {
            return false;
        }
        jas jasVar = (jas) obj;
        if (this.a == jasVar.a && this.b == jasVar.b && this.c == jasVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((a.g(this.a) * 31) + a.g(this.b)) * 31) + a.g(this.c);
    }

    public final String toString() {
        return "Flags(failNewConnections=" + this.a + ", emergencyDisable=" + this.b + ", disableChronicleDataRemovalRequestListener=" + this.c + ")";
    }

    public jas() {
        this(false, false, false);
    }
}
