package defpackage;
/* compiled from: PG */
/* renamed from: jtt  reason: default package */
/* loaded from: classes.dex */
public final class jtt {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;
    public boolean f;
    public byte g;
    public int h;
    public int i;

    public final void a(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null callingPackageName");
    }

    public final void b(int i) {
        this.a = i;
        this.g = (byte) (this.g | 1);
    }

    public final void c() {
        this.g = (byte) (this.g | 8);
    }

    public final void d(boolean z) {
        this.d = z;
        this.g = (byte) (this.g | 2);
    }

    public final void e(boolean z) {
        this.e = z;
        this.g = (byte) (this.g | 4);
    }

    public final void f(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null locale");
    }

    public final void g(boolean z) {
        this.f = z;
        this.g = (byte) (this.g | 16);
    }

    public final void h(int i) {
        if (i != 0) {
            this.h = i;
            return;
        }
        throw new NullPointerException("Null recognizerMode");
    }
}
