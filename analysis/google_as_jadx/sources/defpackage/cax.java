package defpackage;
/* compiled from: PG */
/* renamed from: cax  reason: default package */
/* loaded from: classes.dex */
public final class cax {
    public final cav a;
    public final lhz b;
    public final lgy c;
    private final String d;

    public cax() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cax) {
            cax caxVar = (cax) obj;
            if (this.a.equals(caxVar.a) && this.b.equals(caxVar.b) && this.d.equals(caxVar.d) && hie.L(this.c, caxVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        return this.c.hashCode() ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        lgy lgyVar = this.c;
        lhz lhzVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(lhzVar);
        String valueOf3 = String.valueOf(lgyVar);
        return "ScoredRequest{request=" + valueOf + ", scoringFlags=" + valueOf2 + ", label=" + this.d + ", candidatesScores=" + valueOf3 + "}";
    }

    public cax(cav cavVar, lhz lhzVar, String str, lgy lgyVar) {
        this.a = cavVar;
        this.b = lhzVar;
        this.d = str;
        this.c = lgyVar;
    }
}
