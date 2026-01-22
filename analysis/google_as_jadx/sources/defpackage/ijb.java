package defpackage;
/* compiled from: PG */
/* renamed from: ijb  reason: default package */
/* loaded from: classes.dex */
public final class ijb {
    public final long a;
    private final int b;

    public ijb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ijb) {
            ijb ijbVar = (ijb) obj;
            if (this.b == ijbVar.b && this.a == ijbVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return ((this.b ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "FetchStateWithSize{fetchState=" + this.b + ", size=" + this.a + "}";
    }

    public ijb(int i, long j) {
        this.b = i;
        this.a = j;
    }
}
