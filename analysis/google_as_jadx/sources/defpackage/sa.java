package defpackage;
/* compiled from: PG */
/* renamed from: sa  reason: default package */
/* loaded from: classes.dex */
public final class sa extends sc {
    public final ru a;
    rv b;

    public sa(ri riVar) {
        super(riVar);
        ru ruVar = new ru(this);
        this.a = ruVar;
        this.b = null;
        this.h.l = 6;
        this.i.l = 7;
        ruVar.l = 8;
        this.f = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.sc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        ri riVar;
        rh rhVar;
        ri riVar2;
        ri riVar3;
        ri riVar4 = this.d;
        if (riVar4.e) {
            this.e.c(riVar4.h());
        }
        if (!this.e.i) {
            this.j = this.d.N();
            if (this.d.F) {
                this.b = new rv(this);
            }
            if (this.j != 3) {
                if (this.j == 4 && (riVar3 = this.d.U) != null && riVar3.N() == 1) {
                    int h = (riVar3.h() - this.d.K.b()) - this.d.M.b();
                    j(this.h, riVar3.i.h, this.d.K.b());
                    j(this.i, riVar3.i.i, -this.d.M.b());
                    this.e.c(h);
                    return;
                } else if (this.j == 1) {
                    this.e.c(this.d.h());
                }
            }
        } else if (this.j == 4 && (riVar = this.d.U) != null && riVar.N() == 1) {
            j(this.h, riVar.i.h, this.d.K.b());
            j(this.i, riVar.i.i, -this.d.M.b());
            return;
        }
        rv rvVar = this.e;
        if (rvVar.i) {
            ri riVar5 = this.d;
            if (riVar5.e) {
                rh[] rhVarArr = riVar5.R;
                rh rhVar2 = rhVarArr[2];
                rh rhVar3 = rhVar2.e;
                if (rhVar3 != null && rhVarArr[3].e != null) {
                    if (riVar5.I()) {
                        this.h.e = this.d.R[2].b();
                        this.i.e = -this.d.R[3].b();
                    } else {
                        ru k = k(this.d.R[2]);
                        if (k != null) {
                            j(this.h, k, this.d.R[2].b());
                        }
                        ru k2 = k(this.d.R[3]);
                        if (k2 != null) {
                            j(this.i, k2, -this.d.R[3].b());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    ri riVar6 = this.d;
                    if (riVar6.F) {
                        j(this.a, this.h, riVar6.ab);
                        return;
                    }
                    return;
                } else if (rhVar3 != null) {
                    ru k3 = k(rhVar2);
                    if (k3 != null) {
                        j(this.h, k3, this.d.R[2].b());
                        j(this.i, this.h, this.e.f);
                        ri riVar7 = this.d;
                        if (riVar7.F) {
                            j(this.a, this.h, riVar7.ab);
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    rh rhVar4 = rhVarArr[3];
                    if (rhVar4.e != null) {
                        ru k4 = k(rhVar4);
                        if (k4 != null) {
                            j(this.i, k4, -this.d.R[3].b());
                            j(this.h, this.i, -this.e.f);
                        }
                        ri riVar8 = this.d;
                        if (riVar8.F) {
                            j(this.a, this.h, riVar8.ab);
                            return;
                        }
                        return;
                    }
                    rh rhVar5 = rhVarArr[4];
                    if (rhVar5.e != null) {
                        ru k5 = k(rhVar5);
                        if (k5 != null) {
                            j(this.a, k5, 0);
                            j(this.h, this.a, -this.d.ab);
                            j(this.i, this.h, this.e.f);
                            return;
                        }
                        return;
                    } else if (!(riVar5 instanceof rm) && riVar5.U != null && riVar5.K(7).e == null) {
                        ri riVar9 = this.d;
                        j(this.h, riVar9.U.i.h, riVar9.l());
                        j(this.i, this.h, this.e.f);
                        ri riVar10 = this.d;
                        if (riVar10.F) {
                            j(this.a, this.h, riVar10.ab);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
        } else if (this.j == 3) {
            ri riVar11 = this.d;
            int i = riVar11.t;
            if (i != 2) {
                if (i == 3 && !riVar11.I()) {
                    ri riVar12 = this.d;
                    if (riVar12.s != 3) {
                        rv rvVar2 = riVar12.h.e;
                        this.e.k.add(rvVar2);
                        rvVar2.j.add(this.e);
                        rv rvVar3 = this.e;
                        rvVar3.b = true;
                        rvVar3.j.add(this.h);
                        this.e.j.add(this.i);
                    }
                }
            } else {
                ri riVar13 = riVar11.U;
                if (riVar13 != null) {
                    rv rvVar4 = riVar13.i.e;
                    rvVar.k.add(rvVar4);
                    rvVar4.j.add(this.e);
                    rv rvVar5 = this.e;
                    rvVar5.b = true;
                    rvVar5.j.add(this.h);
                    this.e.j.add(this.i);
                }
            }
            ri riVar14 = this.d;
            rh[] rhVarArr2 = riVar14.R;
            rh rhVar6 = rhVarArr2[2];
            rhVar = rhVar6.e;
            if (rhVar == null && rhVarArr2[3].e != null) {
                if (riVar14.I()) {
                    this.h.e = this.d.R[2].b();
                    this.i.e = -this.d.R[3].b();
                } else {
                    ru k6 = k(this.d.R[2]);
                    ru k7 = k(this.d.R[3]);
                    if (k6 != null) {
                        k6.a(this);
                    }
                    if (k7 != null) {
                        k7.a(this);
                    }
                    this.k = 4;
                }
                if (this.d.F) {
                    i(this.a, this.h, 1, this.b);
                }
            } else if (rhVar == null) {
                ru k8 = k(rhVar6);
                if (k8 != null) {
                    j(this.h, k8, this.d.R[2].b());
                    i(this.i, this.h, 1, this.e);
                    if (this.d.F) {
                        i(this.a, this.h, 1, this.b);
                    }
                    if (this.j == 3) {
                        ri riVar15 = this.d;
                        if (riVar15.X > 0.0f) {
                            rz rzVar = riVar15.h;
                            if (rzVar.j == 3) {
                                rzVar.e.j.add(this.e);
                                this.e.k.add(this.d.h.e);
                                this.e.a = this;
                            }
                        }
                    }
                }
            } else {
                rh rhVar7 = rhVarArr2[3];
                if (rhVar7.e != null) {
                    ru k9 = k(rhVar7);
                    if (k9 != null) {
                        j(this.i, k9, -this.d.R[3].b());
                        i(this.h, this.i, -1, this.e);
                        if (this.d.F) {
                            i(this.a, this.h, 1, this.b);
                        }
                    }
                } else {
                    rh rhVar8 = rhVarArr2[4];
                    if (rhVar8.e != null) {
                        ru k10 = k(rhVar8);
                        if (k10 != null) {
                            j(this.a, k10, 0);
                            i(this.h, this.a, -1, this.b);
                            i(this.i, this.h, 1, this.e);
                        }
                    } else if (!(riVar14 instanceof rm) && (riVar2 = riVar14.U) != null) {
                        j(this.h, riVar2.i.h, riVar14.l());
                        i(this.i, this.h, 1, this.e);
                        if (this.d.F) {
                            i(this.a, this.h, 1, this.b);
                        }
                        if (this.j == 3) {
                            ri riVar16 = this.d;
                            if (riVar16.X > 0.0f) {
                                rz rzVar2 = riVar16.h;
                                if (rzVar2.j == 3) {
                                    rzVar2.e.j.add(this.e);
                                    this.e.k.add(this.d.h.e);
                                    this.e.a = this;
                                }
                            }
                        }
                    }
                }
            }
            if (this.e.k.size() != 0) {
                this.e.c = true;
                return;
            }
            return;
        }
        rvVar.a(this);
        ri riVar142 = this.d;
        rh[] rhVarArr22 = riVar142.R;
        rh rhVar62 = rhVarArr22[2];
        rhVar = rhVar62.e;
        if (rhVar == null) {
        }
        if (rhVar == null) {
        }
        if (this.e.k.size() != 0) {
        }
    }

    @Override // defpackage.sc
    public final void c() {
        ru ruVar = this.h;
        if (ruVar.i) {
            this.d.aa = ruVar.f;
        }
    }

    @Override // defpackage.sc
    public final void d() {
        this.l = null;
        this.h.b();
        this.i.b();
        this.a.b();
        this.e.b();
        this.g = false;
    }

    @Override // defpackage.sc
    public final boolean e() {
        if (this.j != 3 || this.d.t == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.sc, defpackage.rs
    public final void f() {
        rv rvVar;
        float f;
        float f2;
        float f3;
        int i = this.k;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 3) {
                rv rvVar2 = this.e;
                if (rvVar2.c && !rvVar2.i && this.j == 3) {
                    ri riVar = this.d;
                    int i3 = riVar.t;
                    if (i3 != 2) {
                        if (i3 == 3) {
                            rv rvVar3 = riVar.h.e;
                            if (rvVar3.i) {
                                int i4 = riVar.Y;
                                if (i4 != -1) {
                                    if (i4 != 0) {
                                        f = rvVar3.f;
                                        f2 = riVar.X;
                                    } else {
                                        f3 = rvVar3.f * riVar.X;
                                        rvVar2.c((int) (f3 + 0.5f));
                                    }
                                } else {
                                    f = rvVar3.f;
                                    f2 = riVar.X;
                                }
                                f3 = f / f2;
                                rvVar2.c((int) (f3 + 0.5f));
                            }
                        }
                    } else {
                        ri riVar2 = riVar.U;
                        if (riVar2 != null) {
                            if (riVar2.i.e.i) {
                                rvVar2.c((int) ((rvVar.f * riVar.A) + 0.5f));
                            }
                        }
                    }
                }
                ru ruVar = this.h;
                if (ruVar.c) {
                    ru ruVar2 = this.i;
                    if (ruVar2.c) {
                        if (!ruVar.i || !ruVar2.i || !this.e.i) {
                            if (!this.e.i && this.j == 3) {
                                ri riVar3 = this.d;
                                if (riVar3.s == 0 && !riVar3.I()) {
                                    int i5 = ((ru) this.h.k.get(0)).f;
                                    ru ruVar3 = this.h;
                                    int i6 = i5 + ruVar3.e;
                                    int i7 = ((ru) this.i.k.get(0)).f + this.i.e;
                                    ruVar3.c(i6);
                                    this.i.c(i7);
                                    this.e.c(i7 - i6);
                                    return;
                                }
                            }
                            if (!this.e.i && this.j == 3 && this.c == 1 && this.h.k.size() > 0 && this.i.k.size() > 0) {
                                int i8 = ((ru) this.h.k.get(0)).f + this.h.e;
                                int i9 = ((ru) this.i.k.get(0)).f + this.i.e;
                                rv rvVar4 = this.e;
                                int i10 = i9 - i8;
                                int i11 = rvVar4.m;
                                if (i10 < i11) {
                                    rvVar4.c(i10);
                                } else {
                                    rvVar4.c(i11);
                                }
                            }
                            if (this.e.i && this.h.k.size() > 0 && this.i.k.size() > 0) {
                                ru ruVar4 = (ru) this.h.k.get(0);
                                ru ruVar5 = (ru) this.i.k.get(0);
                                int i12 = ruVar4.f;
                                ru ruVar6 = this.h;
                                int i13 = ruVar6.e + i12;
                                int i14 = ruVar5.f;
                                int i15 = this.i.e + i14;
                                float f4 = this.d.af;
                                if (ruVar4 == ruVar5) {
                                    f4 = 0.5f;
                                }
                                if (ruVar4 != ruVar5) {
                                    i14 = i15;
                                }
                                if (ruVar4 != ruVar5) {
                                    i12 = i13;
                                }
                                ruVar6.c((int) (i12 + 0.5f + (((i14 - i12) - this.e.f) * f4)));
                                this.i.c(this.h.f + this.e.f);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ri riVar4 = this.d;
            m(riVar4.K, riVar4.M, 1);
            return;
        }
        throw null;
    }

    public final void g() {
        this.g = false;
        this.h.b();
        this.h.i = false;
        this.i.b();
        this.i.i = false;
        this.a.b();
        this.a.i = false;
        this.e.i = false;
    }

    public final String toString() {
        return "VerticalRun ".concat(String.valueOf(this.d.ai));
    }
}
