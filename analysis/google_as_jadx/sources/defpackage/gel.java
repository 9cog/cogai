package defpackage;
/* compiled from: PG */
/* renamed from: gel  reason: default package */
/* loaded from: classes.dex */
public final class gel {
    public boolean a;
    public String b;
    public boolean c;
    public boolean d;
    public boolean e;
    public gcw f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public short n;

    public final void a(boolean z) {
        this.c = z;
        this.n = (short) (this.n | 2);
    }

    public final void b(boolean z) {
        this.d = z;
        this.n = (short) (this.n | 4);
    }

    public final void c(boolean z) {
        this.i = z;
        this.n = (short) (this.n | 64);
    }

    public final void d(boolean z) {
        this.j = z;
        this.n = (short) (this.n | 128);
    }

    public final void e(boolean z) {
        this.h = z;
        this.n = (short) (this.n | 32);
    }

    public final void f(boolean z) {
        this.k = z;
        this.n = (short) (this.n | 256);
    }

    public final void g(boolean z) {
        this.e = z;
        this.n = (short) (this.n | 8);
    }

    public final void h(boolean z) {
        this.l = z;
        this.n = (short) (this.n | 512);
    }

    public final void i(boolean z) {
        this.g = z;
        this.n = (short) (this.n | 16);
    }

    public final void j(boolean z) {
        this.a = z;
        this.n = (short) (this.n | 1);
    }

    public final void k(boolean z) {
        this.m = z;
        this.n = (short) (this.n | 1024);
    }

    public final void l(gcw gcwVar) {
        if (gcwVar != null) {
            this.f = gcwVar;
            return;
        }
        throw new NullPointerException("Null lensScreenshotFeatures");
    }

    public final void m(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null screenshotBoardingPassTsaPrecheckUrl");
    }
}
