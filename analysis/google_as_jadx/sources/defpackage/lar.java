package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: lar  reason: default package */
/* loaded from: classes.dex */
public final class lar {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;

    public lar() {
        hgz.aa(true);
        hgz.aa(true);
        hgz.aa(true);
        hgz.aa(true);
        hgz.aa(true);
        hgz.aa(true);
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lar) {
            lar larVar = (lar) obj;
            long j = larVar.a;
            long j2 = larVar.b;
            long j3 = larVar.c;
            long j4 = larVar.d;
            long j5 = larVar.e;
            long j6 = larVar.f;
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{0L, 0L, 0L, 0L, 0L, 0L});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.f("hitCount", 0L);
        aA.f("missCount", 0L);
        aA.f("loadSuccessCount", 0L);
        aA.f("loadExceptionCount", 0L);
        aA.f("totalLoadTime", 0L);
        aA.f("evictionCount", 0L);
        return aA.toString();
    }
}
