package defpackage;
/* compiled from: PG */
/* renamed from: gwe  reason: default package */
/* loaded from: classes.dex */
public final class gwe {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public gwe() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gwe) {
            gwe gweVar = (gwe) obj;
            if (this.a.equals(gweVar.a) && this.b == gweVar.b && this.c == gweVar.c && this.d == gweVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        return "RuleSetMetadata{packageName=" + this.a + ", minVersion=" + this.b + ", maxVersion=" + this.c + ", minSdkVersion=" + this.d + "}";
    }

    public gwe(String str, int i, int i2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
