package defpackage;
/* compiled from: PG */
/* renamed from: hvb  reason: default package */
/* loaded from: classes.dex */
public final class hvb {
    public final String a;
    public final kzi b;
    public final kzi c;
    public final boolean d;
    public final boolean e;

    public hvb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hvb) {
            hvb hvbVar = (hvb) obj;
            if (this.a.equals(hvbVar.a) && this.b.equals(hvbVar.b) && this.c.equals(hvbVar.c) && this.d == hvbVar.d && this.e == hvbVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        int i2 = 1237;
        if (true != this.d) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i3 = ((((((hashCode * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ i) * 1000003;
        if (true == this.e) {
            i2 = 1231;
        }
        return i3 ^ i2;
    }

    public final String toString() {
        kzi kziVar = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar);
        return "GetFileGroupRequest{groupName=" + this.a + ", accountOptional=" + valueOf + ", variantIdOptional=" + valueOf2 + ", preserveZipDirectories=" + this.d + ", verifyIsolatedStructure=" + this.e + "}";
    }

    public hvb(String str, kzi kziVar, kzi kziVar2, boolean z, boolean z2) {
        this.a = str;
        this.b = kziVar;
        this.c = kziVar2;
        this.d = z;
        this.e = z2;
    }
}
