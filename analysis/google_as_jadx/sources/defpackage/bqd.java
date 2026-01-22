package defpackage;
/* compiled from: PG */
/* renamed from: bqd  reason: default package */
/* loaded from: classes.dex */
public final class bqd {
    public final bqw a;
    public final boolean b;
    public final long c;
    public final long d;
    public final long e;
    private final bqu f;

    public bqd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqd) {
            bqd bqdVar = (bqd) obj;
            if (this.f.equals(bqdVar.f) && this.a.equals(bqdVar.a) && this.b == bqdVar.b && this.c == bqdVar.c && this.d == bqdVar.d && this.e == bqdVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.f.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.c;
        long j2 = this.d;
        long j3 = this.e;
        return ((int) (j3 ^ (j3 >>> 32))) ^ (((((((hashCode * 1000003) ^ i) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        bqw bqwVar = this.a;
        String obj = this.f.toString();
        String obj2 = bqwVar.toString();
        return "ActivityRecord{taskKey=" + obj + ", state=" + obj2 + ", visible=" + this.b + ", firstVisibleTimestampMillis=" + this.c + ", lastActiveTimestampMillis=" + this.d + ", lastVisibleTimestampMillis=" + this.e + "}";
    }

    public bqd(bqu bquVar, bqw bqwVar, boolean z, long j, long j2, long j3) {
        if (bquVar == null) {
            throw new NullPointerException("Null taskKey");
        }
        this.f = bquVar;
        if (bqwVar != null) {
            this.a = bqwVar;
            this.b = z;
            this.c = j;
            this.d = j2;
            this.e = j3;
            return;
        }
        throw new NullPointerException("Null state");
    }
}
