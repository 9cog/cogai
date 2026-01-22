package defpackage;
/* compiled from: PG */
/* renamed from: bvy  reason: default package */
/* loaded from: classes.dex */
public final class bvy {
    public static final Boolean a = true;
    public final lhz b;
    public final lhz c;
    public final int d;
    public final int e;
    public final float f;
    public final gbj g;
    public final boolean h;
    public final lhz i;
    public final boolean j;

    public bvy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bvy) {
            bvy bvyVar = (bvy) obj;
            if (this.b.equals(bvyVar.b) && this.c.equals(bvyVar.c) && this.d == bvyVar.d && this.e == bvyVar.e) {
                if (Float.floatToIntBits(this.f) == Float.floatToIntBits(bvyVar.f) && this.g.equals(bvyVar.g) && this.h == bvyVar.h && this.i.equals(bvyVar.i) && this.j == bvyVar.j) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ Float.floatToIntBits(this.f)) * 1000003) ^ this.g.hashCode();
        int i2 = 1237;
        if (true != this.h) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode2 = ((((hashCode * 1000003) ^ i) * 1000003) ^ this.i.hashCode()) * 1000003;
        if (true == this.j) {
            i2 = 1231;
        }
        return hashCode2 ^ i2;
    }

    public final String toString() {
        lhz lhzVar = this.i;
        gbj gbjVar = this.g;
        lhz lhzVar2 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(lhzVar2);
        String valueOf3 = String.valueOf(gbjVar);
        String valueOf4 = String.valueOf(lhzVar);
        return "UnpackedSmartReplyModel{targets=" + valueOf + ", targetPackages=" + valueOf2 + ", maxReplies=" + this.d + ", maxInputMessageCount=" + this.e + ", minActionScore=" + this.f + ", uiMode=" + valueOf3 + ", enableSmartActions=" + this.h + ", languagesSupported=" + valueOf4 + ", sortByScore=" + this.j + "}";
    }

    public bvy(lhz lhzVar, lhz lhzVar2, int i, int i2, float f, gbj gbjVar, boolean z, lhz lhzVar3, boolean z2) {
        this.b = lhzVar;
        this.c = lhzVar2;
        this.d = i;
        this.e = i2;
        this.f = f;
        this.g = gbjVar;
        this.h = z;
        this.i = lhzVar3;
        this.j = z2;
    }
}
