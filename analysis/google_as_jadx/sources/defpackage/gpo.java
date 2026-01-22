package defpackage;
/* compiled from: PG */
/* renamed from: gpo  reason: default package */
/* loaded from: classes.dex */
final class gpo {
    public final mbc a;
    public final int b;

    public gpo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gpo) {
            gpo gpoVar = (gpo) obj;
            if (this.a.equals(gpoVar.a) && this.b == gpoVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "DownloadFutureAndVersion{downloadsFuture=" + obj + ", version=" + this.b + "}";
    }

    public gpo(mbc mbcVar, int i) {
        this.a = mbcVar;
        this.b = i;
    }
}
