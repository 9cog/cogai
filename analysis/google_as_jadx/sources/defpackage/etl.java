package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: etl  reason: default package */
/* loaded from: classes.dex */
public final class etl {
    public Integer a;
    public final long b;
    public final int c;
    public final int d;
    public final float e;

    public etl(Integer num, long j, int i, int i2, float f) {
        this.a = num;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = f;
    }

    public final fhs a() {
        Instant ofEpochMilli = Instant.ofEpochMilli(this.b);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new fhs(ofEpochMilli, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etl)) {
            return false;
        }
        etl etlVar = (etl) obj;
        if (ogo.i(this.a, etlVar.a) && this.b == etlVar.b && this.c == etlVar.c && this.d == etlVar.d && Float.compare(this.e, etlVar.e) == 0) {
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
        return (((((((hashCode * 31) + a.l(this.b)) * 31) + this.c) * 31) + this.d) * 31) + Float.floatToIntBits(this.e);
    }

    public final String toString() {
        Integer num = this.a;
        return "FaScorePCorpusEntity(id=" + num + ", triggerTime=" + this.b + ", resultType=" + this.c + ", queryLength=" + this.d + ", probability=" + this.e + ")";
    }

    public etl() {
        this(null, 0L, -1, -1, 0.0f);
    }
}
