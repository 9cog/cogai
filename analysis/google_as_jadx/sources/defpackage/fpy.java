package defpackage;
/* compiled from: PG */
/* renamed from: fpy  reason: default package */
/* loaded from: classes.dex */
public class fpy {
    public static final fpy a = new fpq(0, 0, false, 0);
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;

    public fpy() {
        throw null;
    }

    public final String a(String str) {
        return str.substring(this.b, this.c);
    }

    public final boolean b() {
        return equals(a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fpy) {
            fpy fpyVar = (fpy) obj;
            if (this.b == fpyVar.b && this.c == fpyVar.c && this.d == fpyVar.d && this.e == fpyVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i2 = (this.b ^ 1000003) * 1000003;
        return this.e ^ ((i ^ ((i2 ^ this.c) * 1000003)) * 1000003);
    }

    public String toString() {
        return "TextSpan{beginChar=" + this.b + ", endChar=" + this.c + ", isSmartSelection=" + this.d + ", suggestedPresentationMode=" + this.e + "}";
    }

    public fpy(int i, int i2, boolean z, int i3) {
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = i3;
    }
}
