package defpackage;
/* compiled from: PG */
/* renamed from: fup  reason: default package */
/* loaded from: classes.dex */
public final class fup {
    private boolean a;
    private boolean b;
    private boolean c;
    private float d;
    private float e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;
    private int o;
    private String p;
    private String q;
    private long r;
    private long s;
    private int t;

    public final fuq a() {
        String str;
        String str2;
        if (this.t == 131071 && (str = this.p) != null && (str2 = this.q) != null) {
            return new fuq(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, str, str2, this.r, this.s);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.t & 1) == 0) {
            sb.append(" assistEnabled");
        }
        if ((this.t & 2) == 0) {
            sb.append(" superpacksDownloadEnabled");
        }
        if ((this.t & 4) == 0) {
            sb.append(" ocrFilterEnabled");
        }
        if ((this.t & 8) == 0) {
            sb.append(" ocrMaxAspectRatio");
        }
        if ((this.t & 16) == 0) {
            sb.append(" ocrChipsMaxAspectRatio");
        }
        if ((this.t & 32) == 0) {
            sb.append(" ocrMinHeightFilter");
        }
        if ((this.t & 64) == 0) {
            sb.append(" ocrMinDownscaleRes");
        }
        if ((this.t & 128) == 0) {
            sb.append(" gleamsDarkLaunchEnabled");
        }
        if ((this.t & 256) == 0) {
            sb.append(" gleamsEnabled");
        }
        if ((this.t & 512) == 0) {
            sb.append(" maxGleamsOnScreen");
        }
        if ((this.t & 1024) == 0) {
            sb.append(" assistTimeoutMs");
        }
        if ((this.t & 2048) == 0) {
            sb.append(" gleamsEnforceDailyLimit");
        }
        if ((this.t & 4096) == 0) {
            sb.append(" shouldCeaseGleams");
        }
        if ((this.t & 8192) == 0) {
            sb.append(" gleamsCeased");
        }
        if ((this.t & 16384) == 0) {
            sb.append(" gleamsUi");
        }
        if (this.p == null) {
            sb.append(" templateTableUrl");
        }
        if (this.q == null) {
            sb.append(" webrefModelUrl");
        }
        if ((this.t & 32768) == 0) {
            sb.append(" templateTableVersion");
        }
        if ((this.t & 65536) == 0) {
            sb.append(" webrefModelVersion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.a = z;
        this.t |= 1;
    }

    public final void c(int i) {
        this.k = i;
        this.t |= 1024;
    }

    public final void d(boolean z) {
        this.n = z;
        this.t |= 8192;
    }

    public final void e(boolean z) {
        this.h = z;
        this.t |= 128;
    }

    public final void f(boolean z) {
        this.i = z;
        this.t |= 256;
    }

    public final void g(boolean z) {
        this.l = z;
        this.t |= 2048;
    }

    public final void h(int i) {
        this.o = i;
        this.t |= 16384;
    }

    public final void i(int i) {
        this.j = i;
        this.t |= 512;
    }

    public final void j(float f) {
        this.e = f;
        this.t |= 16;
    }

    public final void k(boolean z) {
        this.c = z;
        this.t |= 4;
    }

    public final void l(float f) {
        this.d = f;
        this.t |= 8;
    }

    public final void m(int i) {
        this.g = i;
        this.t |= 64;
    }

    public final void n(int i) {
        this.f = i;
        this.t |= 32;
    }

    public final void o(boolean z) {
        this.m = z;
        this.t |= 4096;
    }

    public final void p(boolean z) {
        this.b = z;
        this.t |= 2;
    }

    public final void q(String str) {
        if (str != null) {
            this.p = str;
            return;
        }
        throw new NullPointerException("Null templateTableUrl");
    }

    public final void r(long j) {
        this.r = j;
        this.t |= 32768;
    }

    public final void s(String str) {
        if (str != null) {
            this.q = str;
            return;
        }
        throw new NullPointerException("Null webrefModelUrl");
    }

    public final void t(long j) {
        this.s = j;
        this.t |= 65536;
    }
}
