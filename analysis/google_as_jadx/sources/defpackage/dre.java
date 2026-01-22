package defpackage;
/* compiled from: PG */
/* renamed from: dre  reason: default package */
/* loaded from: classes.dex */
public final class dre {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final grp e;
    public final gro f;
    public final String g;

    public dre(long j, String str, grp grpVar, gro groVar) {
        ogo.e(str, "targetLanguage");
        ogo.e(grpVar, "type");
        ogo.e(groVar, "action");
        this.a = j;
        this.b = "";
        this.c = "";
        this.d = str;
        this.e = grpVar;
        this.f = groVar;
        this.g = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dre)) {
            return false;
        }
        dre dreVar = (dre) obj;
        if (this.a == dreVar.a && ogo.i(this.b, dreVar.b) && ogo.i(this.c, dreVar.c) && ogo.i(this.d, dreVar.d) && this.e == dreVar.e && this.f == dreVar.f && ogo.i(this.g, dreVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((a.l(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    public final String toString() {
        return "LiveTranslateChipEvent(timestampMillis=" + this.a + ", conversationId=" + this.b + ", sourceLanguage=" + this.c + ", targetLanguage=" + this.d + ", type=" + this.e + ", action=" + this.f + ", packageName=" + this.g + ")";
    }
}
