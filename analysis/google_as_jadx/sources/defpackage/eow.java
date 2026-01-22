package defpackage;
/* compiled from: PG */
/* renamed from: eow  reason: default package */
/* loaded from: classes.dex */
public final class eow {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public byte i;

    public final void a(boolean z) {
        this.a = z;
        this.i = (byte) (this.i | 1);
    }

    public final void b(boolean z) {
        this.e = z;
        this.i = (byte) (this.i | 16);
    }

    public final void c(boolean z) {
        this.c = z;
        this.i = (byte) (this.i | 4);
    }

    public final void d(boolean z) {
        this.d = z;
        this.i = (byte) (this.i | 8);
    }

    public final void e(boolean z) {
        this.b = z;
        this.i = (byte) (this.i | 2);
    }

    public final void f(boolean z) {
        this.f = z;
        this.i = (byte) (this.i | 32);
    }

    public final void g(boolean z) {
        this.g = z;
        this.i = (byte) (this.i | 64);
    }

    public final void h(boolean z) {
        this.h = z;
        this.i = (byte) (this.i | Byte.MIN_VALUE);
    }
}
