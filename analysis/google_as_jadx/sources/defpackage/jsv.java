package defpackage;
/* compiled from: PG */
/* renamed from: jsv  reason: default package */
/* loaded from: classes.dex */
public final class jsv {
    public static final /* synthetic */ int b = 0;
    public final lgq a;

    static {
        int i = lgq.d;
        new jsv(lmc.a);
    }

    public jsv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jsv) {
            return hie.T(this.a, ((jsv) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "AlternativeSpans{alternativeSpans=" + obj + "}";
    }

    public jsv(lgq lgqVar) {
        if (lgqVar == null) {
            throw new NullPointerException("Null alternativeSpans");
        }
        this.a = lgqVar;
    }
}
