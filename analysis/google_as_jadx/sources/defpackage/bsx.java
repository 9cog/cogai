package defpackage;
/* compiled from: PG */
/* renamed from: bsx  reason: default package */
/* loaded from: classes.dex */
public final class bsx {
    public static final lph a = fkz.a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final float i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    private final int q;
    private final int r;

    public bsx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bsx) {
            bsx bsxVar = (bsx) obj;
            if (this.b == bsxVar.b && this.q == bsxVar.q && this.c == bsxVar.c && this.d == bsxVar.d && this.e == bsxVar.e && this.f == bsxVar.f && this.g == bsxVar.g && this.h == bsxVar.h) {
                if (Float.floatToIntBits(this.i) == Float.floatToIntBits(bsxVar.i) && this.j == bsxVar.j && this.k == bsxVar.k && this.l == bsxVar.l && this.m == bsxVar.m && this.n == bsxVar.n && this.o == bsxVar.o && this.r == bsxVar.r && this.p == bsxVar.p) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 1237;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i5 = this.b;
        int i6 = this.q;
        int i7 = this.c;
        int i8 = this.e;
        if (true != this.f) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i9 = ((i ^ ((((((i5 ^ 1000003) * 1000003) ^ i6) * 1000003) ^ i7) * 1000003)) * 1000003) ^ i8;
        if (true != this.g) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i10 = ((((i9 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true == this.h) {
            i4 = 1231;
        }
        return this.p ^ ((((((((((((((((((i10 ^ i4) * 1000003) ^ Float.floatToIntBits(this.i)) * 1000003) ^ this.j) * 1000003) ^ this.k) * 1000003) ^ this.l) * 1000003) ^ this.m) * 1000003) ^ this.n) * 1000003) ^ this.o) * 1000003) ^ this.r) * 1000003);
    }

    public final String toString() {
        return "AttentionConfig{numFrames=" + this.b + ", facePoseNumFrames=" + this.q + ", captureIntervalMillis=" + this.c + ", attentionEnabled=" + this.d + ", sensorsOnlyBudgetMillis=" + this.e + ", proximitySensorEnabled=" + this.f + ", accelSensorEnabled=" + this.g + ", accelSensorCollectionEnabled=" + this.h + ", accelSensorThresholdMss=" + this.i + ", accelSensorMaxExtensionMillis=" + this.j + ", marginHorizontalPx=" + this.k + ", marginVerticalPx=" + this.l + ", minNumberOfFramesRequiredForSingleCheck=" + this.m + ", minDelayBetweenRequestsMillis=" + this.n + ", maxRequestDurationMillis=" + this.o + ", maxFacePoseRequestDurationMillis=" + this.r + ", maxYawAllowedDegrees=" + this.p + "}";
    }

    public bsx(int i, int i2, int i3, boolean z, int i4, boolean z2, boolean z3, boolean z4, float f, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.b = i;
        this.q = i2;
        this.c = i3;
        this.d = z;
        this.e = i4;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = f;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = i8;
        this.n = i9;
        this.o = i10;
        this.r = i11;
        this.p = i12;
    }
}
