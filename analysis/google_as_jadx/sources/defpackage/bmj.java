package defpackage;
/* compiled from: PG */
/* renamed from: bmj  reason: default package */
/* loaded from: classes.dex */
public final class bmj {
    public final String a;
    public final long b;
    public final long c;
    public final long d;
    private final long e;

    public bmj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bmj) {
            bmj bmjVar = (bmj) obj;
            if (this.a.equals(bmjVar.a) && this.e == bmjVar.e && this.b == bmjVar.b && this.c == bmjVar.c && this.d == bmjVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.d;
        long j2 = j ^ (j >>> 32);
        long j3 = this.c;
        long j4 = j3 ^ (j3 >>> 32);
        long j5 = this.b;
        long j6 = j5 ^ (j5 >>> 32);
        long j7 = this.e;
        return ((((((((int) (j7 ^ (j7 >>> 32))) ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ ((int) j6)) * 1000003) ^ ((int) j4)) * 1000003) ^ ((int) j2);
    }

    public final String toString() {
        return "UsageStats{packageName=" + this.a + ", beginTimeStamp=" + this.e + ", endTimeStamp=" + this.b + ", lastTimeUsed=" + this.c + ", totalTimeInForeground=" + this.d + "}";
    }

    public bmj(String str, long j, long j2, long j3, long j4) {
        this.a = str;
        this.e = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }
}
