package defpackage;
/* compiled from: PG */
/* renamed from: boo  reason: default package */
/* loaded from: classes.dex */
public final class boo {
    public final lgq a;
    public final int b;
    public final lhz c;

    public boo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof boo) {
            boo booVar = (boo) obj;
            if (hie.T(this.a, booVar.a) && this.b == booVar.b && this.c.equals(booVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ ((lmi) this.c).c;
    }

    public final String toString() {
        lhz lhzVar = this.c;
        String obj = this.a.toString();
        String obj2 = lhzVar.toString();
        return "Ranking{rankedCandidates=" + obj + ", recommendedCandidatesCount=" + this.b + ", suppressionReasons=" + obj2 + "}";
    }

    public boo(lgq lgqVar, int i, lhz lhzVar) {
        if (lgqVar == null) {
            throw new NullPointerException("Null rankedCandidates");
        }
        this.a = lgqVar;
        this.b = i;
        if (lhzVar != null) {
            this.c = lhzVar;
            return;
        }
        throw new NullPointerException("Null suppressionReasons");
    }
}
