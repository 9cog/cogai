package defpackage;
/* compiled from: PG */
/* renamed from: jau  reason: default package */
/* loaded from: classes.dex */
public final class jau {
    public final jat a;
    public final hjl b;

    public jau(jat jatVar, hjl hjlVar) {
        ogo.e(jatVar, "policyMode");
        this.a = jatVar;
        this.b = hjlVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jau)) {
            return false;
        }
        jau jauVar = (jau) obj;
        if (this.a == jauVar.a && ogo.i(this.b, jauVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "Config(policyMode=" + this.a + ", policyConformanceCheck=" + this.b + ")";
    }
}
