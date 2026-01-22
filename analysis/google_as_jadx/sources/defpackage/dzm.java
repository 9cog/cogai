package defpackage;
/* compiled from: PG */
/* renamed from: dzm  reason: default package */
/* loaded from: classes.dex */
public final class dzm {
    private String a;
    private boolean b;
    private boolean c;
    private byte d;

    public final dzn a() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new dzn(str, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" modelPath");
        }
        if ((this.d & 1) == 0) {
            sb.append(" canEnablePunctuations");
        }
        if ((this.d & 2) == 0) {
            sb.append(" canEnableApplicationDomain");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 2);
    }

    public final void c(boolean z) {
        this.b = z;
        this.d = (byte) (this.d | 1);
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null modelPath");
    }
}
