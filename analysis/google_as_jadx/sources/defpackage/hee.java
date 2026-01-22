package defpackage;
/* compiled from: PG */
/* renamed from: hee  reason: default package */
/* loaded from: classes.dex */
public final class hee extends hfc {
    public final String a;
    public final Integer b;

    public hee() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hee) {
            hee heeVar = (hee) obj;
            if (this.a.equals(heeVar.a) && this.b.equals(heeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "IntegerFlag{name=" + this.a + ", defaultValue=" + this.b + "}";
    }

    public hee(String str, Integer num) {
        super((byte[]) null);
        this.a = str;
        this.b = num;
    }
}
