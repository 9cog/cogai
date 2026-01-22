package defpackage;
/* compiled from: PG */
/* renamed from: iyu  reason: default package */
/* loaded from: classes.dex */
public final class iyu extends hie {
    private final jac c;

    public iyu(jac jacVar) {
        super(null);
        this.c = jacVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof iyu) && ogo.i(this.c, ((iyu) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Reader(name=" + this.c + ")";
    }
}
