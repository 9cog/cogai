package defpackage;
/* compiled from: PG */
/* renamed from: mex  reason: default package */
/* loaded from: classes.dex */
final class mex implements men {
    private final men a;
    private final int b;

    public mex(men menVar, int i) {
        this.a = menVar;
        this.b = i;
    }

    private final int f(int i) {
        if (i < 0) {
            return -1;
        }
        return i / this.b;
    }

    @Override // defpackage.men
    public final void a(meu meuVar, Exception exc) {
        this.a.a(meuVar, exc);
    }

    @Override // defpackage.men
    public final void c(lwl lwlVar) {
        lwk lwkVar;
        lvz lvzVar;
        lvy lvyVar;
        lvv lvvVar;
        lvs lvsVar;
        lvp lvpVar;
        lvn lvnVar;
        lvk lvkVar;
        if (lwlVar.b == 1) {
            lwkVar = (lwk) lwlVar.c;
        } else {
            lwkVar = lwk.a;
        }
        int i = lwkVar.c;
        int t = lre.t(i);
        if (t != 0) {
            int i2 = t - 1;
            if (i2 != 3) {
                if (i2 == 4) {
                    if (i == 10) {
                        lvvVar = (lvv) lwkVar.d;
                    } else {
                        lvvVar = lvv.a;
                    }
                    int i3 = lvvVar.b;
                    int w = lre.w(i3);
                    int i4 = w - 1;
                    if (w != 0) {
                        if (i4 != 0) {
                            if (i4 == 1) {
                                if (i3 == 2) {
                                    lvnVar = (lvn) lvvVar.c;
                                } else {
                                    lvnVar = lvn.a;
                                }
                                int i5 = lvnVar.c;
                                int F = a.F(i5);
                                int i6 = F - 1;
                                if (F != 0) {
                                    if (i6 == 2) {
                                        if (i5 == 4) {
                                            lvkVar = (lvk) lvnVar.d;
                                        } else {
                                            lvkVar = lvk.a;
                                        }
                                        for (lvj lvjVar : lvkVar.b) {
                                            if (e(lvjVar.c, lvjVar.d)) {
                                            }
                                        }
                                        return;
                                    }
                                } else {
                                    throw null;
                                }
                            }
                        } else {
                            if (i3 == 1) {
                                lvsVar = (lvs) lvvVar.c;
                            } else {
                                lvsVar = lvs.a;
                            }
                            int i7 = lvsVar.c;
                            int v = lre.v(i7);
                            int i8 = v - 1;
                            if (v != 0) {
                                if (i8 == 2) {
                                    if (i7 == 4) {
                                        lvpVar = (lvp) lvsVar.d;
                                    } else {
                                        lvpVar = lvp.a;
                                    }
                                    for (lvo lvoVar : lvpVar.b) {
                                        if (e(lvoVar.c, lvoVar.d)) {
                                        }
                                    }
                                    return;
                                }
                            } else {
                                throw null;
                            }
                        }
                    } else {
                        throw null;
                    }
                }
            } else {
                if (i == 9) {
                    lvzVar = (lvz) lwkVar.d;
                } else {
                    lvzVar = lvz.a;
                }
                int i9 = lvzVar.c;
                int u = lre.u(i9);
                int i10 = u - 1;
                if (u != 0) {
                    if (i10 == 2) {
                        if (i9 == 5) {
                            lvyVar = (lvy) lvzVar.d;
                        } else {
                            lvyVar = lvy.a;
                        }
                        int i11 = this.b;
                        int i12 = lvyVar.c;
                        if (i11 <= 0 || i12 % i11 != 0) {
                            return;
                        }
                    }
                } else {
                    throw null;
                }
            }
            this.a.c(lwlVar);
            return;
        }
        throw null;
    }

    @Override // defpackage.men
    public final void d(meu meuVar) {
        this.a.d(meuVar);
    }

    final boolean e(int i, int i2) {
        if (this.b <= 0 || i2 == 0 || f(i - 1) >= f((i + i2) - 1)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.men
    public final void b(int i) {
    }
}
