package defpackage;
/* compiled from: PG */
/* renamed from: heh  reason: default package */
/* loaded from: classes.dex */
public final class heh extends hfc {
    public final String a;
    public final lgq b;

    public heh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof heh) {
            heh hehVar = (heh) obj;
            if (this.a.equals(hehVar.a) && hie.T(this.b, hehVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "StringListFlag{name=" + this.a + ", defaultValue=" + obj + "}";
    }

    public heh(String str, lgq lgqVar) {
        super((byte[]) null);
        this.a = str;
        if (lgqVar == null) {
            throw new NullPointerException("Null defaultValue");
        }
        this.b = lgqVar;
    }
}
