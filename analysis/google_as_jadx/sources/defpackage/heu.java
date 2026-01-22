package defpackage;
/* compiled from: PG */
/* renamed from: heu  reason: default package */
/* loaded from: classes.dex */
public final class heu {
    public final int a;

    public heu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof heu) && this.a == ((heu) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a ^ 1000003;
    }

    public final String toString() {
        return "PcsGrpcConfig{idleTimeoutSeconds=" + this.a + "}";
    }

    public heu(int i) {
        this.a = i;
    }
}
