package defpackage;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: rj  reason: default package */
/* loaded from: classes.dex */
public final class rj extends rp {
    public int ar;
    public int as;
    public int b;
    public final nzn aH = new nzn(this);
    public final rt a = new rt(this);
    public si aG = null;
    public boolean c = false;
    public final qz d = new qz();
    public int at = 0;
    public int au = 0;
    public rg[] av = new rg[4];
    public rg[] aw = new rg[4];
    public int ax = 257;
    public boolean ay = false;
    public boolean az = false;
    public WeakReference aA = null;
    public WeakReference aB = null;
    public WeakReference aC = null;
    public WeakReference aD = null;
    final HashSet aE = new HashSet();
    public final rq aF = new rq();

    public static void X(ri riVar, si siVar, rq rqVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        if (siVar == null) {
            return;
        }
        if (riVar.ah != 8 && !(riVar instanceof rl) && !(riVar instanceof rf)) {
            rqVar.i = riVar.M();
            rqVar.j = riVar.N();
            rqVar.a = riVar.j();
            rqVar.b = riVar.h();
            rqVar.g = false;
            rqVar.h = 0;
            if (rqVar.i == 3) {
                z = true;
            } else {
                z = false;
            }
            if (rqVar.j == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && riVar.X > 0.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && riVar.X > 0.0f) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z && riVar.F(0) && riVar.s == 0 && !z3) {
                rqVar.i = 2;
                if (z2 && riVar.t == 0) {
                    rqVar.i = 1;
                }
                z = false;
            }
            if (z2 && riVar.F(1) && riVar.t == 0 && !z4) {
                rqVar.j = 2;
                if (z && riVar.s == 0) {
                    rqVar.j = 1;
                }
                z2 = false;
            }
            if (riVar.e()) {
                rqVar.i = 1;
                z = false;
            }
            if (riVar.f()) {
                rqVar.j = 1;
                z2 = false;
            }
            if (z3) {
                if (riVar.u[0] == 4) {
                    rqVar.i = 1;
                } else if (!z2) {
                    if (rqVar.j == 1) {
                        i2 = rqVar.b;
                    } else {
                        rqVar.i = 2;
                        siVar.a(riVar, rqVar);
                        i2 = rqVar.d;
                    }
                    rqVar.i = 1;
                    rqVar.a = (int) (riVar.X * i2);
                }
            }
            if (z4) {
                if (riVar.u[1] == 4) {
                    rqVar.j = 1;
                } else if (!z) {
                    if (rqVar.i == 1) {
                        i = rqVar.a;
                    } else {
                        rqVar.j = 2;
                        siVar.a(riVar, rqVar);
                        i = rqVar.c;
                    }
                    rqVar.j = 1;
                    float f = i;
                    if (riVar.Y == -1) {
                        rqVar.b = (int) (f / riVar.X);
                    } else {
                        rqVar.b = (int) (riVar.X * f);
                    }
                }
            }
            siVar.a(riVar, rqVar);
            riVar.C(rqVar.c);
            riVar.x(rqVar.d);
            riVar.F = rqVar.f;
            riVar.u(rqVar.e);
            rqVar.h = 0;
            boolean z5 = rqVar.g;
            return;
        }
        rqVar.c = 0;
        rqVar.d = 0;
    }

    private final void Z(rh rhVar, rd rdVar) {
        qz qzVar = this.d;
        qzVar.g(rdVar, qzVar.b(rhVar), 0, 5);
    }

    private final void aa(rh rhVar, rd rdVar) {
        qz qzVar = this.d;
        qzVar.g(qzVar.b(rhVar), rdVar, 0, 5);
    }

    private final void ab() {
        this.at = 0;
        this.au = 0;
    }

    @Override // defpackage.ri
    public final void D(boolean z, boolean z2) {
        super.D(z, z2);
        int size = this.aI.size();
        for (int i = 0; i < size; i++) {
            ((ri) this.aI.get(i)).D(z, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x061f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0960 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x096e A[LOOP:14: B:553:0x096c->B:554:0x096e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x09f6  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0a54  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    @Override // defpackage.rp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        qz qzVar;
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        int i8;
        ArrayList arrayList;
        int i9;
        int size;
        int i10;
        boolean z6;
        int max;
        ?? r2;
        boolean z7;
        int max2;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        int max3;
        int max4;
        boolean z10;
        int i13;
        ArrayList arrayList2;
        rf rfVar;
        boolean z11;
        char c;
        int i14;
        ri riVar;
        sb sbVar;
        sb sbVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z12;
        boolean z13;
        this.Z = 0;
        this.aa = 0;
        this.ay = false;
        this.az = false;
        int size2 = this.aI.size();
        int max5 = Math.max(0, j());
        int max6 = Math.max(0, h());
        int[] iArr = this.aq;
        int i20 = iArr[1];
        int i21 = iArr[0];
        int i22 = -1;
        if (this.b == 0 && rn.b(this.ax, 1)) {
            si siVar = this.aG;
            int M = M();
            int N = N();
            rw.b = 0;
            rw.c = 0;
            t();
            ArrayList arrayList3 = this.aI;
            int size3 = arrayList3.size();
            for (int i23 = 0; i23 < size3; i23++) {
                ((ri) arrayList3.get(i23)).t();
            }
            boolean z14 = this.c;
            if (M == 1) {
                v(0, j());
            } else {
                this.J.e(0);
                this.Z = 0;
            }
            int i24 = 0;
            boolean z15 = false;
            boolean z16 = false;
            while (i24 < size3) {
                ri riVar2 = (ri) arrayList3.get(i24);
                if (riVar2 instanceof rl) {
                    rl rlVar = (rl) riVar2;
                    if (rlVar.ar == 1) {
                        int i25 = rlVar.b;
                        if (i25 != i22) {
                            rlVar.a(i25);
                        } else if (rlVar.c != i22 && e()) {
                            rlVar.a(j() - rlVar.c);
                        } else if (e()) {
                            rlVar.a((int) ((rlVar.a * j()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else if ((riVar2 instanceof rf) && ((rf) riVar2).a() == 0) {
                    z16 = true;
                }
                i24++;
                i22 = -1;
            }
            if (z15) {
                for (int i26 = 0; i26 < size3; i26++) {
                    ri riVar3 = (ri) arrayList3.get(i26);
                    if (riVar3 instanceof rl) {
                        rl rlVar2 = (rl) riVar3;
                        if (rlVar2.ar == 1) {
                            rw.a(0, rlVar2, siVar, z14);
                        }
                    }
                }
            }
            int i27 = 0;
            rw.a(0, this, siVar, z14);
            if (z16) {
                for (int i28 = 0; i28 < size3; i28++) {
                    ri riVar4 = (ri) arrayList3.get(i28);
                    if (riVar4 instanceof rf) {
                        rf rfVar2 = (rf) riVar4;
                        if (rfVar2.a() == 0) {
                            rw.d(rfVar2, siVar, 0, z14);
                        }
                    }
                }
            }
            if (N == 1) {
                w(0, h());
                z12 = false;
                z13 = false;
            } else {
                this.K.e(0);
                this.aa = 0;
                z12 = false;
                z13 = false;
                i27 = 0;
            }
            while (i27 < size3) {
                ri riVar5 = (ri) arrayList3.get(i27);
                if (riVar5 instanceof rl) {
                    rl rlVar3 = (rl) riVar5;
                    if (rlVar3.ar == 0) {
                        int i29 = rlVar3.b;
                        if (i29 != -1) {
                            rlVar3.a(i29);
                        } else if (rlVar3.c != -1 && f()) {
                            rlVar3.a(h() - rlVar3.c);
                        } else if (f()) {
                            rlVar3.a((int) ((rlVar3.a * h()) + 0.5f));
                        }
                        z12 = true;
                    }
                } else if ((riVar5 instanceof rf) && ((rf) riVar5).a() == 1) {
                    z13 = true;
                }
                i27++;
            }
            if (z12) {
                for (int i30 = 0; i30 < size3; i30++) {
                    ri riVar6 = (ri) arrayList3.get(i30);
                    if (riVar6 instanceof rl) {
                        rl rlVar4 = (rl) riVar6;
                        if (rlVar4.ar == 0) {
                            rw.b(1, rlVar4, siVar);
                        }
                    }
                }
            }
            rw.b(0, this, siVar);
            if (z13) {
                for (int i31 = 0; i31 < size3; i31++) {
                    ri riVar7 = (ri) arrayList3.get(i31);
                    if (riVar7 instanceof rf) {
                        rf rfVar3 = (rf) riVar7;
                        if (rfVar3.a() == 1) {
                            rw.d(rfVar3, siVar, 1, z14);
                        }
                    }
                }
            }
            for (int i32 = 0; i32 < size3; i32++) {
                ri riVar8 = (ri) arrayList3.get(i32);
                if (riVar8.J() && rw.c(riVar8)) {
                    X(riVar8, siVar, rw.a);
                    if (riVar8 instanceof rl) {
                        if (((rl) riVar8).ar == 0) {
                            rw.b(0, riVar8, siVar);
                        } else {
                            rw.a(0, riVar8, siVar, z14);
                        }
                    } else {
                        rw.a(0, riVar8, siVar, z14);
                        rw.b(0, riVar8, siVar);
                    }
                }
            }
            for (int i33 = 0; i33 < size2; i33++) {
                ri riVar9 = (ri) this.aI.get(i33);
                if (riVar9.J() && !(riVar9 instanceof rl) && !(riVar9 instanceof rf) && !(riVar9 instanceof ro)) {
                    boolean z17 = riVar9.G;
                    int L = riVar9.L(0);
                    int L2 = riVar9.L(1);
                    if (L != 3 || riVar9.s == 1 || L2 != 3 || riVar9.t == 1) {
                        X(riVar9, this.aG, new rq());
                    }
                }
            }
        }
        if (size2 > 2) {
            if (i21 != 2) {
                if (i20 == 2) {
                    i20 = 2;
                }
                i3 = max5;
                i2 = i21;
                i4 = i20;
                i = size2;
                z = false;
                i5 = max6;
                int i34 = 64;
                if (W(64) && !W(128)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                qzVar = this.d;
                qzVar.f = false;
                qzVar.g = false;
                if (this.ax != 0 && z2) {
                    qzVar.g = true;
                }
                ArrayList arrayList4 = this.aI;
                if (M() == 2 && N() != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                ab();
                i6 = i;
                for (i7 = 0; i7 < i6; i7++) {
                    ri riVar10 = (ri) this.aI.get(i7);
                    if (riVar10 instanceof rp) {
                        ((rp) riVar10).T();
                    }
                }
                z4 = z;
                z5 = true;
                int i35 = 0;
                while (z5) {
                    int i36 = i35 + 1;
                    try {
                        this.d.k();
                        ab();
                        q(this.d);
                        for (int i37 = 0; i37 < i6; i37++) {
                            ((ri) this.aI.get(i37)).q(this.d);
                        }
                        qz qzVar2 = this.d;
                        boolean W = W(i34);
                        b(qzVar2, W);
                        int size4 = this.aI.size();
                        int i38 = 0;
                        boolean z18 = false;
                        while (i38 < size4) {
                            try {
                                riVar = (ri) this.aI.get(i38);
                                riVar.y(0, false);
                                i14 = i36;
                            } catch (Exception e) {
                                e = e;
                                i14 = i36;
                            }
                            try {
                                riVar.y(1, false);
                                z18 |= riVar instanceof rf;
                                i38++;
                                i36 = i14;
                            } catch (Exception e2) {
                                e = e2;
                                i8 = i5;
                                arrayList = arrayList4;
                                i9 = i14;
                                e.printStackTrace();
                                PrintStream printStream = System.out;
                                e.toString();
                                printStream.println("EXCEPTION : ".concat(e.toString()));
                                rn.a[2] = false;
                                boolean W2 = W(64);
                                R(W2);
                                size = this.aI.size();
                                z6 = false;
                                while (i10 < size) {
                                }
                                if (z3) {
                                }
                                max = Math.max(this.ac, j());
                                if (max <= j()) {
                                }
                                max2 = Math.max(this.ad, h());
                                if (max2 <= h()) {
                                }
                                if (z4) {
                                }
                                if (i9 <= 8) {
                                }
                                z5 = z9 & z8;
                                i35 = i9;
                                i5 = i11;
                                arrayList4 = arrayList;
                                i34 = 64;
                            }
                        }
                        int i39 = i36;
                        if (z18) {
                            for (int i40 = 0; i40 < size4; i40++) {
                                ri riVar11 = (ri) this.aI.get(i40);
                                if (riVar11 instanceof rf) {
                                    rf rfVar4 = (rf) riVar11;
                                    int i41 = 0;
                                    while (i41 < rfVar4.as) {
                                        ri riVar12 = rfVar4.ar[i41];
                                        if (!rfVar4.b && !riVar12.d()) {
                                            rfVar = rfVar4;
                                        } else {
                                            int i42 = rfVar4.a;
                                            rfVar = rfVar4;
                                            if (i42 != 0) {
                                                if (i42 == 1) {
                                                    z11 = true;
                                                } else {
                                                    if (i42 != 2) {
                                                        c = 3;
                                                        if (i42 != 3) {
                                                            continue;
                                                        }
                                                    } else {
                                                        c = 3;
                                                    }
                                                    try {
                                                        riVar12.y(1, true);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        i8 = i5;
                                                        arrayList = arrayList4;
                                                        i9 = i39;
                                                        e.printStackTrace();
                                                        PrintStream printStream2 = System.out;
                                                        e.toString();
                                                        printStream2.println("EXCEPTION : ".concat(e.toString()));
                                                        rn.a[2] = false;
                                                        boolean W22 = W(64);
                                                        R(W22);
                                                        size = this.aI.size();
                                                        z6 = false;
                                                        while (i10 < size) {
                                                        }
                                                        if (z3) {
                                                        }
                                                        max = Math.max(this.ac, j());
                                                        if (max <= j()) {
                                                        }
                                                        max2 = Math.max(this.ad, h());
                                                        if (max2 <= h()) {
                                                        }
                                                        if (z4) {
                                                        }
                                                        if (i9 <= 8) {
                                                        }
                                                        z5 = z9 & z8;
                                                        i35 = i9;
                                                        i5 = i11;
                                                        arrayList4 = arrayList;
                                                        i34 = 64;
                                                    }
                                                }
                                            } else {
                                                z11 = true;
                                            }
                                            riVar12.y(0, z11);
                                        }
                                        i41++;
                                        rfVar4 = rfVar;
                                    }
                                    continue;
                                }
                            }
                        }
                        this.aE.clear();
                        int i43 = 0;
                        while (i43 < size4) {
                            int i44 = i5;
                            ArrayList arrayList5 = arrayList4;
                            int i45 = i39;
                            boolean z19 = W;
                            ri riVar13 = (ri) this.aI.get(i43);
                            if (riVar13.E()) {
                                if (riVar13 instanceof ro) {
                                    this.aE.add(riVar13);
                                } else {
                                    riVar13.b(qzVar2, z19);
                                }
                            }
                            i43++;
                            i39 = i45;
                            W = z19;
                            arrayList4 = arrayList5;
                            i5 = i44;
                        }
                        while (this.aE.size() > 0) {
                            int size5 = this.aE.size();
                            Iterator it = this.aE.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ro roVar = (ro) ((ri) it.next());
                                HashSet hashSet = this.aE;
                                Iterator it2 = it;
                                for (int i46 = 0; i46 < roVar.as; i46++) {
                                    if (hashSet.contains(roVar.ar[i46])) {
                                        roVar.b(qzVar2, W);
                                        this.aE.remove(roVar);
                                        break;
                                    }
                                }
                                it = it2;
                            }
                            if (size5 == this.aE.size()) {
                                Iterator it3 = this.aE.iterator();
                                while (it3.hasNext()) {
                                    ((ri) it3.next()).b(qzVar2, W);
                                }
                                this.aE.clear();
                            }
                        }
                        if (qz.a) {
                            try {
                                HashSet hashSet2 = new HashSet();
                                for (int i47 = 0; i47 < size4; i47++) {
                                    ri riVar14 = (ri) this.aI.get(i47);
                                    if (!riVar14.E()) {
                                        hashSet2.add(riVar14);
                                    }
                                }
                                if (M() == 2) {
                                    i13 = 0;
                                } else {
                                    i13 = 1;
                                }
                                arrayList = arrayList4;
                                boolean z20 = W;
                                i8 = i5;
                                i9 = i39;
                                try {
                                    p(this, qzVar2, hashSet2, i13, false);
                                    Iterator it4 = hashSet2.iterator();
                                    while (it4.hasNext()) {
                                        ri riVar15 = (ri) it4.next();
                                        rn.a(this, qzVar2, riVar15);
                                        riVar15.b(qzVar2, z20);
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    PrintStream printStream22 = System.out;
                                    e.toString();
                                    printStream22.println("EXCEPTION : ".concat(e.toString()));
                                    rn.a[2] = false;
                                    boolean W222 = W(64);
                                    R(W222);
                                    size = this.aI.size();
                                    z6 = false;
                                    while (i10 < size) {
                                    }
                                    if (z3) {
                                        int i48 = 0;
                                        int i49 = 0;
                                        while (i12 < i6) {
                                        }
                                        max3 = Math.max(this.ac, i48);
                                        max4 = Math.max(this.ad, i49);
                                        if (i2 == 2) {
                                            C(max3);
                                            this.aq[0] = 2;
                                            z6 = true;
                                            z4 = true;
                                        }
                                        if (i4 == 2) {
                                            x(max4);
                                            this.aq[1] = 2;
                                            z6 = true;
                                            z4 = true;
                                        }
                                    }
                                    max = Math.max(this.ac, j());
                                    if (max <= j()) {
                                    }
                                    max2 = Math.max(this.ad, h());
                                    if (max2 <= h()) {
                                    }
                                    if (z4) {
                                    }
                                    if (i9 <= 8) {
                                    }
                                    z5 = z9 & z8;
                                    i35 = i9;
                                    i5 = i11;
                                    arrayList4 = arrayList;
                                    i34 = 64;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                i8 = i5;
                                arrayList = arrayList4;
                                i9 = i39;
                            }
                        } else {
                            i8 = i5;
                            arrayList = arrayList4;
                            i9 = i39;
                            boolean z21 = W;
                            for (int i50 = 0; i50 < size4; i50++) {
                                ri riVar16 = (ri) this.aI.get(i50);
                                if (riVar16 instanceof rj) {
                                    int[] iArr2 = riVar16.aq;
                                    int i51 = iArr2[0];
                                    int i52 = iArr2[1];
                                    if (i51 == 2) {
                                        riVar16.P(1);
                                        i51 = 2;
                                    }
                                    if (i52 == 2) {
                                        riVar16.Q(1);
                                        i52 = 2;
                                    }
                                    riVar16.b(qzVar2, z21);
                                    if (i51 == 2) {
                                        riVar16.P(2);
                                    }
                                    if (i52 == 2) {
                                        riVar16.Q(2);
                                    }
                                } else {
                                    rn.a(this, qzVar2, riVar16);
                                    if (!riVar16.E()) {
                                        riVar16.b(qzVar2, z21);
                                    }
                                }
                            }
                        }
                        if (this.at > 0) {
                            arrayList2 = null;
                            try {
                                kr.v(this, qzVar2, null, 0);
                            } catch (Exception e6) {
                                e = e6;
                                e.printStackTrace();
                                PrintStream printStream222 = System.out;
                                e.toString();
                                printStream222.println("EXCEPTION : ".concat(e.toString()));
                                rn.a[2] = false;
                                boolean W2222 = W(64);
                                R(W2222);
                                size = this.aI.size();
                                z6 = false;
                                while (i10 < size) {
                                }
                                if (z3) {
                                }
                                max = Math.max(this.ac, j());
                                if (max <= j()) {
                                }
                                max2 = Math.max(this.ad, h());
                                if (max2 <= h()) {
                                }
                                if (z4) {
                                }
                                if (i9 <= 8) {
                                }
                                z5 = z9 & z8;
                                i35 = i9;
                                i5 = i11;
                                arrayList4 = arrayList;
                                i34 = 64;
                            }
                        } else {
                            arrayList2 = null;
                        }
                        if (this.au > 0) {
                            kr.v(this, qzVar2, arrayList2, 1);
                        }
                        WeakReference weakReference = this.aA;
                        if (weakReference != null && weakReference.get() != null) {
                            aa((rh) this.aA.get(), this.d.b(this.K));
                            this.aA = null;
                        }
                        WeakReference weakReference2 = this.aC;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            Z((rh) this.aC.get(), this.d.b(this.M));
                            this.aC = null;
                        }
                        WeakReference weakReference3 = this.aB;
                        if (weakReference3 != null && weakReference3.get() != null) {
                            aa((rh) this.aB.get(), this.d.b(this.J));
                            this.aB = null;
                        }
                        WeakReference weakReference4 = this.aD;
                        if (weakReference4 != null && weakReference4.get() != null) {
                            Z((rh) this.aD.get(), this.d.b(this.L));
                            try {
                                this.aD = null;
                            } catch (Exception e7) {
                                e = e7;
                                e.printStackTrace();
                                PrintStream printStream2222 = System.out;
                                e.toString();
                                printStream2222.println("EXCEPTION : ".concat(e.toString()));
                                rn.a[2] = false;
                                boolean W22222 = W(64);
                                R(W22222);
                                size = this.aI.size();
                                z6 = false;
                                while (i10 < size) {
                                }
                                if (z3) {
                                }
                                max = Math.max(this.ac, j());
                                if (max <= j()) {
                                }
                                max2 = Math.max(this.ad, h());
                                if (max2 <= h()) {
                                }
                                if (z4) {
                                }
                                if (i9 <= 8) {
                                }
                                z5 = z9 & z8;
                                i35 = i9;
                                i5 = i11;
                                arrayList4 = arrayList;
                                i34 = 64;
                            }
                        }
                        this.d.j();
                    } catch (Exception e8) {
                        e = e8;
                        i8 = i5;
                        arrayList = arrayList4;
                        i9 = i36;
                    }
                    rn.a[2] = false;
                    boolean W222222 = W(64);
                    R(W222222);
                    size = this.aI.size();
                    z6 = false;
                    for (i10 = 0; i10 < size; i10++) {
                        ri riVar17 = (ri) this.aI.get(i10);
                        riVar17.R(W222222);
                        if (riVar17.k == -1 && riVar17.l == -1) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        z6 |= z10;
                    }
                    if (z3 && i9 < 8 && rn.a[2]) {
                        int i482 = 0;
                        int i492 = 0;
                        for (i12 = 0; i12 < i6; i12++) {
                            ri riVar18 = (ri) this.aI.get(i12);
                            i482 = Math.max(i482, riVar18.Z + riVar18.j());
                            i492 = Math.max(i492, riVar18.aa + riVar18.h());
                        }
                        max3 = Math.max(this.ac, i482);
                        max4 = Math.max(this.ad, i492);
                        if (i2 == 2 && j() < max3) {
                            C(max3);
                            this.aq[0] = 2;
                            z6 = true;
                            z4 = true;
                        }
                        if (i4 == 2 && h() < max4) {
                            x(max4);
                            this.aq[1] = 2;
                            z6 = true;
                            z4 = true;
                        }
                    }
                    max = Math.max(this.ac, j());
                    if (max <= j()) {
                        C(max);
                        r2 = 1;
                        this.aq[0] = 1;
                        z7 = true;
                        z4 = true;
                    } else {
                        r2 = 1;
                        z7 = z6;
                    }
                    max2 = Math.max(this.ad, h());
                    if (max2 <= h()) {
                        x(max2);
                        this.aq[r2] = r2;
                        z8 = r2;
                        z4 = z8;
                    } else {
                        z8 = z7;
                    }
                    if (z4) {
                        int[] iArr3 = this.aq;
                        if (iArr3[0] == 2 && i3 > 0 && j() > i3) {
                            this.ay = r2;
                            iArr3[0] = r2;
                            C(i3);
                            z8 = r2;
                            z4 = z8;
                        }
                        int[] iArr4 = this.aq;
                        if (iArr4[r2] == 2 && i8 > 0) {
                            i11 = i8;
                            if (h() > i11) {
                                this.az = r2;
                                iArr4[r2] = r2;
                                x(i11);
                                z8 = true;
                                z4 = true;
                            }
                        } else {
                            i11 = i8;
                        }
                    } else {
                        i11 = i8;
                    }
                    if (i9 <= 8) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    z5 = z9 & z8;
                    i35 = i9;
                    i5 = i11;
                    arrayList4 = arrayList;
                    i34 = 64;
                }
                this.aI = arrayList4;
                if (z4) {
                    int[] iArr5 = this.aq;
                    iArr5[0] = i2;
                    iArr5[1] = i4;
                }
                S(this.d.j);
            }
            if (rn.b(this.ax, 1024)) {
                si siVar2 = this.aG;
                ArrayList arrayList6 = this.aI;
                int size6 = arrayList6.size();
                for (int i53 = 0; i53 < size6; i53++) {
                    ri riVar19 = (ri) arrayList6.get(i53);
                    if (kr.u(M(), N(), riVar19.M(), riVar19.N()) && !(riVar19 instanceof rk)) {
                    }
                    i3 = max5;
                    i2 = i21;
                    i4 = i20;
                    i = size2;
                    z = false;
                    i5 = max6;
                    break;
                }
                ArrayList arrayList7 = null;
                int i54 = 0;
                ArrayList arrayList8 = null;
                ArrayList arrayList9 = null;
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                ArrayList arrayList12 = null;
                while (i54 < size6) {
                    int i55 = size2;
                    ri riVar20 = (ri) arrayList6.get(i54);
                    int i56 = max6;
                    int i57 = i20;
                    int i58 = max5;
                    int i59 = i21;
                    if (!kr.u(M(), N(), riVar20.M(), riVar20.N())) {
                        X(riVar20, siVar2, this.aF);
                    }
                    boolean z22 = riVar20 instanceof rl;
                    if (z22) {
                        rl rlVar5 = (rl) riVar20;
                        if (rlVar5.ar == 0) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            arrayList9.add(rlVar5);
                        }
                        if (rlVar5.ar == 1) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(rlVar5);
                        }
                    }
                    if (riVar20 instanceof rm) {
                        if (riVar20 instanceof rf) {
                            rf rfVar5 = (rf) riVar20;
                            if (rfVar5.a() == 0) {
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(rfVar5);
                            }
                            if (rfVar5.a() == 1) {
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                }
                                arrayList10.add(rfVar5);
                            }
                        } else {
                            rm rmVar = (rm) riVar20;
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(rmVar);
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            arrayList10.add(rmVar);
                        }
                    }
                    if (riVar20.J.e == null && riVar20.L.e == null && !z22 && !(riVar20 instanceof rf)) {
                        if (arrayList11 == null) {
                            arrayList11 = new ArrayList();
                        }
                        arrayList11.add(riVar20);
                    }
                    if (riVar20.K.e == null && riVar20.M.e == null && riVar20.N.e == null && !z22 && !(riVar20 instanceof rf)) {
                        if (arrayList12 == null) {
                            arrayList12 = new ArrayList();
                        }
                        arrayList12.add(riVar20);
                    }
                    i54++;
                    max6 = i56;
                    size2 = i55;
                    i20 = i57;
                    max5 = i58;
                    i21 = i59;
                }
                int i60 = max5;
                int i61 = max6;
                int i62 = i21;
                int i63 = i20;
                i = size2;
                ArrayList arrayList13 = new ArrayList();
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    for (int i64 = 0; i64 < size7; i64++) {
                        kr.s((rl) arrayList7.get(i64), 0, arrayList13, null);
                    }
                }
                if (arrayList8 != null) {
                    int size8 = arrayList8.size();
                    for (int i65 = 0; i65 < size8; i65++) {
                        rm rmVar2 = (rm) arrayList8.get(i65);
                        sb s = kr.s(rmVar2, 0, arrayList13, null);
                        rmVar2.T(arrayList13, 0, s);
                        s.b(arrayList13);
                    }
                }
                HashSet hashSet3 = K(2).a;
                if (hashSet3 != null) {
                    Iterator it5 = hashSet3.iterator();
                    while (it5.hasNext()) {
                        kr.s(((rh) it5.next()).d, 0, arrayList13, null);
                    }
                }
                HashSet hashSet4 = K(4).a;
                if (hashSet4 != null) {
                    Iterator it6 = hashSet4.iterator();
                    while (it6.hasNext()) {
                        kr.s(((rh) it6.next()).d, 0, arrayList13, null);
                    }
                }
                HashSet hashSet5 = K(7).a;
                if (hashSet5 != null) {
                    Iterator it7 = hashSet5.iterator();
                    while (it7.hasNext()) {
                        kr.s(((rh) it7.next()).d, 0, arrayList13, null);
                    }
                }
                int i66 = 0;
                sb sbVar3 = null;
                if (arrayList11 != null) {
                    int size9 = arrayList11.size();
                    int i67 = 0;
                    while (i67 < size9) {
                        kr.s((ri) arrayList11.get(i67), i66, arrayList13, sbVar3);
                        i67++;
                        i66 = 0;
                        sbVar3 = null;
                    }
                }
                if (arrayList9 != null) {
                    int size10 = arrayList9.size();
                    for (int i68 = 0; i68 < size10; i68++) {
                        kr.s((rl) arrayList9.get(i68), 1, arrayList13, null);
                    }
                }
                if (arrayList10 != null) {
                    int size11 = arrayList10.size();
                    for (int i69 = 0; i69 < size11; i69++) {
                        rm rmVar3 = (rm) arrayList10.get(i69);
                        sb s2 = kr.s(rmVar3, 1, arrayList13, null);
                        rmVar3.T(arrayList13, 1, s2);
                        s2.b(arrayList13);
                    }
                }
                HashSet hashSet6 = K(3).a;
                if (hashSet6 != null) {
                    Iterator it8 = hashSet6.iterator();
                    while (it8.hasNext()) {
                        kr.s(((rh) it8.next()).d, 1, arrayList13, null);
                    }
                }
                HashSet hashSet7 = K(6).a;
                if (hashSet7 != null) {
                    Iterator it9 = hashSet7.iterator();
                    while (it9.hasNext()) {
                        kr.s(((rh) it9.next()).d, 1, arrayList13, null);
                    }
                }
                HashSet hashSet8 = K(5).a;
                if (hashSet8 != null) {
                    Iterator it10 = hashSet8.iterator();
                    while (it10.hasNext()) {
                        kr.s(((rh) it10.next()).d, 1, arrayList13, null);
                    }
                }
                HashSet hashSet9 = K(7).a;
                if (hashSet9 != null) {
                    Iterator it11 = hashSet9.iterator();
                    while (it11.hasNext()) {
                        kr.s(((rh) it11.next()).d, 1, arrayList13, null);
                    }
                }
                sb sbVar4 = null;
                int i70 = 1;
                if (arrayList12 != null) {
                    int size12 = arrayList12.size();
                    int i71 = 0;
                    while (i71 < size12) {
                        kr.s((ri) arrayList12.get(i71), i70, arrayList13, sbVar4);
                        i71++;
                        sbVar4 = null;
                        i70 = 1;
                    }
                }
                for (int i72 = 0; i72 < size6; i72++) {
                    ri riVar21 = (ri) arrayList6.get(i72);
                    int[] iArr6 = riVar21.aq;
                    if (iArr6[0] == 3 && iArr6[1] == 3) {
                        sb t = kr.t(arrayList13, riVar21.ao);
                        sb t2 = kr.t(arrayList13, riVar21.ap);
                        if (t != null && t2 != null) {
                            t.c(0, t2);
                            t2.d = 2;
                            arrayList13.remove(t);
                        }
                    }
                }
                int i73 = 1;
                if (arrayList13.size() > 1) {
                    if (M() == 2) {
                        int size13 = arrayList13.size();
                        sbVar = null;
                        int i74 = 0;
                        int i75 = 0;
                        while (i74 < size13) {
                            sb sbVar5 = (sb) arrayList13.get(i74);
                            if (sbVar5.d != i73) {
                                int a = sbVar5.a(this.d, 0);
                                if (a > i75) {
                                    sbVar = sbVar5;
                                }
                                if (a > i75) {
                                    i75 = a;
                                }
                            }
                            i74++;
                            i73 = 1;
                        }
                        if (sbVar != null) {
                            P(1);
                            C(i75);
                            if (N() == 2) {
                                int size14 = arrayList13.size();
                                sbVar2 = null;
                                int i76 = 0;
                                for (int i77 = 0; i77 < size14; i77++) {
                                    sb sbVar6 = (sb) arrayList13.get(i77);
                                    if (sbVar6.d != 0) {
                                        int a2 = sbVar6.a(this.d, 1);
                                        if (a2 > i76) {
                                            sbVar2 = sbVar6;
                                        }
                                        if (a2 > i76) {
                                            i76 = a2;
                                        }
                                    }
                                }
                                if (sbVar2 != null) {
                                    Q(1);
                                    x(i76);
                                    if (sbVar == null || sbVar2 != null) {
                                        if (i62 == 2) {
                                            if (i60 < j() && i60 > 0) {
                                                C(i60);
                                                this.ay = true;
                                                i16 = i60;
                                            } else {
                                                i16 = j();
                                            }
                                            i17 = i63;
                                            i18 = 2;
                                            i15 = 2;
                                        } else {
                                            i15 = i62;
                                            i16 = i60;
                                            i17 = i63;
                                            i18 = 2;
                                        }
                                        if (i17 == i18) {
                                            if (i61 < h() && i61 > 0) {
                                                x(i61);
                                                this.az = true;
                                                i19 = i61;
                                            } else {
                                                i19 = h();
                                            }
                                            i17 = 2;
                                        } else {
                                            i19 = i61;
                                        }
                                        i3 = i16;
                                        i5 = i19;
                                        i2 = i15;
                                        i4 = i17;
                                        z = true;
                                        int i342 = 64;
                                        if (W(64)) {
                                        }
                                        z2 = true;
                                        qzVar = this.d;
                                        qzVar.f = false;
                                        qzVar.g = false;
                                        if (this.ax != 0) {
                                            qzVar.g = true;
                                        }
                                        ArrayList arrayList42 = this.aI;
                                        if (M() == 2) {
                                        }
                                        z3 = true;
                                        ab();
                                        i6 = i;
                                        while (i7 < i6) {
                                        }
                                        z4 = z;
                                        z5 = true;
                                        int i352 = 0;
                                        while (z5) {
                                        }
                                        this.aI = arrayList42;
                                        if (z4) {
                                        }
                                        S(this.d.j);
                                    }
                                }
                            }
                            sbVar2 = null;
                            if (sbVar == null) {
                            }
                            if (i62 == 2) {
                            }
                            if (i17 == i18) {
                            }
                            i3 = i16;
                            i5 = i19;
                            i2 = i15;
                            i4 = i17;
                            z = true;
                            int i3422 = 64;
                            if (W(64)) {
                            }
                            z2 = true;
                            qzVar = this.d;
                            qzVar.f = false;
                            qzVar.g = false;
                            if (this.ax != 0) {
                            }
                            ArrayList arrayList422 = this.aI;
                            if (M() == 2) {
                            }
                            z3 = true;
                            ab();
                            i6 = i;
                            while (i7 < i6) {
                            }
                            z4 = z;
                            z5 = true;
                            int i3522 = 0;
                            while (z5) {
                            }
                            this.aI = arrayList422;
                            if (z4) {
                            }
                            S(this.d.j);
                        }
                    }
                    sbVar = null;
                    if (N() == 2) {
                    }
                    sbVar2 = null;
                    if (sbVar == null) {
                    }
                    if (i62 == 2) {
                    }
                    if (i17 == i18) {
                    }
                    i3 = i16;
                    i5 = i19;
                    i2 = i15;
                    i4 = i17;
                    z = true;
                    int i34222 = 64;
                    if (W(64)) {
                    }
                    z2 = true;
                    qzVar = this.d;
                    qzVar.f = false;
                    qzVar.g = false;
                    if (this.ax != 0) {
                    }
                    ArrayList arrayList4222 = this.aI;
                    if (M() == 2) {
                    }
                    z3 = true;
                    ab();
                    i6 = i;
                    while (i7 < i6) {
                    }
                    z4 = z;
                    z5 = true;
                    int i35222 = 0;
                    while (z5) {
                    }
                    this.aI = arrayList4222;
                    if (z4) {
                    }
                    S(this.d.j);
                }
                i5 = i61;
                i4 = i63;
                i3 = i60;
                i2 = i62;
                z = false;
                int i342222 = 64;
                if (W(64)) {
                }
                z2 = true;
                qzVar = this.d;
                qzVar.f = false;
                qzVar.g = false;
                if (this.ax != 0) {
                }
                ArrayList arrayList42222 = this.aI;
                if (M() == 2) {
                }
                z3 = true;
                ab();
                i6 = i;
                while (i7 < i6) {
                }
                z4 = z;
                z5 = true;
                int i352222 = 0;
                while (z5) {
                }
                this.aI = arrayList42222;
                if (z4) {
                }
                S(this.d.j);
            }
        }
        i = size2;
        i2 = i21;
        i3 = max5;
        i4 = i20;
        i5 = max6;
        z = false;
        int i3422222 = 64;
        if (W(64)) {
        }
        z2 = true;
        qzVar = this.d;
        qzVar.f = false;
        qzVar.g = false;
        if (this.ax != 0) {
        }
        ArrayList arrayList422222 = this.aI;
        if (M() == 2) {
        }
        z3 = true;
        ab();
        i6 = i;
        while (i7 < i6) {
        }
        z4 = z;
        z5 = true;
        int i3522222 = 0;
        while (z5) {
        }
        this.aI = arrayList422222;
        if (z4) {
        }
        S(this.d.j);
    }

    public final void U(int i) {
        this.ax = i;
        qz.a = W(512);
    }

    public final boolean V(boolean z, int i) {
        boolean z2;
        boolean z3;
        rt rtVar = this.a;
        boolean z4 = false;
        int L = rtVar.a.L(0);
        int L2 = rtVar.a.L(1);
        rj rjVar = rtVar.a;
        int k = rjVar.k();
        int l = rjVar.l();
        if (z) {
            if (L != 2) {
                if (L2 == 2) {
                    L2 = 2;
                }
            }
            ArrayList arrayList = rtVar.e;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    sc scVar = (sc) arrayList.get(i2);
                    if (scVar.f == i && !scVar.e()) {
                        z3 = false;
                        break;
                    }
                    i2++;
                } else {
                    z3 = true;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && L == 2) {
                    rtVar.a.P(1);
                    rj rjVar2 = rtVar.a;
                    rjVar2.C(rtVar.a(rjVar2, 0));
                    rj rjVar3 = rtVar.a;
                    rjVar3.h.e.c(rjVar3.j());
                }
            } else if (z3 && L2 == 2) {
                rtVar.a.Q(1);
                rj rjVar4 = rtVar.a;
                rjVar4.x(rtVar.a(rjVar4, 1));
                rj rjVar5 = rtVar.a;
                rjVar5.i.e.c(rjVar5.h());
            }
        }
        if (i == 0) {
            rj rjVar6 = rtVar.a;
            int i3 = rjVar6.aq[0];
            if (i3 == 1 || i3 == 4) {
                int j = rjVar6.j() + k;
                rjVar6.h.i.c(j);
                rtVar.a.h.e.c(j - k);
                z2 = true;
            }
            z2 = false;
        } else {
            rj rjVar7 = rtVar.a;
            int i4 = rjVar7.aq[1];
            if (i4 == 1 || i4 == 4) {
                int h = rjVar7.h() + l;
                rjVar7.i.i.c(h);
                rtVar.a.i.e.c(h - l);
                z2 = true;
            }
            z2 = false;
        }
        rtVar.c();
        ArrayList arrayList2 = rtVar.e;
        int size2 = arrayList2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            sc scVar2 = (sc) arrayList2.get(i5);
            if (scVar2.f == i && (scVar2.d != rtVar.a || scVar2.g)) {
                scVar2.c();
            }
        }
        ArrayList arrayList3 = rtVar.e;
        int size3 = arrayList3.size();
        int i6 = 0;
        while (true) {
            if (i6 < size3) {
                sc scVar3 = (sc) arrayList3.get(i6);
                if (scVar3.f == i && ((z2 || scVar3.d != rtVar.a) && (!scVar3.h.i || !scVar3.i.i || (!(scVar3 instanceof rr) && !scVar3.e.i)))) {
                    break;
                }
                i6++;
            } else {
                z4 = true;
                break;
            }
        }
        rtVar.a.P(L);
        rtVar.a.Q(L2);
        return z4;
    }

    public final boolean W(int i) {
        if ((this.ax & i) == i) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ri riVar, int i) {
        if (i == 0) {
            int i2 = this.at + 1;
            rg[] rgVarArr = this.aw;
            int length = rgVarArr.length;
            if (i2 >= length) {
                this.aw = (rg[]) Arrays.copyOf(rgVarArr, length + length);
            }
            rg[] rgVarArr2 = this.aw;
            int i3 = this.at;
            rgVarArr2[i3] = new rg(riVar, 0, this.c);
            this.at = i3 + 1;
            return;
        }
        int i4 = this.au + 1;
        rg[] rgVarArr3 = this.av;
        int length2 = rgVarArr3.length;
        if (i4 >= length2) {
            this.av = (rg[]) Arrays.copyOf(rgVarArr3, length2 + length2);
        }
        rg[] rgVarArr4 = this.av;
        int i5 = this.au;
        rgVarArr4[i5] = new rg(riVar, 1, this.c);
        this.au = i5 + 1;
    }

    public final void c() {
        this.a.b = true;
    }

    @Override // defpackage.rp, defpackage.ri
    public final void s() {
        this.d.k();
        this.ar = 0;
        this.as = 0;
        super.s();
    }
}
