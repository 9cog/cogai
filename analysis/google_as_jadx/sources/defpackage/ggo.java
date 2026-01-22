package defpackage;
/* compiled from: PG */
/* renamed from: ggo  reason: default package */
/* loaded from: classes.dex */
public final class ggo {
    public final String a;
    private final long b;
    private final String c;
    private final int d;
    private final String e;
    private final lgq f;
    private final lgq g;
    private final lgq h;
    private final lgq i;
    private final lgq j;
    private final String k;
    private final String l;
    private final String m;
    private final double n;

    public ggo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ggo) {
            ggo ggoVar = (ggo) obj;
            if (this.b == ggoVar.b && this.c.equals(ggoVar.c) && this.a.equals(ggoVar.a) && this.d == ggoVar.d && this.e.equals(ggoVar.e) && hie.T(this.f, ggoVar.f) && hie.T(this.g, ggoVar.g) && hie.T(this.h, ggoVar.h) && hie.T(this.i, ggoVar.i) && hie.T(this.j, ggoVar.j) && this.k.equals(ggoVar.k) && this.l.equals(ggoVar.l) && this.m.equals(ggoVar.m)) {
                if (Double.doubleToLongBits(this.n) == Double.doubleToLongBits(ggoVar.n)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        int hashCode = ((((((((((((((((((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003) ^ this.k.hashCode()) * 1000003) ^ this.l.hashCode()) * 1000003) ^ this.m.hashCode();
        return ((int) ((Double.doubleToLongBits(this.n) >>> 32) ^ Double.doubleToLongBits(this.n))) ^ (hashCode * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.j;
        lgq lgqVar2 = this.i;
        lgq lgqVar3 = this.h;
        lgq lgqVar4 = this.g;
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(lgqVar4);
        String valueOf3 = String.valueOf(lgqVar3);
        String valueOf4 = String.valueOf(lgqVar2);
        String valueOf5 = String.valueOf(lgqVar);
        return "AppInfo{id=" + this.b + ", title=" + this.c + ", packageName=" + this.a + ", userId=" + this.d + ", className=" + this.e + ", categories=" + valueOf + ", keywords=" + valueOf2 + ", titleBreakpointInfo=" + valueOf3 + ", keywordsBreakpointInfo=" + valueOf4 + ", categoriesBreakpointInfo=" + valueOf5 + ", titleTokens=" + this.k + ", categoryTokens=" + this.l + ", keywordTokens=" + this.m + ", foregroundUsageScore=" + this.n + "}";
    }

    public ggo(long j, String str, String str2, int i, String str3, lgq lgqVar, lgq lgqVar2, lgq lgqVar3, lgq lgqVar4, lgq lgqVar5, String str4, String str5, String str6, double d) {
        this.b = j;
        this.c = str;
        this.a = str2;
        this.d = i;
        this.e = str3;
        this.f = lgqVar;
        this.g = lgqVar2;
        this.h = lgqVar3;
        this.i = lgqVar4;
        this.j = lgqVar5;
        this.k = str4;
        this.l = str5;
        this.m = str6;
        this.n = d;
    }
}
