package defpackage;
/* compiled from: PG */
/* renamed from: env  reason: default package */
/* loaded from: classes.dex */
public final class env {
    public final String a;
    public final long b;
    public final long c;

    public env(String str, long j) {
        ogo.e(str, "relativePath");
        this.a = str;
        this.b = j;
        this.c = j / 1000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof env)) {
            return false;
        }
        env envVar = (env) obj;
        if (ogo.i(this.a, envVar.a) && this.b == envVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + a.l(this.b);
    }

    public final String toString() {
        return "DirectoryStats(relativePath=" + this.a + ", byteSize=" + this.b + ")";
    }
}
