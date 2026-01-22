package defpackage;
/* compiled from: PG */
/* renamed from: caq  reason: default package */
/* loaded from: classes.dex */
public final class caq {
    public String a;
    private long b;
    private boolean c;
    private cau d;
    private byte e;

    public final car a() {
        String str;
        cau cauVar;
        if (this.e == 3 && (str = this.a) != null && (cauVar = this.d) != null) {
            return new car(str, this.b, this.c, cauVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" requestId");
        }
        if ((this.e & 1) == 0) {
            sb.append(" historyTimestampMs");
        }
        if ((this.e & 2) == 0) {
            sb.append(" matchedRequest");
        }
        if (this.d == null) {
            sb.append(" userAction");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(long j) {
        this.b = j;
        this.e = (byte) (this.e | 1);
    }

    public final void c(boolean z) {
        this.c = z;
        this.e = (byte) (this.e | 2);
    }

    public final void d(cau cauVar) {
        if (cauVar != null) {
            this.d = cauVar;
            return;
        }
        throw new NullPointerException("Null userAction");
    }
}
