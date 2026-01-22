package defpackage;
/* compiled from: PG */
/* renamed from: cal  reason: default package */
/* loaded from: classes.dex */
public final class cal {
    public final lgy a;
    public final boolean b;

    public cal() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cal) {
            cal calVar = (cal) obj;
            if (hie.L(this.a, calVar.a) && this.b == calVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ (hashCode * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "Scores{scores=" + valueOf + ", matchesLabel=" + this.b + "}";
    }

    public cal(lgy lgyVar, boolean z) {
        this.a = lgyVar;
        this.b = z;
    }
}
