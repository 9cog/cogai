package defpackage;
/* compiled from: PG */
/* renamed from: drf  reason: default package */
/* loaded from: classes.dex */
public final class drf {
    private final long a;
    private final grq b;
    private final String c;
    private final String d;

    public drf(long j, grq grqVar, String str) {
        ogo.e(grqVar, "type");
        ogo.e(str, "language");
        this.a = j;
        this.b = grqVar;
        this.c = str;
        this.d = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof drf)) {
            return false;
        }
        drf drfVar = (drf) obj;
        if (this.a == drfVar.a && this.b == drfVar.b && ogo.i(this.c, drfVar.c) && ogo.i(this.d, drfVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((a.l(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "LiveTranslateConfigChangedEvent(timestampMillis=" + this.a + ", type=" + this.b + ", language=" + this.c + ", packageName=" + this.d + ")";
    }
}
