package defpackage;
/* compiled from: PG */
/* renamed from: cav  reason: default package */
/* loaded from: classes.dex */
public final class cav {
    public final long a;
    public final int b;
    public final boq c;
    public final cah d;
    public final cau e;
    public final long f;
    public final long g;
    public final boa h;
    public final cai i;
    public final can j;
    private final int k;
    private final String l;
    private final String m;
    private final lgy n;

    public cav() {
        throw null;
    }

    public final boolean equals(Object obj) {
        boa boaVar;
        can canVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof cav) {
            cav cavVar = (cav) obj;
            if (this.a == cavVar.a && this.b == cavVar.b && this.k == cavVar.k && this.c.equals(cavVar.c) && this.l.equals(cavVar.l) && this.m.equals(cavVar.m) && this.d.equals(cavVar.d) && this.e.equals(cavVar.e) && this.f == cavVar.f && this.g == cavVar.g && ((boaVar = this.h) != null ? boaVar.equals(cavVar.h) : cavVar.h == null) && hie.L(this.n, cavVar.n) && this.i.equals(cavVar.i) && ((canVar = this.j) != null ? canVar.equals(cavVar.j) : cavVar.j == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        long j = this.a;
        int hashCode2 = ((((((((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.k) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.l.hashCode()) * 1000003) ^ this.m.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        boa boaVar = this.h;
        int i = 0;
        if (boaVar == null) {
            hashCode = 0;
        } else {
            hashCode = boaVar.hashCode();
        }
        long j2 = this.f;
        long j3 = this.g;
        int hashCode3 = ((((((((((hashCode2 * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003) ^ hashCode) * 1000003) ^ this.n.hashCode()) * 1000003) ^ this.i.hashCode()) * 1000003;
        can canVar = this.j;
        if (canVar != null) {
            i = canVar.hashCode();
        }
        return hashCode3 ^ i;
    }

    public final String toString() {
        can canVar = this.j;
        cai caiVar = this.i;
        lgy lgyVar = this.n;
        boa boaVar = this.h;
        cau cauVar = this.e;
        cah cahVar = this.d;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(cahVar);
        String valueOf3 = String.valueOf(cauVar);
        String valueOf4 = String.valueOf(boaVar);
        String valueOf5 = String.valueOf(lgyVar);
        String valueOf6 = String.valueOf(caiVar);
        String valueOf7 = String.valueOf(canVar);
        return "RequestData{requestTimeMs=" + this.a + ", modelVersion=" + this.b + ", tcVersion=" + this.k + ", targetSlot=" + valueOf + ", deviceLocale=" + this.l + ", languageTags=" + this.m + ", allCandidateEvaluations=" + valueOf2 + ", userAction=" + valueOf3 + ", userActionTimeMs=" + this.f + ", processingDurationMs=" + this.g + ", selectedCandidate=" + valueOf4 + ", candidateIdToUserActionMap=" + valueOf5 + ", modelStatus=" + valueOf6 + ", inputContextStatistics=" + valueOf7 + "}";
    }

    public cav(long j, int i, int i2, boq boqVar, String str, String str2, cah cahVar, cau cauVar, long j2, long j3, boa boaVar, lgy lgyVar, cai caiVar, can canVar) {
        this.a = j;
        this.b = i;
        this.k = i2;
        this.c = boqVar;
        this.l = str;
        this.m = str2;
        this.d = cahVar;
        this.e = cauVar;
        this.f = j2;
        this.g = j3;
        this.h = boaVar;
        this.n = lgyVar;
        this.i = caiVar;
        this.j = canVar;
    }
}
