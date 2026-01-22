package defpackage;
/* compiled from: PG */
/* renamed from: fuq  reason: default package */
/* loaded from: classes.dex */
public final class fuq {
    public final boolean a;
    public final boolean b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;
    private final boolean g;
    private final int h;
    private final boolean i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final int o;
    private final String p;
    private final String q;
    private final long r;
    private final long s;

    public fuq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fuq) {
            fuq fuqVar = (fuq) obj;
            if (this.a == fuqVar.a && this.g == fuqVar.g && this.b == fuqVar.b) {
                if (Float.floatToIntBits(this.c) == Float.floatToIntBits(fuqVar.c)) {
                    if (Float.floatToIntBits(this.d) == Float.floatToIntBits(fuqVar.d) && this.e == fuqVar.e && this.h == fuqVar.h && this.i == fuqVar.i && this.f == fuqVar.f && this.j == fuqVar.j && this.k == fuqVar.k && this.l == fuqVar.l && this.m == fuqVar.m && this.n == fuqVar.n && this.o == fuqVar.o && this.p.equals(fuqVar.p) && this.q.equals(fuqVar.q) && this.r == fuqVar.r && this.s == fuqVar.s) {
                        return true;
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
        int i8 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.g) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i9 = i ^ 1000003;
        if (true != this.b) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int floatToIntBits = ((((((((((((i9 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003) ^ Float.floatToIntBits(this.d)) * 1000003) ^ this.e) * 1000003) ^ this.h) * 1000003;
        if (true != this.i) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i10 = (floatToIntBits ^ i4) * 1000003;
        if (true != this.f) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i11 = (((((i10 ^ i5) * 1000003) ^ this.j) * 1000003) ^ this.k) * 1000003;
        if (true != this.l) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i12 = (i11 ^ i6) * 1000003;
        if (true != this.m) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int i13 = (i12 ^ i7) * 1000003;
        if (true == this.n) {
            i8 = 1231;
        }
        long j = this.r;
        long j2 = this.s;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((((((((((i13 ^ i8) * 1000003) ^ this.o) * 1000003) ^ this.p.hashCode()) * 1000003) ^ this.q.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "MatchmakerSettings{assistEnabled=" + this.a + ", superpacksDownloadEnabled=" + this.g + ", ocrFilterEnabled=" + this.b + ", ocrMaxAspectRatio=" + this.c + ", ocrChipsMaxAspectRatio=" + this.d + ", ocrMinHeightFilter=" + this.e + ", ocrMinDownscaleRes=" + this.h + ", gleamsDarkLaunchEnabled=" + this.i + ", gleamsEnabled=" + this.f + ", maxGleamsOnScreen=" + this.j + ", assistTimeoutMs=" + this.k + ", gleamsEnforceDailyLimit=" + this.l + ", shouldCeaseGleams=" + this.m + ", gleamsCeased=" + this.n + ", gleamsUi=" + this.o + ", templateTableUrl=" + this.p + ", webrefModelUrl=" + this.q + ", templateTableVersion=" + this.r + ", webrefModelVersion=" + this.s + "}";
    }

    public fuq(boolean z, boolean z2, boolean z3, float f, float f2, int i, int i2, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, int i5, String str, String str2, long j, long j2) {
        this.a = z;
        this.g = z2;
        this.b = z3;
        this.c = f;
        this.d = f2;
        this.e = i;
        this.h = i2;
        this.i = z4;
        this.f = z5;
        this.j = i3;
        this.k = i4;
        this.l = z6;
        this.m = z7;
        this.n = z8;
        this.o = i5;
        this.p = str;
        this.q = str2;
        this.r = j;
        this.s = j2;
    }
}
