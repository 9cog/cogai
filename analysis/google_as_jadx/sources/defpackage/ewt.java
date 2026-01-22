package defpackage;
/* compiled from: PG */
/* renamed from: ewt  reason: default package */
/* loaded from: classes.dex */
public final class ewt {
    public final ewi a;
    public final ewe b;
    public final int c;
    private final ewg d;
    private final exa e;

    public ewt(ewi ewiVar, ewe eweVar, int i, ewg ewgVar, exa exaVar) {
        ogo.e(ewiVar, "echoAppTarget");
        ogo.e(eweVar, "container");
        ogo.e(ewgVar, "coordinates");
        ogo.e(exaVar, "span");
        this.a = ewiVar;
        this.b = eweVar;
        this.c = i;
        this.d = ewgVar;
        this.e = exaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewt)) {
            return false;
        }
        ewt ewtVar = (ewt) obj;
        if (ogo.i(this.a, ewtVar.a) && this.b == ewtVar.b && this.c == ewtVar.c && ogo.i(this.d, ewtVar.d) && ogo.i(this.e, ewtVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "LauncherItem(echoAppTarget=" + this.a + ", container=" + this.b + ", pageId=" + this.c + ", coordinates=" + this.d + ", span=" + this.e + ")";
    }
}
