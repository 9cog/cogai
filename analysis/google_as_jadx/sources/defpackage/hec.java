package defpackage;
/* compiled from: PG */
/* renamed from: hec  reason: default package */
/* loaded from: classes.dex */
public final class hec extends hfc {
    public final String a;
    public final Enum b;
    public final Class c;

    public hec() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hec) {
            hec hecVar = (hec) obj;
            if (this.a.equals(hecVar.a) && this.b.equals(hecVar.b) && this.c.equals(hecVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        Class cls = this.c;
        String obj = this.b.toString();
        String obj2 = cls.toString();
        return "EnumFlag{name=" + this.a + ", defaultValue=" + obj + ", type=" + obj2 + "}";
    }

    public hec(String str, Enum r3, Class cls) {
        super((byte[]) null);
        this.a = str;
        if (r3 == null) {
            throw new NullPointerException("Null defaultValue");
        }
        this.b = r3;
        this.c = cls;
    }
}
