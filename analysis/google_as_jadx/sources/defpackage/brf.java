package defpackage;
/* compiled from: PG */
/* renamed from: brf  reason: default package */
/* loaded from: classes.dex */
public final class brf {
    public static final brf a = a(new dyt[0]);
    public final lgq b;

    public brf() {
        throw null;
    }

    public static brf a(dyt... dytVarArr) {
        return new brf(lgq.l(dytVarArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof brf) {
            return hie.T(this.b, ((brf) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.b.toString();
        return "AnnotatorOutputs{allowedEventAnnotations=" + obj + "}";
    }

    public brf(lgq lgqVar) {
        if (lgqVar == null) {
            throw new NullPointerException("Null allowedEventAnnotations");
        }
        this.b = lgqVar;
    }
}
