package defpackage;
/* compiled from: PG */
/* renamed from: hak  reason: default package */
/* loaded from: classes.dex */
final class hak {
    public final boolean a;
    public final lgy b;

    public hak() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hak) {
            hak hakVar = (hak) obj;
            if (this.a == hakVar.a && hie.L(this.b, hakVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.b.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "LabelResult{hasLabel=" + this.a + ", newLabels=" + obj + "}";
    }

    public hak(boolean z, lgy lgyVar) {
        this.a = z;
        if (lgyVar == null) {
            throw new NullPointerException("Null newLabels");
        }
        this.b = lgyVar;
    }
}
