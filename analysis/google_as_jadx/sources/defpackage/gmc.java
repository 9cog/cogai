package defpackage;
/* compiled from: PG */
/* renamed from: gmc  reason: default package */
/* loaded from: classes.dex */
final class gmc extends gmq {
    public ncc a;
    public int b;
    private long c;
    private String d;
    private byte e;

    @Override // defpackage.gmq
    public final gmr a() {
        int i;
        String str;
        ncc nccVar;
        if (this.e == 1 && (i = this.b) != 0 && (str = this.d) != null && (nccVar = this.a) != null) {
            return new gmd(this.c, i, str, nccVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.e == 0) {
            sb.append(" timestampMs");
        }
        if (this.b == 0) {
            sb.append(" eventType");
        }
        if (this.d == null) {
            sb.append(" textInWindow");
        }
        if (this.a == null) {
            sb.append(" snapshot");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // defpackage.gmq
    public final void b(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("Null textInWindow");
    }

    @Override // defpackage.gmq
    public final void c(long j) {
        this.c = j;
        this.e = (byte) 1;
    }
}
