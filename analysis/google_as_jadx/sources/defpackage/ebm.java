package defpackage;
/* compiled from: PG */
/* renamed from: ebm  reason: default package */
/* loaded from: classes.dex */
public final class ebm {
    public final ebu a;
    private final boolean b;
    private final ebs c;

    public ebm(ebs ebsVar, ebu ebuVar) {
        ogo.e(ebsVar, "buildType");
        this.b = true;
        this.c = ebsVar;
        this.a = ebuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebm)) {
            return false;
        }
        ebm ebmVar = (ebm) obj;
        boolean z = ebmVar.b;
        if (this.c == ebmVar.c && ogo.i(this.a, ebmVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.c.hashCode() + 38161;
        ebu ebuVar = this.a;
        if (ebuVar == null) {
            hashCode = 0;
        } else {
            hashCode = ebuVar.hashCode();
        }
        return (hashCode2 * 31) + hashCode;
    }

    public final String toString() {
        return "BuildInfo(isOem=true, buildType=" + this.c + ", prodBuildInfo=" + this.a + ")";
    }
}
