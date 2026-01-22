package defpackage;
/* compiled from: PG */
/* renamed from: rz  reason: default package */
/* loaded from: classes.dex */
public final class rz extends sc {
    private static final int[] a = new int[2];

    public rz(ri riVar) {
        super(riVar);
        this.h.l = 4;
        this.i.l = 5;
        this.f = 0;
    }

    private static final void n(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i4 - i3;
        int i7 = i2 - i;
        if (i5 != -1) {
            if (i5 != 0) {
                iArr[0] = i7;
                iArr[1] = (int) ((i7 * f) + 0.5f);
                return;
            }
            iArr[0] = (int) ((i6 * f) + 0.5f);
            iArr[1] = i6;
            return;
        }
        float f2 = (i7 / f) + 0.5f;
        int i8 = (int) ((i6 * f) + 0.5f);
        if (i8 <= i7) {
            iArr[0] = i8;
            iArr[1] = i6;
            return;
        }
        int i9 = (int) f2;
        if (i9 <= i6) {
            iArr[0] = i7;
            iArr[1] = i9;
        }
    }

    @Override // defpackage.sc
    public final void b() {
        ri riVar;
        ri riVar2;
        ri riVar3;
        ri riVar4 = this.d;
        if (riVar4.e) {
            this.e.c(riVar4.j());
        }
        if (!this.e.i) {
            int M = this.d.M();
            this.j = M;
            if (M != 3) {
                if (this.j == 4 && (riVar3 = this.d.U) != null && (riVar3.M() == 1 || riVar3.M() == 4)) {
                    int j = (riVar3.j() - this.d.J.b()) - this.d.L.b();
                    j(this.h, riVar3.h.h, this.d.J.b());
                    j(this.i, riVar3.h.i, -this.d.L.b());
                    this.e.c(j);
                    return;
                } else if (this.j == 1) {
                    this.e.c(this.d.j());
                }
            }
        } else if (this.j == 4 && (riVar = this.d.U) != null && (riVar.M() == 1 || riVar.M() == 4)) {
            j(this.h, riVar.h.h, this.d.J.b());
            j(this.i, riVar.h.i, -this.d.L.b());
            return;
        }
        rv rvVar = this.e;
        if (rvVar.i) {
            ri riVar5 = this.d;
            if (riVar5.e) {
                rh[] rhVarArr = riVar5.R;
                rh rhVar = rhVarArr[0];
                rh rhVar2 = rhVar.e;
                if (rhVar2 != null && rhVarArr[1].e != null) {
                    if (riVar5.H()) {
                        this.h.e = this.d.R[0].b();
                        this.i.e = -this.d.R[1].b();
                        return;
                    }
                    ru k = k(this.d.R[0]);
                    if (k != null) {
                        j(this.h, k, this.d.R[0].b());
                    }
                    ru k2 = k(this.d.R[1]);
                    if (k2 != null) {
                        j(this.i, k2, -this.d.R[1].b());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                } else if (rhVar2 != null) {
                    ru k3 = k(rhVar);
                    if (k3 != null) {
                        j(this.h, k3, this.d.R[0].b());
                        j(this.i, this.h, this.e.f);
                        return;
                    }
                    return;
                } else {
                    rh rhVar3 = rhVarArr[1];
                    if (rhVar3.e != null) {
                        ru k4 = k(rhVar3);
                        if (k4 != null) {
                            j(this.i, k4, -this.d.R[1].b());
                            j(this.h, this.i, -this.e.f);
                            return;
                        }
                        return;
                    } else if (!(riVar5 instanceof rm) && riVar5.U != null && riVar5.K(7).e == null) {
                        ri riVar6 = this.d;
                        j(this.h, riVar6.U.h.h, riVar6.k());
                        j(this.i, this.h, this.e.f);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (this.j == 3) {
            ri riVar7 = this.d;
            int i = riVar7.s;
            if (i != 2) {
                if (i == 3) {
                    if (riVar7.t == 3) {
                        this.h.a = this;
                        this.i.a = this;
                        sa saVar = riVar7.i;
                        saVar.h.a = this;
                        saVar.i.a = this;
                        rvVar.a = this;
                        if (riVar7.I()) {
                            this.e.k.add(this.d.i.e);
                            this.d.i.e.j.add(this.e);
                            sa saVar2 = this.d.i;
                            saVar2.e.a = this;
                            this.e.k.add(saVar2.h);
                            this.e.k.add(this.d.i.i);
                            this.d.i.h.j.add(this.e);
                            this.d.i.i.j.add(this.e);
                        } else if (this.d.H()) {
                            this.d.i.e.k.add(this.e);
                            this.e.j.add(this.d.i.e);
                        } else {
                            this.d.i.e.k.add(this.e);
                        }
                    } else {
                        rv rvVar2 = riVar7.i.e;
                        rvVar.k.add(rvVar2);
                        rvVar2.j.add(this.e);
                        this.d.i.h.j.add(this.e);
                        this.d.i.i.j.add(this.e);
                        rv rvVar3 = this.e;
                        rvVar3.b = true;
                        rvVar3.j.add(this.h);
                        this.e.j.add(this.i);
                        this.h.k.add(this.e);
                        this.i.k.add(this.e);
                    }
                }
            } else {
                ri riVar8 = riVar7.U;
                if (riVar8 != null) {
                    rv rvVar4 = riVar8.i.e;
                    rvVar.k.add(rvVar4);
                    rvVar4.j.add(this.e);
                    rv rvVar5 = this.e;
                    rvVar5.b = true;
                    rvVar5.j.add(this.h);
                    this.e.j.add(this.i);
                }
            }
        }
        ri riVar9 = this.d;
        rh[] rhVarArr2 = riVar9.R;
        rh rhVar4 = rhVarArr2[0];
        rh rhVar5 = rhVar4.e;
        if (rhVar5 != null && rhVarArr2[1].e != null) {
            if (riVar9.H()) {
                this.h.e = this.d.R[0].b();
                this.i.e = -this.d.R[1].b();
                return;
            }
            ru k5 = k(this.d.R[0]);
            ru k6 = k(this.d.R[1]);
            if (k5 != null) {
                k5.a(this);
            }
            if (k6 != null) {
                k6.a(this);
            }
            this.k = 4;
        } else if (rhVar5 != null) {
            ru k7 = k(rhVar4);
            if (k7 != null) {
                j(this.h, k7, this.d.R[0].b());
                i(this.i, this.h, 1, this.e);
            }
        } else {
            rh rhVar6 = rhVarArr2[1];
            if (rhVar6.e != null) {
                ru k8 = k(rhVar6);
                if (k8 != null) {
                    j(this.i, k8, -this.d.R[1].b());
                    i(this.h, this.i, -1, this.e);
                }
            } else if (!(riVar9 instanceof rm) && (riVar2 = riVar9.U) != null) {
                j(this.h, riVar2.h.h, riVar9.k());
                i(this.i, this.h, 1, this.e);
            }
        }
    }

    @Override // defpackage.sc
    public final void c() {
        ru ruVar = this.h;
        if (ruVar.i) {
            this.d.Z = ruVar.f;
        }
    }

    @Override // defpackage.sc
    public final void d() {
        this.l = null;
        this.h.b();
        this.i.b();
        this.e.b();
        this.g = false;
    }

    @Override // defpackage.sc
    public final boolean e() {
        if (this.j != 3 || this.d.s == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.sc, defpackage.rs
    public final void f() {
        rv rvVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        float f3;
        int i = this.k;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 3) {
                rv rvVar2 = this.e;
                if (!rvVar2.i && this.j == 3) {
                    ri riVar = this.d;
                    int i3 = riVar.s;
                    if (i3 != 2) {
                        if (i3 == 3) {
                            int i4 = riVar.t;
                            if (i4 != 0 && i4 != 3) {
                                int i5 = riVar.Y;
                                if (i5 != -1) {
                                    if (i5 != 0) {
                                        f = riVar.i.e.f;
                                        f2 = riVar.X;
                                    } else {
                                        f3 = riVar.i.e.f / riVar.X;
                                        rvVar2.c((int) (f3 + 0.5f));
                                    }
                                } else {
                                    f = riVar.i.e.f;
                                    f2 = riVar.X;
                                }
                                f3 = f * f2;
                                rvVar2.c((int) (f3 + 0.5f));
                            } else {
                                sa saVar = riVar.i;
                                ru ruVar = saVar.h;
                                ru ruVar2 = saVar.i;
                                if (riVar.J.e != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (riVar.K.e != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (riVar.L.e != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (riVar.M.e != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                int i6 = riVar.Y;
                                if (z && z2 && z3 && z4) {
                                    float f4 = riVar.X;
                                    if (ruVar.i && ruVar2.i) {
                                        ru ruVar3 = this.h;
                                        if (ruVar3.c && this.i.c) {
                                            int i7 = ((ru) ruVar3.k.get(0)).f + this.h.e;
                                            int i8 = ((ru) this.i.k.get(0)).f - this.i.e;
                                            int i9 = ruVar.f + ruVar.e;
                                            int i10 = ruVar2.f - ruVar2.e;
                                            int[] iArr = a;
                                            n(iArr, i7, i8, i9, i10, f4, i6);
                                            this.e.c(iArr[0]);
                                            this.d.i.e.c(iArr[1]);
                                            return;
                                        }
                                        return;
                                    }
                                    ru ruVar4 = this.h;
                                    if (ruVar4.i) {
                                        ru ruVar5 = this.i;
                                        if (ruVar5.i) {
                                            if (ruVar.c && ruVar2.c) {
                                                int i11 = ruVar4.f + ruVar4.e;
                                                int i12 = ruVar5.f - ruVar5.e;
                                                int i13 = ((ru) ruVar.k.get(0)).f + ruVar.e;
                                                int i14 = ((ru) ruVar2.k.get(0)).f - ruVar2.e;
                                                int[] iArr2 = a;
                                                n(iArr2, i11, i12, i13, i14, f4, i6);
                                                this.e.c(iArr2[0]);
                                                this.d.i.e.c(iArr2[1]);
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                    ru ruVar6 = this.h;
                                    if (ruVar6.c && this.i.c && ruVar.c && ruVar2.c) {
                                        int i15 = ((ru) ruVar6.k.get(0)).f + this.h.e;
                                        int i16 = ((ru) this.i.k.get(0)).f - this.i.e;
                                        int i17 = ((ru) ruVar.k.get(0)).f + ruVar.e;
                                        int i18 = ((ru) ruVar2.k.get(0)).f - ruVar2.e;
                                        int[] iArr3 = a;
                                        n(iArr3, i15, i16, i17, i18, f4, i6);
                                        this.e.c(iArr3[0]);
                                        this.d.i.e.c(iArr3[1]);
                                    } else {
                                        return;
                                    }
                                } else if (z && z3) {
                                    ru ruVar7 = this.h;
                                    if (ruVar7.c && this.i.c) {
                                        float f5 = riVar.X;
                                        int i19 = (((ru) this.i.k.get(0)).f - this.i.e) - (((ru) ruVar7.k.get(0)).f + this.h.e);
                                        if (i6 != -1 && i6 != 0) {
                                            int h = h(i19, 0);
                                            int i20 = (int) ((h / f5) + 0.5f);
                                            int h2 = h(i20, 1);
                                            if (i20 != h2) {
                                                h = (int) ((h2 * f5) + 0.5f);
                                            }
                                            this.e.c(h);
                                            this.d.i.e.c(h2);
                                        } else {
                                            int h3 = h(i19, 0);
                                            int i21 = (int) ((h3 * f5) + 0.5f);
                                            int h4 = h(i21, 1);
                                            if (i21 != h4) {
                                                h3 = (int) ((h4 / f5) + 0.5f);
                                            }
                                            this.e.c(h3);
                                            this.d.i.e.c(h4);
                                        }
                                    } else {
                                        return;
                                    }
                                } else if (z2 && z4) {
                                    if (ruVar.c && ruVar2.c) {
                                        float f6 = riVar.X;
                                        int i22 = (((ru) ruVar2.k.get(0)).f - ruVar2.e) - (((ru) ruVar.k.get(0)).f + ruVar.e);
                                        if (i6 != 0) {
                                            int h5 = h(i22, 1);
                                            int i23 = (int) ((h5 / f6) + 0.5f);
                                            int h6 = h(i23, 0);
                                            if (i23 != h6) {
                                                h5 = (int) ((h6 * f6) + 0.5f);
                                            }
                                            this.e.c(h6);
                                            this.d.i.e.c(h5);
                                        } else {
                                            int h7 = h(i22, 1);
                                            int i24 = (int) ((h7 * f6) + 0.5f);
                                            int h8 = h(i24, 0);
                                            if (i24 != h8) {
                                                h7 = (int) ((h8 / f6) + 0.5f);
                                            }
                                            this.e.c(h8);
                                            this.d.i.e.c(h7);
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        ri riVar2 = riVar.U;
                        if (riVar2 != null) {
                            if (riVar2.h.e.i) {
                                rvVar2.c((int) ((rvVar.f * riVar.x) + 0.5f));
                            }
                        }
                    }
                }
                ru ruVar8 = this.h;
                if (ruVar8.c) {
                    ru ruVar9 = this.i;
                    if (ruVar9.c) {
                        if (!ruVar8.i || !ruVar9.i || !this.e.i) {
                            if (!this.e.i && this.j == 3) {
                                ri riVar3 = this.d;
                                if (riVar3.s == 0 && !riVar3.H()) {
                                    int i25 = ((ru) this.h.k.get(0)).f;
                                    ru ruVar10 = this.h;
                                    int i26 = i25 + ruVar10.e;
                                    int i27 = ((ru) this.i.k.get(0)).f + this.i.e;
                                    ruVar10.c(i26);
                                    this.i.c(i27);
                                    this.e.c(i27 - i26);
                                    return;
                                }
                            }
                            if (!this.e.i && this.j == 3 && this.c == 1 && this.h.k.size() > 0 && this.i.k.size() > 0) {
                                int min = Math.min((((ru) this.i.k.get(0)).f + this.i.e) - (((ru) this.h.k.get(0)).f + this.h.e), this.e.m);
                                ri riVar4 = this.d;
                                int i28 = riVar4.w;
                                int max = Math.max(riVar4.v, min);
                                if (i28 > 0) {
                                    max = Math.min(i28, max);
                                }
                                this.e.c(max);
                            }
                            if (this.e.i) {
                                ru ruVar11 = (ru) this.h.k.get(0);
                                ru ruVar12 = (ru) this.i.k.get(0);
                                int i29 = ruVar11.f;
                                ru ruVar13 = this.h;
                                int i30 = ruVar13.e + i29;
                                int i31 = ruVar12.f;
                                int i32 = this.i.e + i31;
                                float f7 = this.d.ae;
                                if (ruVar11 == ruVar12) {
                                    f7 = 0.5f;
                                }
                                if (ruVar11 != ruVar12) {
                                    i31 = i32;
                                }
                                if (ruVar11 != ruVar12) {
                                    i29 = i30;
                                }
                                ruVar13.c((int) (i29 + 0.5f + (((i31 - i29) - this.e.f) * f7)));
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
            ri riVar5 = this.d;
            m(riVar5.J, riVar5.L, 0);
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
        this.e.i = false;
    }

    public final String toString() {
        return "HorizontalRun ".concat(String.valueOf(this.d.ai));
    }
}
