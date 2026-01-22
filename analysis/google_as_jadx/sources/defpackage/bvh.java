package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bvh  reason: default package */
/* loaded from: classes.dex */
public final class bvh {
    public final boolean a;
    public final long b;
    public final long c;
    public final Set d;
    public final boolean e;
    private final boolean f;
    private final long g;
    private final boolean h;
    private final long i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final int n;
    private final float o;
    private final float p;

    public bvh(boolean z, long j, long j2, boolean z2, Set set, long j3, boolean z3, long j4, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, float f, float f2) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.f = z2;
        this.d = set;
        this.g = j3;
        this.h = z3;
        this.i = j4;
        this.e = z4;
        this.j = z5;
        this.k = z6;
        this.l = z7;
        this.m = z8;
        this.n = i;
        this.o = f;
        this.p = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvh)) {
            return false;
        }
        bvh bvhVar = (bvh) obj;
        if (this.a == bvhVar.a && oiw.f(this.b, bvhVar.b) && oiw.f(this.c, bvhVar.c) && this.f == bvhVar.f && ogo.i(this.d, bvhVar.d) && this.g == bvhVar.g && this.h == bvhVar.h && this.i == bvhVar.i && this.e == bvhVar.e && this.j == bvhVar.j && this.k == bvhVar.k && this.l == bvhVar.l && this.m == bvhVar.m && this.n == bvhVar.n && Float.compare(this.o, bvhVar.o) == 0 && Float.compare(this.p, bvhVar.p) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = oiw.b;
        int g = a.g(this.a);
        Set set = this.d;
        boolean z = this.f;
        int l = (((((((g * 31) + a.l(this.b)) * 31) + a.l(this.c)) * 31) + a.g(z)) * 31) + set.hashCode();
        float f = this.o;
        boolean z2 = this.m;
        boolean z3 = this.l;
        boolean z4 = this.k;
        boolean z5 = this.j;
        boolean z6 = this.e;
        long j = this.i;
        return (((((((((((((((((((((l * 31) + a.l(this.g)) * 31) + a.g(this.h)) * 31) + a.l(j)) * 31) + a.g(z6)) * 31) + a.g(z5)) * 31) + a.g(z4)) * 31) + a.g(z3)) * 31) + a.g(z2)) * 31) + this.n) * 31) + Float.floatToIntBits(f)) * 31) + Float.floatToIntBits(this.p);
    }

    public final String toString() {
        long j = this.c;
        String e = oiw.e(this.b);
        String e2 = oiw.e(j);
        return "AutofillConfig(autofillEnabled=" + this.a + ", candidateProviderTimeout=" + e + ", proactiveRequestMinInterval=" + e2 + ", showAiCoreIcon=" + this.f + ", smartReplyBlockedPackages=" + this.d + ", odllmSmartReplyMaxInputLength=" + this.g + ", aiCorePersistentOnP24=" + this.h + ", aiCoreDailyQuota=" + this.i + ", smartReplyEnabled=" + this.e + ", aiCorePackageUpdateRebindEnabled=" + this.j + ", useAicorePrepareInferenceEngine=" + this.k + ", checkAicorePersistentMode=" + this.l + ", autofillScreenshotMemoryEnabled=" + this.m + ", recencyWithScoreRankerDecayThresholdInHours=" + this.n + ", recencyWithScoreRankerDecayConstant=" + this.o + ", recencyWithScoreRankerDecayRate=" + this.p + ")";
    }
}
