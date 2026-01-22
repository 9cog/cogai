package defpackage;

import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: car  reason: default package */
/* loaded from: classes.dex */
public final class car implements bou {
    private final String a;
    private final long b;
    private final boolean c;
    private final cau d;

    public car() {
        throw null;
    }

    public static caq b() {
        caq caqVar = new caq();
        caqVar.a = "POP-UP";
        caqVar.c(false);
        caqVar.d(cau.NONE);
        return caqVar;
    }

    @Override // defpackage.bou
    public final void a(PrintWriter printWriter) {
        String substring;
        String a = dys.a(this.b);
        if (this.a.length() <= 6) {
            substring = this.a;
        } else {
            String str = this.a;
            substring = str.substring(str.length() - 6);
        }
        printWriter.printf("  [%s] - id=%s ac=%s m=%b", a, substring, this.d, Boolean.valueOf(this.c));
        printWriter.println();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof car) {
            car carVar = (car) obj;
            if (this.a.equals(carVar.a) && this.b == carVar.b && this.c == carVar.c && this.d.equals(carVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.b;
        return this.d.hashCode() ^ (((((hashCode * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.d);
        return "LocalUserActionInfo{requestId=" + this.a + ", historyTimestampMs=" + this.b + ", matchedRequest=" + this.c + ", userAction=" + valueOf + "}";
    }

    public car(String str, long j, boolean z, cau cauVar) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = cauVar;
    }
}
