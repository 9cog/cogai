package defpackage;
/* compiled from: PG */
/* renamed from: jkv  reason: default package */
/* loaded from: classes.dex */
public final class jkv {
    public final String a;
    public final String b;

    public jkv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jkv) {
            jkv jkvVar = (jkv) obj;
            if (this.a.equals(jkvVar.a) && this.b.equals(jkvVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ZipfileParams{downloadUrl=" + this.a + ", hashValueSha1=" + this.b + "}";
    }

    public jkv(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null downloadUrl");
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
            return;
        }
        throw new NullPointerException("Null hashValueSha1");
    }
}
