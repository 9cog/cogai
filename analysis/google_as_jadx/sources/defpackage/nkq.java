package defpackage;
/* compiled from: PG */
/* renamed from: nkq  reason: default package */
/* loaded from: classes.dex */
public final class nkq {
    public static final nkq a = new nkq();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nkq nkqVar = (nkq) obj;
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 1;
    }

    public final String toString() {
        String hexString = Integer.toHexString(1);
        return "BindServiceFlags{" + hexString + "}";
    }
}
