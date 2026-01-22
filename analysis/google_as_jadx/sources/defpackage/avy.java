package defpackage;
/* compiled from: PG */
/* renamed from: avy  reason: default package */
/* loaded from: classes.dex */
public final class avy {
    public final String a;
    public final int b;
    public final int c;

    public avy(String str, int i, int i2) {
        ogo.e(str, "workSpecId");
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof avy)) {
            return false;
        }
        avy avyVar = (avy) obj;
        if (ogo.i(this.a, avyVar.a) && this.b == avyVar.b && this.c == avyVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return "SystemIdInfo(workSpecId=" + this.a + ", generation=" + this.b + ", systemId=" + this.c + ')';
    }
}
