package defpackage;
/* compiled from: PG */
/* renamed from: lqp  reason: default package */
/* loaded from: classes.dex */
public final class lqp {
    public final lru a;
    public final String b;

    public lqp(lru lruVar, String str) {
        lre.m(lruVar, "parser");
        this.a = lruVar;
        lre.m(str, "message");
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lqp) {
            lqp lqpVar = (lqp) obj;
            if (this.a.equals(lqpVar.a) && this.b.equals(lqpVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }
}
