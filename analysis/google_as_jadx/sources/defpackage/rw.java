package defpackage;

import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: rw  reason: default package */
/* loaded from: classes.dex */
public final class rw {
    public static final rq a = new rq();
    public static int b = 0;
    public static int c = 0;

    public static void a(int i, ri riVar, si siVar, boolean z) {
        boolean z2;
        rh rhVar;
        rh rhVar2;
        boolean z3;
        rh rhVar3;
        rh rhVar4;
        if (!riVar.n) {
            b++;
            if (!(riVar instanceof rj) && riVar.J() && c(riVar)) {
                rj.X(riVar, siVar, new rq());
            }
            rh K = riVar.K(2);
            rh K2 = riVar.K(4);
            int a2 = K.a();
            int a3 = K2.a();
            HashSet hashSet = K.a;
            if (hashSet != null && K.c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    int i2 = i + 1;
                    rh rhVar5 = (rh) it.next();
                    ri riVar2 = rhVar5.d;
                    boolean c2 = c(riVar2);
                    if (riVar2.J() && c2) {
                        rj.X(riVar2, siVar, new rq());
                    }
                    rh rhVar6 = riVar2.J;
                    if ((rhVar5 == rhVar6 && (rhVar4 = riVar2.L.e) != null && rhVar4.c) || (rhVar5 == riVar2.L && (rhVar3 = rhVar6.e) != null && rhVar3.c)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (riVar2.M() == 3 && !c2) {
                        if (riVar2.M() == 3 && riVar2.w >= 0 && riVar2.v >= 0 && ((riVar2.ah == 8 || (riVar2.s == 0 && riVar2.X == 0.0f)) && !riVar2.H() && z3 && !riVar2.H())) {
                            f(i2, riVar, siVar, riVar2, z);
                        }
                    } else if (!riVar2.J()) {
                        rh rhVar7 = riVar2.J;
                        if (rhVar5 == rhVar7 && riVar2.L.e == null) {
                            int b2 = rhVar7.b() + a2;
                            riVar2.v(b2, riVar2.j() + b2);
                            a(i2, riVar2, siVar, z);
                        } else {
                            rh rhVar8 = riVar2.L;
                            if (rhVar5 == rhVar8 && rhVar7.e == null) {
                                int b3 = a2 - rhVar8.b();
                                riVar2.v(b3 - riVar2.j(), b3);
                                a(i2, riVar2, siVar, z);
                            } else if (z3 && !riVar2.H()) {
                                e(i2, siVar, riVar2, z);
                            }
                        }
                    }
                }
            }
            if (!(riVar instanceof rl)) {
                HashSet hashSet2 = K2.a;
                if (hashSet2 != null && K2.c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        int i3 = i + 1;
                        rh rhVar9 = (rh) it2.next();
                        ri riVar3 = rhVar9.d;
                        boolean c3 = c(riVar3);
                        if (riVar3.J() && c3) {
                            rj.X(riVar3, siVar, new rq());
                        }
                        rh rhVar10 = riVar3.J;
                        if ((rhVar9 == rhVar10 && (rhVar2 = riVar3.L.e) != null && rhVar2.c) || (rhVar9 == riVar3.L && (rhVar = rhVar10.e) != null && rhVar.c)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (riVar3.M() == 3 && !c3) {
                            if (riVar3.M() == 3 && riVar3.w >= 0 && riVar3.v >= 0 && (riVar3.ah == 8 || (riVar3.s == 0 && riVar3.X == 0.0f))) {
                                if (!riVar3.H() && z2 && !riVar3.H()) {
                                    f(i3, riVar, siVar, riVar3, z);
                                }
                            }
                        } else if (!riVar3.J()) {
                            rh rhVar11 = riVar3.J;
                            if (rhVar9 == rhVar11 && riVar3.L.e == null) {
                                int b4 = rhVar11.b() + a3;
                                riVar3.v(b4, riVar3.j() + b4);
                                a(i3, riVar3, siVar, z);
                            } else {
                                rh rhVar12 = riVar3.L;
                                if (rhVar9 == rhVar12 && rhVar11.e == null) {
                                    int b5 = a3 - rhVar12.b();
                                    riVar3.v(b5 - riVar3.j(), b5);
                                    a(i3, riVar3, siVar, z);
                                } else if (z2 && !riVar3.H()) {
                                    e(i3, siVar, riVar3, z);
                                }
                            }
                        }
                    }
                }
                riVar.n = true;
            }
        }
    }

    public static void b(int i, ri riVar, si siVar) {
        boolean z;
        rh rhVar;
        rh rhVar2;
        boolean z2;
        rh rhVar3;
        rh rhVar4;
        if (!riVar.o) {
            c++;
            if (!(riVar instanceof rj) && riVar.J() && c(riVar)) {
                rj.X(riVar, siVar, new rq());
            }
            rh K = riVar.K(3);
            rh K2 = riVar.K(5);
            int a2 = K.a();
            int a3 = K2.a();
            HashSet hashSet = K.a;
            if (hashSet != null && K.c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    int i2 = i + 1;
                    rh rhVar5 = (rh) it.next();
                    ri riVar2 = rhVar5.d;
                    boolean c2 = c(riVar2);
                    if (riVar2.J() && c2) {
                        rj.X(riVar2, siVar, new rq());
                    }
                    rh rhVar6 = riVar2.K;
                    if ((rhVar5 == rhVar6 && (rhVar4 = riVar2.M.e) != null && rhVar4.c) || (rhVar5 == riVar2.M && (rhVar3 = rhVar6.e) != null && rhVar3.c)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (riVar2.N() == 3 && !c2) {
                        if (riVar2.N() == 3 && riVar2.z >= 0 && riVar2.y >= 0 && (riVar2.ah == 8 || (riVar2.t == 0 && riVar2.X == 0.0f))) {
                            if (!riVar2.I() && z2 && !riVar2.I()) {
                                h(i2, riVar, siVar, riVar2);
                            }
                        }
                    } else if (!riVar2.J()) {
                        rh rhVar7 = riVar2.K;
                        if (rhVar5 == rhVar7 && riVar2.M.e == null) {
                            int b2 = rhVar7.b() + a2;
                            riVar2.w(b2, riVar2.h() + b2);
                            b(i2, riVar2, siVar);
                        } else {
                            rh rhVar8 = riVar2.M;
                            if (rhVar5 == rhVar8 && rhVar7.e == null) {
                                int b3 = a2 - rhVar8.b();
                                riVar2.w(b3 - riVar2.h(), b3);
                                b(i2, riVar2, siVar);
                            } else if (z2 && !riVar2.I()) {
                                g(i2, siVar, riVar2);
                            }
                        }
                    }
                }
            }
            if (!(riVar instanceof rl)) {
                HashSet hashSet2 = K2.a;
                if (hashSet2 != null && K2.c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        int i3 = i + 1;
                        rh rhVar9 = (rh) it2.next();
                        ri riVar3 = rhVar9.d;
                        boolean c3 = c(riVar3);
                        if (riVar3.J() && c3) {
                            rj.X(riVar3, siVar, new rq());
                        }
                        rh rhVar10 = riVar3.K;
                        if ((rhVar9 == rhVar10 && (rhVar2 = riVar3.M.e) != null && rhVar2.c) || (rhVar9 == riVar3.M && (rhVar = rhVar10.e) != null && rhVar.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (riVar3.N() == 3 && !c3) {
                            if (riVar3.N() == 3 && riVar3.z >= 0 && riVar3.y >= 0 && (riVar3.ah == 8 || (riVar3.t == 0 && riVar3.X == 0.0f))) {
                                if (!riVar3.I() && z && !riVar3.I()) {
                                    h(i3, riVar, siVar, riVar3);
                                }
                            }
                        } else if (!riVar3.J()) {
                            rh rhVar11 = riVar3.K;
                            if (rhVar9 == rhVar11 && riVar3.M.e == null) {
                                int b4 = rhVar11.b() + a3;
                                riVar3.w(b4, riVar3.h() + b4);
                                b(i3, riVar3, siVar);
                            } else {
                                rh rhVar12 = riVar3.M;
                                if (rhVar9 == rhVar12 && rhVar11.e == null) {
                                    int b5 = a3 - rhVar12.b();
                                    riVar3.w(b5 - riVar3.h(), b5);
                                    b(i3, riVar3, siVar);
                                } else if (z && !riVar3.I()) {
                                    g(i3, siVar, riVar3);
                                }
                            }
                        }
                    }
                }
                rh K3 = riVar.K(6);
                if (K3.a != null && K3.c) {
                    int a4 = K3.a();
                    Iterator it3 = K3.a.iterator();
                    while (it3.hasNext()) {
                        int i4 = i + 1;
                        rh rhVar13 = (rh) it3.next();
                        ri riVar4 = rhVar13.d;
                        boolean c4 = c(riVar4);
                        if (riVar4.J() && c4) {
                            rj.X(riVar4, siVar, new rq());
                        }
                        if (riVar4.N() != 3 || c4) {
                            if (!riVar4.J() && rhVar13 == riVar4.N) {
                                int b6 = rhVar13.b() + a4;
                                if (riVar4.F) {
                                    int i5 = b6 - riVar4.ab;
                                    int i6 = riVar4.W + i5;
                                    riVar4.aa = i5;
                                    riVar4.K.e(i5);
                                    riVar4.M.e(i6);
                                    riVar4.N.e(b6);
                                    riVar4.m = true;
                                }
                                b(i4, riVar4, siVar);
                            }
                        }
                    }
                }
                riVar.o = true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        if (r8.F(0) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        if (r0 != 3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
        if (r8.G(0, r8.j()) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0066, code lost:
        if (r8.F(1) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0069, code lost:
        if (r1 != 3) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
        if (r8.G(1, r8.h()) != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(ri riVar) {
        boolean z;
        boolean z2;
        int M = riVar.M();
        int N = riVar.N();
        ri riVar2 = riVar.U;
        if (riVar2 == null) {
            riVar2 = null;
        }
        if (riVar2 != null) {
            riVar2.M();
        }
        if (riVar2 != null) {
            riVar2.N();
        }
        if (M != 1 && !riVar.e() && M != 2) {
            if (M == 3) {
                if (riVar.s == 0) {
                    if (riVar.X == 0.0f) {
                    }
                }
            }
            if (riVar.s == 1) {
            }
            z = false;
            if (N != 1 && !riVar.f() && N != 2) {
                if (N != 3) {
                    if (riVar.t == 0) {
                        if (riVar.X == 0.0f) {
                        }
                    }
                }
                if (riVar.t == 1) {
                }
                z2 = false;
                if (riVar.X > 0.0f) {
                    if (z || z2) {
                        return true;
                    }
                    z = false;
                    z2 = false;
                }
                if (z || !z2) {
                    return false;
                }
                return true;
            }
            z2 = true;
            if (riVar.X > 0.0f) {
            }
            if (z) {
            }
            return false;
        }
        z = true;
        if (N != 1) {
            if (N != 3) {
            }
            if (riVar.t == 1) {
            }
            z2 = false;
            if (riVar.X > 0.0f) {
            }
            if (z) {
            }
            return false;
        }
        z2 = true;
        if (riVar.X > 0.0f) {
        }
        if (z) {
        }
        return false;
    }

    public static void d(rf rfVar, si siVar, int i, boolean z) {
        if (rfVar.c()) {
            if (i == 0) {
                a(1, rfVar, siVar, z);
            } else {
                b(1, rfVar, siVar);
            }
        }
    }

    private static void e(int i, si siVar, ri riVar, boolean z) {
        float f;
        float f2 = riVar.ae;
        int a2 = riVar.J.e.a();
        int a3 = riVar.L.e.a();
        int b2 = riVar.J.b() + a2;
        int b3 = a3 - riVar.L.b();
        if (a2 == a3) {
            b3 = a3;
        }
        if (a2 == a3) {
            b2 = a2;
        }
        if (a2 == a3) {
            f2 = 0.5f;
        }
        int j = riVar.j();
        int i2 = (b3 - b2) - j;
        if (b2 > b3) {
            i2 = (b2 - b3) - j;
        }
        if (i2 > 0) {
            f = (f2 * i2) + 0.5f;
        } else {
            f = f2 * i2;
        }
        int i3 = ((int) f) + b2;
        int i4 = i3 + j;
        if (b2 > b3) {
            i4 = i3 - j;
        }
        riVar.v(i3, i4);
        a(i + 1, riVar, siVar, z);
    }

    private static void f(int i, ri riVar, si siVar, ri riVar2, boolean z) {
        int j;
        float f = riVar2.ae;
        int a2 = riVar2.J.e.a() + riVar2.J.b();
        int a3 = riVar2.L.e.a() - riVar2.L.b();
        if (a3 >= a2) {
            int j2 = riVar2.j();
            int i2 = a3 - a2;
            if (riVar2.ah != 8) {
                int i3 = riVar2.s;
                if (i3 == 2) {
                    if (riVar instanceof rj) {
                        j = riVar.j();
                    } else {
                        j = riVar.U.j();
                    }
                    j2 = (int) (riVar2.ae * 0.5f * j);
                } else if (i3 == 0) {
                    j2 = i2;
                }
                j2 = Math.max(riVar2.v, j2);
                int i4 = riVar2.w;
                if (i4 > 0) {
                    j2 = Math.min(i4, j2);
                }
            }
            int i5 = a2 + ((int) ((f * (i2 - j2)) + 0.5f));
            riVar2.v(i5, j2 + i5);
            a(i + 1, riVar2, siVar, z);
        }
    }

    private static void g(int i, si siVar, ri riVar) {
        float f;
        float f2 = riVar.af;
        int a2 = riVar.K.e.a();
        int a3 = riVar.M.e.a();
        int b2 = riVar.K.b() + a2;
        int b3 = a3 - riVar.M.b();
        if (a2 == a3) {
            b3 = a3;
        }
        if (a2 == a3) {
            b2 = a2;
        }
        if (a2 == a3) {
            f2 = 0.5f;
        }
        int h = riVar.h();
        int i2 = (b3 - b2) - h;
        if (b2 > b3) {
            i2 = (b2 - b3) - h;
        }
        if (i2 > 0) {
            f = (f2 * i2) + 0.5f;
        } else {
            f = f2 * i2;
        }
        int i3 = (int) f;
        int i4 = b2 + i3;
        int i5 = i4 + h;
        if (b2 > b3) {
            i4 = b2 - i3;
            i5 = i4 - h;
        }
        riVar.w(i4, i5);
        b(i + 1, riVar, siVar);
    }

    private static void h(int i, ri riVar, si siVar, ri riVar2) {
        int h;
        float f = riVar2.af;
        int a2 = riVar2.K.e.a() + riVar2.K.b();
        int a3 = riVar2.M.e.a() - riVar2.M.b();
        if (a3 >= a2) {
            int h2 = riVar2.h();
            int i2 = a3 - a2;
            if (riVar2.ah != 8) {
                int i3 = riVar2.t;
                if (i3 == 2) {
                    if (riVar instanceof rj) {
                        h = riVar.h();
                    } else {
                        h = riVar.U.h();
                    }
                    h2 = (int) (f * 0.5f * h);
                } else if (i3 == 0) {
                    h2 = i2;
                }
                h2 = Math.max(riVar2.y, h2);
                int i4 = riVar2.z;
                if (i4 > 0) {
                    h2 = Math.min(i4, h2);
                }
            }
            int i5 = a2 + ((int) ((f * (i2 - h2)) + 0.5f));
            riVar2.w(i5, h2 + i5);
            b(i + 1, riVar2, siVar);
        }
    }
}
