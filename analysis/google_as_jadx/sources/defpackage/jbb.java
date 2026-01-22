package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: jbb  reason: default package */
/* loaded from: classes.dex */
public final class jbb {
    public final String a;
    public final long b;
    public final List c;
    public final List d;
    public final List e;

    public jbb(String str, long j, List list, List list2, List list3) {
        ogo.e(list, "retentions");
        ogo.e(list2, "fields");
        ogo.e(list3, "annotations");
        this.a = str;
        this.b = j;
        this.c = list;
        this.d = list2;
        this.e = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbb)) {
            return false;
        }
        jbb jbbVar = (jbb) obj;
        if (ogo.i(this.a, jbbVar.a) && this.b == jbbVar.b && ogo.i(this.c, jbbVar.c) && ogo.i(this.d, jbbVar.d) && ogo.i(this.e, jbbVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + a.l(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "PolicyTarget(schemaName=" + this.a + ", maxAgeMs=" + this.b + ", retentions=" + this.c + ", fields=" + this.d + ", annotations=" + this.e + ")";
    }
}
