package defpackage;
/* compiled from: PG */
/* renamed from: kbm  reason: default package */
/* loaded from: classes.dex */
public final class kbm {
    public final String a;
    public final kbt b;
    private final String c;

    public kbm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kbm) {
            kbm kbmVar = (kbm) obj;
            if (this.a.equals(kbmVar.a) && this.c.equals(kbmVar.c) && this.b.equals(kbmVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "SurveyInternalEvent{sessionId=" + this.a + ", triggerId=" + this.c + ", surveyStyle=" + valueOf + "}";
    }

    public kbm(String str, String str2, kbt kbtVar) {
        this.a = str;
        this.c = str2;
        this.b = kbtVar;
    }
}
