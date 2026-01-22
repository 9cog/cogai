package defpackage;
/* compiled from: PG */
/* renamed from: hsk  reason: default package */
/* loaded from: classes.dex */
public final class hsk {
    public static final hsk a = new hsk(0, 0, 0);
    public final long b;
    public final long c;
    public final long d;

    public hsk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsk) {
            hsk hskVar = (hsk) obj;
            if (this.b == hskVar.b && this.c == hskVar.c && this.d == hskVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.d;
        long j2 = this.b;
        long j3 = this.c;
        return ((int) (j ^ (j >>> 32))) ^ ((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        return "SchedStat{cpuTimeNs=" + this.b + ", runDelayNs=" + this.c + ", runCount=" + this.d + "}";
    }

    public hsk(long j, long j2, long j3) {
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
