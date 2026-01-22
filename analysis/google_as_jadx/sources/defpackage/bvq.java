package defpackage;
/* compiled from: PG */
/* renamed from: bvq  reason: default package */
/* loaded from: classes.dex */
public final class bvq {
    public final ecm a;
    public final lhz b;

    public bvq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bvq) {
            bvq bvqVar = (bvq) obj;
            if (this.a.equals(bvqVar.a) && this.b.equals(bvqVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        lhz lhzVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(lhzVar);
        return "ScreenContextConfig{target=" + valueOf + ", supportedLocales=" + valueOf2 + "}";
    }

    public bvq(ecm ecmVar, lhz lhzVar) {
        this.a = ecmVar;
        this.b = lhzVar;
    }
}
