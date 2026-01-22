package defpackage;
/* compiled from: PG */
/* renamed from: jsc  reason: default package */
/* loaded from: classes.dex */
public final class jsc {
    public int a;
    private int b;
    private byte c;

    public final jsd a() {
        int i;
        if (this.c == 1 && (i = this.a) != 0) {
            return new jsd(i, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == 0) {
            sb.append(" errorType");
        }
        if (this.c == 0) {
            sb.append(" errorCode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.b = i;
        this.c = (byte) 1;
    }

    public final gwy c() {
        if (this.c != 3) {
            StringBuilder sb = new StringBuilder();
            if ((this.c & 1) == 0) {
                sb.append(" left");
            }
            if ((this.c & 2) == 0) {
                sb.append(" right");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new gwy(this.b, this.a);
    }

    public final void d(int i) {
        this.b = i;
        this.c = (byte) (this.c | 1);
    }

    public final void e(int i) {
        this.a = i;
        this.c = (byte) (this.c | 2);
    }
}
