package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: qz  reason: default package */
/* loaded from: classes.dex */
public final class qz {
    public static boolean a = false;
    public static long b;
    public final iru j;
    private final qy r;
    private qy s;
    private int k = 1000;
    public boolean c = false;
    int d = 0;
    private int l = 32;
    private int m = 32;
    public boolean f = false;
    public boolean g = false;
    private boolean[] n = new boolean[32];
    int h = 1;
    int i = 0;
    private int o = 32;
    private rd[] p = new rd[1000];
    private int q = 0;
    qy[] e = new qy[32];

    public qz() {
        t();
        iru iruVar = new iru((byte[]) null);
        this.j = iruVar;
        this.r = new rc(iruVar);
        this.s = new qy(iruVar);
    }

    public static final int o(Object obj) {
        rd rdVar = ((rh) obj).h;
        if (rdVar != null) {
            return (int) (rdVar.f + 0.5f);
        }
        return 0;
    }

    private final void q(qy qyVar) {
        int i;
        if (qyVar.d) {
            qyVar.a.d(this, qyVar.b);
        } else {
            qy[] qyVarArr = this.e;
            int i2 = this.i;
            qyVarArr[i2] = qyVar;
            rd rdVar = qyVar.a;
            rdVar.d = i2;
            this.i = i2 + 1;
            rdVar.e(this, qyVar);
        }
        if (this.c) {
            int i3 = 0;
            while (i3 < this.i) {
                if (this.e[i3] == null) {
                    System.out.println("WTF");
                }
                qy qyVar2 = this.e[i3];
                if (qyVar2 != null && qyVar2.d) {
                    qyVar2.a.d(this, qyVar2.b);
                    ((out) this.j.c).h(qyVar2);
                    this.e[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.i;
                        if (i4 >= i) {
                            break;
                        }
                        qy[] qyVarArr2 = this.e;
                        int i6 = i4 - 1;
                        qy qyVar3 = qyVarArr2[i4];
                        qyVarArr2[i6] = qyVar3;
                        rd rdVar2 = qyVar3.a;
                        if (rdVar2.d == i4) {
                            rdVar2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.e[i5] = null;
                    }
                    this.i = i - 1;
                    i3--;
                }
                i3++;
            }
            this.c = false;
        }
    }

    private final void r() {
        for (int i = 0; i < this.i; i++) {
            qy qyVar = this.e[i];
            qyVar.a.f = qyVar.b;
        }
    }

    private final void s() {
        int i = this.l;
        int i2 = i + i;
        this.l = i2;
        this.e = (qy[]) Arrays.copyOf(this.e, i2);
        this.j.b = (rd[]) Arrays.copyOf((Object[]) this.j.b, this.l);
        int i3 = this.l;
        this.n = new boolean[i3];
        this.m = i3;
        this.o = i3;
    }

    private final void t() {
        for (int i = 0; i < this.i; i++) {
            qy qyVar = this.e[i];
            if (qyVar != null) {
                ((out) this.j.c).h(qyVar);
            }
            this.e[i] = null;
        }
    }

    private final void u(qy qyVar) {
        qx qxVar;
        int i;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.n[i2] = false;
        }
        boolean z = false;
        int i3 = 0;
        while (!z) {
            z = true;
            i3++;
            int i4 = this.h;
            if (i3 < i4 + i4) {
                rd rdVar = qyVar.a;
                if (rdVar != null) {
                    this.n[rdVar.c] = true;
                }
                rd k = qyVar.k(this.n);
                if (k != null) {
                    boolean[] zArr = this.n;
                    int i5 = k.c;
                    if (!zArr[i5]) {
                        zArr[i5] = true;
                    } else {
                        return;
                    }
                }
                if (k != null) {
                    float f = Float.MAX_VALUE;
                    int i6 = -1;
                    for (int i7 = 0; i7 < this.i; i7++) {
                        qy qyVar2 = this.e[i7];
                        if (qyVar2.a.n != 1 && !qyVar2.d && (i = (qxVar = qyVar2.e).e) != -1) {
                            int i8 = 0;
                            while (true) {
                                if (i != -1 && i8 < qxVar.a) {
                                    if (qxVar.b[i] == k.c) {
                                        float a2 = qyVar2.e.a(k);
                                        if (a2 < 0.0f) {
                                            float f2 = (-qyVar2.b) / a2;
                                            if (f2 < f) {
                                                i6 = i7;
                                                f = f2;
                                            }
                                        }
                                    } else {
                                        i = qxVar.c[i];
                                        i8++;
                                    }
                                }
                            }
                        }
                    }
                    if (i6 >= 0) {
                        qy qyVar3 = this.e[i6];
                        qyVar3.a.d = -1;
                        qyVar3.b(k);
                        rd rdVar2 = qyVar3.a;
                        rdVar2.d = i6;
                        rdVar2.e(this, qyVar3);
                    }
                    z = false;
                }
            } else {
                return;
            }
        }
    }

    private final rd v(int i) {
        rd rdVar = (rd) ((out) this.j.a).g();
        if (rdVar == null) {
            rdVar = new rd(i);
            rdVar.n = i;
        } else {
            rdVar.c();
            rdVar.n = i;
        }
        int i2 = this.q;
        int i3 = this.k;
        if (i2 >= i3) {
            int i4 = i3 + i3;
            this.k = i4;
            this.p = (rd[]) Arrays.copyOf(this.p, i4);
        }
        rd[] rdVarArr = this.p;
        int i5 = this.q;
        this.q = i5 + 1;
        rdVarArr[i5] = rdVar;
        return rdVar;
    }

    public final qy a() {
        qy qyVar = (qy) ((out) this.j.c).g();
        if (qyVar == null) {
            qyVar = new qy(this.j);
            b++;
        } else {
            qyVar.a = null;
            qyVar.e.f();
            qyVar.b = 0.0f;
            qyVar.d = false;
        }
        rd.a++;
        return qyVar;
    }

    public final rd b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.h + 1 >= this.m) {
            s();
        }
        rh rhVar = (rh) obj;
        rd rdVar = rhVar.h;
        if (rdVar == null) {
            rhVar.i();
            rdVar = rhVar.h;
        }
        int i = rdVar.c;
        if (i != -1) {
            if (i > this.d || ((rd[]) this.j.b)[i] == null) {
                if (i != -1) {
                    rdVar.c();
                }
            }
            return rdVar;
        }
        int i2 = this.d + 1;
        this.d = i2;
        this.h++;
        rdVar.c = i2;
        rdVar.n = 1;
        ((rd[]) this.j.b)[i2] = rdVar;
        return rdVar;
    }

    public final rd c() {
        if (this.h + 1 >= this.m) {
            s();
        }
        rd v = v(3);
        int i = this.d + 1;
        this.d = i;
        this.h++;
        v.c = i;
        ((rd[]) this.j.b)[i] = v;
        return v;
    }

    public final void d(rd rdVar, rd rdVar2, int i, float f, rd rdVar3, rd rdVar4, int i2, int i3) {
        qy a2 = a();
        if (rdVar2 == rdVar3) {
            a2.e.g(rdVar, 1.0f);
            a2.e.g(rdVar4, 1.0f);
            a2.e.g(rdVar2, -2.0f);
        } else if (f == 0.5f) {
            a2.e.g(rdVar, 1.0f);
            a2.e.g(rdVar2, -1.0f);
            a2.e.g(rdVar3, -1.0f);
            a2.e.g(rdVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                a2.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            a2.e.g(rdVar, -1.0f);
            a2.e.g(rdVar2, 1.0f);
            a2.b = i;
        } else if (f >= 1.0f) {
            a2.e.g(rdVar4, -1.0f);
            a2.e.g(rdVar3, 1.0f);
            a2.b = -i2;
        } else {
            float f2 = 1.0f - f;
            a2.e.g(rdVar, f2);
            a2.e.g(rdVar2, -f2);
            a2.e.g(rdVar3, -f);
            a2.e.g(rdVar4, f);
            if (i > 0 || i2 > 0) {
                a2.b = ((-i) * f2) + (i2 * f);
            }
        }
        if (i3 != 8) {
            a2.f(this, i3);
        }
        e(a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b9 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(qy qyVar) {
        boolean z;
        boolean z2;
        rd rdVar;
        rd a2;
        if (this.i + 1 >= this.o || this.h + 1 >= this.m) {
            s();
        }
        if (!qyVar.d) {
            if (this.e.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int i = qyVar.e.a;
                    for (int i2 = 0; i2 < i; i2++) {
                        rd d = qyVar.e.d(i2);
                        if (d.d == -1 && !d.g) {
                            boolean z4 = d.m;
                        } else {
                            qyVar.c.add(d);
                        }
                    }
                    int size = qyVar.c.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            rd rdVar2 = (rd) qyVar.c.get(i3);
                            if (rdVar2.g) {
                                qyVar.c(this, rdVar2, true);
                            } else {
                                boolean z5 = rdVar2.m;
                                qyVar.d(this, this.e[rdVar2.d], true);
                            }
                        }
                        qyVar.c.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (qyVar.a != null && qyVar.e.a == 0) {
                    qyVar.d = true;
                    this.c = true;
                }
            }
            if (!qyVar.e()) {
                float f = qyVar.b;
                if (f < 0.0f) {
                    qyVar.b = -f;
                    qx qxVar = qyVar.e;
                    int i4 = qxVar.e;
                    for (int i5 = 0; i4 != -1 && i5 < qxVar.a; i5++) {
                        float[] fArr = qxVar.d;
                        fArr[i4] = -fArr[i4];
                        i4 = qxVar.c[i4];
                    }
                }
                int i6 = qyVar.e.a;
                float f2 = 0.0f;
                float f3 = 0.0f;
                rd rdVar3 = null;
                rd rdVar4 = null;
                boolean z6 = false;
                boolean z7 = false;
                for (int i7 = 0; i7 < i6; i7++) {
                    float b2 = qyVar.e.b(i7);
                    rd d2 = qyVar.e.d(i7);
                    if (d2.n == 1) {
                        if (rdVar3 == null) {
                            z6 = qy.l(d2);
                        } else if (f2 > b2) {
                            z6 = qy.l(d2);
                        } else if (!z6 && qy.l(d2)) {
                            z6 = true;
                        }
                        rdVar3 = d2;
                        f2 = b2;
                    } else if (rdVar3 == null) {
                        if (b2 < 0.0f) {
                            if (rdVar4 == null) {
                                z7 = qy.l(d2);
                            } else if (f3 > b2) {
                                z7 = qy.l(d2);
                            } else if (!z7 && qy.l(d2)) {
                                z7 = true;
                            }
                            rdVar4 = d2;
                            rdVar3 = null;
                            f3 = b2;
                        }
                        rdVar3 = null;
                    }
                }
                if (rdVar3 == null) {
                    rdVar3 = rdVar4;
                }
                if (rdVar3 == null) {
                    z = true;
                } else {
                    qyVar.b(rdVar3);
                    z = false;
                }
                if (qyVar.e.a == 0) {
                    qyVar.d = true;
                }
                if (z) {
                    if (this.h + 1 >= this.m) {
                        s();
                    }
                    rd v = v(3);
                    int i8 = this.d + 1;
                    this.d = i8;
                    this.h++;
                    v.c = i8;
                    ((rd[]) this.j.b)[i8] = v;
                    qyVar.a = v;
                    int i9 = this.i;
                    q(qyVar);
                    if (this.i == i9 + 1) {
                        qy qyVar2 = this.s;
                        qyVar2.a = null;
                        qyVar2.e.f();
                        int i10 = 0;
                        while (true) {
                            qx qxVar2 = qyVar.e;
                            if (i10 >= qxVar2.a) {
                                break;
                            }
                            qyVar2.e.e(qxVar2.d(i10), qyVar.e.b(i10), true);
                            i10++;
                        }
                        u(this.s);
                        if (v.d == -1) {
                            if (qyVar.a == v && (a2 = qyVar.a(null, v)) != null) {
                                qyVar.b(a2);
                            }
                            if (!qyVar.d) {
                                qyVar.a.e(this, qyVar);
                            }
                            ((out) this.j.c).h(qyVar);
                            this.i--;
                        }
                        z2 = true;
                        rdVar = qyVar.a;
                        if (rdVar == null) {
                            if ((rdVar.n != 1 && qyVar.b < 0.0f) || z2) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                z2 = false;
                rdVar = qyVar.a;
                if (rdVar == null) {
                }
            } else {
                return;
            }
        }
        q(qyVar);
    }

    public final void f(rd rdVar, int i) {
        int i2 = rdVar.d;
        if (i2 == -1) {
            rdVar.d(this, i);
            for (int i3 = 0; i3 < this.d + 1; i3++) {
                rd rdVar2 = ((rd[]) this.j.b)[i3];
            }
        } else if (i2 != -1) {
            qy qyVar = this.e[i2];
            if (qyVar.d) {
                qyVar.b = i;
            } else if (qyVar.e.a == 0) {
                qyVar.d = true;
                qyVar.b = i;
            } else {
                qy a2 = a();
                if (i < 0) {
                    a2.b = -i;
                    a2.e.g(rdVar, 1.0f);
                } else {
                    a2.b = i;
                    a2.e.g(rdVar, -1.0f);
                }
                e(a2);
            }
        } else {
            float f = i;
            qy a3 = a();
            a3.a = rdVar;
            rdVar.f = f;
            a3.b = f;
            a3.d = true;
            e(a3);
        }
    }

    public final void g(rd rdVar, rd rdVar2, int i, int i2) {
        qy a2 = a();
        rd c = c();
        c.e = 0;
        a2.h(rdVar, rdVar2, c, i);
        if (i2 != 8) {
            i(a2, (int) (-a2.e.a(c)), i2);
        }
        e(a2);
    }

    public final void h(rd rdVar, rd rdVar2, int i, int i2) {
        qy a2 = a();
        rd c = c();
        c.e = 0;
        a2.i(rdVar, rdVar2, c, i);
        if (i2 != 8) {
            i(a2, (int) (-a2.e.a(c)), i2);
        }
        e(a2);
    }

    final void i(qy qyVar, int i, int i2) {
        qyVar.e.g(p(i2), i);
    }

    public final void j() {
        qy qyVar = this.r;
        if (qyVar.e()) {
            r();
        } else if (this.g) {
            for (int i = 0; i < this.i; i++) {
                if (!this.e[i].d) {
                    l(this.r);
                    return;
                }
            }
            r();
        } else {
            l(qyVar);
        }
    }

    public final void k() {
        iru iruVar;
        int i = 0;
        while (true) {
            iruVar = this.j;
            rd[] rdVarArr = (rd[]) iruVar.b;
            if (i >= rdVarArr.length) {
                break;
            }
            rd rdVar = rdVarArr[i];
            if (rdVar != null) {
                rdVar.c();
            }
            i++;
        }
        Object obj = iruVar.a;
        rd[] rdVarArr2 = this.p;
        int i2 = this.q;
        int length = rdVarArr2.length;
        if (i2 > length) {
            i2 = length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            rd rdVar2 = rdVarArr2[i3];
            out outVar = (out) obj;
            int i4 = outVar.a;
            if (i4 < 256) {
                ((Object[]) outVar.b)[i4] = rdVar2;
                outVar.a = i4 + 1;
            }
        }
        this.q = 0;
        Arrays.fill((Object[]) this.j.b, (Object) null);
        this.d = 0;
        rc rcVar = (rc) this.r;
        rcVar.f = 0;
        rcVar.b = 0.0f;
        this.h = 1;
        for (int i5 = 0; i5 < this.i; i5++) {
            qy qyVar = this.e[i5];
        }
        t();
        this.i = 0;
        this.s = new qy(this.j);
    }

    final void l(qy qyVar) {
        boolean z;
        boolean z2;
        int i = 0;
        while (true) {
            if (i >= this.i) {
                break;
            }
            qy qyVar2 = this.e[i];
            if (qyVar2.a.n != 1) {
                float f = 0.0f;
                if (qyVar2.b < 0.0f) {
                    boolean z3 = false;
                    int i2 = 0;
                    while (!z3) {
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < this.i) {
                            qy qyVar3 = this.e[i5];
                            if (qyVar3.a.n != 1 && !qyVar3.d && qyVar3.b < f) {
                                int i7 = qyVar3.e.a;
                                int i8 = 0;
                                while (i8 < i7) {
                                    rd d = qyVar3.e.d(i8);
                                    float a2 = qyVar3.e.a(d);
                                    if (a2 > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = d.h[i9] / a2;
                                            if ((f3 < f2 && i9 == i6) || i9 > i6) {
                                                i4 = d.c;
                                                i6 = i9;
                                                f2 = f3;
                                                i3 = i5;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i5++;
                            f = 0.0f;
                        }
                        if (i3 != -1) {
                            qy qyVar4 = this.e[i3];
                            qyVar4.a.d = -1;
                            qyVar4.b(((rd[]) this.j.b)[i4]);
                            rd rdVar = qyVar4.a;
                            rdVar.d = i3;
                            rdVar.e(this, qyVar4);
                            z = false;
                        } else {
                            z = true;
                        }
                        if (i2 > this.h / 2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        z3 = (!z2) | z;
                        f = 0.0f;
                    }
                }
            }
            i++;
        }
        u(qyVar);
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(rd rdVar, rd rdVar2, int i, int i2) {
        boolean z;
        if (i2 == 8) {
            if (rdVar2.g && rdVar.d == -1) {
                rdVar.d(this, rdVar2.f + i);
                return;
            }
            i2 = 8;
        }
        qy a2 = a();
        if (i != 0) {
            if (i < 0) {
                i = -i;
                z = true;
            } else {
                z = false;
            }
            a2.b = i;
            if (z) {
                a2.e.g(rdVar, 1.0f);
                a2.e.g(rdVar2, -1.0f);
                if (i2 != 8) {
                    a2.f(this, i2);
                }
                e(a2);
            }
        }
        a2.e.g(rdVar, -1.0f);
        a2.e.g(rdVar2, 1.0f);
        if (i2 != 8) {
        }
        e(a2);
    }

    public final void n(rd rdVar, rd rdVar2, rd rdVar3, rd rdVar4, float f) {
        qy a2 = a();
        a2.g(rdVar, rdVar2, rdVar3, rdVar4, f);
        e(a2);
    }

    public final rd p(int i) {
        if (this.h + 1 >= this.m) {
            s();
        }
        rd v = v(4);
        int i2 = this.d + 1;
        this.d = i2;
        this.h++;
        v.c = i2;
        v.e = i;
        ((rd[]) this.j.b)[i2] = v;
        rc rcVar = (rc) this.r;
        rb rbVar = rcVar.g;
        rbVar.a = v;
        Arrays.fill(rbVar.a.i, 0.0f);
        v.i[v.e] = 1.0f;
        rcVar.m(v);
        return v;
    }
}
