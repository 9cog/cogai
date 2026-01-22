package defpackage;
/* compiled from: PG */
/* renamed from: cqu  reason: default package */
/* loaded from: classes.dex */
final class cqu {
    public final String a;
    public final String b;

    public cqu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cqu) {
            cqu cquVar = (cqu) obj;
            if (this.a.equals(cquVar.a) && this.b.equals(cquVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "PunctuationResult{original=" + this.a + ", punctuated=" + this.b + "}";
    }

    public cqu(String str, String str2) {
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null punctuated");
        }
        this.b = str2;
    }
}
