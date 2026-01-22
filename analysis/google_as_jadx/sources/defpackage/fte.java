package defpackage;
/* compiled from: PG */
/* renamed from: fte  reason: default package */
/* loaded from: classes.dex */
public abstract class fte implements dyk {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final gcu d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final boolean r;
    private final boolean s;
    private final int t;
    private final int u;
    private final int v;
    private final float w;
    private final float x;
    private final float y;
    private final boolean z;

    public fte() {
        throw null;
    }

    public void b() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fte) {
            fte fteVar = (fte) obj;
            if (this.a == fteVar.a && this.b == fteVar.b && this.c == fteVar.c && this.d.equals(fteVar.d) && this.e == fteVar.e && this.n == fteVar.n && this.f == fteVar.f && this.g == fteVar.g && this.h == fteVar.h && this.i == fteVar.i && this.o == fteVar.o && this.p == fteVar.p && this.q == fteVar.q && this.r == fteVar.r && this.s == fteVar.s && this.t == fteVar.t && this.u == fteVar.u && this.v == fteVar.v) {
                if (Float.floatToIntBits(this.w) == Float.floatToIntBits(fteVar.w)) {
                    if (Float.floatToIntBits(this.x) == Float.floatToIntBits(fteVar.x) && this.j == fteVar.j) {
                        if (Float.floatToIntBits(this.y) == Float.floatToIntBits(fteVar.y)) {
                            fteVar.b();
                            if (this.z == fteVar.z && this.k == fteVar.k && this.l == fteVar.l && this.m == fteVar.m) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 1231;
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
        int i20 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int hashCode = ((((((i20 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003) ^ this.d.hashCode()) * 1000003;
        if (true != this.e) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i21 = (hashCode ^ i4) * 1000003;
        if (true != this.n) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i22 = (i21 ^ i5) * 1000003;
        if (true != this.f) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i23 = (i22 ^ i6) * 1000003;
        if (true != this.g) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int i24 = (i23 ^ i7) * 1000003;
        if (true != this.h) {
            i8 = 1237;
        } else {
            i8 = 1231;
        }
        int i25 = (i24 ^ i8) * 1000003;
        if (true != this.i) {
            i9 = 1237;
        } else {
            i9 = 1231;
        }
        int i26 = (i25 ^ i9) * 1000003;
        if (true != this.o) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        int i27 = (i26 ^ i10) * 1000003;
        if (true != this.p) {
            i11 = 1237;
        } else {
            i11 = 1231;
        }
        int i28 = (i27 ^ i11) * 1000003;
        if (true != this.q) {
            i12 = 1237;
        } else {
            i12 = 1231;
        }
        int i29 = (i28 ^ i12) * 1000003;
        if (true != this.r) {
            i13 = 1237;
        } else {
            i13 = 1231;
        }
        int i30 = (i29 ^ i13) * 1000003;
        if (true != this.s) {
            i14 = 1237;
        } else {
            i14 = 1231;
        }
        int floatToIntBits = (((((((((((i30 ^ i14) * 1000003) ^ this.t) * 1000003) ^ this.u) * 1000003) ^ this.v) * 1000003) ^ Float.floatToIntBits(this.w)) * 1000003) ^ Float.floatToIntBits(this.x)) * 1000003;
        if (true != this.j) {
            i15 = 1237;
        } else {
            i15 = 1231;
        }
        int floatToIntBits2 = (((((floatToIntBits ^ i15) * 1000003) ^ Float.floatToIntBits(this.y)) * 1000003) ^ 1237) * 1000003;
        if (true != this.z) {
            i16 = 1237;
        } else {
            i16 = 1231;
        }
        int i31 = (floatToIntBits2 ^ i16) * 1000003;
        if (true != this.k) {
            i17 = 1237;
        } else {
            i17 = 1231;
        }
        int i32 = (i31 ^ i17) * 1000003;
        if (true != this.l) {
            i18 = 1237;
        } else {
            i18 = 1231;
        }
        int i33 = (i32 ^ i18) * 1000003;
        if (true != this.m) {
            i19 = 1237;
        }
        return i33 ^ i19;
    }

    public final String toString() {
        String obj = this.d.toString();
        StringBuilder sb = new StringBuilder("OverviewConfig{overviewEnabled=");
        sb.append(this.a);
        sb.append(", chipsEnabled=");
        sb.append(this.b);
        sb.append(", imageSelectionEnabled=");
        sb.append(this.c);
        sb.append(", lensOverviewFeatures=");
        sb.append(obj);
        sb.append(", longPressScreenProcessorEnabled=");
        sb.append(this.e);
        sb.append(", vkpEnabled=");
        sb.append(this.n);
        sb.append(", japaneseOcrEnabled=");
        sb.append(this.f);
        sb.append(", screenProcessorEnabled=");
        sb.append(this.g);
        sb.append(", selectModeEnabled=");
        sb.append(this.h);
        sb.append(", debugChipEnabled=");
        sb.append(this.i);
        sb.append(", chipsVkpOcrEnabled=");
        sb.append(this.o);
        sb.append(", chipsContentCaptureEnabled=");
        sb.append(this.p);
        sb.append(", chipsVkpOcrFallbackEnabled=");
        sb.append(this.q);
        sb.append(", chipsVkpOcrBlacklistEnabled=");
        sb.append(this.r);
        sb.append(", chipsContentCaptureBlacklistEnabled=");
        sb.append(this.s);
        sb.append(", chipsScreenMaxCharCount=");
        sb.append(this.t);
        sb.append(", chipsBlockMaxCharCount=");
        sb.append(this.u);
        sb.append(", chipsTextEntityRankingMode=");
        sb.append(this.v);
        sb.append(", minChippableImageRatio=");
        sb.append(this.w);
        sb.append(", imageSizeMultiplier=");
        sb.append(this.x);
        sb.append(", smartRecEnabled=");
        sb.append(this.j);
        sb.append(", minEntityTopicalityScore=");
        sb.append(this.y);
        sb.append(", smartRecDebugChipEnabled=false, smartRecAppChipsEnabled=");
        sb.append(this.z);
        sb.append(", imageSearchEnabled=");
        sb.append(this.k);
        boolean z = this.m;
        boolean z2 = this.l;
        sb.append(", barcodeDetectionEnabled=");
        sb.append(z2);
        sb.append(", contentClassificationActionsEnabled=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public fte(boolean z, boolean z2, boolean z3, gcu gcuVar, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i, int i2, int i3, boolean z13, float f, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = gcuVar;
        this.e = true;
        this.n = z4;
        this.f = z5;
        this.g = z6;
        this.h = true;
        this.i = z7;
        this.o = z8;
        this.p = z9;
        this.q = z10;
        this.r = z11;
        this.s = z12;
        this.t = i;
        this.u = i2;
        this.v = i3;
        this.w = 0.3f;
        this.x = 2.0f;
        this.j = z13;
        this.y = f;
        this.z = z14;
        this.k = z15;
        this.l = z16;
        this.m = z17;
    }
}
