package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fho  reason: default package */
/* loaded from: classes.dex */
public final class fho implements ewl {
    private final Instant a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final String f;
    private final fhp g;
    private final int h;
    private final float i;
    private final ews j;
    private final byte[] k;

    public fho(Instant instant, String str, int i, int i2, int i3, String str2, fhp fhpVar, int i4, float f) {
        ogo.e(instant, "triggerTime");
        ogo.e(str, "query");
        ogo.e(str2, "docId");
        ogo.e(fhpVar, "docType");
        this.a = instant;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str2;
        this.g = fhpVar;
        this.h = i4;
        this.i = f;
        this.j = ews.PNB_AGGREGATION;
        this.k = new byte[0];
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.j;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.a;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        return ogy.y(this.f, i + ":" + str);
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fho)) {
            return false;
        }
        fho fhoVar = (fho) obj;
        if (ogo.i(this.a, fhoVar.a) && ogo.i(this.b, fhoVar.b) && this.c == fhoVar.c && this.d == fhoVar.d && this.e == fhoVar.e && ogo.i(this.f, fhoVar.f) && this.g == fhoVar.g && this.h == fhoVar.h && Float.compare(this.i, fhoVar.i) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + Float.floatToIntBits(this.i);
    }

    public final String toString() {
        return "PnbAggregationEvent(triggerTime=" + this.a + ", query=" + this.b + ", searchCounts=" + this.c + ", weekNumber=" + this.d + ", dayOfWeek=" + this.e + ", docId=" + this.f + ", docType=" + this.g + ", clicks=" + this.h + ", positionAdjustedImpressions=" + this.i + ")";
    }
}
