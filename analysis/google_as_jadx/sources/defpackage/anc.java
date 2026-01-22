package defpackage;
/* compiled from: PG */
/* renamed from: anc  reason: default package */
/* loaded from: classes.dex */
public final class anc {
    public static final anc a = new anc(0);
    public static final anc b = new anc(1);
    public static final anc c = new anc(2);
    public static final anc d = new anc(3);
    public final int e;

    public anc(int i) {
        this.e = i;
        if (i >= 0 && i < 4) {
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof anc) && this.e == ((anc) obj).e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e;
    }

    public final String toString() {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "unknown position:" + this.e;
                    }
                    return "bottom";
                }
                return "right";
            }
            return "top";
        }
        return "left";
    }
}
