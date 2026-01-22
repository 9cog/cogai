package defpackage;
/* compiled from: PG */
/* renamed from: ftj  reason: default package */
/* loaded from: classes.dex */
public final class ftj {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;

    public ftj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ftj) {
            ftj ftjVar = (ftj) obj;
            if (this.a == ftjVar.a && this.b == ftjVar.b && this.c == ftjVar.c && this.d == ftjVar.d && this.e == ftjVar.e && this.f == ftjVar.f && this.g == ftjVar.g && this.h == ftjVar.h && this.i == ftjVar.i && this.j == ftjVar.j && this.k == ftjVar.k && this.l == ftjVar.l) {
                return true;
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
        int i9 = 1237;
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
        int i10 = i ^ 1000003;
        if (true != this.c) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i11 = ((((i10 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true != this.d) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        int i12 = (i11 ^ i4) * 1000003;
        if (true != this.e) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i13 = (i12 ^ i5) * 1000003;
        if (true != this.f) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i14 = (i13 ^ i6) * 1000003;
        if (true != this.g) {
            i7 = 1237;
        } else {
            i7 = 1231;
        }
        int i15 = (i14 ^ i7) * 1000003;
        if (true != this.h) {
            i8 = 1237;
        } else {
            i8 = 1231;
        }
        int i16 = (i15 ^ i8) * 1000003;
        if (true == this.i) {
            i9 = 1231;
        }
        return this.l ^ ((((((i16 ^ i9) * 1000003) ^ this.j) * 1000003) ^ this.k) * 1000003);
    }

    public final String toString() {
        return "OverviewSettings{overviewEnabled=" + this.a + ", chipsEnabled=" + this.b + ", screenProcessorEnabled=" + this.c + ", debugChipEnabled=" + this.d + ", chipsVkpOcrEnabled=" + this.e + ", chipsContentCaptureEnabled=" + this.f + ", chipsVkpOcrFallbackEnabled=" + this.g + ", chipsVkpOcrBlacklistEnabled=" + this.h + ", chipsContentCaptureBlacklistEnabled=" + this.i + ", chipsTextEntityRankingMode=" + this.j + ", chipsScreenMaxCharCount=" + this.k + ", chipsBlockMaxCharCount=" + this.l + "}";
    }

    public ftj(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, int i2, int i3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
        this.j = i;
        this.k = i2;
        this.l = i3;
    }
}
