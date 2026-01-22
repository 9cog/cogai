package defpackage;
/* compiled from: PG */
/* renamed from: eii  reason: default package */
/* loaded from: classes.dex */
public final class eii {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public byte e;

    public final void a(int i) {
        this.b = i;
        this.e = (byte) (this.e | 2);
    }

    public final void b(boolean z) {
        this.a = z;
        this.e = (byte) (this.e | 1);
    }

    public final void c(int i) {
        this.c = i;
        this.e = (byte) (this.e | 4);
    }

    public final void d(int i) {
        this.d = i;
        this.e = (byte) (this.e | 8);
    }
}
