package p0;

import java.util.ArrayList;
import java.util.Arrays;
import p0.e;
/* loaded from: classes.dex */
public class g extends l {

    /* renamed from: i1  reason: collision with root package name */
    private e[] f12483i1;
    private int L0 = -1;
    private int M0 = -1;
    private int N0 = -1;
    private int O0 = -1;
    private int P0 = -1;
    private int Q0 = -1;
    private float R0 = 0.5f;
    private float S0 = 0.5f;
    private float T0 = 0.5f;
    private float U0 = 0.5f;
    private float V0 = 0.5f;
    private float W0 = 0.5f;
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 2;

    /* renamed from: a1  reason: collision with root package name */
    private int f12475a1 = 2;

    /* renamed from: b1  reason: collision with root package name */
    private int f12476b1 = 0;

    /* renamed from: c1  reason: collision with root package name */
    private int f12477c1 = -1;

    /* renamed from: d1  reason: collision with root package name */
    private int f12478d1 = 0;

    /* renamed from: e1  reason: collision with root package name */
    private ArrayList<a> f12479e1 = new ArrayList<>();

    /* renamed from: f1  reason: collision with root package name */
    private e[] f12480f1 = null;

    /* renamed from: g1  reason: collision with root package name */
    private e[] f12481g1 = null;

    /* renamed from: h1  reason: collision with root package name */
    private int[] f12482h1 = null;

    /* renamed from: j1  reason: collision with root package name */
    private int f12484j1 = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private int f12485a;

        /* renamed from: d  reason: collision with root package name */
        private d f12488d;

        /* renamed from: e  reason: collision with root package name */
        private d f12489e;

        /* renamed from: f  reason: collision with root package name */
        private d f12490f;

        /* renamed from: g  reason: collision with root package name */
        private d f12491g;

        /* renamed from: h  reason: collision with root package name */
        private int f12492h;

        /* renamed from: i  reason: collision with root package name */
        private int f12493i;

        /* renamed from: j  reason: collision with root package name */
        private int f12494j;

        /* renamed from: k  reason: collision with root package name */
        private int f12495k;

        /* renamed from: q  reason: collision with root package name */
        private int f12501q;

        /* renamed from: b  reason: collision with root package name */
        private e f12486b = null;

        /* renamed from: c  reason: collision with root package name */
        int f12487c = 0;

        /* renamed from: l  reason: collision with root package name */
        private int f12496l = 0;

        /* renamed from: m  reason: collision with root package name */
        private int f12497m = 0;

        /* renamed from: n  reason: collision with root package name */
        private int f12498n = 0;

        /* renamed from: o  reason: collision with root package name */
        private int f12499o = 0;

        /* renamed from: p  reason: collision with root package name */
        private int f12500p = 0;

        public a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f12492h = 0;
            this.f12493i = 0;
            this.f12494j = 0;
            this.f12495k = 0;
            this.f12501q = 0;
            this.f12485a = i10;
            this.f12488d = dVar;
            this.f12489e = dVar2;
            this.f12490f = dVar3;
            this.f12491g = dVar4;
            this.f12492h = g.this.P0();
            this.f12493i = g.this.R0();
            this.f12494j = g.this.Q0();
            this.f12495k = g.this.O0();
            this.f12501q = i11;
        }

        private void h() {
            this.f12496l = 0;
            this.f12497m = 0;
            this.f12486b = null;
            this.f12487c = 0;
            int i10 = this.f12499o;
            for (int i11 = 0; i11 < i10 && this.f12498n + i11 < g.this.f12484j1; i11++) {
                e eVar = g.this.f12483i1[this.f12498n + i11];
                if (this.f12485a == 0) {
                    int P = eVar.P();
                    int i12 = g.this.X0;
                    if (eVar.O() == 8) {
                        i12 = 0;
                    }
                    this.f12496l += P + i12;
                    int A1 = g.this.A1(eVar, this.f12501q);
                    if (this.f12486b == null || this.f12487c < A1) {
                        this.f12486b = eVar;
                        this.f12487c = A1;
                        this.f12497m = A1;
                    }
                } else {
                    int B1 = g.this.B1(eVar, this.f12501q);
                    int A12 = g.this.A1(eVar, this.f12501q);
                    int i13 = g.this.Y0;
                    if (eVar.O() == 8) {
                        i13 = 0;
                    }
                    this.f12497m += A12 + i13;
                    if (this.f12486b == null || this.f12487c < B1) {
                        this.f12486b = eVar;
                        this.f12487c = B1;
                        this.f12496l = B1;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f12485a == 0) {
                int B1 = g.this.B1(eVar, this.f12501q);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    this.f12500p++;
                    B1 = 0;
                }
                this.f12496l += B1 + (eVar.O() != 8 ? g.this.X0 : 0);
                int A1 = g.this.A1(eVar, this.f12501q);
                if (this.f12486b == null || this.f12487c < A1) {
                    this.f12486b = eVar;
                    this.f12487c = A1;
                    this.f12497m = A1;
                }
            } else {
                int B12 = g.this.B1(eVar, this.f12501q);
                int A12 = g.this.A1(eVar, this.f12501q);
                if (eVar.M() == e.b.MATCH_CONSTRAINT) {
                    this.f12500p++;
                    A12 = 0;
                }
                this.f12497m += A12 + (eVar.O() != 8 ? g.this.Y0 : 0);
                if (this.f12486b == null || this.f12487c < B12) {
                    this.f12486b = eVar;
                    this.f12487c = B12;
                    this.f12496l = B12;
                }
            }
            this.f12499o++;
        }

        public void c() {
            this.f12487c = 0;
            this.f12486b = null;
            this.f12496l = 0;
            this.f12497m = 0;
            this.f12498n = 0;
            this.f12499o = 0;
            this.f12500p = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:136:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x02d0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void d(boolean z9, int i10, boolean z10) {
            d dVar;
            d dVar2;
            int i11;
            e eVar;
            d dVar3;
            d dVar4;
            d dVar5;
            d dVar6;
            e eVar2;
            d dVar7;
            d dVar8;
            int i12 = this.f12499o;
            for (int i13 = 0; i13 < i12 && this.f12498n + i13 < g.this.f12484j1; i13++) {
                e eVar3 = g.this.f12483i1[this.f12498n + i13];
                if (eVar3 != null) {
                    eVar3.Z();
                }
            }
            if (i12 == 0 || this.f12486b == null) {
                return;
            }
            boolean z11 = z10 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z9 ? (i12 - 1) - i16 : i16;
                if (this.f12498n + i17 >= g.this.f12484j1) {
                    break;
                }
                if (g.this.f12483i1[this.f12498n + i17].O() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            e eVar4 = null;
            if (this.f12485a == 0) {
                e eVar5 = this.f12486b;
                eVar5.y0(g.this.M0);
                int i18 = this.f12493i;
                if (i10 > 0) {
                    i18 += g.this.Y0;
                }
                eVar5.C.a(this.f12489e, i18);
                if (z10) {
                    eVar5.E.a(this.f12491g, this.f12495k);
                }
                if (i10 > 0) {
                    this.f12489e.f12415b.E.a(eVar5.C, 0);
                }
                if (g.this.f12475a1 == 3 && !eVar5.S()) {
                    for (int i19 = 0; i19 < i12; i19++) {
                        int i20 = z9 ? (i12 - 1) - i19 : i19;
                        if (this.f12498n + i20 >= g.this.f12484j1) {
                            break;
                        }
                        eVar2 = g.this.f12483i1[this.f12498n + i20];
                        if (eVar2.S()) {
                            break;
                        }
                    }
                }
                eVar2 = eVar5;
                int i21 = 0;
                while (i21 < i12) {
                    int i22 = z9 ? (i12 - 1) - i21 : i21;
                    if (this.f12498n + i22 >= g.this.f12484j1) {
                        return;
                    }
                    e eVar6 = g.this.f12483i1[this.f12498n + i22];
                    if (i21 == 0) {
                        eVar6.j(eVar6.B, this.f12488d, this.f12492h);
                    }
                    if (i22 == 0) {
                        int i23 = g.this.L0;
                        float f10 = g.this.R0;
                        if (this.f12498n == 0 && g.this.N0 != -1) {
                            i23 = g.this.N0;
                            f10 = g.this.T0;
                        } else if (z10 && g.this.P0 != -1) {
                            i23 = g.this.P0;
                            f10 = g.this.V0;
                        }
                        eVar6.j0(i23);
                        eVar6.i0(f10);
                    }
                    if (i21 == i12 - 1) {
                        eVar6.j(eVar6.D, this.f12490f, this.f12494j);
                    }
                    if (eVar4 != null) {
                        eVar6.B.a(eVar4.D, g.this.X0);
                        if (i21 == i14) {
                            eVar6.B.n(this.f12492h);
                        }
                        eVar4.D.a(eVar6.B, 0);
                        if (i21 == i15 + 1) {
                            eVar4.D.n(this.f12494j);
                        }
                    }
                    if (eVar6 != eVar5) {
                        if (g.this.f12475a1 == 3 && eVar2.S() && eVar6 != eVar2 && eVar6.S()) {
                            dVar7 = eVar6.F;
                            dVar8 = eVar2.F;
                        } else {
                            int i24 = g.this.f12475a1;
                            if (i24 != 0) {
                                if (i24 != 1) {
                                    d dVar9 = eVar6.C;
                                    if (z11) {
                                        dVar9.a(this.f12489e, this.f12493i);
                                        eVar6.E.a(this.f12491g, this.f12495k);
                                    } else {
                                        dVar9.a(eVar5.C, 0);
                                    }
                                }
                                dVar7 = eVar6.E;
                                dVar8 = eVar5.E;
                            } else {
                                dVar7 = eVar6.C;
                                dVar8 = eVar5.C;
                            }
                        }
                        dVar7.a(dVar8, 0);
                    }
                    i21++;
                    eVar4 = eVar6;
                }
                return;
            }
            e eVar7 = this.f12486b;
            eVar7.j0(g.this.L0);
            int i25 = this.f12492h;
            if (i10 > 0) {
                i25 += g.this.X0;
            }
            if (!z9) {
                eVar7.B.a(this.f12488d, i25);
                if (z10) {
                    eVar7.D.a(this.f12490f, this.f12494j);
                }
                if (i10 > 0) {
                    dVar = this.f12488d.f12415b.D;
                    dVar2 = eVar7.B;
                    dVar.a(dVar2, 0);
                }
                i11 = 0;
                while (i11 < i12) {
                    eVar = g.this.f12483i1[this.f12498n + i11];
                    if (i11 == 0) {
                    }
                    if (i11 == i12 - 1) {
                    }
                    if (eVar4 != null) {
                    }
                    if (eVar != eVar7) {
                    }
                    i11++;
                    eVar4 = eVar;
                }
                return;
            }
            eVar7.D.a(this.f12490f, i25);
            if (z10) {
                eVar7.B.a(this.f12488d, this.f12494j);
            }
            if (i10 > 0) {
                dVar = this.f12490f.f12415b.B;
                dVar2 = eVar7.D;
                dVar.a(dVar2, 0);
            }
            i11 = 0;
            while (i11 < i12 && this.f12498n + i11 < g.this.f12484j1) {
                eVar = g.this.f12483i1[this.f12498n + i11];
                if (i11 == 0) {
                    eVar.j(eVar.C, this.f12489e, this.f12493i);
                    int i26 = g.this.M0;
                    float f11 = g.this.S0;
                    if (this.f12498n == 0 && g.this.O0 != -1) {
                        i26 = g.this.O0;
                        f11 = g.this.U0;
                    } else if (z10 && g.this.Q0 != -1) {
                        i26 = g.this.Q0;
                        f11 = g.this.W0;
                    }
                    eVar.y0(i26);
                    eVar.x0(f11);
                }
                if (i11 == i12 - 1) {
                    eVar.j(eVar.E, this.f12491g, this.f12495k);
                }
                if (eVar4 != null) {
                    eVar.C.a(eVar4.E, g.this.Y0);
                    if (i11 == i14) {
                        eVar.C.n(this.f12493i);
                    }
                    eVar4.E.a(eVar.C, 0);
                    if (i11 == i15 + 1) {
                        eVar4.E.n(this.f12495k);
                    }
                }
                if (eVar != eVar7) {
                    int i27 = g.this.Z0;
                    if (z9) {
                        if (i27 != 0) {
                            if (i27 == 1) {
                                dVar5 = eVar.B;
                                dVar6 = eVar7.B;
                                dVar5.a(dVar6, 0);
                            } else if (i27 == 2) {
                                eVar.B.a(eVar7.B, 0);
                            }
                        }
                        dVar5 = eVar.D;
                        dVar6 = eVar7.D;
                        dVar5.a(dVar6, 0);
                    } else {
                        if (i27 != 0) {
                            if (i27 != 1) {
                                if (i27 == 2) {
                                    d dVar10 = eVar.B;
                                    if (z11) {
                                        dVar10.a(this.f12488d, this.f12492h);
                                        eVar.D.a(this.f12490f, this.f12494j);
                                    } else {
                                        dVar10.a(eVar7.B, 0);
                                    }
                                }
                                i11++;
                                eVar4 = eVar;
                            }
                            dVar3 = eVar.D;
                            dVar4 = eVar7.D;
                        } else {
                            dVar3 = eVar.B;
                            dVar4 = eVar7.B;
                        }
                        dVar3.a(dVar4, 0);
                        i11++;
                        eVar4 = eVar;
                    }
                }
                i11++;
                eVar4 = eVar;
            }
        }

        public int e() {
            return this.f12485a == 1 ? this.f12497m - g.this.Y0 : this.f12497m;
        }

        public int f() {
            return this.f12485a == 0 ? this.f12496l - g.this.X0 : this.f12496l;
        }

        public void g(int i10) {
            g gVar;
            e.b y9;
            int P;
            e.b bVar;
            int i11;
            int i12 = this.f12500p;
            if (i12 == 0) {
                return;
            }
            int i13 = this.f12499o;
            int i14 = i10 / i12;
            for (int i15 = 0; i15 < i13 && this.f12498n + i15 < g.this.f12484j1; i15++) {
                e eVar = g.this.f12483i1[this.f12498n + i15];
                if (this.f12485a == 0) {
                    if (eVar != null && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f12445l == 0) {
                        gVar = g.this;
                        y9 = e.b.FIXED;
                        bVar = eVar.M();
                        i11 = eVar.v();
                        P = i14;
                        gVar.T0(eVar, y9, P, bVar, i11);
                    }
                } else {
                    if (eVar != null && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f12447m == 0) {
                        gVar = g.this;
                        y9 = eVar.y();
                        P = eVar.P();
                        bVar = e.b.FIXED;
                        i11 = i14;
                        gVar.T0(eVar, y9, P, bVar, i11);
                    }
                }
            }
            h();
        }

        public void i(int i10) {
            this.f12498n = i10;
        }

        public void j(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f12485a = i10;
            this.f12488d = dVar;
            this.f12489e = dVar2;
            this.f12490f = dVar3;
            this.f12491g = dVar4;
            this.f12492h = i11;
            this.f12493i = i12;
            this.f12494j = i13;
            this.f12495k = i14;
            this.f12501q = i15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A1(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.M() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f12447m;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f12461t * i10);
                if (i12 != eVar.v()) {
                    T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i12);
                }
                return i12;
            } else if (i11 == 1) {
                return eVar.v();
            } else {
                if (i11 == 3) {
                    return (int) ((eVar.P() * eVar.Q) + 0.5f);
                }
            }
        }
        return eVar.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B1(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.y() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f12445l;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f12455q * i10);
                if (i12 != eVar.P()) {
                    T0(eVar, e.b.FIXED, i12, eVar.M(), eVar.v());
                }
                return i12;
            } else if (i11 == 1) {
                return eVar.P();
            } else {
                if (i11 == 3) {
                    return (int) ((eVar.v() * eVar.Q) + 0.5f);
                }
            }
        }
        return eVar.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x010b -> B:40:0x0057). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x010d -> B:40:0x0057). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0113 -> B:40:0x0057). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0115 -> B:40:0x0057). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void C1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        boolean z9;
        e eVar;
        int i14 = this.f12477c1;
        if (i11 == 0) {
            if (i14 <= 0) {
                i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < i10; i16++) {
                    if (i16 > 0) {
                        i15 += this.X0;
                    }
                    e eVar2 = eVarArr[i16];
                    if (eVar2 != null) {
                        i15 += B1(eVar2, i12);
                        if (i15 > i12) {
                            break;
                        }
                        i14++;
                    }
                }
            }
            i13 = i14;
            i14 = 0;
        } else {
            if (i14 <= 0) {
                i14 = 0;
                int i17 = 0;
                for (int i18 = 0; i18 < i10; i18++) {
                    if (i18 > 0) {
                        i17 += this.Y0;
                    }
                    e eVar3 = eVarArr[i18];
                    if (eVar3 != null) {
                        i17 += A1(eVar3, i12);
                        if (i17 > i12) {
                            break;
                        }
                        i14++;
                    }
                }
            }
            i13 = 0;
        }
        if (this.f12482h1 == null) {
            this.f12482h1 = new int[2];
        }
        if ((i14 != 0 || i11 != 1) && (i13 != 0 || i11 != 0)) {
            z9 = false;
            while (!z9) {
                if (i11 == 0) {
                    i14 = (int) Math.ceil(i10 / i13);
                } else {
                    i13 = (int) Math.ceil(i10 / i14);
                }
                e[] eVarArr2 = this.f12481g1;
                if (eVarArr2 == null || eVarArr2.length < i13) {
                    this.f12481g1 = new e[i13];
                } else {
                    Arrays.fill(eVarArr2, (Object) null);
                }
                e[] eVarArr3 = this.f12480f1;
                if (eVarArr3 == null || eVarArr3.length < i14) {
                    this.f12480f1 = new e[i14];
                } else {
                    Arrays.fill(eVarArr3, (Object) null);
                }
                for (int i19 = 0; i19 < i13; i19++) {
                    for (int i20 = 0; i20 < i14; i20++) {
                        int i21 = (i20 * i13) + i19;
                        if (i11 == 1) {
                            i21 = (i19 * i14) + i20;
                        }
                        if (i21 < eVarArr.length && (eVar = eVarArr[i21]) != null) {
                            int B1 = B1(eVar, i12);
                            e eVar4 = this.f12481g1[i19];
                            if (eVar4 == null || eVar4.P() < B1) {
                                this.f12481g1[i19] = eVar;
                            }
                            int A1 = A1(eVar, i12);
                            e eVar5 = this.f12480f1[i20];
                            if (eVar5 == null || eVar5.v() < A1) {
                                this.f12480f1[i20] = eVar;
                            }
                        }
                    }
                }
                int i22 = 0;
                for (int i23 = 0; i23 < i13; i23++) {
                    e eVar6 = this.f12481g1[i23];
                    if (eVar6 != null) {
                        if (i23 > 0) {
                            i22 += this.X0;
                        }
                        i22 += B1(eVar6, i12);
                    }
                }
                int i24 = 0;
                for (int i25 = 0; i25 < i14; i25++) {
                    e eVar7 = this.f12480f1[i25];
                    if (eVar7 != null) {
                        if (i25 > 0) {
                            i24 += this.Y0;
                        }
                        i24 += A1(eVar7, i12);
                    }
                }
                iArr[0] = i22;
                iArr[1] = i24;
                if (i11 != 0) {
                    if (i24 > i12 && i14 > 1) {
                        i14--;
                    }
                } else if (i22 > i12 && i13 > 1) {
                    i13--;
                }
                while (!z9) {
                }
            }
            int[] iArr2 = this.f12482h1;
            iArr2[0] = i13;
            iArr2[1] = i14;
        }
        z9 = true;
        while (!z9) {
        }
        int[] iArr22 = this.f12482h1;
        iArr22[0] = i13;
        iArr22[1] = i14;
    }

    private void D1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        int i14;
        d dVar;
        int Q0;
        d dVar2;
        int O0;
        int i15;
        if (i10 == 0) {
            return;
        }
        this.f12479e1.clear();
        a aVar = new a(i11, this.B, this.C, this.D, this.E, i12);
        this.f12479e1.add(aVar);
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        if (i11 == 0) {
            while (i18 < i10) {
                e eVar = eVarArr[i18];
                int B1 = B1(eVar, i12);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    i16++;
                }
                int i19 = i16;
                boolean z9 = (i17 == i12 || (this.X0 + i17) + B1 > i12) && aVar.f12486b != null;
                if (!z9 && i18 > 0 && (i15 = this.f12477c1) > 0 && i18 % i15 == 0) {
                    z9 = true;
                }
                if (z9) {
                    aVar = new a(i11, this.B, this.C, this.D, this.E, i12);
                    aVar.i(i18);
                    this.f12479e1.add(aVar);
                } else if (i18 > 0) {
                    i17 += this.X0 + B1;
                    aVar.b(eVar);
                    i18++;
                    i16 = i19;
                }
                i17 = B1;
                aVar.b(eVar);
                i18++;
                i16 = i19;
            }
        } else {
            while (i18 < i10) {
                e eVar2 = eVarArr[i18];
                int A1 = A1(eVar2, i12);
                if (eVar2.M() == e.b.MATCH_CONSTRAINT) {
                    i16++;
                }
                int i20 = i16;
                boolean z10 = (i17 == i12 || (this.Y0 + i17) + A1 > i12) && aVar.f12486b != null;
                if (!z10 && i18 > 0 && (i13 = this.f12477c1) > 0 && i18 % i13 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = new a(i11, this.B, this.C, this.D, this.E, i12);
                    aVar.i(i18);
                    this.f12479e1.add(aVar);
                } else if (i18 > 0) {
                    i17 += this.Y0 + A1;
                    aVar.b(eVar2);
                    i18++;
                    i16 = i20;
                }
                i17 = A1;
                aVar.b(eVar2);
                i18++;
                i16 = i20;
            }
        }
        int size = this.f12479e1.size();
        d dVar3 = this.B;
        d dVar4 = this.C;
        d dVar5 = this.D;
        d dVar6 = this.E;
        int P0 = P0();
        int R0 = R0();
        int Q02 = Q0();
        int O02 = O0();
        e.b y9 = y();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z11 = y9 == bVar || M() == bVar;
        if (i16 > 0 && z11) {
            for (int i21 = 0; i21 < size; i21++) {
                a aVar2 = this.f12479e1.get(i21);
                aVar2.g(i12 - (i11 == 0 ? aVar2.f() : aVar2.e()));
            }
        }
        int i22 = R0;
        int i23 = Q02;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = P0;
        d dVar7 = dVar4;
        d dVar8 = dVar3;
        int i28 = O02;
        while (i26 < size) {
            a aVar3 = this.f12479e1.get(i26);
            if (i11 == 0) {
                if (i26 < size - 1) {
                    dVar2 = this.f12479e1.get(i26 + 1).f12486b.C;
                    O0 = 0;
                } else {
                    dVar2 = this.E;
                    O0 = O0();
                }
                d dVar9 = aVar3.f12486b.E;
                d dVar10 = dVar8;
                d dVar11 = dVar8;
                int i29 = i24;
                d dVar12 = dVar7;
                int i30 = i25;
                d dVar13 = dVar5;
                d dVar14 = dVar5;
                i14 = i26;
                aVar3.j(i11, dVar10, dVar12, dVar13, dVar2, i27, i22, i23, O0, i12);
                int max = Math.max(i30, aVar3.f());
                i24 = i29 + aVar3.e();
                if (i14 > 0) {
                    i24 += this.Y0;
                }
                dVar8 = dVar11;
                i25 = max;
                dVar7 = dVar9;
                i22 = 0;
                dVar = dVar14;
                int i31 = O0;
                dVar6 = dVar2;
                i28 = i31;
            } else {
                d dVar15 = dVar8;
                int i32 = i24;
                int i33 = i25;
                i14 = i26;
                if (i14 < size - 1) {
                    dVar = this.f12479e1.get(i14 + 1).f12486b.B;
                    Q0 = 0;
                } else {
                    dVar = this.D;
                    Q0 = Q0();
                }
                d dVar16 = aVar3.f12486b.D;
                aVar3.j(i11, dVar15, dVar7, dVar, dVar6, i27, i22, Q0, i28, i12);
                i25 = i33 + aVar3.f();
                int max2 = Math.max(i32, aVar3.e());
                if (i14 > 0) {
                    i25 += this.X0;
                }
                i24 = max2;
                i23 = Q0;
                dVar8 = dVar16;
                i27 = 0;
            }
            i26 = i14 + 1;
            dVar5 = dVar;
        }
        iArr[0] = i25;
        iArr[1] = i24;
    }

    private void E1(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f12479e1.size() == 0) {
            aVar = new a(i11, this.B, this.C, this.D, this.E, i12);
            this.f12479e1.add(aVar);
        } else {
            a aVar2 = this.f12479e1.get(0);
            aVar2.c();
            aVar = aVar2;
            aVar.j(i11, this.B, this.C, this.D, this.E, P0(), R0(), Q0(), O0(), i12);
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(eVarArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    private void z1(boolean z9) {
        e eVar;
        if (this.f12482h1 == null || this.f12481g1 == null || this.f12480f1 == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f12484j1; i10++) {
            this.f12483i1[i10].Z();
        }
        int[] iArr = this.f12482h1;
        int i11 = iArr[0];
        int i12 = iArr[1];
        e eVar2 = null;
        for (int i13 = 0; i13 < i11; i13++) {
            e eVar3 = this.f12481g1[z9 ? (i11 - i13) - 1 : i13];
            if (eVar3 != null && eVar3.O() != 8) {
                if (i13 == 0) {
                    eVar3.j(eVar3.B, this.B, P0());
                    eVar3.j0(this.L0);
                    eVar3.i0(this.R0);
                }
                if (i13 == i11 - 1) {
                    eVar3.j(eVar3.D, this.D, Q0());
                }
                if (i13 > 0) {
                    eVar3.j(eVar3.B, eVar2.D, this.X0);
                    eVar2.j(eVar2.D, eVar3.B, 0);
                }
                eVar2 = eVar3;
            }
        }
        for (int i14 = 0; i14 < i12; i14++) {
            e eVar4 = this.f12480f1[i14];
            if (eVar4 != null && eVar4.O() != 8) {
                if (i14 == 0) {
                    eVar4.j(eVar4.C, this.C, R0());
                    eVar4.y0(this.M0);
                    eVar4.x0(this.S0);
                }
                if (i14 == i12 - 1) {
                    eVar4.j(eVar4.E, this.E, O0());
                }
                if (i14 > 0) {
                    eVar4.j(eVar4.C, eVar2.E, this.Y0);
                    eVar2.j(eVar2.E, eVar4.C, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = (i16 * i11) + i15;
                if (this.f12478d1 == 1) {
                    i17 = (i15 * i12) + i16;
                }
                e[] eVarArr = this.f12483i1;
                if (i17 < eVarArr.length && (eVar = eVarArr[i17]) != null && eVar.O() != 8) {
                    e eVar5 = this.f12481g1[i15];
                    e eVar6 = this.f12480f1[i16];
                    if (eVar != eVar5) {
                        eVar.j(eVar.B, eVar5.B, 0);
                        eVar.j(eVar.D, eVar5.D, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.j(eVar.C, eVar6.C, 0);
                        eVar.j(eVar.E, eVar6.E, 0);
                    }
                }
            }
        }
    }

    public void F1(float f10) {
        this.T0 = f10;
    }

    public void G1(int i10) {
        this.N0 = i10;
    }

    public void H1(float f10) {
        this.U0 = f10;
    }

    public void I1(int i10) {
        this.O0 = i10;
    }

    public void J1(int i10) {
        this.Z0 = i10;
    }

    public void K1(float f10) {
        this.R0 = f10;
    }

    public void L1(int i10) {
        this.X0 = i10;
    }

    public void M1(int i10) {
        this.L0 = i10;
    }

    public void N1(float f10) {
        this.V0 = f10;
    }

    public void O1(int i10) {
        this.P0 = i10;
    }

    public void P1(float f10) {
        this.W0 = f10;
    }

    public void Q1(int i10) {
        this.Q0 = i10;
    }

    public void R1(int i10) {
        this.f12477c1 = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r18.M0 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (r18.M0 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        r18.M0 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    @Override // p0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int[] iArr;
        boolean z9;
        char c10;
        if (this.f12509x0 > 0 && !U0()) {
            X0(0, 0);
            W0(false);
            return;
        }
        int P0 = P0();
        int Q0 = Q0();
        int R0 = R0();
        int O0 = O0();
        int[] iArr2 = new int[2];
        int i16 = (i11 - P0) - Q0;
        int i17 = this.f12478d1;
        if (i17 == 1) {
            i16 = (i13 - R0) - O0;
        }
        int i18 = i16;
        if (i17 == 0) {
            if (this.L0 == -1) {
                this.L0 = 0;
            }
        } else if (this.L0 == -1) {
            this.L0 = 0;
        }
        e[] eVarArr = this.f12508w0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            i14 = this.f12509x0;
            if (i19 >= i14) {
                break;
            }
            if (this.f12508w0[i19].O() == 8) {
                i20++;
            }
            i19++;
        }
        if (i20 > 0) {
            eVarArr = new e[i14 - i20];
            int i21 = 0;
            for (int i22 = 0; i22 < this.f12509x0; i22++) {
                e eVar = this.f12508w0[i22];
                if (eVar.O() != 8) {
                    eVarArr[i21] = eVar;
                    i21++;
                }
            }
            i15 = i21;
        } else {
            i15 = i14;
        }
        this.f12483i1 = eVarArr;
        this.f12484j1 = i15;
        int i23 = this.f12476b1;
        if (i23 == 0) {
            iArr = iArr2;
            z9 = true;
            E1(eVarArr, i15, this.f12478d1, i18, iArr2);
        } else if (i23 == 1) {
            iArr = iArr2;
            z9 = true;
            D1(eVarArr, i15, this.f12478d1, i18, iArr2);
        } else if (i23 != 2) {
            iArr = iArr2;
            c10 = 0;
            z9 = true;
            int i24 = iArr[c10] + P0 + Q0;
            int i25 = iArr[z9 ? 1 : 0] + R0 + O0;
            if (i10 != 1073741824) {
                i24 = i11;
            } else if (i10 == Integer.MIN_VALUE) {
                i24 = Math.min(i24, i11);
            } else if (i10 != 0) {
                i24 = 0;
            }
            if (i12 != 1073741824) {
                i25 = i13;
            } else if (i12 == Integer.MIN_VALUE) {
                i25 = Math.min(i25, i13);
            } else if (i12 != 0) {
                i25 = 0;
            }
            X0(i24, i25);
            E0(i24);
            h0(i25);
            if (this.f12509x0 <= 0) {
                z9 = false;
            }
            W0(z9);
        } else {
            z9 = true;
            iArr = iArr2;
            C1(eVarArr, i15, this.f12478d1, i18, iArr2);
        }
        c10 = 0;
        int i242 = iArr[c10] + P0 + Q0;
        int i252 = iArr[z9 ? 1 : 0] + R0 + O0;
        if (i10 != 1073741824) {
        }
        if (i12 != 1073741824) {
        }
        X0(i242, i252);
        E0(i242);
        h0(i252);
        if (this.f12509x0 <= 0) {
        }
        W0(z9);
    }

    public void S1(int i10) {
        this.f12478d1 = i10;
    }

    public void T1(int i10) {
        this.f12475a1 = i10;
    }

    public void U1(float f10) {
        this.S0 = f10;
    }

    public void V1(int i10) {
        this.Y0 = i10;
    }

    public void W1(int i10) {
        this.M0 = i10;
    }

    public void X1(int i10) {
        this.f12476b1 = i10;
    }

    @Override // p0.e
    public void f(o0.d dVar) {
        super.f(dVar);
        boolean a12 = G() != null ? ((f) G()).a1() : false;
        int i10 = this.f12476b1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f12479e1.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f12479e1.get(i11).d(a12, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                z1(a12);
            }
        } else if (this.f12479e1.size() > 0) {
            this.f12479e1.get(0).d(a12, 0, true);
        }
        W0(false);
    }
}
