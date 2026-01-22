package defpackage;
/* compiled from: PG */
/* renamed from: rf  reason: default package */
/* loaded from: classes.dex */
public final class rf extends rm {
    public int a = 0;
    public boolean b = true;
    public int c = 0;
    boolean d = false;

    public final int a() {
        int i = this.a;
        if (i != 0 && i != 1) {
            if (i == 2 || i == 3) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f4, code lost:
        if (r6 != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f8, code lost:
        if (r7 != false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    @Override // defpackage.ri
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(qz qzVar, boolean z) {
        rh[] rhVarArr;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        rh[] rhVarArr2 = this.R;
        rhVarArr2[0] = this.J;
        rhVarArr2[2] = this.K;
        rhVarArr2[1] = this.L;
        rhVarArr2[3] = this.M;
        int i7 = 0;
        while (true) {
            rhVarArr = this.R;
            int length = rhVarArr.length;
            if (i7 >= 6) {
                break;
            }
            rh rhVar = rhVarArr[i7];
            rhVar.h = qzVar.b(rhVar);
            i7++;
        }
        int i8 = this.a;
        if (i8 >= 0 && i8 < 4) {
            rh rhVar2 = rhVarArr[i8];
            if (!this.d) {
                c();
            }
            if (this.d) {
                this.d = false;
                int i9 = this.a;
                if (i9 != 0 && i9 != 1) {
                    if (i9 == 2 || i9 == 3) {
                        qzVar.f(this.K.h, this.aa);
                        qzVar.f(this.M.h, this.aa);
                        return;
                    }
                    return;
                }
                qzVar.f(this.J.h, this.Z);
                qzVar.f(this.L.h, this.Z);
                return;
            }
            for (int i10 = 0; i10 < this.as; i10++) {
                ri riVar = this.ar[i10];
                if ((this.b || riVar.d()) && ((((i5 = this.a) == 0 || i5 == 1) && riVar.M() == 3 && riVar.J.e != null && riVar.L.e != null) || (((i6 = this.a) == 2 || i6 == 3) && riVar.N() == 3 && riVar.K.e != null && riVar.M.e != null))) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            if (!this.J.f() && !this.L.f()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!this.K.f() && !this.M.f()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z2) {
                int i11 = this.a;
                i = 5;
                if (i11 == 0) {
                    if (!z3) {
                        i11 = 0;
                        z3 = false;
                    }
                    for (i2 = 0; i2 < this.as; i2++) {
                        ri riVar2 = this.ar[i2];
                        if (this.b || riVar2.d()) {
                            rd b = qzVar.b(riVar2.R[this.a]);
                            rh[] rhVarArr3 = riVar2.R;
                            int i12 = this.a;
                            rh rhVar3 = rhVarArr3[i12];
                            rhVar3.h = b;
                            rh rhVar4 = rhVar3.e;
                            if (rhVar4 != null && rhVar4.d == this) {
                                i4 = rhVar3.f;
                            } else {
                                i4 = 0;
                            }
                            if (i12 != 0 && i12 != 2) {
                                qy a = qzVar.a();
                                rd c = qzVar.c();
                                c.e = 0;
                                a.h(rhVar2.h, b, c, this.c + i4);
                                qzVar.e(a);
                            } else {
                                qy a2 = qzVar.a();
                                rd c2 = qzVar.c();
                                c2.e = 0;
                                a2.i(rhVar2.h, b, c2, this.c - i4);
                                qzVar.e(a2);
                            }
                            qzVar.m(rhVar2.h, b, this.c + i4, i);
                        }
                    }
                    i3 = this.a;
                    if (i3 == 0) {
                        qzVar.m(this.L.h, this.J.h, 0, 8);
                        qzVar.m(this.J.h, this.U.L.h, 0, 4);
                        qzVar.m(this.J.h, this.U.J.h, 0, 0);
                        return;
                    } else if (i3 == 1) {
                        qzVar.m(this.J.h, this.L.h, 0, 8);
                        qzVar.m(this.J.h, this.U.J.h, 0, 4);
                        qzVar.m(this.J.h, this.U.L.h, 0, 0);
                        return;
                    } else if (i3 == 2) {
                        qzVar.m(this.M.h, this.K.h, 0, 8);
                        qzVar.m(this.K.h, this.U.M.h, 0, 4);
                        qzVar.m(this.K.h, this.U.K.h, 0, 0);
                        return;
                    } else if (i3 == 3) {
                        qzVar.m(this.K.h, this.M.h, 0, 8);
                        qzVar.m(this.K.h, this.U.K.h, 0, 4);
                        qzVar.m(this.K.h, this.U.M.h, 0, 0);
                        return;
                    } else {
                        return;
                    }
                }
                if (i11 == 2) {
                    if (!z4) {
                        z4 = false;
                    }
                    while (i2 < this.as) {
                    }
                    i3 = this.a;
                    if (i3 == 0) {
                    }
                }
                if (i11 == 1) {
                }
                if (i11 == 3) {
                }
            }
            i = 4;
            while (i2 < this.as) {
            }
            i3 = this.a;
            if (i3 == 0) {
            }
        }
    }

    public final boolean c() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.as;
            if (i4 >= i) {
                break;
            }
            ri riVar = this.ar[i4];
            if ((this.b || riVar.d()) && ((((i2 = this.a) == 0 || i2 == 1) && !riVar.e()) || (((i3 = this.a) == 2 || i3 == 3) && !riVar.f()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.as; i6++) {
            ri riVar2 = this.ar[i6];
            if (this.b || riVar2.d()) {
                if (!z2) {
                    int i7 = this.a;
                    if (i7 == 0) {
                        i5 = riVar2.K(2).a();
                    } else if (i7 == 1) {
                        i5 = riVar2.K(4).a();
                    } else if (i7 == 2) {
                        i5 = riVar2.K(3).a();
                    } else if (i7 == 3) {
                        i5 = riVar2.K(5).a();
                    }
                }
                int i8 = this.a;
                if (i8 == 0) {
                    i5 = Math.min(i5, riVar2.K(2).a());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, riVar2.K(4).a());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, riVar2.K(3).a());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, riVar2.K(5).a());
                }
                z2 = true;
            }
        }
        int i9 = i5 + this.c;
        int i10 = this.a;
        if (i10 != 0 && i10 != 1) {
            w(i9, i9);
        } else {
            v(i9, i9);
        }
        this.d = true;
        return true;
    }

    @Override // defpackage.ri
    public final boolean d() {
        return true;
    }

    @Override // defpackage.ri
    public final boolean e() {
        return this.d;
    }

    @Override // defpackage.ri
    public final boolean f() {
        return this.d;
    }

    @Override // defpackage.ri
    public final String toString() {
        String str = "[Barrier] " + this.ai + " {";
        for (int i = 0; i < this.as; i++) {
            ri riVar = this.ar[i];
            if (i > 0) {
                str = str.concat(", ");
            }
            str = str.concat(String.valueOf(riVar.ai));
        }
        return str.concat("}");
    }
}
