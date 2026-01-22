package defpackage;
/* compiled from: PG */
/* renamed from: gsf  reason: default package */
/* loaded from: classes.dex */
public final class gsf {
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;

    public gsf() {
        throw null;
    }

    public static gse a() {
        gse gseVar = new gse();
        gseVar.d("");
        gseVar.c(false);
        gseVar.f(0L);
        gseVar.e(0);
        gseVar.g(0);
        gseVar.b(1);
        gseVar.h(1);
        return gseVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gsf) {
            gsf gsfVar = (gsf) obj;
            if (this.a.equals(gsfVar.a) && this.b == gsfVar.b && this.c == gsfVar.c && this.d == gsfVar.d && this.e == gsfVar.e && this.f == gsfVar.f && this.g == gsfVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.e) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.c;
        int i2 = ((((hashCode * 1000003) ^ this.b) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        return this.g ^ ((((((i2 ^ this.d) * 1000003) ^ i) * 1000003) ^ this.f) * 1000003);
    }

    public final String toString() {
        return "LanguageEntity{name=" + this.a + ", usage=" + this.b + ", size=" + this.c + ", preference=" + this.d + ", isTarget=" + this.e + ", capability=" + this.f + ", useArea=" + this.g + "}";
    }

    public gsf(String str, int i, long j, int i2, boolean z, int i3, int i4) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = i4;
    }
}
