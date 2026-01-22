package defpackage;
/* compiled from: PG */
/* renamed from: csy  reason: default package */
/* loaded from: classes.dex */
final class csy {
    public final String a;
    public final int b;

    public csy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof csy) {
            csy csyVar = (csy) obj;
            if (this.a.equals(csyVar.a) && this.b == csyVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "VersionedResource{path=" + this.a + ", version=" + this.b + "}";
    }

    public csy(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
