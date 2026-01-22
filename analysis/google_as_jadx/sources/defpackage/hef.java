package defpackage;
/* compiled from: PG */
/* renamed from: hef  reason: default package */
/* loaded from: classes.dex */
public final class hef extends hfc {
    public final String a;
    public final Long b;

    public hef() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hef) {
            hef hefVar = (hef) obj;
            if (this.a.equals(hefVar.a) && this.b.equals(hefVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "LongFlag{name=" + this.a + ", defaultValue=" + this.b + "}";
    }

    public hef(String str, Long l) {
        super((byte[]) null);
        this.a = str;
        this.b = l;
    }
}
