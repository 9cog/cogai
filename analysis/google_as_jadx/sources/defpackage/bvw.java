package defpackage;
/* compiled from: PG */
/* renamed from: bvw  reason: default package */
/* loaded from: classes.dex */
public final class bvw {
    public final gbj a;
    public final lgq b;
    public final ecm c;
    public final ecm d;
    private final gba e;

    public bvw() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bvw) {
            bvw bvwVar = (bvw) obj;
            if (this.e.equals(bvwVar.e) && this.a.equals(bvwVar.a) && hie.T(this.b, bvwVar.b) && this.c.equals(bvwVar.c) && this.d.equals(bvwVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.e.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        ecm ecmVar = this.d;
        ecm ecmVar2 = this.c;
        lgq lgqVar = this.b;
        gbj gbjVar = this.a;
        String valueOf = String.valueOf(this.e);
        String valueOf2 = String.valueOf(gbjVar);
        String valueOf3 = String.valueOf(lgqVar);
        String valueOf4 = String.valueOf(ecmVar2);
        String valueOf5 = String.valueOf(ecmVar);
        return "UnpackedRankerModel{rankerModel=" + valueOf + ", uiMode=" + valueOf2 + ", candidateProviders=" + valueOf3 + ", autofillAllowlist=" + valueOf4 + ", screenContextAllowlist=" + valueOf5 + "}";
    }

    public bvw(gba gbaVar, gbj gbjVar, lgq lgqVar, ecm ecmVar, ecm ecmVar2) {
        this.e = gbaVar;
        this.a = gbjVar;
        this.b = lgqVar;
        this.c = ecmVar;
        this.d = ecmVar2;
    }
}
