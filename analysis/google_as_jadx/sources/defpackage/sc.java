package defpackage;
/* compiled from: PG */
/* renamed from: sc  reason: default package */
/* loaded from: classes.dex */
public abstract class sc implements rs {
    public int c;
    public ri d;
    protected int j;
    chy l;
    public final rv e = new rv(this);
    public int f = 0;
    public boolean g = false;
    public final ru h = new ru(this);
    public final ru i = new ru(this);
    protected int k = 1;

    public sc(ri riVar) {
        this.d = riVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final void j(ru ruVar, ru ruVar2, int i) {
        ruVar.k.add(ruVar2);
        ruVar.e = i;
        ruVar2.j.add(ruVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final ru k(rh rhVar) {
        rh rhVar2 = rhVar.e;
        if (rhVar2 != null) {
            int i = rhVar2.i;
            ri riVar = rhVar2.d;
            int i2 = i - 1;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                return null;
                            }
                            return riVar.i.a;
                        }
                        return riVar.i.i;
                    }
                    return riVar.h.i;
                }
                return riVar.i.h;
            }
            return riVar.h.h;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final ru l(rh rhVar, int i) {
        sc scVar;
        rh rhVar2 = rhVar.e;
        if (rhVar2 != null) {
            ri riVar = rhVar2.d;
            if (i == 0) {
                scVar = riVar.h;
            } else {
                scVar = riVar.i;
            }
            int i2 = rhVar2.i - 1;
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    return null;
                }
                return scVar.i;
            }
            return scVar.h;
        }
        return null;
    }

    public long a() {
        rv rvVar = this.e;
        if (rvVar.i) {
            return rvVar.f;
        }
        return 0L;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract boolean e();

    @Override // defpackage.rs
    public void f() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int h(int i, int i2) {
        if (i2 == 0) {
            ri riVar = this.d;
            int i3 = riVar.w;
            int max = Math.max(riVar.v, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
            return i;
        }
        ri riVar2 = this.d;
        int i4 = riVar2.z;
        int max2 = Math.max(riVar2.y, i);
        if (i4 > 0) {
            max2 = Math.min(i4, i);
        }
        if (max2 == i) {
            return i;
        }
        return max2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void i(ru ruVar, ru ruVar2, int i, rv rvVar) {
        ruVar.k.add(ruVar2);
        ruVar.k.add(this.e);
        ruVar.g = i;
        ruVar.h = rvVar;
        ruVar2.j.add(ruVar);
        rvVar.j.add(ruVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
        if (r10.c == 3) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(rh rhVar, rh rhVar2, int i) {
        int i2;
        float f;
        sc scVar;
        rv rvVar;
        float f2;
        sc scVar2;
        rv rvVar2;
        int i3;
        ru k = k(rhVar);
        ru k2 = k(rhVar2);
        if (k.i && k2.i) {
            int b = k.f + rhVar.b();
            int b2 = k2.f - rhVar2.b();
            rv rvVar3 = this.e;
            int i4 = b2 - b;
            if (!rvVar3.i && this.j == 3) {
                int i5 = this.c;
                if (i5 != 0) {
                    int i6 = 1;
                    if (i5 != 1) {
                        int i7 = 0;
                        if (i5 != 2) {
                            if (i5 == 3) {
                                ri riVar = this.d;
                                rz rzVar = riVar.h;
                                if (rzVar.j == 3 && rzVar.c == 3) {
                                    sa saVar = riVar.i;
                                    if (saVar.j == 3) {
                                    }
                                }
                                if (i == 0) {
                                    i = 0;
                                    scVar2 = riVar.i;
                                } else {
                                    i = 1;
                                    i7 = 1;
                                    scVar2 = rzVar;
                                }
                                if (scVar2.e.i) {
                                    float f3 = riVar.X;
                                    if (i == 1) {
                                        i3 = (int) ((rvVar2.f / f3) + 0.5f);
                                    } else {
                                        i3 = (int) ((f3 * rvVar2.f) + 0.5f);
                                    }
                                    rvVar3.c(i3);
                                }
                                i = i7;
                            }
                        } else {
                            ri riVar2 = this.d;
                            ri riVar3 = riVar2.U;
                            if (riVar3 != null) {
                                if (i == 0) {
                                    scVar = riVar3.h;
                                    i6 = 0;
                                } else {
                                    scVar = riVar3.i;
                                    i7 = 1;
                                }
                                if (scVar.e.i) {
                                    if (i6 == 0) {
                                        f2 = riVar2.x;
                                    } else {
                                        f2 = riVar2.A;
                                    }
                                    rvVar3.c(h((int) ((rvVar.f * f2) + 0.5f), i6));
                                    i = i6;
                                }
                                i = i7;
                            }
                        }
                    } else {
                        this.e.c(Math.min(h(rvVar3.m, i), i4));
                    }
                } else {
                    rvVar3.c(h(i4, i));
                }
            }
            rv rvVar4 = this.e;
            if (rvVar4.i) {
                if (rvVar4.f == i4) {
                    this.h.c(b);
                    this.i.c(b2);
                    return;
                }
                if (i == 0) {
                    f = this.d.ae;
                } else {
                    f = this.d.af;
                }
                if (k == k2) {
                    b = k.f;
                    b2 = k2.f;
                    f = 0.5f;
                }
                this.h.c((int) (b + 0.5f + (((b2 - b) - i2) * f)));
                this.i.c(this.h.f + this.e.f);
            }
        }
    }
}
