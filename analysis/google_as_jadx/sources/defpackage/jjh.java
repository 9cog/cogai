package defpackage;
/* compiled from: PG */
/* renamed from: jjh  reason: default package */
/* loaded from: classes.dex */
public final class jjh {
    private final String a;
    private final jis b;

    public jjh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjh) {
            jjh jjhVar = (jjh) obj;
            if (this.a.equals(jjhVar.a) && this.b.equals(jjhVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "NamedTracker{name=" + this.a + ", tracker=" + obj + "}";
    }

    public jjh(String str, jis jisVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.a = str;
        this.b = jisVar;
    }
}
