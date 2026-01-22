package defpackage;
/* compiled from: PG */
/* renamed from: ego  reason: default package */
/* loaded from: classes.dex */
public final class ego {
    public final long a;
    public final int b;

    public ego() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ego)) {
            return false;
        }
        ego egoVar = (ego) obj;
        if (this.a == egoVar.a && this.b == egoVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (a.l(this.a) * 31) + this.b;
    }

    public final String toString() {
        return "LocationSettings(minUpdateIntervalSeconds=" + this.a + ", minTravelDistanceMeters=" + this.b + ")";
    }

    public ego(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public /* synthetic */ ego(byte[] bArr) {
        this(21600L, 100000);
    }
}
