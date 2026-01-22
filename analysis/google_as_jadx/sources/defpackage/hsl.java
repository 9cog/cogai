package defpackage;
/* compiled from: PG */
/* renamed from: hsl  reason: default package */
/* loaded from: classes.dex */
public final class hsl {
    public final int a;
    private final long b;
    private final String c;
    private final String d;

    public hsl() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsl) {
            hsl hslVar = (hsl) obj;
            if (this.a == hslVar.a && this.b == hslVar.b && this.c.equals(hslVar.c) && this.d.equals(hslVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        int i = this.a;
        int i2 = (int) (j ^ (j >>> 32));
        return this.d.hashCode() ^ ((((i2 ^ ((i ^ 1000003) * 1000003)) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "ThreadIdentifier{tid=" + this.a + ", id=" + this.b + ", name=" + this.c + ", threadPoolName=" + this.d + "}";
    }

    public hsl(int i, long j, String str, String str2) {
        this.a = i;
        this.b = j;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.c = str;
        this.d = str2;
    }
}
