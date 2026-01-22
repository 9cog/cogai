package defpackage;
/* compiled from: PG */
/* renamed from: fhv  reason: default package */
/* loaded from: classes.dex */
public final class fhv {
    public final String a;
    public final String b;
    private final fhu c;
    private final boolean d;
    private final String e;

    public fhv(fhu fhuVar, String str, String str2, boolean z, String str3) {
        ogo.e(fhuVar, "type");
        ogo.e(str, "title");
        this.c = fhuVar;
        this.a = str;
        this.b = str2;
        this.d = z;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhv)) {
            return false;
        }
        fhv fhvVar = (fhv) obj;
        if (this.c == fhvVar.c && ogo.i(this.a, fhvVar.a) && ogo.i(this.b, fhvVar.b) && this.d == fhvVar.d && ogo.i(this.e, fhvVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.c.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + a.g(this.d)) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "SearchSettingsConfig(type=" + this.c + ", title=" + this.a + ", key=" + this.b + ", enabled=" + this.d + ", packageName=" + this.e + ")";
    }
}
