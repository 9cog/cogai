package defpackage;
/* compiled from: PG */
/* renamed from: heg  reason: default package */
/* loaded from: classes.dex */
public final class heg extends hfc {
    public final String a;
    public final String b;

    public heg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof heg) {
            heg hegVar = (heg) obj;
            if (this.a.equals(hegVar.a) && this.b.equals(hegVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "StringFlag{name=" + this.a + ", defaultValue=" + this.b + "}";
    }

    public heg(String str, String str2) {
        super((byte[]) null);
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null defaultValue");
        }
        this.b = str2;
    }
}
