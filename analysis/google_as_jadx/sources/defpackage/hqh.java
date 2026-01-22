package defpackage;
/* compiled from: PG */
/* renamed from: hqh  reason: default package */
/* loaded from: classes.dex */
public final class hqh {
    public final mza a;
    public final kzi b;
    public final kzi c;
    private final kzi d;

    public hqh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hqh) {
            hqh hqhVar = (hqh) obj;
            if (this.a.equals(hqhVar.a) && this.b.equals(hqhVar.b) && this.c.equals(hqhVar.c) && this.d.equals(hqhVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003)) * 1000003) ^ 2040732332;
    }

    public final String toString() {
        kzi kziVar = this.d;
        kzi kziVar2 = this.c;
        kzi kziVar3 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(kziVar3);
        String valueOf3 = String.valueOf(kziVar2);
        String valueOf4 = String.valueOf(kziVar);
        return "SodaInitParams{sodaCoreConfig=" + valueOf + ", sodaTransportFactory=" + valueOf2 + ", sodaDataProvider=" + valueOf3 + ", sodaApaAppFlow=" + valueOf4 + "}";
    }

    public hqh(mza mzaVar, kzi kziVar, kzi kziVar2, kzi kziVar3) {
        this.a = mzaVar;
        this.b = kziVar;
        this.c = kziVar2;
        this.d = kziVar3;
    }
}
