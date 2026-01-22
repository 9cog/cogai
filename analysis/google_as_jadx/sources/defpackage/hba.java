package defpackage;
/* compiled from: PG */
/* renamed from: hba  reason: default package */
/* loaded from: classes.dex */
public abstract class hba implements dyk {
    public final boolean a;
    public final boolean b;
    public final lgq c;
    public final lhz d;
    public final boolean e;
    public final long f;
    public final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final lhz k;
    private final lhz l;

    public hba() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hba) {
            hba hbaVar = (hba) obj;
            if (this.a == hbaVar.a && this.b == hbaVar.b && hie.T(this.c, hbaVar.c) && this.d.equals(hbaVar.d) && this.e == hbaVar.e && this.h == hbaVar.h && this.f == hbaVar.f && this.i == hbaVar.i && this.g == hbaVar.g && this.j == hbaVar.j && this.k.equals(hbaVar.k) && this.l.equals(hbaVar.l)) {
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
        int i7 = 1237;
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
        int hashCode = ((((((i ^ 1000003) * 1000003) ^ i2) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        if (true != this.e) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i8 = ((hashCode * 1000003) ^ i3) * 1000003;
        if (true != this.h) {
            i4 = 1237;
        } else {
            i4 = 1231;
        }
        long j = this.f;
        int i9 = (((i8 ^ i4) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        if (true != this.i) {
            i5 = 1237;
        } else {
            i5 = 1231;
        }
        int i10 = (i9 ^ i5) * 1000003;
        if (true != this.g) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i11 = (i10 ^ i6) * 1000003;
        if (true == this.j) {
            i7 = 1231;
        }
        return this.l.hashCode() ^ ((((i11 ^ i7) * 1000003) ^ this.k.hashCode()) * 1000003);
    }

    public final String toString() {
        lhz lhzVar = this.l;
        lhz lhzVar2 = this.k;
        lhz lhzVar3 = this.d;
        String obj = this.c.toString();
        String obj2 = lhzVar3.toString();
        String obj3 = lhzVar2.toString();
        String obj4 = lhzVar.toString();
        return "VisualCortexConfig{visualCortexEnabled=" + this.a + ", shouldEnableForCommonPackages=" + this.b + ", disabledPackages=" + obj + ", disabledFeatures=" + obj2 + ", controlSystemEnabled=" + this.e + ", trimVisualPropertySet=" + this.h + ", viewTreeEventDelayInMills=" + this.f + ", enableFastViewHierarchyParse=" + this.i + ", addChildListToVisualNodeInfo=" + this.g + ", enableVcV2=" + this.j + ", enabledPackagesForVcV2=" + obj3 + ", enabledPackagesForLatencyImprovement=" + obj4 + "}";
    }

    public hba(boolean z, boolean z2, lgq lgqVar, lhz lhzVar, boolean z3, boolean z4, long j, boolean z5, boolean z6, boolean z7, lhz lhzVar2, lhz lhzVar3) {
        this.a = z;
        this.b = z2;
        this.c = lgqVar;
        this.d = lhzVar;
        this.e = z3;
        this.h = z4;
        this.f = j;
        this.i = z5;
        this.g = z6;
        this.j = z7;
        this.k = lhzVar2;
        this.l = lhzVar3;
    }
}
