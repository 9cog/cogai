package defpackage;
/* compiled from: PG */
/* renamed from: bqy  reason: default package */
/* loaded from: classes.dex */
public final class bqy {
    public final lgq a;
    public final String b;
    public final bqu c;
    public final long d;

    public bqy() {
        throw null;
    }

    public static htg a(String str) {
        htg htgVar = new htg();
        if (str != null) {
            htgVar.b = str;
            htgVar.d(-1L);
            return htgVar;
        }
        throw new NullPointerException("Null sessionId");
    }

    public final boolean equals(Object obj) {
        bqu bquVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqy) {
            bqy bqyVar = (bqy) obj;
            if (hie.T(this.a, bqyVar.a) && this.b.equals(bqyVar.b) && ((bquVar = this.c) != null ? bquVar.equals(bqyVar.c) : bqyVar.c == null) && this.d == bqyVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        bqu bquVar = this.c;
        if (bquVar == null) {
            hashCode = 0;
        } else {
            hashCode = bquVar.hashCode();
        }
        long j = this.d;
        return ((int) (j ^ (j >>> 32))) ^ (((hashCode2 * 1000003) ^ hashCode) * 1000003);
    }

    public final String toString() {
        bqu bquVar = this.c;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bquVar);
        return "UpdateEvents{updates=" + valueOf + ", sessionId=" + this.b + ", taskKey=" + valueOf2 + ", timestampMillis=" + this.d + "}";
    }

    public bqy(lgq lgqVar, String str, bqu bquVar, long j) {
        this.a = lgqVar;
        this.b = str;
        this.c = bquVar;
        this.d = j;
    }
}
