package defpackage;
/* compiled from: PG */
/* renamed from: awe  reason: default package */
/* loaded from: classes.dex */
public final class awe {
    public final String a;
    public final int b;

    public awe(String str, int i) {
        ogo.e(str, "workSpecId");
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awe)) {
            return false;
        }
        awe aweVar = (awe) obj;
        if (ogo.i(this.a, aweVar.a) && this.b == aweVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "WorkGenerationalId(workSpecId=" + this.a + ", generation=" + this.b + ')';
    }
}
