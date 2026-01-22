package defpackage;
/* compiled from: PG */
/* renamed from: fti  reason: default package */
/* loaded from: classes.dex */
public final class fti {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private short m;

    public final ftj a() {
        if (this.m != 4095) {
            StringBuilder sb = new StringBuilder();
            if ((this.m & 1) == 0) {
                sb.append(" overviewEnabled");
            }
            if ((this.m & 2) == 0) {
                sb.append(" chipsEnabled");
            }
            if ((this.m & 4) == 0) {
                sb.append(" screenProcessorEnabled");
            }
            if ((this.m & 8) == 0) {
                sb.append(" debugChipEnabled");
            }
            if ((this.m & 16) == 0) {
                sb.append(" chipsVkpOcrEnabled");
            }
            if ((this.m & 32) == 0) {
                sb.append(" chipsContentCaptureEnabled");
            }
            if ((this.m & 64) == 0) {
                sb.append(" chipsVkpOcrFallbackEnabled");
            }
            if ((this.m & 128) == 0) {
                sb.append(" chipsVkpOcrBlacklistEnabled");
            }
            if ((this.m & 256) == 0) {
                sb.append(" chipsContentCaptureBlacklistEnabled");
            }
            if ((this.m & 512) == 0) {
                sb.append(" chipsTextEntityRankingMode");
            }
            if ((this.m & 1024) == 0) {
                sb.append(" chipsScreenMaxCharCount");
            }
            if ((this.m & 2048) == 0) {
                sb.append(" chipsBlockMaxCharCount");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new ftj(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    public final void b(int i) {
        this.l = i;
        this.m = (short) (this.m | 2048);
    }

    public final void c(boolean z) {
        this.i = z;
        this.m = (short) (this.m | 256);
    }

    public final void d(boolean z) {
        this.f = z;
        this.m = (short) (this.m | 32);
    }

    public final void e(boolean z) {
        this.b = z;
        this.m = (short) (this.m | 2);
    }

    public final void f(int i) {
        this.k = i;
        this.m = (short) (this.m | 1024);
    }

    public final void g(int i) {
        this.j = i;
        this.m = (short) (this.m | 512);
    }

    public final void h(boolean z) {
        this.h = z;
        this.m = (short) (this.m | 128);
    }

    public final void i(boolean z) {
        this.e = z;
        this.m = (short) (this.m | 16);
    }

    public final void j(boolean z) {
        this.g = z;
        this.m = (short) (this.m | 64);
    }

    public final void k(boolean z) {
        this.d = z;
        this.m = (short) (this.m | 8);
    }

    public final void l(boolean z) {
        this.a = z;
        this.m = (short) (this.m | 1);
    }

    public final void m(boolean z) {
        this.c = z;
        this.m = (short) (this.m | 4);
    }
}
