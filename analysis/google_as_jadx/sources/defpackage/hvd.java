package defpackage;
/* compiled from: PG */
/* renamed from: hvd  reason: default package */
/* loaded from: classes.dex */
public final class hvd {
    public final boolean a;
    public final kzi b;
    public final kzi c;
    public final kzi d;
    public final kzi e;
    public final boolean f;
    public final boolean g;

    public hvd() {
        throw null;
    }

    public static hvc a() {
        hvc hvcVar = new hvc(null);
        hvcVar.b(false);
        hvcVar.b = (byte) (hvcVar.b | 2);
        hvcVar.c(false);
        hvcVar.a = true;
        hvcVar.b = (byte) (hvcVar.b | 8);
        return hvcVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hvd) {
            hvd hvdVar = (hvd) obj;
            if (this.a == hvdVar.a && this.b.equals(hvdVar.b) && this.c.equals(hvdVar.c) && this.d.equals(hvdVar.d) && this.e.equals(hvdVar.e) && this.f == hvdVar.f && this.g == hvdVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 1231;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i4 = ((i ^ 1000003) * 1000003) ^ 1237;
        if (true != this.f) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i5 = ((((((((((i4 * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ i2) * 1000003;
        if (true != this.g) {
            i3 = 1237;
        }
        return i5 ^ i3;
    }

    public final String toString() {
        kzi kziVar = this.e;
        kzi kziVar2 = this.d;
        kzi kziVar3 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar3);
        String valueOf3 = String.valueOf(kziVar2);
        String valueOf4 = String.valueOf(kziVar);
        return "GetFileGroupsByFilterRequest{includeAllGroups=" + this.a + ", groupWithNoAccountOnly=false, groupNameOptional=" + valueOf + ", groupNamePrefixOptional=" + valueOf2 + ", accountOptional=" + valueOf3 + ", sourceOptional=" + valueOf4 + ", preserveZipDirectories=" + this.f + ", verifyIsolatedStructure=" + this.g + "}";
    }

    public hvd(boolean z, kzi kziVar, kzi kziVar2, kzi kziVar3, kzi kziVar4, boolean z2, boolean z3) {
        this.a = z;
        this.b = kziVar;
        this.c = kziVar2;
        this.d = kziVar3;
        this.e = kziVar4;
        this.f = z2;
        this.g = z3;
    }
}
