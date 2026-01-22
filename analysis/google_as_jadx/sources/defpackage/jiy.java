package defpackage;
/* compiled from: PG */
/* renamed from: jiy  reason: default package */
/* loaded from: classes.dex */
final class jiy {
    public final long a;
    private final jjt b;

    public jiy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jiy) {
            jiy jiyVar = (jiy) obj;
            if (this.b.equals(jiyVar.b) && this.a == jiyVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "RecentAppFlow{appFlow=" + obj + ", loggedTimeNanos=" + this.a + "}";
    }

    public jiy(jjt jjtVar, long j) {
        this.b = jjtVar;
        this.a = j;
    }
}
