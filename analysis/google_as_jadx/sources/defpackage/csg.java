package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: csg  reason: default package */
/* loaded from: classes.dex */
public final class csg {
    public final String a;
    public final kzk b;
    private final long c;

    public csg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof csg) {
            csg csgVar = (csg) obj;
            if (this.a.equals(csgVar.a) && this.c == csgVar.c && this.b.equals(csgVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        kzk kzkVar = this.b;
        return ((((int) this.c) ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ kzkVar.hashCode();
    }

    public final String toString() {
        String obj = this.b.toString();
        return "SuperpackMetadata{name=" + this.a + ", quota=" + this.c + ", packsFilter=" + obj + "}";
    }

    public csg(String str, long j, kzk kzkVar) {
        this.a = str;
        this.c = j;
        this.b = kzkVar;
    }
}
