package defpackage;
/* compiled from: PG */
/* renamed from: jjv  reason: default package */
/* loaded from: classes.dex */
public final class jjv {
    public final lgq a;
    public final int b;

    public jjv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjv) {
            jjv jjvVar = (jjv) obj;
            if (hie.T(this.a, jjvVar.a)) {
                int i = this.b;
                int i2 = jjvVar.b;
                if (i != 0) {
                    if (i == i2) {
                        return true;
                    }
                } else {
                    throw null;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        a.Q(i);
        return i ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        if (i != 0) {
            str = Integer.toString(a.z(i));
        } else {
            str = "null";
        }
        return "FlowRecordsData{records=" + valueOf + ", status=" + str + "}";
    }

    public jjv(lgq lgqVar, int i) {
        this.a = lgqVar;
        this.b = i;
    }
}
