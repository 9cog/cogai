package defpackage;
/* compiled from: PG */
/* renamed from: jka  reason: default package */
/* loaded from: classes.dex */
public final class jka {
    public final String a;
    private final kzi b;
    private final kzi c;
    private final kzi d;
    private final kzi e;
    private final kzi f;
    private final kzi g;

    public jka() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jka) {
            jka jkaVar = (jka) obj;
            if (this.a.equals(jkaVar.a) && this.b.equals(jkaVar.b) && this.c.equals(jkaVar.c) && this.d.equals(jkaVar.d) && this.e.equals(jkaVar.e) && this.f.equals(jkaVar.f) && this.g.equals(jkaVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 1237;
    }

    public final String toString() {
        kzi kziVar = this.g;
        kzi kziVar2 = this.f;
        kzi kziVar3 = this.e;
        kzi kziVar4 = this.d;
        kzi kziVar5 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar5);
        String valueOf3 = String.valueOf(kziVar4);
        String valueOf4 = String.valueOf(kziVar3);
        String valueOf5 = String.valueOf(kziVar2);
        String valueOf6 = String.valueOf(kziVar);
        return "TransportConfiguration{logSource=" + this.a + ", accountNameFutureSupplier=" + valueOf + ", zwiebackOverrideFutureSupplier=" + valueOf2 + ", transportExecutorService=" + valueOf3 + ", appFlowProtoWrapper=" + valueOf4 + ", eventCode=" + valueOf5 + ", logVerifier=" + valueOf6 + ", sendAsSemanticEvent=false}";
    }

    public jka(kzi kziVar, kzi kziVar2, kzi kziVar3, kzi kziVar4, kzi kziVar5, kzi kziVar6) {
        this.a = "TEST";
        this.b = kziVar;
        this.c = kziVar2;
        this.d = kziVar3;
        this.e = kziVar4;
        this.f = kziVar5;
        this.g = kziVar6;
    }
}
