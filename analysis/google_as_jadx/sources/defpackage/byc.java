package defpackage;
/* compiled from: PG */
/* renamed from: byc  reason: default package */
/* loaded from: classes.dex */
public final class byc {
    public final gax a;
    public final gbj b;
    public final int c;
    public final bol d;
    public final long e;

    public byc(gax gaxVar, gbj gbjVar, int i, bol bolVar, long j) {
        ogo.e(gaxVar, "providerType");
        ogo.e(gbjVar, "uiMode");
        ogo.e(bolVar, "modelCandidates");
        this.a = gaxVar;
        this.b = gbjVar;
        this.c = i;
        this.d = bolVar;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof byc)) {
            return false;
        }
        byc bycVar = (byc) obj;
        if (this.a == bycVar.a && this.b == bycVar.b && this.c == bycVar.c && ogo.i(this.d, bycVar.d) && this.e == bycVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + a.l(this.e);
    }

    public final String toString() {
        return "CandidateProviderCandidates(providerType=" + this.a + ", uiMode=" + this.b + ", maxCandidates=" + this.c + ", modelCandidates=" + this.d + ", processingDurationMillis=" + this.e + ")";
    }
}
