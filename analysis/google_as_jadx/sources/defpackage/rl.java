package defpackage;
/* compiled from: PG */
/* renamed from: rl  reason: default package */
/* loaded from: classes.dex */
public final class rl extends ri {
    private boolean as;
    public float a = -1.0f;
    public int b = -1;
    public int c = -1;
    public rh d = this.K;
    public int ar = 0;

    public rl() {
        this.S.clear();
        this.S.add(this.d);
        int length = this.R.length;
        for (int i = 0; i < 6; i++) {
            this.R[i] = this.d;
        }
    }

    @Override // defpackage.ri
    public final rh K(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return null;
                    }
                }
            }
            if (this.ar != 0) {
                return null;
            }
            return this.d;
        }
        if (this.ar != 1) {
            return null;
        }
        return this.d;
    }

    @Override // defpackage.ri
    public final void R(boolean z) {
        if (this.U == null) {
            return;
        }
        int o = qz.o(this.d);
        if (this.ar == 1) {
            this.Z = o;
            this.aa = 0;
            x(this.U.h());
            C(0);
            return;
        }
        this.Z = 0;
        this.aa = o;
        C(this.U.j());
        x(0);
    }

    public final void a(int i) {
        this.d.e(i);
        this.as = true;
    }

    @Override // defpackage.ri
    public final void b(qz qzVar, boolean z) {
        boolean z2;
        ri riVar = this.U;
        if (riVar != null) {
            Object K = riVar.K(2);
            Object K2 = riVar.K(4);
            ri riVar2 = this.U;
            boolean z3 = true;
            if (riVar2 != null && riVar2.aq[0] == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.ar == 0) {
                K = riVar.K(3);
                K2 = riVar.K(5);
                if (riVar2 == null || riVar2.aq[1] != 2) {
                    z3 = false;
                }
                z2 = z3;
            }
            if (this.as) {
                rh rhVar = this.d;
                if (rhVar.c) {
                    rd b = qzVar.b(rhVar);
                    qzVar.f(b, this.d.a());
                    if (this.b != -1) {
                        if (z2) {
                            qzVar.g(qzVar.b(K2), b, 0, 5);
                        }
                    } else if (this.c != -1 && z2) {
                        rd b2 = qzVar.b(K2);
                        qzVar.g(b, qzVar.b(K), 0, 5);
                        qzVar.g(b2, b, 0, 5);
                    }
                    this.as = false;
                    return;
                }
            }
            if (this.b != -1) {
                rd b3 = qzVar.b(this.d);
                qzVar.m(b3, qzVar.b(K), this.b, 8);
                if (z2) {
                    qzVar.g(qzVar.b(K2), b3, 0, 5);
                }
            } else if (this.c != -1) {
                rd b4 = qzVar.b(this.d);
                rd b5 = qzVar.b(K2);
                qzVar.m(b4, b5, -this.c, 8);
                if (z2) {
                    qzVar.g(b4, qzVar.b(K), 0, 5);
                    qzVar.g(b5, b4, 0, 5);
                }
            } else if (this.a != -1.0f) {
                rd b6 = qzVar.b(this.d);
                rd b7 = qzVar.b(K2);
                float f = this.a;
                qy a = qzVar.a();
                a.e.g(b6, -1.0f);
                a.e.g(b7, f);
                qzVar.e(a);
            }
        }
    }

    public final void c(int i) {
        if (this.ar != i) {
            this.ar = i;
            this.S.clear();
            if (this.ar == 1) {
                this.d = this.J;
            } else {
                this.d = this.K;
            }
            this.S.add(this.d);
            int length = this.R.length;
            for (int i2 = 0; i2 < 6; i2++) {
                this.R[i2] = this.d;
            }
        }
    }

    @Override // defpackage.ri
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ri
    public final boolean e() {
        return this.as;
    }

    @Override // defpackage.ri
    public final boolean f() {
        return this.as;
    }
}
