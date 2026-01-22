package defpackage;
/* compiled from: PG */
/* renamed from: ffx  reason: default package */
/* loaded from: classes.dex */
public final class ffx {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;

    public ffx() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffx)) {
            return false;
        }
        ffx ffxVar = (ffx) obj;
        if (Float.compare(this.a, ffxVar.a) == 0 && Float.compare(this.b, ffxVar.b) == 0 && Float.compare(this.c, ffxVar.c) == 0 && Float.compare(this.d, ffxVar.d) == 0 && Float.compare(this.e, ffxVar.e) == 0 && this.f == ffxVar.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + a.g(this.f);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        boolean z = this.f;
        return "AppUsageStats(recencyScore=" + f + ", weightFreqSum=" + f2 + ", todScore=" + f3 + ", cooccurCount=" + f4 + ", cooccurScore=" + f5 + ", observed=" + z + ")";
    }

    public /* synthetic */ ffx(byte[] bArr) {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = false;
    }
}
