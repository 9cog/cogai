package defpackage;
/* compiled from: PG */
/* renamed from: iww  reason: default package */
/* loaded from: classes.dex */
final class iww implements ixa {
    public final ixa a;
    private boolean b = false;
    private boolean c = true;

    public iww(ixa ixaVar) {
        this.a = ixaVar;
    }

    @Override // defpackage.ixa
    public final int a() {
        return this.a.a();
    }

    @Override // defpackage.ixa
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.ixa
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.ixa
    public final synchronized void d() {
        this.b = true;
        if (!this.c) {
            g();
        }
    }

    @Override // defpackage.ixa
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.ixa
    public final int f(byte[] bArr, int i, int i2) {
        return this.a.f(bArr, i, i2);
    }

    public final void g() {
        this.a.d();
    }

    public final synchronized void h() {
        this.b = false;
    }

    public final synchronized void i() {
        this.c = false;
    }

    public final synchronized boolean j() {
        return this.b;
    }
}
