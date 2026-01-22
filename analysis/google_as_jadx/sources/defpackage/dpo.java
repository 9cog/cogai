package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: dpo  reason: default package */
/* loaded from: classes.dex */
public final class dpo {
    private final String a;
    private final String b;
    private final Instant c;

    public dpo(String str, String str2, Instant instant) {
        ogo.e(str, "eventId");
        ogo.e(str2, "packageName");
        ogo.e(instant, "timestamp");
        this.a = str;
        this.b = str2;
        this.c = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpo)) {
            return false;
        }
        dpo dpoVar = (dpo) obj;
        if (ogo.i(this.a, dpoVar.a) && ogo.i(this.b, dpoVar.b) && ogo.i(this.c, dpoVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "PecanUsageEvent(eventId=" + this.a + ", packageName=" + this.b + ", timestamp=" + this.c + ")";
    }
}
