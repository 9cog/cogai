package defpackage;
/* compiled from: PG */
/* renamed from: chd  reason: default package */
/* loaded from: classes.dex */
public final class chd {
    public final int a;
    public final int b;
    public final int c;

    public chd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof chd) {
            chd chdVar = (chd) obj;
            if (this.c == chdVar.c && this.a == chdVar.a && this.b == chdVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.c;
        a.J(i);
        return this.b ^ ((((i ^ 1000003) * 1000003) ^ this.a) * 1000003);
    }

    public final String toString() {
        String str;
        if (this.c != 1) {
            str = "HIGH_INTENSITY";
        } else {
            str = "NONE";
        }
        int i = this.a;
        int i2 = this.b;
        return "CaptionStyleSegment{captionStyle=" + str + ", startIndex=" + i + ", endIndex=" + i2 + "}";
    }

    public chd(int i, int i2) {
        this.c = 2;
        this.a = i;
        this.b = i2;
    }
}
