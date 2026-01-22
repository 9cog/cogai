package defpackage;
/* compiled from: PG */
/* renamed from: gcv  reason: default package */
/* loaded from: classes.dex */
public final class gcv {
    private boolean a;
    private long b;
    private boolean c;
    private byte d;

    public final gcw a() {
        if (this.d != 7) {
            StringBuilder sb = new StringBuilder();
            if ((this.d & 1) == 0) {
                sb.append(" killSwitchEnabled");
            }
            if ((this.d & 2) == 0) {
                sb.append(" minLensScreenshotsAgsaAppVersion");
            }
            if ((this.d & 4) == 0) {
                sb.append(" enableLensScreenshotsTranslateAction");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new gcw(this.a, this.b, this.c);
    }

    public final void b(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 4);
    }

    public final void c(boolean z) {
        this.a = z;
        this.d = (byte) (this.d | 1);
    }

    public final void d(long j) {
        this.b = j;
        this.d = (byte) (this.d | 2);
    }
}
