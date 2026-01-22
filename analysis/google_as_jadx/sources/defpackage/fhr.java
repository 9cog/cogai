package defpackage;
/* compiled from: PG */
/* renamed from: fhr  reason: default package */
/* loaded from: classes.dex */
public final class fhr {
    public final String a;
    public final int b;

    public fhr(String str, int i) {
        ogo.e(str, "token");
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhr)) {
            return false;
        }
        fhr fhrVar = (fhr) obj;
        if (ogo.i(this.a, fhrVar.a) && this.b == fhrVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "TokenInfo(token=" + this.a + ", index=" + this.b + ")";
    }
}
