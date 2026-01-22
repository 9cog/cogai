package defpackage;
/* compiled from: PG */
/* renamed from: gvy  reason: default package */
/* loaded from: classes.dex */
public final class gvy {
    public final lhz a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    private final boolean f;

    public gvy(lhz lhzVar, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        ogo.e(lhzVar, "appBlocklist");
        this.a = lhzVar;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.f = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvy)) {
            return false;
        }
        gvy gvyVar = (gvy) obj;
        if (ogo.i(this.a, gvyVar.a) && this.b == gvyVar.b && this.c == gvyVar.c && this.d == gvyVar.d && this.f == gvyVar.f && this.e == gvyVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        boolean z = this.e;
        boolean z2 = this.f;
        boolean z3 = this.d;
        return (((((((((this.a.hashCode() * 31) + this.b) * 31) + a.g(this.c)) * 31) + a.g(z3)) * 31) + a.g(z2)) * 31) + a.g(z);
    }

    public final String toString() {
        return "ViewSemanticsConfig(appBlocklist=" + this.a + ", modelVersion=" + this.b + ", memoryReduction=" + this.c + ", enableHeuristicLabeling=" + this.d + ", enableDebugHeuristicLabeling=" + this.f + ", enableContactNameFromContentDesc=" + this.e + ")";
    }
}
