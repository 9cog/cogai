package defpackage;
/* compiled from: PG */
/* renamed from: egu  reason: default package */
/* loaded from: classes.dex */
public final class egu {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final long e;
    public final int f;
    private final long g;
    private final int h;

    public egu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof egu) {
            egu eguVar = (egu) obj;
            if (this.a == eguVar.a && this.b == eguVar.b && this.g == eguVar.g && this.h == eguVar.h && this.c == eguVar.c && this.d == eguVar.d && this.e == eguVar.e && this.f == eguVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.b) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i4 = i ^ 1000003;
        long j = this.g;
        int i5 = this.h;
        if (true == this.c) {
            i3 = 1231;
        }
        long j2 = this.d;
        long j3 = this.e;
        return this.f ^ (((((((((((((i4 * 1000003) ^ i2) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ i5) * 1000003) ^ i3) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        return "InternalStatsLogConfig{enabled=" + this.a + ", activeUsersLoggerEnabled=" + this.b + ", activeUsersLoggingTimeoutSeconds=" + this.g + ", activeUsersLoggingMaxDelayHours=" + this.h + ", activeUsersLoggerNonPersistent=" + this.c + ", activeUsersLoggerNonPersistentInitialDelay=" + this.d + ", activeUsersLoggerNonPersistentPeriod=" + this.e + ", activeUsersLoggerRescheduleLimit=" + this.f + "}";
    }

    public egu(boolean z, boolean z2, long j, int i, boolean z3, long j2, long j3, int i2) {
        this.a = z;
        this.b = z2;
        this.g = j;
        this.h = i;
        this.c = z3;
        this.d = j2;
        this.e = j3;
        this.f = i2;
    }
}
