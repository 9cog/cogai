package defpackage;
/* compiled from: PG */
/* renamed from: ies  reason: default package */
/* loaded from: classes.dex */
public final class ies {
    public final lww a;
    public final lwo b;

    public ies() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ies) {
            ies iesVar = (ies) obj;
            if (this.a.equals(iesVar.a) && this.b.equals(iesVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        lwo lwoVar = this.b;
        String obj = this.a.toString();
        String obj2 = lwoVar.toString();
        return "FileGroupStatusWithDetails{fileGroupStatus=" + obj + ", fileGroupDetails=" + obj2 + "}";
    }

    public ies(lww lwwVar, lwo lwoVar) {
        if (lwwVar == null) {
            throw new NullPointerException("Null fileGroupStatus");
        }
        this.a = lwwVar;
        if (lwoVar != null) {
            this.b = lwoVar;
            return;
        }
        throw new NullPointerException("Null fileGroupDetails");
    }
}
