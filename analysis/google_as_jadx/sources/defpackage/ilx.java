package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: ilx  reason: default package */
/* loaded from: classes.dex */
public final class ilx {
    public static final ilx a = new ilw().a();
    public final lgy b;

    public ilx() {
        throw null;
    }

    public static void d(String str, String str2, ClassCastException classCastException) {
        ((lpe) ((lpe) ((lpe) ilj.a.h()).i(classCastException)).j("com/google/android/libraries/micore/superpacks/base/PropertyBag", "logTypeWarning", 127, "PropertyBag.java")).G("Failed to find a property for name %s with type %s, returning default value", str, str2);
    }

    public final Object a(String str) {
        return this.b.get(str);
    }

    public final String b(String str, String str2) {
        Object obj = this.b.get(str);
        if (obj == null) {
            return str2;
        }
        try {
            return (String) obj;
        } catch (ClassCastException e) {
            d(str, "String", e);
            return str2;
        }
    }

    public final Set c() {
        return this.b.keySet();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ilx) {
            return hie.L(this.b, ((ilx) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ 1000003;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "PropertyBag{map=" + valueOf + "}";
    }

    public ilx(lgy lgyVar) {
        this.b = lgyVar;
    }
}
