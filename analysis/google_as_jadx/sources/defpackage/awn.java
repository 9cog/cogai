package defpackage;
/* compiled from: PG */
/* renamed from: awn  reason: default package */
/* loaded from: classes.dex */
public final class awn {
    public final String a;
    public final aqg b;

    public awn(String str, aqg aqgVar) {
        ogo.e(str, "id");
        ogo.e(aqgVar, "state");
        this.a = str;
        this.b = aqgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awn)) {
            return false;
        }
        awn awnVar = (awn) obj;
        if (ogo.i(this.a, awnVar.a) && this.b == awnVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "IdAndState(id=" + this.a + ", state=" + this.b + ')';
    }
}
