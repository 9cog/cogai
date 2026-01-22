package defpackage;
/* compiled from: PG */
/* renamed from: ebu  reason: default package */
/* loaded from: classes.dex */
public final class ebu {
    public final ebl a;
    public final ebk b;
    private final int c;
    private final ebj d;
    private final String e;

    public ebu(ebl eblVar, int i, ebk ebkVar, ebj ebjVar, String str) {
        ogo.e(eblVar, "sdk");
        ogo.e(ebkVar, "flavor");
        ogo.e(ebjVar, "device");
        ogo.e(str, "cl");
        this.a = eblVar;
        this.c = i;
        this.b = ebkVar;
        this.d = ebjVar;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebu)) {
            return false;
        }
        ebu ebuVar = (ebu) obj;
        if (this.a == ebuVar.a && this.c == ebuVar.c && this.b == ebuVar.b && this.d == ebuVar.d && ogo.i(this.e, ebuVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.c) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "ProdBuildInfo(sdk=" + this.a + ", version=" + this.c + ", flavor=" + this.b + ", device=" + this.d + ", cl=" + this.e + ")";
    }
}
