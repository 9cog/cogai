package defpackage;
/* compiled from: PG */
/* renamed from: bqe  reason: default package */
/* loaded from: classes.dex */
public final class bqe {
    public final bqu a;
    public final boolean b;
    public final long c;
    public final long d;

    public bqe() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqe) {
            bqe bqeVar = (bqe) obj;
            if (this.a.equals(bqeVar.a) && this.b == bqeVar.b && this.c == bqeVar.c && this.d == bqeVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.c;
        long j2 = this.d;
        return ((int) (j2 ^ (j2 >>> 32))) ^ (((((hashCode * 1000003) ^ i) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "TaskRecord{getTaskKey=" + obj + ", captured=" + this.b + ", getResumeTimestampMillis=" + this.c + ", getPauseTimestampMillis=" + this.d + "}";
    }

    public bqe(bqu bquVar, boolean z, long j, long j2) {
        if (bquVar == null) {
            throw new NullPointerException("Null getTaskKey");
        }
        this.a = bquVar;
        this.b = z;
        this.c = j;
        this.d = j2;
    }
}
