package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: dpd  reason: default package */
/* loaded from: classes.dex */
public final class dpd {
    private final String a;
    private final String b;
    private final Instant c;
    private final long d;
    private final String e;

    public dpd(String str, String str2, Instant instant, long j, String str3) {
        ogo.e(str, "eventId");
        ogo.e(str2, "packageName");
        ogo.e(instant, "timestamp");
        ogo.e(str3, "className");
        this.a = str;
        this.b = str2;
        this.c = instant;
        this.d = j;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpd)) {
            return false;
        }
        dpd dpdVar = (dpd) obj;
        if (ogo.i(this.a, dpdVar.a) && ogo.i(this.b, dpdVar.b) && ogo.i(this.c, dpdVar.c) && this.d == dpdVar.d && ogo.i(this.e, dpdVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + a.l(this.d)) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "PecanLatencyAnalyticsEvent(eventId=" + this.a + ", packageName=" + this.b + ", timestamp=" + this.c + ", processingTimeMillis=" + this.d + ", className=" + this.e + ")";
    }
}
