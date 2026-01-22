package defpackage;
/* compiled from: PG */
/* renamed from: huw  reason: default package */
/* loaded from: classes.dex */
public final class huw {
    public final String a;
    public final kzi b;
    public final kzi c;
    public final kzi d;
    public final kzi e;
    public final kzi f;
    public final kzi g;
    public final kzi h;
    public final long i;
    public final boolean j;
    public final int k;

    public huw() {
        throw null;
    }

    public static huv a() {
        huv huvVar = new huv(null);
        huvVar.f = (byte) (huvVar.f | 1);
        huvVar.c(0L);
        huvVar.g = 2;
        byte b = huvVar.f;
        huvVar.e = true;
        huvVar.f = (byte) (b | 12);
        return huvVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof huw) {
            huw huwVar = (huw) obj;
            if (this.a.equals(huwVar.a) && this.b.equals(huwVar.b) && this.c.equals(huwVar.c) && this.d.equals(huwVar.d) && this.e.equals(huwVar.e) && this.f.equals(huwVar.f) && this.g.equals(huwVar.g) && this.h.equals(huwVar.h) && this.i == huwVar.i) {
                int i = this.k;
                int i2 = huwVar.k;
                if (i != 0) {
                    if (i == i2 && this.j == huwVar.j) {
                        return true;
                    }
                } else {
                    throw null;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ 2040732332) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
        int i2 = this.k;
        a.J(i2);
        if (true != this.j) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.i;
        return ((((((((int) (j ^ (j >>> 32))) ^ (hashCode * (-721379959))) * 1000003) ^ i2) * 1000003) ^ 1237) * 1000003) ^ i;
    }

    public final String toString() {
        String str;
        int i = this.k;
        kzi kziVar = this.h;
        kzi kziVar2 = this.g;
        kzi kziVar3 = this.f;
        kzi kziVar4 = this.e;
        kzi kziVar5 = this.d;
        kzi kziVar6 = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar6);
        String valueOf3 = String.valueOf(kziVar5);
        String valueOf4 = String.valueOf(kziVar4);
        String valueOf5 = String.valueOf(kziVar3);
        String valueOf6 = String.valueOf(kziVar2);
        String valueOf7 = String.valueOf(kziVar);
        if (i != 1) {
            if (i != 2) {
                str = "null";
            } else {
                str = "ALL";
            }
        } else {
            str = "NONE";
        }
        long j = this.i;
        String str2 = this.a;
        boolean z = this.j;
        return "DownloadFileGroupRequest{groupName=" + str2 + ", accountOptional=" + valueOf + ", variantIdOptional=" + valueOf2 + ", contentTitleOptional=" + valueOf3 + ", contentTextOptional=" + valueOf4 + ", contentIntentOptional=" + valueOf5 + ", downloadConditionsOptional=" + valueOf6 + ", listenerOptional=" + valueOf7 + ", groupSizeBytes=0, groupSizeBytesLong=" + j + ", showNotifications=" + str + ", preserveZipDirectories=false, verifyIsolatedStructure=" + z + "}";
    }

    public huw(String str, kzi kziVar, kzi kziVar2, kzi kziVar3, kzi kziVar4, kzi kziVar5, kzi kziVar6, kzi kziVar7, long j, int i, boolean z) {
        this.a = str;
        this.b = kziVar;
        this.c = kziVar2;
        this.d = kziVar3;
        this.e = kziVar4;
        this.f = kziVar5;
        this.g = kziVar6;
        this.h = kziVar7;
        this.i = j;
        this.k = i;
        this.j = z;
    }
}
