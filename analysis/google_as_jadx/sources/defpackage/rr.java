package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: rr  reason: default package */
/* loaded from: classes.dex */
public final class rr extends sc {
    ArrayList a;
    private int b;

    public rr(ri riVar, int i) {
        super(riVar);
        ri riVar2;
        int i2;
        this.a = new ArrayList();
        this.f = i;
        ri riVar3 = this.d;
        ri n = riVar3.n(i);
        while (true) {
            ri riVar4 = n;
            riVar2 = riVar3;
            riVar3 = riVar4;
            if (riVar3 == null) {
                break;
            }
            n = riVar3.n(this.f);
        }
        this.d = riVar2;
        this.a.add(riVar2.o(this.f));
        ri m = riVar2.m(this.f);
        while (m != null) {
            this.a.add(m.o(this.f));
            m = m.m(this.f);
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sc scVar = (sc) arrayList.get(i3);
            int i4 = this.f;
            if (i4 == 0) {
                scVar.d.f = this;
            } else if (i4 == 1) {
                scVar.d.g = this;
            }
        }
        if (this.f == 0 && ((rj) this.d.U).c && this.a.size() > 1) {
            ArrayList arrayList2 = this.a;
            this.d = ((sc) arrayList2.get(arrayList2.size() - 1)).d;
        }
        if (this.f == 0) {
            i2 = this.d.aj;
        } else {
            i2 = this.d.ak;
        }
        this.b = i2;
    }

    private final ri g() {
        for (int i = 0; i < this.a.size(); i++) {
            ri riVar = ((sc) this.a.get(i)).d;
            if (riVar.ah != 8) {
                return riVar;
            }
        }
        return null;
    }

    private final ri n() {
        ri riVar;
        int size = this.a.size();
        do {
            size--;
            if (size >= 0) {
                riVar = ((sc) this.a.get(size)).d;
            } else {
                return null;
            }
        } while (riVar.ah == 8);
        return riVar;
    }

    @Override // defpackage.sc
    public final long a() {
        int size = this.a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            sc scVar = (sc) this.a.get(i);
            j = j + scVar.h.e + scVar.a() + scVar.i.e;
        }
        return j;
    }

    @Override // defpackage.sc
    public final void b() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((sc) arrayList.get(i)).b();
        }
        int size2 = this.a.size();
        if (size2 <= 0) {
            return;
        }
        ri riVar = ((sc) this.a.get(0)).d;
        ri riVar2 = ((sc) this.a.get(size2 - 1)).d;
        if (this.f == 0) {
            rh rhVar = riVar.J;
            rh rhVar2 = riVar2.L;
            ru l = l(rhVar, 0);
            int b = rhVar.b();
            ri g = g();
            if (g != null) {
                b = g.J.b();
            }
            if (l != null) {
                j(this.h, l, b);
            }
            ru l2 = l(rhVar2, 0);
            int b2 = rhVar2.b();
            ri n = n();
            if (n != null) {
                b2 = n.L.b();
            }
            if (l2 != null) {
                j(this.i, l2, -b2);
            }
        } else {
            rh rhVar3 = riVar.K;
            rh rhVar4 = riVar2.M;
            ru l3 = l(rhVar3, 1);
            int b3 = rhVar3.b();
            ri g2 = g();
            if (g2 != null) {
                b3 = g2.K.b();
            }
            if (l3 != null) {
                j(this.h, l3, b3);
            }
            ru l4 = l(rhVar4, 1);
            int b4 = rhVar4.b();
            ri n2 = n();
            if (n2 != null) {
                b4 = n2.M.b();
            }
            if (l4 != null) {
                j(this.i, l4, -b4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.sc
    public final void c() {
        for (int i = 0; i < this.a.size(); i++) {
            ((sc) this.a.get(i)).c();
        }
    }

    @Override // defpackage.sc
    public final void d() {
        this.l = null;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((sc) arrayList.get(i)).d();
        }
    }

    @Override // defpackage.sc
    public final boolean e() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (!((sc) this.a.get(i)).e()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x03c4, code lost:
        r10 = r10 - r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    @Override // defpackage.sc, defpackage.rs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        float f2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f3;
        float f4;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z3;
        int i21;
        int i22;
        ru ruVar = this.h;
        if (ruVar.i) {
            ru ruVar2 = this.i;
            if (ruVar2.i) {
                ri riVar = this.d.U;
                if (riVar instanceof rj) {
                    z = ((rj) riVar).c;
                } else {
                    z = false;
                }
                int i23 = ruVar2.f - ruVar.f;
                int size = this.a.size();
                int i24 = 0;
                while (true) {
                    i = 8;
                    if (i24 < size) {
                        if (((sc) this.a.get(i24)).d.ah != 8) {
                            break;
                        }
                        i24++;
                    } else {
                        i24 = -1;
                        break;
                    }
                }
                int i25 = size - 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= 0) {
                        if (((sc) this.a.get(i26)).d.ah != 8) {
                            break;
                        }
                        i26--;
                    } else {
                        i26 = -1;
                        break;
                    }
                }
                int i27 = 0;
                while (true) {
                    int i28 = 3;
                    if (i27 < 2) {
                        i3 = 0;
                        int i29 = 0;
                        i19 = 0;
                        i20 = 0;
                        f = 0.0f;
                        while (i29 < size) {
                            sc scVar = (sc) this.a.get(i29);
                            ri riVar2 = scVar.d;
                            if (riVar2.ah != i) {
                                i20++;
                                if (i29 > 0 && i29 >= i24) {
                                    i3 += scVar.h.e;
                                }
                                rv rvVar = scVar.e;
                                int i30 = rvVar.f;
                                if (scVar.j != i28) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    int i31 = this.f;
                                    if (i31 == 0) {
                                        if (!riVar2.h.e.i) {
                                            return;
                                        }
                                    } else if (i31 == 1 && !riVar2.i.e.i) {
                                        return;
                                    }
                                    i21 = i30;
                                } else {
                                    i21 = i30;
                                    if (scVar.c == 1 && i27 == 0) {
                                        i22 = rvVar.m;
                                        i19++;
                                    } else if (rvVar.i) {
                                        i22 = i21;
                                    }
                                    z3 = true;
                                    if (z3) {
                                        i19++;
                                        float f5 = riVar2.al[this.f];
                                        if (f5 >= 0.0f) {
                                            f += f5;
                                        }
                                    } else {
                                        i3 += i22;
                                    }
                                    if (i29 < i25 && i29 < i26) {
                                        i3 += -scVar.i.e;
                                    }
                                }
                                i22 = i21;
                                if (z3) {
                                }
                                if (i29 < i25) {
                                    i3 += -scVar.i.e;
                                }
                            }
                            i29++;
                            i = 8;
                            i28 = 3;
                        }
                        if (i3 < i23 || i19 == 0) {
                            break;
                        }
                        i27++;
                        i = 8;
                    } else {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        f = 0.0f;
                        break;
                    }
                }
                i2 = i19;
                i4 = i20;
                int i32 = this.h.f;
                if (z) {
                    i32 = this.i.f;
                }
                if (i3 > i23) {
                    float f6 = i3 - i23;
                    if (z) {
                        i32 += (int) ((f6 / 2.0f) + 0.5f);
                    } else {
                        i32 -= (int) ((f6 / 2.0f) + 0.5f);
                    }
                }
                if (i2 > 0) {
                    float f7 = i23 - i3;
                    float f8 = (f7 / i2) + 0.5f;
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < size) {
                        sc scVar2 = (sc) this.a.get(i33);
                        int i35 = i3;
                        ri riVar3 = scVar2.d;
                        int i36 = i32;
                        boolean z4 = z;
                        if (riVar3.ah != 8 && scVar2.j == 3) {
                            rv rvVar2 = scVar2.e;
                            if (!rvVar2.i) {
                                int i37 = (int) f8;
                                if (f > 0.0f) {
                                    f4 = f8;
                                    i37 = (int) (((riVar3.al[this.f] * f7) / f) + 0.5f);
                                } else {
                                    f4 = f8;
                                }
                                if (this.f == 0) {
                                    i16 = riVar3.w;
                                    i17 = riVar3.v;
                                } else {
                                    i16 = riVar3.z;
                                    i17 = riVar3.y;
                                }
                                f3 = f7;
                                i15 = i4;
                                if (scVar2.c == 1) {
                                    i18 = Math.min(i37, rvVar2.m);
                                } else {
                                    i18 = i37;
                                }
                                int max = Math.max(i17, i18);
                                if (i16 > 0) {
                                    max = Math.min(i16, max);
                                }
                                if (max != i37) {
                                    i34++;
                                    i37 = max;
                                }
                                scVar2.e.c(i37);
                                i33++;
                                i3 = i35;
                                i32 = i36;
                                z = z4;
                                f8 = f4;
                                f7 = f3;
                                i4 = i15;
                            }
                        }
                        i15 = i4;
                        f3 = f7;
                        f4 = f8;
                        i33++;
                        i3 = i35;
                        i32 = i36;
                        z = z4;
                        f8 = f4;
                        f7 = f3;
                        i4 = i15;
                    }
                    z2 = z;
                    int i38 = i3;
                    i5 = i4;
                    i6 = i32;
                    if (i34 > 0) {
                        i2 -= i34;
                        i3 = 0;
                        for (int i39 = 0; i39 < size; i39++) {
                            sc scVar3 = (sc) this.a.get(i39);
                            if (scVar3.d.ah != 8) {
                                if (i39 > 0 && i39 >= i24) {
                                    i3 += scVar3.h.e;
                                }
                                i3 += scVar3.e.f;
                                if (i39 < i25 && i39 < i26) {
                                    i3 += -scVar3.i.e;
                                }
                            }
                        }
                    } else {
                        i3 = i38;
                    }
                    i8 = 2;
                    if (this.b == 2 && i34 == 0) {
                        i7 = 0;
                        this.b = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    z2 = z;
                    i5 = i4;
                    i6 = i32;
                    i7 = 0;
                    i8 = 2;
                }
                if (i3 > i23) {
                    this.b = i8;
                }
                if (i5 > 0 && i2 == 0) {
                    if (i24 == i26) {
                        this.b = i8;
                    }
                    i2 = i7;
                }
                int i40 = this.b;
                if (i40 == 1) {
                    int i41 = i5;
                    if (i41 > 1) {
                        i13 = (i23 - i3) / (i41 - 1);
                    } else if (i41 == 1) {
                        i13 = (i23 - i3) / 2;
                    } else {
                        i13 = i7;
                    }
                    if (i2 > 0) {
                        i13 = i7;
                    }
                    int i42 = i6;
                    for (int i43 = i7; i43 < size; i43++) {
                        if (z2) {
                            i14 = size - (i43 + 1);
                        } else {
                            i14 = i43;
                        }
                        sc scVar4 = (sc) this.a.get(i14);
                        if (scVar4.d.ah == 8) {
                            scVar4.h.c(i42);
                            scVar4.i.c(i42);
                        } else {
                            if (i43 > 0) {
                                if (z2) {
                                    i42 -= i13;
                                } else {
                                    i42 += i13;
                                }
                            }
                            if (i43 > 0 && i43 >= i24) {
                                if (z2) {
                                    i42 -= scVar4.h.e;
                                } else {
                                    i42 += scVar4.h.e;
                                }
                            }
                            if (z2) {
                                scVar4.i.c(i42);
                            } else {
                                scVar4.h.c(i42);
                            }
                            rv rvVar3 = scVar4.e;
                            int i44 = rvVar3.f;
                            if (scVar4.j == 3 && scVar4.c == 1) {
                                i44 = rvVar3.m;
                            }
                            if (z2) {
                                i42 -= i44;
                            } else {
                                i42 += i44;
                            }
                            if (z2) {
                                scVar4.h.c(i42);
                            } else {
                                scVar4.i.c(i42);
                            }
                            scVar4.g = true;
                            if (i43 < i25 && i43 < i26) {
                                if (z2) {
                                    i42 -= -scVar4.i.e;
                                } else {
                                    i42 += -scVar4.i.e;
                                }
                            }
                        }
                    }
                    return;
                }
                int i45 = i5;
                if (i40 == 0) {
                    int i46 = (i23 - i3) / (i45 + 1);
                    if (i2 > 0) {
                        i46 = i7;
                    }
                    int i47 = i6;
                    for (int i48 = i7; i48 < size; i48++) {
                        if (z2) {
                            i11 = size - (i48 + 1);
                        } else {
                            i11 = i48;
                        }
                        sc scVar5 = (sc) this.a.get(i11);
                        if (scVar5.d.ah == 8) {
                            scVar5.h.c(i47);
                            scVar5.i.c(i47);
                        } else {
                            if (z2) {
                                i12 = i47 - i46;
                            } else {
                                i12 = i47 + i46;
                            }
                            if (i48 > 0 && i48 >= i24) {
                                if (z2) {
                                    i12 -= scVar5.h.e;
                                } else {
                                    i12 += scVar5.h.e;
                                }
                            }
                            if (z2) {
                                scVar5.i.c(i12);
                            } else {
                                scVar5.h.c(i12);
                            }
                            rv rvVar4 = scVar5.e;
                            int i49 = rvVar4.f;
                            if (scVar5.j == 3 && scVar5.c == 1) {
                                i49 = Math.min(i49, rvVar4.m);
                            }
                            if (z2) {
                                i47 = i12 - i49;
                            } else {
                                i47 = i12 + i49;
                            }
                            if (z2) {
                                scVar5.h.c(i47);
                            } else {
                                scVar5.i.c(i47);
                            }
                            if (i48 < i25 && i48 < i26) {
                                if (z2) {
                                    i47 -= -scVar5.i.e;
                                } else {
                                    i47 += -scVar5.i.e;
                                }
                            }
                        }
                    }
                } else if (i40 == 2) {
                    int i50 = i23 - i3;
                    if (this.f == 0) {
                        f2 = this.d.ae;
                    } else {
                        f2 = this.d.af;
                    }
                    if (z2) {
                        f2 = 1.0f - f2;
                    }
                    int i51 = (int) ((i50 * f2) + 0.5f);
                    if (i51 < 0 || i2 > 0) {
                        i51 = i7;
                    }
                    if (z2) {
                        i9 = i6 - i51;
                    } else {
                        i9 = i6 + i51;
                    }
                    int i52 = i7;
                    while (i52 < size) {
                        int i53 = i52 + 1;
                        if (z2) {
                            i10 = size - i53;
                        } else {
                            i10 = i52;
                        }
                        sc scVar6 = (sc) this.a.get(i10);
                        if (scVar6.d.ah == 8) {
                            scVar6.h.c(i9);
                            scVar6.i.c(i9);
                        } else {
                            if (i52 > 0 && i52 >= i24) {
                                if (z2) {
                                    i9 -= scVar6.h.e;
                                } else {
                                    i9 += scVar6.h.e;
                                }
                            }
                            if (z2) {
                                scVar6.i.c(i9);
                            } else {
                                scVar6.h.c(i9);
                            }
                            rv rvVar5 = scVar6.e;
                            int i54 = rvVar5.f;
                            if (scVar6.j == 3 && scVar6.c == 1) {
                                i54 = rvVar5.m;
                            }
                            i9 += i54;
                            if (z2) {
                                scVar6.h.c(i9);
                            } else {
                                scVar6.i.c(i9);
                            }
                            if (i52 < i25 && i52 < i26) {
                                if (z2) {
                                    i9 -= -scVar6.i.e;
                                } else {
                                    i9 += -scVar6.i.e;
                                }
                            }
                        }
                        i52 = i53;
                    }
                }
            }
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append("<");
            sb.append((sc) arrayList.get(i));
            sb.append("> ");
        }
        return sb.toString();
    }
}
