package defpackage;
/* compiled from: PG */
/* renamed from: hxl  reason: default package */
/* loaded from: classes.dex */
public final class hxl {
    public final String a;
    public final kzi b;
    public final kzi c;

    public hxl() {
        throw null;
    }

    public static hxk a() {
        hxk hxkVar = new hxk(null);
        hxkVar.a = (byte) 1;
        return hxkVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hxl) {
            hxl hxlVar = (hxl) obj;
            if (this.a.equals(hxlVar.a) && this.b.equals(hxlVar.b) && this.c.equals(hxlVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332) * 1000003) ^ 1237;
    }

    public final String toString() {
        kzi kziVar = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(kziVar);
        return "RemoveFileGroupRequest{groupName=" + this.a + ", accountOptional=" + valueOf + ", variantIdOptional=" + valueOf2 + ", pendingOnly=false}";
    }

    public hxl(String str, kzi kziVar, kzi kziVar2) {
        this.a = str;
        this.b = kziVar;
        this.c = kziVar2;
    }
}
