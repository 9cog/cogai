package defpackage;
/* compiled from: PG */
/* renamed from: gct  reason: default package */
/* loaded from: classes.dex */
public final class gct {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private long e;
    private byte f;

    public final gcu a() {
        if (this.f != 31) {
            StringBuilder sb = new StringBuilder();
            if ((this.f & 1) == 0) {
                sb.append(" killSwitchEnabled");
            }
            if ((this.f & 2) == 0) {
                sb.append(" longPressImageSearchEnabled");
            }
            if ((this.f & 4) == 0) {
                sb.append(" selectModeImageSearchEnabled");
            }
            if ((this.f & 8) == 0) {
                sb.append(" translateActionEnabled");
            }
            if ((this.f & 16) == 0) {
                sb.append(" minLensAgsaAppVersion");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new gcu(this.a, this.b, this.c, this.d, this.e);
    }

    public final void b(boolean z) {
        this.a = z;
        this.f = (byte) (this.f | 1);
    }

    public final void c(boolean z) {
        this.b = z;
        this.f = (byte) (this.f | 2);
    }

    public final void d(long j) {
        this.e = j;
        this.f = (byte) (this.f | 16);
    }

    public final void e(boolean z) {
        this.c = z;
        this.f = (byte) (this.f | 4);
    }

    public final void f(boolean z) {
        this.d = z;
        this.f = (byte) (this.f | 8);
    }
}
