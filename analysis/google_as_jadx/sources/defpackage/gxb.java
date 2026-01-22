package defpackage;
/* compiled from: PG */
/* renamed from: gxb  reason: default package */
/* loaded from: classes.dex */
public final class gxb {
    private boolean a;
    private boolean b;
    private byte c;

    public final gxc a() {
        if (this.c != 3) {
            StringBuilder sb = new StringBuilder();
            if ((this.c & 1) == 0) {
                sb.append(" individualChat");
            }
            if ((this.c & 2) == 0) {
                sb.append(" receivedOnly");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new gxc(this.a, this.b);
    }

    public final void b(boolean z) {
        this.a = z;
        this.c = (byte) (this.c | 1);
    }

    public final void c(boolean z) {
        this.b = z;
        this.c = (byte) (this.c | 2);
    }

    public final bzu d() {
        if (this.c != 3) {
            StringBuilder sb = new StringBuilder();
            if ((this.c & 1) == 0) {
                sb.append(" autofillEnabled");
            }
            if ((this.c & 2) == 0) {
                sb.append(" smartReplyEnabled");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new bzu(this.a, this.b);
    }

    public final void e(boolean z) {
        this.a = z;
        this.c = (byte) (this.c | 1);
    }

    public final void f(boolean z) {
        this.b = z;
        this.c = (byte) (this.c | 2);
    }
}
