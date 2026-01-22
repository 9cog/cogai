package defpackage;

import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: byp  reason: default package */
/* loaded from: classes.dex */
public final class byp implements bou {
    private final String a;
    private final bqi b;
    private final long c;
    private final boolean d;

    public byp(String str, bqi bqiVar, long j, boolean z) {
        ogo.e(str, "componentName");
        this.a = str;
        this.b = bqiVar;
        this.c = j;
        this.d = z;
    }

    @Override // defpackage.bou
    public final void a(PrintWriter printWriter) {
        ogo.e(printWriter, "pw");
        printWriter.printf("  [%s] - [CALLBACK] slot=%s:%s res=%b\n", dys.a(this.c), this.a, this.b, Boolean.valueOf(this.d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof byp)) {
            return false;
        }
        byp bypVar = (byp) obj;
        if (ogo.i(this.a, bypVar.a) && ogo.i(this.b, bypVar.b) && this.c == bypVar.c && this.d == bypVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + a.l(this.c)) * 31) + a.g(this.d);
    }

    public final String toString() {
        return "LocalRequestCallbackInfo(componentName=" + this.a + ", autofillId=" + this.b + ", requestTimestampMs=" + this.c + ", result=" + this.d + ")";
    }
}
