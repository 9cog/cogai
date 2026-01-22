package defpackage;
/* compiled from: PG */
/* renamed from: aig  reason: default package */
/* loaded from: classes.dex */
public final class aig extends aih {
    private final akg a;

    public aig(ajm ajmVar, String str) {
        super(ajmVar, str);
        this.a = ajmVar.k(str);
    }

    @Override // defpackage.ajk
    public final double a(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final int b() {
        p();
        return 0;
    }

    @Override // defpackage.ajk
    public final long c(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final String d(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final String e(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final void f(int i, double d) {
        p();
        this.a.d(i, d);
    }

    @Override // defpackage.ajk
    public final void g(int i, long j) {
        p();
        this.a.e(i, j);
    }

    @Override // defpackage.ajk
    public final void h(int i) {
        p();
        this.a.f(i);
    }

    @Override // defpackage.ajk
    public final void i(int i, String str) {
        ogo.e(str, "value");
        p();
        this.a.g(i, str);
    }

    @Override // defpackage.ajk
    public final void j() {
        this.a.close();
        r();
    }

    @Override // defpackage.ajk
    public final boolean l(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final boolean m() {
        p();
        this.a.a.execute();
        return false;
    }

    @Override // defpackage.ajk
    public final byte[] n(int i) {
        p();
        wp.e(21, "no row");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final void o(byte[] bArr) {
        ogo.e(bArr, "value");
        p();
        this.a.c(5, bArr);
    }

    @Override // defpackage.ajk
    public final void k() {
    }
}
