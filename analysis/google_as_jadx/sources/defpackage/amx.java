package defpackage;
/* compiled from: PG */
/* renamed from: amx  reason: default package */
/* loaded from: classes.dex */
public final class amx {
    public static final amx a = new amx(0);
    public static final amx b = new amx(1);
    private final int c;

    private amx(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof amx) && this.c == ((amx) obj).c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c * 31;
    }

    public final String toString() {
        if (this.c != 0) {
            return "JUMP_CUT";
        }
        return "DEFAULT";
    }
}
