package defpackage;
/* compiled from: PG */
/* renamed from: bzm  reason: default package */
/* loaded from: classes.dex */
public final class bzm implements dyw {
    public static final dyt a = new dyu(bzm.class, "autofill_request_processed");
    public static final dyt b = new dyu(bzm.class, "input_field_observed");
    public static final dyt c = new dyu(bzm.class, "input_field_updates");
    public final jcf d;

    public bzm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bzm) {
            return this.d.equals(((bzm) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ 1000003;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.d);
        return "ScreenContextAnnotation{screenContextEvent=" + valueOf + "}";
    }

    public bzm(jcf jcfVar) {
        this.d = jcfVar;
    }
}
