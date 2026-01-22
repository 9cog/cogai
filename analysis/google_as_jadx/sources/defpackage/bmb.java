package defpackage;
/* compiled from: PG */
/* renamed from: bmb  reason: default package */
/* loaded from: classes.dex */
public final class bmb {
    public final String a;
    public final long b;
    public final double c;
    public final double d;

    public bmb(String str, long j, double d, double d2) {
        ogo.e(str, "packageName");
        this.a = str;
        this.b = j;
        this.c = d;
        this.d = d2;
    }

    public static /* synthetic */ bmb a(bmb bmbVar, long j, double d, double d2, int i) {
        String str;
        if ((i & 1) != 0) {
            str = bmbVar.a;
        } else {
            str = null;
        }
        if ((i & 2) != 0) {
            j = bmbVar.b;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            d = bmbVar.c;
        }
        double d3 = d;
        if ((i & 8) != 0) {
            d2 = bmbVar.d;
        }
        ogo.e(str, "packageName");
        return new bmb(str, j2, d3, d2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bmb)) {
            return false;
        }
        bmb bmbVar = (bmb) obj;
        if (ogo.i(this.a, bmbVar.a) && this.b == bmbVar.b && Double.compare(this.c, bmbVar.c) == 0 && Double.compare(this.d, bmbVar.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + a.l(this.b)) * 31) + wq.m(this.c)) * 31) + wq.m(this.d);
    }

    public final String toString() {
        return "AppUsageProfile(packageName=" + this.a + ", lastTimeUsed=" + this.b + ", foregroundTimeScore=" + this.c + ", launchFrequencyScore=" + this.d + ")";
    }

    public /* synthetic */ bmb(String str) {
        this(str, 0L, 0.0d, 0.0d);
    }
}
