package defpackage;
/* compiled from: PG */
/* renamed from: gwy  reason: default package */
/* loaded from: classes.dex */
public final class gwy {
    public final int a;
    public final int b;

    public gwy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gwy) {
            gwy gwyVar = (gwy) obj;
            if (this.a == gwyVar.a && this.b == gwyVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AlignmentPair{left=" + this.a + ", right=" + this.b + "}";
    }

    public gwy(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
