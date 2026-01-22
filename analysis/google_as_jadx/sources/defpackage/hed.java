package defpackage;
/* compiled from: PG */
/* renamed from: hed  reason: default package */
/* loaded from: classes.dex */
public final class hed extends hfc {
    public final String a;
    public final Float b;

    public hed() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hed) {
            hed hedVar = (hed) obj;
            if (this.a.equals(hedVar.a) && this.b.equals(hedVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "FloatFlag{name=" + this.a + ", defaultValue=" + this.b + "}";
    }

    public hed(String str, Float f) {
        super((byte[]) null);
        this.a = str;
        this.b = f;
    }
}
