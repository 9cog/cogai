package defpackage;
/* compiled from: PG */
/* renamed from: eqk  reason: default package */
/* loaded from: classes.dex */
public final class eqk implements dyw {
    public static final dyt a = new dyu(eqk.class, "app_switch_event");
    public final jbo b;

    public eqk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eqk) {
            return this.b.equals(((eqk) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.b.toString();
        return "AppSwitchAnnotation{value=" + obj + "}";
    }

    public eqk(jbo jboVar) {
        if (jboVar == null) {
            throw new NullPointerException("Null value");
        }
        this.b = jboVar;
    }
}
