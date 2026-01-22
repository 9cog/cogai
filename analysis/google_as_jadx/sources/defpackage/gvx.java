package defpackage;
/* compiled from: PG */
/* renamed from: gvx  reason: default package */
/* loaded from: classes.dex */
public final class gvx {
    public final Object a;
    public final lhz b;

    public gvx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gvx) {
            gvx gvxVar = (gvx) obj;
            if (this.a.equals(gvxVar.a) && this.b.equals(gvxVar.b)) {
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
        return "UnpackedViewSemanticsModel{rules=" + valueOf + ", packages=" + valueOf2 + "}";
    }

    public gvx(Object obj, lhz lhzVar) {
        this.a = obj;
        this.b = lhzVar;
    }
}
