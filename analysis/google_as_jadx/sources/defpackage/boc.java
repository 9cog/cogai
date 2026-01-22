package defpackage;
/* compiled from: PG */
/* renamed from: boc  reason: default package */
/* loaded from: classes.dex */
public final class boc {
    public final String a;
    public final long b;
    public final efu c;
    public final boq d;
    public final bqi e;
    public final int f;
    public final String g;
    private final brb h;

    public boc(String str, long j, efu efuVar, boq boqVar, bqi bqiVar, int i, String str2, brb brbVar) {
        ogo.e(str, "requestId");
        ogo.e(str2, "languageTags");
        this.a = str;
        this.b = j;
        this.c = efuVar;
        this.d = boqVar;
        this.e = bqiVar;
        this.f = i;
        this.g = str2;
        this.h = brbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof boc)) {
            return false;
        }
        boc bocVar = (boc) obj;
        if (ogo.i(this.a, bocVar.a) && this.b == bocVar.b && ogo.i(this.c, bocVar.c) && ogo.i(this.d, bocVar.d) && ogo.i(this.e, bocVar.e) && this.f == bocVar.f && ogo.i(this.g, bocVar.g) && ogo.i(this.h, bocVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        efu efuVar = this.c;
        int i = 0;
        if (efuVar == null) {
            hashCode = 0;
        } else {
            hashCode = efuVar.hashCode();
        }
        int l = (((((((((((hashCode2 + a.l(this.b)) * 31) + hashCode) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g.hashCode()) * 31;
        brb brbVar = this.h;
        if (brbVar != null) {
            i = brbVar.hashCode();
        }
        return l + i;
    }

    public final String toString() {
        return "AutofillContext(requestId=" + this.a + ", timestampMs=" + this.b + ", deviceLocale=" + this.c + ", targetSlot=" + this.d + ", autofillId=" + this.e + ", maxSuggestions=" + this.f + ", languageTags=" + this.g + ", visualPropertySet=" + this.h + ")";
    }
}
