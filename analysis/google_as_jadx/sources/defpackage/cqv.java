package defpackage;
/* compiled from: PG */
/* renamed from: cqv  reason: default package */
/* loaded from: classes.dex */
final class cqv {
    public final String a;
    public final String b;

    public cqv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cqv) {
            cqv cqvVar = (cqv) obj;
            if (this.a.equals(cqvVar.a) && this.b.equals(cqvVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "TextSplit{punctuatedHead=" + this.a + ", tail=" + this.b + "}";
    }

    public cqv(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null punctuatedHead");
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
            return;
        }
        throw new NullPointerException("Null tail");
    }
}
