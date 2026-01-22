package defpackage;
/* compiled from: PG */
/* renamed from: gwz  reason: default package */
/* loaded from: classes.dex */
public final class gwz {
    public final String a;
    public final String b;

    public gwz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gwz) {
            gwz gwzVar = (gwz) obj;
            if (this.a.equals(gwzVar.a) && this.b.equals(gwzVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ContactTitle{contactName=" + this.a + ", title=" + this.b + "}";
    }

    public gwz(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
