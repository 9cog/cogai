package defpackage;
/* compiled from: PG */
/* renamed from: jiz  reason: default package */
/* loaded from: classes.dex */
final class jiz {
    private final String a;
    private final String b;

    public jiz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jiz) {
            jiz jizVar = (jiz) obj;
            if (this.a.equals(jizVar.a) && this.b.equals(jizVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Tag{tag=" + this.a + ", value=" + this.b + "}";
    }

    public jiz(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null tag");
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
            return;
        }
        throw new NullPointerException("Null value");
    }
}
