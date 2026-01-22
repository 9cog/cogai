package defpackage;
/* compiled from: PG */
/* renamed from: kgn  reason: default package */
/* loaded from: classes.dex */
public final class kgn {
    public final kgs a;
    public final String b;

    public kgn() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kgn) {
            kgn kgnVar = (kgn) obj;
            if (this.a.equals(kgnVar.a) && this.b.equals(kgnVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "Configuration{pipelineConfig=" + obj + ", nativeLibraryName=" + this.b + "}";
    }

    public kgn(kgs kgsVar, String str) {
        if (kgsVar == null) {
            throw new NullPointerException("Null pipelineConfig");
        }
        this.a = kgsVar;
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null nativeLibraryName");
    }
}
