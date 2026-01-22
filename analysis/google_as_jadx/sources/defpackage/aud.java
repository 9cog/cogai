package defpackage;
/* compiled from: PG */
/* renamed from: aud  reason: default package */
/* loaded from: classes.dex */
public final class aud {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public aud(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aud)) {
            return false;
        }
        aud audVar = (aud) obj;
        if (this.a == audVar.a && this.b == audVar.b && this.c == audVar.c && this.d == audVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int g = a.g(this.a);
        boolean z = this.d;
        return (((((g * 31) + a.g(this.b)) * 31) + a.g(this.c)) * 31) + a.g(z);
    }

    public final String toString() {
        return "NetworkState(isConnected=" + this.a + ", isValidated=" + this.b + ", isMetered=" + this.c + ", isNotRoaming=" + this.d + ')';
    }
}
