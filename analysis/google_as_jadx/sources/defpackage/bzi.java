package defpackage;
/* compiled from: PG */
/* renamed from: bzi  reason: default package */
/* loaded from: classes.dex */
public final class bzi implements dyw {
    public static final dyt a = new dyu(bzi.class, "autofill_context_request");
    public final String b;
    public final long c;

    public bzi() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bzi) {
            bzi bziVar = (bzi) obj;
            if (this.b.equals(bziVar.b) && this.c == bziVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        return ((int) (j ^ (j >>> 32))) ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AFContextRequestEventAnnotation{autofillId=" + this.b + ", requestTimeMs=" + this.c + "}";
    }

    public bzi(String str, long j) {
        if (str == null) {
            throw new NullPointerException("Null autofillId");
        }
        this.b = str;
        this.c = j;
    }
}
