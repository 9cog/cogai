package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eur  reason: default package */
/* loaded from: classes.dex */
public final class eur {
    public Integer a;
    public final long b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final String h;
    public final int i;
    public final float j;

    public eur(Integer num, long j, String str, int i, int i2, int i3, String str2, String str3, int i4, float f) {
        ogo.e(str, "query");
        ogo.e(str2, "docId");
        ogo.e(str3, "docType");
        this.a = num;
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = str2;
        this.h = str3;
        this.i = i4;
        this.j = f;
    }

    public final fho a() {
        Instant ofEpochMilli = Instant.ofEpochMilli(this.b);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new fho(ofEpochMilli, this.c, this.d, this.e, this.f, this.g, fhp.a(this.h), this.i, this.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eur)) {
            return false;
        }
        eur eurVar = (eur) obj;
        if (ogo.i(this.a, eurVar.a) && this.b == eurVar.b && ogo.i(this.c, eurVar.c) && this.d == eurVar.d && this.e == eurVar.e && this.f == eurVar.f && ogo.i(this.g, eurVar.g) && ogo.i(this.h, eurVar.h) && this.i == eurVar.i && Float.compare(this.j, eurVar.j) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j = this.b;
        String str = this.c;
        int l = (((((((((((hashCode * 31) + a.l(j)) * 31) + str.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode();
        return (((((l * 31) + this.h.hashCode()) * 31) + this.i) * 31) + Float.floatToIntBits(this.j);
    }

    public final String toString() {
        Integer num = this.a;
        return "PnbAggregationEntity(id=" + num + ", triggerTime=" + this.b + ", query=" + this.c + ", searchCounts=" + this.d + ", weekNumber=" + this.e + ", dayOfWeek=" + this.f + ", docId=" + this.g + ", docType=" + this.h + ", clicks=" + this.i + ", positionAdjustedImpressions=" + this.j + ")";
    }

    public eur() {
        this(null, 0L, "", -1, -1, -1, "", "", 0, 0.0f);
    }
}
