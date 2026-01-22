package defpackage;
/* compiled from: PG */
/* renamed from: hui  reason: default package */
/* loaded from: classes.dex */
public final class hui {
    public final hum a;
    public final kzi b;
    public final kzi c;

    public hui() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hui) {
            hui huiVar = (hui) obj;
            if (this.a.equals(huiVar.a) && this.b.equals(huiVar.b) && this.c.equals(huiVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332;
    }

    public final String toString() {
        kzi kziVar = this.c;
        kzi kziVar2 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(kziVar2);
        String valueOf3 = String.valueOf(kziVar);
        return "AddFileGroupRequest{dataFileGroup=" + valueOf + ", accountOptional=" + valueOf2 + ", variantIdOptional=" + valueOf3 + "}";
    }

    public hui(hum humVar, kzi kziVar, kzi kziVar2) {
        this.a = humVar;
        this.b = kziVar;
        this.c = kziVar2;
    }
}
