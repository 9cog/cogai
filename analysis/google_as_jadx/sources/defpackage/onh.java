package defpackage;
/* compiled from: PG */
/* renamed from: onh  reason: default package */
/* loaded from: classes.dex */
public final class onh {
    public static final ong a = new ong();
    public final Object b;

    public /* synthetic */ onh(Object obj) {
        this.b = obj;
    }

    public static final Object a(Object obj) {
        if (!(obj instanceof ong)) {
            return obj;
        }
        return null;
    }

    public static final boolean b(Object obj) {
        if (!(obj instanceof ong)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof onh) && ogo.i(this.b, ((onh) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.b;
        if (obj instanceof onf) {
            return ((onf) obj).toString();
        }
        return a.al(obj, "Value(", ")");
    }
}
