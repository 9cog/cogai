package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: awo  reason: default package */
/* loaded from: classes.dex */
public final class awo {
    public final String a;
    public final aqg b;
    public final apa c;
    public final long d;
    public final long e;
    public final long f;
    public final aow g;
    public final int h;
    public final aor i;
    public final long j;
    public final long k;
    public final int l;
    public final int m;
    public final long n;
    public final int o;
    public final List p;
    public final List q;

    public awo(String str, aqg aqgVar, apa apaVar, long j, long j2, long j3, aow aowVar, int i, aor aorVar, long j4, long j5, int i2, int i3, long j6, int i4, List list, List list2) {
        ogo.e(str, "id");
        ogo.e(aqgVar, "state");
        ogo.e(apaVar, "output");
        ogo.e(aorVar, "backoffPolicy");
        ogo.e(list, "tags");
        ogo.e(list2, "progress");
        this.a = str;
        this.b = aqgVar;
        this.c = apaVar;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = aowVar;
        this.h = i;
        this.i = aorVar;
        this.j = j4;
        this.k = j5;
        this.l = i2;
        this.m = i3;
        this.n = j6;
        this.o = i4;
        this.p = list;
        this.q = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awo)) {
            return false;
        }
        awo awoVar = (awo) obj;
        if (ogo.i(this.a, awoVar.a) && this.b == awoVar.b && ogo.i(this.c, awoVar.c) && this.d == awoVar.d && this.e == awoVar.e && this.f == awoVar.f && ogo.i(this.g, awoVar.g) && this.h == awoVar.h && this.i == awoVar.i && this.j == awoVar.j && this.k == awoVar.k && this.l == awoVar.l && this.m == awoVar.m && this.n == awoVar.n && this.o == awoVar.o && ogo.i(this.p, awoVar.p) && ogo.i(this.q, awoVar.q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        aow aowVar = this.g;
        long j = this.f;
        int l = (((((((((((hashCode * 31) + a.l(this.d)) * 31) + a.l(this.e)) * 31) + a.l(j)) * 31) + aowVar.hashCode()) * 31) + this.h) * 31) + this.i.hashCode();
        List list = this.p;
        long j2 = this.n;
        return (((((((((((((((l * 31) + a.l(this.j)) * 31) + a.l(this.k)) * 31) + this.l) * 31) + this.m) * 31) + a.l(j2)) * 31) + this.o) * 31) + list.hashCode()) * 31) + this.q.hashCode();
    }

    public final String toString() {
        return "WorkInfoPojo(id=" + this.a + ", state=" + this.b + ", output=" + this.c + ", initialDelay=" + this.d + ", intervalDuration=" + this.e + ", flexDuration=" + this.f + ", constraints=" + this.g + ", runAttemptCount=" + this.h + ", backoffPolicy=" + this.i + ", backoffDelayDuration=" + this.j + ", lastEnqueueTime=" + this.k + ", periodCount=" + this.l + ", generation=" + this.m + ", nextScheduleTimeOverride=" + this.n + ", stopReason=" + this.o + ", tags=" + this.p + ", progress=" + this.q + ')';
    }
}
