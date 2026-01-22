package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ets  reason: default package */
/* loaded from: classes.dex */
public final class ets {
    public Integer a;
    public final long b;
    public final int c;
    public final String d;
    public final float e;

    public ets(Integer num, long j, int i, String str, float f) {
        ogo.e(str, "query");
        this.a = num;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = f;
    }

    public final fht a() {
        Instant ofEpochMilli = Instant.ofEpochMilli(this.b);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new fht(ofEpochMilli, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ets)) {
            return false;
        }
        ets etsVar = (ets) obj;
        if (ogo.i(this.a, etsVar.a) && this.b == etsVar.b && this.c == etsVar.c && ogo.i(this.d, etsVar.d) && Float.compare(this.e, etsVar.e) == 0) {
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
        return (((((((hashCode * 31) + a.l(this.b)) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + Float.floatToIntBits(this.e);
    }

    public final String toString() {
        Integer num = this.a;
        return "FaScorePQueryEntity(id=" + num + ", triggerTime=" + this.b + ", resultType=" + this.c + ", query=" + this.d + ", probability=" + this.e + ")";
    }

    public ets() {
        this(null, 0L, -1, "", 0.0f);
    }
}
