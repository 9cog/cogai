package defpackage;
/* compiled from: PG */
/* renamed from: ehu  reason: default package */
/* loaded from: classes.dex */
public final class ehu {
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public byte f;

    public final void a(boolean z) {
        this.e = z;
        this.f = (byte) (this.f | 16);
    }

    public final void b(boolean z) {
        this.c = z;
        this.f = (byte) (this.f | 4);
    }

    public final void c(boolean z) {
        this.d = z;
        this.f = (byte) (this.f | 8);
    }

    public final void d(boolean z) {
        this.b = z;
        this.f = (byte) (this.f | 2);
    }

    public final void e(int i) {
        this.a = i;
        this.f = (byte) (this.f | 1);
    }
}
