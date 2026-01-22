package defpackage;
/* compiled from: PG */
/* renamed from: bla  reason: default package */
/* loaded from: classes.dex */
public final class bla {
    public final String a;
    public final double b;
    public final long c;

    public bla(String str, double d, long j) {
        ogo.e(str, "appKey");
        this.a = str;
        this.b = d;
        this.c = j;
    }

    public static /* synthetic */ bla a(bla blaVar, double d, int i) {
        String str;
        if ((i & 1) != 0) {
            str = blaVar.a;
        } else {
            str = null;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            d = blaVar.b;
        }
        long j = blaVar.c;
        ogo.e(str2, "appKey");
        return new bla(str2, d, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bla)) {
            return false;
        }
        bla blaVar = (bla) obj;
        if (ogo.i(this.a, blaVar.a) && Double.compare(this.b, blaVar.b) == 0 && this.c == blaVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.b);
        return (((this.a.hashCode() * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + a.l(this.c);
    }

    public final String toString() {
        return "ActionInvocation(appKey=" + this.a + ", frequencyScore=" + this.b + ", lastInvokeTimeInMillis=" + this.c + ")";
    }
}
