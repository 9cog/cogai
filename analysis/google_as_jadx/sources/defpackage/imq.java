package defpackage;
/* compiled from: PG */
/* renamed from: imq  reason: default package */
/* loaded from: classes.dex */
public final class imq {
    public final String a;
    public final int b;
    public final int c;
    public final char d;
    public final boolean e;
    public final boolean f;

    public imq() {
        throw null;
    }

    public static imp a() {
        imp impVar = new imp();
        impVar.c = (byte) (impVar.c | 1);
        impVar.b((char) 0);
        impVar.b = true;
        impVar.c = (byte) (impVar.c | 16);
        impVar.e(0);
        impVar.c(false);
        impVar.d(Integer.MAX_VALUE);
        return impVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof imq) {
            imq imqVar = (imq) obj;
            String str = this.a;
            if (str != null ? str.equals(imqVar.a) : imqVar.a == null) {
                if (this.b == imqVar.b && this.c == imqVar.c && this.d == imqVar.d && this.e == imqVar.e && this.f == imqVar.f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        String str = this.a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = this.b;
        int i3 = this.c;
        char c = this.d;
        int i4 = 1237;
        if (true != this.e) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i5 = ((((((hashCode ^ 1000003) * (-721379959)) ^ i2) * 1000003) ^ i3) * 1000003) ^ c;
        if (true == this.f) {
            i4 = 1231;
        }
        return (((i5 * 1000003) ^ i) * 1000003) ^ i4;
    }

    public final String toString() {
        return "Column{name=" + this.a + ", width=0, minWidth=" + this.b + ", maxWidth=" + this.c + ", border=" + this.d + ", autoWidth=" + this.e + ", leftAligned=" + this.f + "}";
    }

    public imq(String str, int i, int i2, char c, boolean z, boolean z2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = c;
        this.e = z;
        this.f = z2;
    }
}
