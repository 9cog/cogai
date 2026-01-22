package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: rt  reason: default package */
/* loaded from: classes.dex */
public final class rt {
    public final rj a;
    public final rj d;
    final ArrayList f;
    public si g;
    private final rq h;
    public boolean b = true;
    public boolean c = true;
    public final ArrayList e = new ArrayList();

    public rt(rj rjVar) {
        new ArrayList();
        this.g = null;
        this.h = new rq();
        this.f = new ArrayList();
        this.a = rjVar;
        this.d = rjVar;
    }

    private final void e(sc scVar, int i, ArrayList arrayList) {
        for (rs rsVar : scVar.h.j) {
            if (rsVar instanceof ru) {
                g((ru) rsVar, i, scVar.i, arrayList, null);
            } else if (rsVar instanceof sc) {
                g(((sc) rsVar).h, i, scVar.i, arrayList, null);
            }
        }
        for (rs rsVar2 : scVar.i.j) {
            if (rsVar2 instanceof ru) {
                g((ru) rsVar2, i, scVar.h, arrayList, null);
            } else if (rsVar2 instanceof sc) {
                g(((sc) rsVar2).i, i, scVar.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (rs rsVar3 : ((sa) scVar).a.j) {
                if (rsVar3 instanceof ru) {
                    g((ru) rsVar3, 1, null, arrayList, null);
                }
            }
        }
    }

    private final void f(ri riVar, int i, int i2, int i3, int i4) {
        rq rqVar = this.h;
        rqVar.i = i;
        rqVar.j = i3;
        rqVar.a = i2;
        rqVar.b = i4;
        this.g.a(riVar, rqVar);
        riVar.C(this.h.c);
        riVar.x(this.h.d);
        rq rqVar2 = this.h;
        riVar.F = rqVar2.f;
        riVar.u(rqVar2.e);
    }

    private final void g(ru ruVar, int i, ru ruVar2, ArrayList arrayList, chy chyVar) {
        sc scVar = ruVar.d;
        if (scVar.l == null) {
            rj rjVar = this.a;
            if (scVar != rjVar.h && scVar != rjVar.i) {
                if (chyVar == null) {
                    chyVar = new chy(scVar);
                    arrayList.add(chyVar);
                }
                scVar.l = chyVar;
                ((ArrayList) chyVar.b).add(scVar);
                for (rs rsVar : scVar.h.j) {
                    if (rsVar instanceof ru) {
                        g((ru) rsVar, i, ruVar2, arrayList, chyVar);
                    }
                }
                for (rs rsVar2 : scVar.i.j) {
                    if (rsVar2 instanceof ru) {
                        g((ru) rsVar2, i, ruVar2, arrayList, chyVar);
                    }
                }
                if (i == 1 && (scVar instanceof sa)) {
                    for (rs rsVar3 : ((sa) scVar).a.j) {
                        if (rsVar3 instanceof ru) {
                            g((ru) rsVar3, 1, ruVar2, arrayList, chyVar);
                        }
                    }
                }
                for (ru ruVar3 : scVar.h.k) {
                    g(ruVar3, i, ruVar2, arrayList, chyVar);
                }
                for (ru ruVar4 : scVar.i.k) {
                    g(ruVar4, i, ruVar2, arrayList, chyVar);
                }
                if (i == 1 && (scVar instanceof sa)) {
                    for (ru ruVar5 : ((sa) scVar).a.k) {
                        g(ruVar5, 1, ruVar2, arrayList, chyVar);
                    }
                }
            }
        }
    }

    public final int a(rj rjVar, int i) {
        ru ruVar;
        ru ruVar2;
        sc scVar;
        long a;
        ru ruVar3;
        ru ruVar4;
        int i2;
        float f;
        long j;
        rt rtVar = this;
        rj rjVar2 = rjVar;
        int size = rtVar.f.size();
        int i3 = 0;
        long j2 = 0;
        long j3 = 0;
        while (i3 < size) {
            chy chyVar = (chy) rtVar.f.get(i3);
            Object obj = chyVar.a;
            if (!(obj instanceof rr) ? !(i != 0 ? (obj instanceof sa) : (obj instanceof rz)) : ((rr) obj).f != i) {
                a = j2;
            } else {
                if (i == 0) {
                    ruVar = rjVar2.h.h;
                } else {
                    ruVar = rjVar2.i.h;
                }
                if (i == 0) {
                    ruVar2 = rjVar2.h.i;
                } else {
                    ruVar2 = rjVar2.i.i;
                }
                boolean contains = ((sc) obj).h.k.contains(ruVar);
                boolean contains2 = ((sc) chyVar.a).i.k.contains(ruVar2);
                long a2 = ((sc) chyVar.a).a();
                if (contains && contains2) {
                    long i4 = chyVar.i(((sc) chyVar.a).h, j2);
                    long h = chyVar.h(((sc) chyVar.a).i, j2);
                    long j4 = i4 - a2;
                    sc scVar2 = (sc) chyVar.a;
                    long j5 = scVar2.i.e;
                    if (j4 >= (-i2)) {
                        j4 += j5;
                    }
                    long j6 = scVar2.h.e;
                    long j7 = ((-h) - a2) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    ri riVar = scVar2.d;
                    if (i == 0) {
                        f = riVar.ae;
                    } else {
                        f = riVar.af;
                    }
                    float f2 = 1.0f - f;
                    if (f > 0.0f) {
                        j = (((float) j7) / f) + (((float) j4) / f2);
                    } else {
                        j = 0;
                    }
                    float f3 = (float) j;
                    a = (j6 + ((((f * f3) + 0.5f) + a2) + ((f3 * f2) + 0.5f))) - j5;
                } else if (contains) {
                    a = Math.max(chyVar.i(((sc) chyVar.a).h, ruVar4.e), ((sc) chyVar.a).h.e + a2);
                } else if (contains2) {
                    a = Math.max(-chyVar.h(((sc) chyVar.a).i, ruVar3.e), (-((sc) chyVar.a).i.e) + a2);
                } else {
                    a = (scVar.h.e + ((sc) chyVar.a).a()) - ((sc) chyVar.a).i.e;
                }
            }
            j3 = Math.max(j3, a);
            i3++;
            rtVar = this;
            rjVar2 = rjVar;
            j2 = 0;
        }
        return (int) j3;
    }

    public final void b() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.d.h.d();
        this.d.i.d();
        arrayList.add(this.d.h);
        arrayList.add(this.d.i);
        ArrayList arrayList2 = this.d.aI;
        int size = arrayList2.size();
        HashSet hashSet = null;
        for (int i = 0; i < size; i++) {
            ri riVar = (ri) arrayList2.get(i);
            if (riVar instanceof rl) {
                arrayList.add(new rx(riVar));
            } else {
                if (riVar.H()) {
                    if (riVar.f == null) {
                        riVar.f = new rr(riVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(riVar.f);
                } else {
                    arrayList.add(riVar.h);
                }
                if (riVar.I()) {
                    if (riVar.g == null) {
                        riVar.g = new rr(riVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(riVar.g);
                } else {
                    arrayList.add(riVar.i);
                }
                if (riVar instanceof rm) {
                    arrayList.add(new ry(riVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((sc) arrayList.get(i2)).d();
        }
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            sc scVar = (sc) arrayList.get(i3);
            if (scVar.d != this.d) {
                scVar.b();
            }
        }
        this.f.clear();
        chy.c = 0;
        e(this.a.h, 0, this.f);
        e(this.a.i, 1, this.f);
        this.b = false;
    }

    public final void c() {
        int i;
        boolean z;
        int i2;
        boolean z2;
        rv rvVar;
        ArrayList arrayList = this.a.aI;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ri riVar = (ri) arrayList.get(i3);
            if (!riVar.e) {
                int[] iArr = riVar.aq;
                int i4 = iArr[0];
                int i5 = iArr[1];
                int i6 = riVar.s;
                int i7 = riVar.t;
                if (i4 != 2) {
                    if (i4 == 3) {
                        if (i6 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i = 3;
                    } else {
                        i = i4;
                        z = false;
                    }
                } else {
                    i = i4;
                    z = true;
                }
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (i7 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i2 = 3;
                    } else {
                        i2 = i5;
                        z2 = false;
                    }
                } else {
                    i2 = i5;
                    z2 = true;
                }
                rv rvVar2 = riVar.h.e;
                boolean z3 = rvVar2.i;
                rv rvVar3 = riVar.i.e;
                boolean z4 = rvVar3.i;
                if (z3 && z4) {
                    f(riVar, 1, rvVar2.f, 1, rvVar3.f);
                    riVar.e = true;
                } else if (z3 && z2) {
                    f(riVar, 1, rvVar2.f, 2, rvVar3.f);
                    if (i2 == 3) {
                        riVar.i.e.m = riVar.h();
                    } else {
                        riVar.i.e.c(riVar.h());
                        riVar.e = true;
                    }
                } else if (z4 && z) {
                    f(riVar, 2, rvVar2.f, 1, rvVar3.f);
                    if (i == 3) {
                        riVar.h.e.m = riVar.j();
                    } else {
                        riVar.h.e.c(riVar.j());
                        riVar.e = true;
                    }
                }
                if (riVar.e && (rvVar = riVar.i.b) != null) {
                    rvVar.c(riVar.ab);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(rj rjVar) {
        int i;
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = rjVar.aI;
        int size = arrayList.size();
        char c2 = 0;
        int i6 = 0;
        while (i6 < size) {
            ri riVar = (ri) arrayList.get(i6);
            int[] iArr = riVar.aq;
            int i7 = iArr[c2];
            int i8 = iArr[1];
            if (riVar.ah == 8) {
                riVar.e = true;
            } else {
                float f = riVar.x;
                int i9 = 2;
                if (f < 1.0f && i7 == 3) {
                    riVar.s = 2;
                    i7 = 3;
                }
                float f2 = riVar.A;
                if (f2 < 1.0f && i8 == 3) {
                    riVar.t = 2;
                    i8 = 3;
                }
                if (riVar.X > 0.0f) {
                    if (i7 == 3 && (i8 == 2 || i8 == 1)) {
                        riVar.s = 3;
                    } else if (i8 == 3 && (i7 == 2 || i7 == 1)) {
                        riVar.t = 3;
                    } else if (i7 == 3 && i8 == 3) {
                        if (riVar.s == 0) {
                            riVar.s = 3;
                        }
                        if (riVar.t == 0) {
                            riVar.t = 3;
                        }
                    }
                }
                if (i7 == 3 && riVar.s == 1 && (riVar.J.e == null || riVar.L.e == null)) {
                    i7 = 2;
                }
                if (i8 == 3 && riVar.t == 1 && (riVar.K.e == null || riVar.M.e == null)) {
                    i = 2;
                } else {
                    i = i8;
                }
                rz rzVar = riVar.h;
                rzVar.j = i7;
                int i10 = riVar.s;
                rzVar.c = i10;
                sa saVar = riVar.i;
                saVar.j = i;
                int i11 = riVar.t;
                saVar.c = i11;
                if (i7 != 4 && i7 != 1) {
                    if (i7 == 2) {
                        i7 = 2;
                    }
                    if (i7 == 3 && (i == 2 || i == 1)) {
                        if (i10 != 3) {
                            if (i == 2) {
                                f(riVar, 2, 0, 2, 0);
                            }
                            int h = riVar.h();
                            f(riVar, 1, (int) ((h * riVar.X) + 0.5f), 1, h);
                            riVar.h.e.c(riVar.j());
                            riVar.i.e.c(riVar.h());
                            riVar.e = true;
                        } else if (i10 == 1) {
                            f(riVar, 2, 0, i, 0);
                            riVar.h.e.m = riVar.j();
                        } else if (i10 == 2) {
                            int i12 = rjVar.aq[c2];
                            if (i12 == 1 || i12 == 4) {
                                f(riVar, 1, (int) ((f * rjVar.j()) + 0.5f), i, riVar.h());
                                riVar.h.e.c(riVar.j());
                                riVar.i.e.c(riVar.h());
                                riVar.e = true;
                            }
                        } else {
                            rh[] rhVarArr = riVar.R;
                            if (rhVarArr[c2].e == null || rhVarArr[1].e == null) {
                                f(riVar, 2, 0, i, 0);
                                riVar.h.e.c(riVar.j());
                                riVar.i.e.c(riVar.h());
                                riVar.e = true;
                            }
                        }
                    }
                    if (i != 3 && (i7 == 2 || i7 == 1)) {
                        if (i11 == 3) {
                            if (i7 == 2) {
                                f(riVar, 2, 0, 2, 0);
                            }
                            int j = riVar.j();
                            float f3 = riVar.X;
                            if (riVar.Y == -1) {
                                f3 = 1.0f / f3;
                            }
                            f(riVar, 1, j, 1, (int) ((j * f3) + 0.5f));
                            riVar.h.e.c(riVar.j());
                            riVar.i.e.c(riVar.h());
                            riVar.e = true;
                        } else if (i11 == 1) {
                            f(riVar, i7, 0, 2, 0);
                            riVar.i.e.m = riVar.h();
                        } else {
                            i5 = i7;
                            if (i11 == 2) {
                                int i13 = rjVar.aq[1];
                                if (i13 == 1 || i13 == 4) {
                                    f(riVar, i5, riVar.j(), 1, (int) ((f2 * rjVar.h()) + 0.5f));
                                    riVar.h.e.c(riVar.j());
                                    riVar.i.e.c(riVar.h());
                                    riVar.e = true;
                                }
                            } else {
                                rh[] rhVarArr2 = riVar.R;
                                if (rhVarArr2[2].e == null || rhVarArr2[3].e == null) {
                                    f(riVar, 2, 0, 3, 0);
                                    riVar.h.e.c(riVar.j());
                                    riVar.i.e.c(riVar.h());
                                    riVar.e = true;
                                    c = 0;
                                    i6++;
                                    c2 = c;
                                }
                            }
                        }
                    } else {
                        i5 = i7;
                    }
                    if (i5 == 3 && i == 3) {
                        if (i10 == 1 && i11 != 1) {
                            if (i11 == 2 && i10 == 2) {
                                int[] iArr2 = rjVar.aq;
                                c = 0;
                                if (iArr2[0] == 1 && iArr2[1] == 1) {
                                    f(riVar, 1, (int) ((f * rjVar.j()) + 0.5f), 1, (int) ((f2 * rjVar.h()) + 0.5f));
                                    riVar.h.e.c(riVar.j());
                                    riVar.i.e.c(riVar.h());
                                    riVar.e = true;
                                }
                            }
                        } else {
                            c = 0;
                            f(riVar, 2, 0, 2, 0);
                            riVar.h.e.m = riVar.j();
                            riVar.i.e.m = riVar.h();
                        }
                        i6++;
                        c2 = c;
                    }
                    c = 0;
                    i6++;
                    c2 = c;
                }
                if (i != 4 && i != 1) {
                    if (i == 2) {
                        c = c2;
                    }
                    if (i7 == 3) {
                        if (i10 != 3) {
                        }
                    }
                    if (i != 3) {
                    }
                    i5 = i7;
                    if (i5 == 3) {
                        if (i10 == 1) {
                        }
                        c = 0;
                        f(riVar, 2, 0, 2, 0);
                        riVar.h.e.m = riVar.j();
                        riVar.i.e.m = riVar.h();
                        i6++;
                        c2 = c;
                    }
                    c = 0;
                    i6++;
                    c2 = c;
                } else {
                    c = c2;
                    i9 = i;
                }
                int j2 = riVar.j();
                if (i7 == 4) {
                    i2 = (rjVar.j() - riVar.J.f) - riVar.L.f;
                    i3 = 1;
                } else {
                    i2 = j2;
                    i3 = i7;
                }
                int h2 = riVar.h();
                if (i9 == 4) {
                    i4 = (rjVar.h() - riVar.K.f) - riVar.M.f;
                    i9 = 1;
                } else {
                    i4 = h2;
                }
                f(riVar, i3, i2, i9, i4);
                riVar.h.e.c(riVar.j());
                riVar.i.e.c(riVar.h());
                riVar.e = true;
                i6++;
                c2 = c;
            }
            c = c2;
            i6++;
            c2 = c;
        }
    }
}
