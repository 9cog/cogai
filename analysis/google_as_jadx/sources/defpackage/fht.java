package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fht  reason: default package */
/* loaded from: classes.dex */
public final class fht implements ewl {
    private final Instant a;
    private final int b;
    private final String c;
    private final float d;
    private final ews e;
    private final byte[] f;

    public fht(Instant instant, int i, String str, float f) {
        ogo.e(instant, "triggerTime");
        ogo.e(str, "query");
        this.a = instant;
        this.b = i;
        this.c = str;
        this.d = f;
        this.e = ews.FA_SCORE_P_QUERY;
        this.f = new byte[0];
    }

    @Override // defpackage.ewl
    public final ews a() {
        return this.e;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.a;
    }

    @Override // defpackage.ewl
    public final boolean c(String str, int i) {
        ogo.e(str, "packageName");
        return false;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fht)) {
            return false;
        }
        fht fhtVar = (fht) obj;
        if (ogo.i(this.a, fhtVar.a) && this.b == fhtVar.b && ogo.i(this.c, fhtVar.c) && Float.compare(this.d, fhtVar.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d);
    }

    public final String toString() {
        return "FaScorePQueryEvent(triggerTime=" + this.a + ", resultType=" + this.b + ", query=" + this.c + ", probability=" + this.d + ")";
    }
}
