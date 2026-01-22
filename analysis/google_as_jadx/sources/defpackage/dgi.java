package defpackage;
/* compiled from: PG */
/* renamed from: dgi  reason: default package */
/* loaded from: classes.dex */
public final class dgi {
    public final dgh a;
    private final long b;

    public dgi() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dgi) {
            dgi dgiVar = (dgi) obj;
            if (this.a.equals(dgiVar.a) && this.b == dgiVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        return ((int) (j ^ (j >>> 32))) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "TtsResponse{ttsRequest=" + valueOf + ", responseLatencyMs=" + this.b + "}";
    }

    public dgi(dgh dghVar, long j) {
        this.a = dghVar;
        this.b = j;
    }
}
