package defpackage;
/* compiled from: PG */
/* renamed from: gis  reason: default package */
/* loaded from: classes.dex */
public final class gis {
    public lgq a;
    public jpv b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;
    public mxk h;
    public boolean i;
    public boolean j;
    public boolean k;
    public hin l;
    public hip m;
    public boolean n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;

    public final void a(hin hinVar) {
        if (hinVar != null) {
            this.l = hinVar;
            return;
        }
        throw new NullPointerException("Null biasNameOptions");
    }

    public final void b(boolean z) {
        this.k = z;
        this.y |= 128;
    }

    public final void c(hip hipVar) {
        if (hipVar != null) {
            this.m = hipVar;
            return;
        }
        throw new NullPointerException("Null commandBiasingEmergencyFixConfig");
    }

    public final void d(boolean z) {
        this.x = z;
        this.y |= 262144;
    }

    public final void e(jpv jpvVar) {
        if (jpvVar != null) {
            this.b = jpvVar;
            return;
        }
        throw new NullPointerException("Null domainIdMap");
    }

    public final void f(boolean z) {
        this.r = z;
        this.y |= 4096;
    }

    public final void g(boolean z) {
        this.q = z;
        this.y |= 2048;
    }

    public final void h(boolean z) {
        this.c = z;
        this.y |= 1;
    }

    public final void i(lgq lgqVar) {
        if (lgqVar != null) {
            this.a = lgqVar;
            return;
        }
        throw new NullPointerException("Null firstPartyAppWhitelist");
    }

    public final void j(int i) {
        this.v = i;
        this.y |= 65536;
    }

    public final void k(int i) {
        this.o = i;
        this.y |= 512;
    }

    public final void l(int i) {
        this.p = i;
        this.y |= 1024;
    }

    public final void m(boolean z) {
        this.w = z;
        this.y |= 131072;
    }

    public final void n(mxk mxkVar) {
        if (mxkVar != null) {
            this.h = mxkVar;
            return;
        }
        throw new NullPointerException("Null onDeviceBiasingParams");
    }

    public final void o(boolean z) {
        this.j = z;
        this.y |= 64;
    }

    public final void p(boolean z) {
        this.i = z;
        this.y |= 32;
    }

    public final void q(boolean z) {
        this.g = z;
        this.y |= 16;
    }

    public final void r(boolean z) {
        this.n = z;
        this.y |= 256;
    }

    public final void s(boolean z) {
        this.f = z;
        this.y |= 8;
    }

    public final void t(int i) {
        this.e = i;
        this.y |= 4;
    }

    public final void u(boolean z) {
        this.d = z;
        this.y |= 2;
    }

    public final void v(boolean z) {
        this.u = z;
        this.y |= 32768;
    }

    public final void w(int i) {
        this.t = i;
        this.y |= 16384;
    }

    public final void x(int i) {
        this.s = i;
        this.y |= 8192;
    }
}
