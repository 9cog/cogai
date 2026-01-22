package defpackage;
/* compiled from: PG */
/* renamed from: heb  reason: default package */
/* loaded from: classes.dex */
public final class heb extends hfc {
    public final String a;
    public final Boolean b;

    public heb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof heb) {
            heb hebVar = (heb) obj;
            if (this.a.equals(hebVar.a) && this.b.equals(hebVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "BooleanFlag{name=" + this.a + ", defaultValue=" + this.b + "}";
    }

    public heb(String str, Boolean bool) {
        super((byte[]) null);
        this.a = str;
        this.b = bool;
    }
}
