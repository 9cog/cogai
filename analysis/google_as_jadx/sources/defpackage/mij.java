package defpackage;
/* compiled from: PG */
/* renamed from: mij  reason: default package */
/* loaded from: classes.dex */
public final class mij {
    public lgq a;
    public String b;
    private boolean c;
    private byte d;

    public final mio a() {
        lgq lgqVar;
        if (this.d == 1 && (lgqVar = this.a) != null) {
            return new mio(lgqVar, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" conversationActions");
        }
        if (this.d == 0) {
            sb.append(" sensitive");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.c = z;
        this.d = (byte) 1;
    }
}
