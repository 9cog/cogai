package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nhj  reason: default package */
/* loaded from: classes.dex */
public final class nhj {
    public final String a;
    public final nhi b;
    public final long c;
    public final nht d;
    public final nht e;

    public nhj(String str, nhi nhiVar, long j, nht nhtVar) {
        this.a = str;
        a.x(nhiVar, "severity");
        this.b = nhiVar;
        this.c = j;
        this.d = null;
        this.e = nhtVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nhj) {
            nhj nhjVar = (nhj) obj;
            if (a.m(this.a, nhjVar.a) && a.m(this.b, nhjVar.b) && this.c == nhjVar.c) {
                nht nhtVar = nhjVar.d;
                if (a.m(null, null) && a.m(this.e, nhjVar.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Long.valueOf(this.c), null, this.e});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("description", this.a);
        aA.b("severity", this.b);
        aA.f("timestampNanos", this.c);
        aA.b("channelRef", null);
        aA.b("subchannelRef", this.e);
        return aA.toString();
    }
}
