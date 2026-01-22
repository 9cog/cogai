package defpackage;
/* compiled from: PG */
/* renamed from: jji  reason: default package */
/* loaded from: classes.dex */
public final class jji {
    public final int a;
    public final lhz b;
    public final jjj c;

    public jji() {
        throw null;
    }

    public final int a() {
        return this.c.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jji) {
            jji jjiVar = (jji) obj;
            if (this.a == jjiVar.a && this.b.equals(jjiVar.b) && this.c.equals(jjiVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.c.hashCode() ^ ((((i ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        jjj jjjVar = this.c;
        String obj = this.b.toString();
        String obj2 = jjjVar.toString();
        return "AppFlowEventIdentifier{eventId=" + this.a + ", loggerId=" + obj + ", clientId=" + obj2 + "}";
    }

    public jji(int i, lhz lhzVar, jjj jjjVar) {
        this.a = i;
        if (lhzVar == null) {
            throw new NullPointerException("Null loggerId");
        }
        this.b = lhzVar;
        if (jjjVar != null) {
            this.c = jjjVar;
            return;
        }
        throw new NullPointerException("Null clientId");
    }
}
