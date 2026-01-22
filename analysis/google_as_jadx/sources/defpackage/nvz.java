package defpackage;

import java.util.Arrays;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nvz  reason: default package */
/* loaded from: classes.dex */
public final class nvz {
    final int a;
    final long b;
    final long c;
    final double d;
    final Long e;
    final Set f;

    public nvz(int i, long j, long j2, double d, Long l, Set set) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
        this.f = lhz.G(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nvz)) {
            return false;
        }
        nvz nvzVar = (nvz) obj;
        if (this.a != nvzVar.a || this.b != nvzVar.b || this.c != nvzVar.c || Double.compare(this.d, nvzVar.d) != 0 || !a.m(this.e, nvzVar.e) || !a.m(this.f, nvzVar.f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Double.valueOf(this.d), this.e, this.f});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.e("maxAttempts", this.a);
        aA.f("initialBackoffNanos", this.b);
        aA.f("maxBackoffNanos", this.c);
        aA.c("backoffMultiplier", String.valueOf(this.d));
        aA.b("perAttemptRecvTimeoutNanos", this.e);
        aA.b("retryableStatusCodes", this.f);
        return aA.toString();
    }
}
