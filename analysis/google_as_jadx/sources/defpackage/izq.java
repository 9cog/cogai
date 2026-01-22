package defpackage;
/* compiled from: PG */
/* renamed from: izq  reason: default package */
/* loaded from: classes.dex */
public final class izq extends hie {
    public final hie c;

    public izq(hie hieVar) {
        super(null);
        this.c = hieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof izq) && ogo.i(this.c, ((izq) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "List(itemFieldType=" + this.c + ")";
    }
}
