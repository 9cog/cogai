package defpackage;
/* compiled from: PG */
/* renamed from: ent  reason: default package */
/* loaded from: classes.dex */
public final class ent {
    public final boolean a;
    public final int b;
    public final long c;
    public final String d;

    public ent(boolean z, int i, long j, String str) {
        ogo.e(str, "directoryReportKnownDirectoryNames");
        this.a = z;
        this.b = i;
        this.c = j;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ent)) {
            return false;
        }
        ent entVar = (ent) obj;
        if (this.a == entVar.a && this.b == entVar.b && this.c == entVar.c && ogo.i(this.d, entVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int g = a.g(this.a);
        String str = this.d;
        return (((((g * 31) + this.b) * 31) + a.l(this.c)) * 31) + str.hashCode();
    }

    public final String toString() {
        return "StorageStatsConfig(enableStorageStats=" + this.a + ", directoryReportSearchDepth=" + this.b + ", workerRepeatIntervalMinutes=" + this.c + ", directoryReportKnownDirectoryNames=" + this.d + ")";
    }
}
