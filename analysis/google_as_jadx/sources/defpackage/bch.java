package defpackage;
/* compiled from: PG */
/* renamed from: bch  reason: default package */
/* loaded from: classes.dex */
public final class bch {
    public Object a;
    public Object b;

    public final boolean equals(Object obj) {
        if (!(obj instanceof vq)) {
            return false;
        }
        vq vqVar = (vq) obj;
        if (!a.m(vqVar.a, this.a) || !a.m(vqVar.b, this.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.a;
        int i = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.b;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        return "Pair{" + valueOf + " " + valueOf2 + "}";
    }
}
