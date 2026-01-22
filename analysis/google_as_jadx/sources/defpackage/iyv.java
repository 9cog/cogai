package defpackage;
/* compiled from: PG */
/* renamed from: iyv  reason: default package */
/* loaded from: classes.dex */
public final class iyv extends hie {
    private final jac c;

    public iyv(jac jacVar) {
        super(null);
        this.c = jacVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof iyv) && ogo.i(this.c, ((iyv) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Writer(name=" + this.c + ")";
    }
}
