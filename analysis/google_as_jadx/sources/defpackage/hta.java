package defpackage;
/* compiled from: PG */
/* renamed from: hta  reason: default package */
/* loaded from: classes.dex */
public final class hta {
    public final int a;
    public final int b;

    public hta() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hta) {
            hta htaVar = (hta) obj;
            if (this.a == htaVar.a && this.b == htaVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Gaze{x=" + this.a + ", y=" + this.b + "}";
    }

    public hta(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
