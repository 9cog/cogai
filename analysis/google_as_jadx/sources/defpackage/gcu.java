package defpackage;
/* compiled from: PG */
/* renamed from: gcu  reason: default package */
/* loaded from: classes.dex */
public final class gcu {
    public static final gcu a = a().a();
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;

    public gcu() {
        throw null;
    }

    public static gct a() {
        gct gctVar = new gct();
        gctVar.b(false);
        gctVar.c(false);
        gctVar.e(false);
        gctVar.f(false);
        gctVar.d(0L);
        return gctVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gcu) {
            gcu gcuVar = (gcu) obj;
            if (this.b == gcuVar.b && this.c == gcuVar.c && this.d == gcuVar.d && this.e == gcuVar.e && this.f == gcuVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 1237;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.c) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i5 = i ^ 1000003;
        if (true != this.d) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i6 = ((((i5 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true == this.e) {
            i4 = 1231;
        }
        long j = this.f;
        return ((int) (j ^ (j >>> 32))) ^ ((i6 ^ i4) * 1000003);
    }

    public final String toString() {
        return "LensOverviewFeatures{killSwitchEnabled=" + this.b + ", longPressImageSearchEnabled=" + this.c + ", selectModeImageSearchEnabled=" + this.d + ", translateActionEnabled=" + this.e + ", minLensAgsaAppVersion=" + this.f + "}";
    }

    public gcu(boolean z, boolean z2, boolean z3, boolean z4, long j) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
    }
}
