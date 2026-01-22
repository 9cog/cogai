package defpackage;
/* compiled from: PG */
/* renamed from: izs  reason: default package */
/* loaded from: classes.dex */
public final class izs extends hie {
    public final String c;

    public izs(String str) {
        super(null);
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof izs) && ogo.i(this.c, ((izs) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Nested(name=" + this.c + ")";
    }
}
