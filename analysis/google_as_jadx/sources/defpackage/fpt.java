package defpackage;
/* compiled from: PG */
/* renamed from: fpt  reason: default package */
/* loaded from: classes.dex */
public class fpt {
    public final String a;
    public final lgq b;
    public final boolean c;

    public fpt() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fpt) {
            fpt fptVar = (fpt) obj;
            if (this.a.equals(fptVar.a) && hie.T(this.b, fptVar.b) && this.c == fptVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ (hashCode * 1000003);
    }

    public String toString() {
        String obj = this.b.toString();
        return "EntitySuggestionGroup{name=" + this.a + ", suggestions=" + obj + ", hiddenSuggestion=" + this.c + "}";
    }

    public fpt(String str, lgq lgqVar, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.a = str;
        if (lgqVar != null) {
            this.b = lgqVar;
            this.c = z;
            return;
        }
        throw new NullPointerException("Null suggestions");
    }
}
