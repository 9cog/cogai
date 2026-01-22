package defpackage;
/* compiled from: PG */
/* renamed from: ebh  reason: default package */
/* loaded from: classes.dex */
public final class ebh implements dyw {
    public static final dyt a = new dyu(ebh.class, "autofill_observed_entities");
    public final lgq b;

    public ebh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ebh) {
            return hie.T(this.b, ((ebh) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.b.toString();
        return "AutofillObservedEntitiesAnnotation{value=" + obj + "}";
    }

    public ebh(lgq lgqVar) {
        if (lgqVar == null) {
            throw new NullPointerException("Null value");
        }
        this.b = lgqVar;
    }
}
