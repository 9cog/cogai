package defpackage;
/* compiled from: PG */
/* renamed from: brg  reason: default package */
/* loaded from: classes.dex */
public class brg {
    public final bre a;
    public final bql b;
    public final brf c;

    public brg() {
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof brg) {
            brg brgVar = (brg) obj;
            if (this.a.equals(brgVar.a) && this.b.equals(brgVar.b) && this.c.equals(brgVar.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        brf brfVar = this.c;
        bql bqlVar = this.b;
        String obj = this.a.toString();
        String obj2 = bqlVar.toString();
        String obj3 = brfVar.toString();
        return "AnnotatorSpec{annotator=" + obj + ", trigger=" + obj2 + ", outputs=" + obj3 + "}";
    }

    public brg(bre breVar, bql bqlVar, brf brfVar) {
        this.a = breVar;
        this.b = bqlVar;
        this.c = brfVar;
    }
}
