package defpackage;
/* compiled from: PG */
/* renamed from: aqf  reason: default package */
/* loaded from: classes.dex */
public final class aqf {
    private final long a;
    private final long b;

    public aqf(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ogo.i(getClass(), obj.getClass())) {
            aqf aqfVar = (aqf) obj;
            if (aqfVar.a == this.a && aqfVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (a.l(this.a) * 31) + a.l(this.b);
    }

    public final String toString() {
        return "PeriodicityInfo{repeatIntervalMillis=" + this.a + ", flexIntervalMillis=" + this.b + '}';
    }
}
