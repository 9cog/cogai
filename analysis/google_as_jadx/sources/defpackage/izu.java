package defpackage;
/* compiled from: PG */
/* renamed from: izu  reason: default package */
/* loaded from: classes.dex */
public final class izu extends hie {
    private final String c;

    public izu() {
        super(null);
        this.c = "android.os.IBinder";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof izu) && ogo.i(this.c, ((izu) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Opaque(name=" + this.c + ")";
    }
}
