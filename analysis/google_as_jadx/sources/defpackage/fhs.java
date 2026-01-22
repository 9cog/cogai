package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fhs  reason: default package */
/* loaded from: classes.dex */
public final class fhs implements ewl {
    private final Instant a;
    private final int b;
    private final int c;
    private final float d;
    private final ews e;
    private final byte[] f;

    public fhs(Instant instant, int i, int i2, float f) {
        ogo.e(instant, "triggerTime");
        this.a = instant;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = ews.FA_SCORE_P_CORPUS;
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
        if (!(obj instanceof fhs)) {
            return false;
        }
        fhs fhsVar = (fhs) obj;
        if (ogo.i(this.a, fhsVar.a) && this.b == fhsVar.b && this.c == fhsVar.c && Float.compare(this.d, fhsVar.d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + Float.floatToIntBits(this.d);
    }

    public final String toString() {
        return "FaScorePCorpusEvent(triggerTime=" + this.a + ", resultType=" + this.b + ", queryLength=" + this.c + ", probability=" + this.d + ")";
    }
}
