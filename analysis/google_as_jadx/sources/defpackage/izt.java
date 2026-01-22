package defpackage;
/* compiled from: PG */
/* renamed from: izt  reason: default package */
/* loaded from: classes.dex */
public final class izt extends hie {
    public final hie c;

    public izt(hie hieVar) {
        super(null);
        this.c = hieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof izt) && ogo.i(this.c, ((izt) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Nullable(itemFieldType=" + this.c + ")";
    }
}
