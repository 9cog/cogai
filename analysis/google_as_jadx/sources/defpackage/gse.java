package defpackage;
/* compiled from: PG */
/* renamed from: gse  reason: default package */
/* loaded from: classes.dex */
public final class gse {
    private String a;
    private int b;
    private long c;
    private int d;
    private boolean e;
    private int f;
    private int g;
    private byte h;

    public final gsf a() {
        String str;
        if (this.h == 63 && (str = this.a) != null) {
            return new gsf(str, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if ((this.h & 1) == 0) {
            sb.append(" usage");
        }
        if ((this.h & 2) == 0) {
            sb.append(" size");
        }
        if ((this.h & 4) == 0) {
            sb.append(" preference");
        }
        if ((this.h & 8) == 0) {
            sb.append(" isTarget");
        }
        if ((this.h & 16) == 0) {
            sb.append(" capability");
        }
        if ((this.h & 32) == 0) {
            sb.append(" useArea");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.f = i;
        this.h = (byte) (this.h | 16);
    }

    public final void c(boolean z) {
        this.e = z;
        this.h = (byte) (this.h | 8);
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null name");
    }

    public final void e(int i) {
        this.d = i;
        this.h = (byte) (this.h | 4);
    }

    public final void f(long j) {
        this.c = j;
        this.h = (byte) (this.h | 2);
    }

    public final void g(int i) {
        this.b = i;
        this.h = (byte) (this.h | 1);
    }

    public final void h(int i) {
        this.g = i;
        this.h = (byte) (this.h | 32);
    }
}
