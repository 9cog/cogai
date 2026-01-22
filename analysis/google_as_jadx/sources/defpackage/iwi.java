package defpackage;
/* compiled from: PG */
/* renamed from: iwi  reason: default package */
/* loaded from: classes.dex */
public final class iwi {
    public final String a;
    public final long b;
    public final ikz c;
    private final int d;

    public iwi(String str, long j, ikz ikzVar) {
        this.a = str;
        this.b = j;
        this.d = 2;
        this.c = ikzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwi)) {
            return false;
        }
        iwi iwiVar = (iwi) obj;
        if (!ogo.i(this.a, iwiVar.a) || this.b != iwiVar.b) {
            return false;
        }
        int i = iwiVar.d;
        if (ogo.i(this.c, iwiVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + ((int) this.b)) * 31) + 2) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "SuperpackConfig(name=" + this.a + ", quota=" + this.b + ", gcBehavior=2, downloadPriority=" + this.c + ")";
    }

    public iwi(String str, long j) {
        this(str, j, new iko(100, 0));
    }
}
