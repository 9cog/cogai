package com.google.android.material.carousel;
/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    final int f7332a;

    /* renamed from: b  reason: collision with root package name */
    float f7333b;

    /* renamed from: c  reason: collision with root package name */
    int f7334c;

    /* renamed from: d  reason: collision with root package name */
    int f7335d;

    /* renamed from: e  reason: collision with root package name */
    float f7336e;

    /* renamed from: f  reason: collision with root package name */
    float f7337f;

    /* renamed from: g  reason: collision with root package name */
    final int f7338g;

    /* renamed from: h  reason: collision with root package name */
    final float f7339h;

    a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f7332a = i10;
        this.f7333b = u0.a.b(f10, f11, f12);
        this.f7334c = i11;
        this.f7336e = f13;
        this.f7335d = i12;
        this.f7337f = f14;
        this.f7338g = i13;
        d(f15, f11, f12, f14);
        this.f7339h = b(f14);
    }

    private float a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    private float b(float f10) {
        if (g()) {
            return Math.abs(f10 - this.f7337f) * this.f7332a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        int i10 = 1;
        a aVar = null;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar2 = new a(i10, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f7339h < aVar.f7339h) {
                        if (aVar2.f7339h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                i12++;
            }
        }
        return aVar;
    }

    private void d(float f10, float f11, float f12, float f13) {
        float f14;
        float f15 = f10 - f();
        int i10 = this.f7334c;
        if (i10 > 0 && f15 > 0.0f) {
            float f16 = this.f7333b;
            this.f7333b = f16 + Math.min(f15 / i10, f12 - f16);
        } else if (i10 > 0 && f15 < 0.0f) {
            float f17 = this.f7333b;
            this.f7333b = f17 + Math.max(f15 / i10, f11 - f17);
        }
        int i11 = this.f7334c;
        float f18 = i11 > 0 ? this.f7333b : 0.0f;
        this.f7333b = f18;
        float a10 = a(f10, i11, f18, this.f7335d, this.f7338g);
        this.f7337f = a10;
        float f19 = (this.f7333b + a10) / 2.0f;
        this.f7336e = f19;
        int i12 = this.f7335d;
        if (i12 <= 0 || a10 == f13) {
            return;
        }
        float f20 = (f13 - a10) * this.f7338g;
        float min = Math.min(Math.abs(f20), f19 * 0.1f * i12);
        if (f20 > 0.0f) {
            this.f7336e -= min / this.f7335d;
            f14 = this.f7337f + (min / this.f7338g);
        } else {
            this.f7336e += min / this.f7335d;
            f14 = this.f7337f - (min / this.f7338g);
        }
        this.f7337f = f14;
    }

    private float f() {
        return (this.f7337f * this.f7338g) + (this.f7336e * this.f7335d) + (this.f7333b * this.f7334c);
    }

    private boolean g() {
        int i10 = this.f7338g;
        if (i10 <= 0 || this.f7334c <= 0 || this.f7335d <= 0) {
            return i10 <= 0 || this.f7334c <= 0 || this.f7337f > this.f7333b;
        }
        float f10 = this.f7337f;
        float f11 = this.f7336e;
        return f10 > f11 && f11 > this.f7333b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f7334c + this.f7335d + this.f7338g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f7332a + ", smallCount=" + this.f7334c + ", smallSize=" + this.f7333b + ", mediumCount=" + this.f7335d + ", mediumSize=" + this.f7336e + ", largeCount=" + this.f7338g + ", largeSize=" + this.f7337f + ", cost=" + this.f7339h + "]";
    }
}
