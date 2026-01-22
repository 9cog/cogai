package defpackage;
/* compiled from: PG */
/* renamed from: fvu  reason: default package */
/* loaded from: classes.dex */
public final class fvu extends doz {
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fvu(String str) {
        super(null);
        ogo.e(str, "name");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvu) && ogo.i(this.a, ((fvu) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PackageName(name=" + this.a + ")";
    }
}
