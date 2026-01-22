package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ri  reason: default package */
/* loaded from: classes.dex */
public class ri {
    public float A;
    int B;
    float C;
    public final int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final rh J;
    public final rh K;
    public final rh L;
    public final rh M;
    public final rh N;
    final rh O;
    final rh P;
    public final rh Q;
    public final rh[] R;
    protected final ArrayList S;
    public final boolean[] T;
    public ri U;
    int V;
    public int W;
    public float X;
    public int Y;
    public int Z;
    public int aa;
    public int ab;
    public int ac;
    public int ad;
    public float ae;
    public float af;
    public Object ag;
    public int ah;
    public String ai;
    public int aj;
    public int ak;
    public final float[] al;
    public final ri[] am;
    public final ri[] an;
    public int ao;
    public int ap;
    public final int[] aq;
    private boolean b;
    public rr f;
    public rr g;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public final int[] u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;
    public boolean e = false;
    public rz h = null;
    public sa i = null;
    public final boolean[] j = {true, true};
    private boolean a = true;
    public int k = -1;
    public int l = -1;

    public ri() {
        new HashMap();
        this.b = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.E = Float.NaN;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        rh rhVar = new rh(this, 2);
        this.J = rhVar;
        rh rhVar2 = new rh(this, 3);
        this.K = rhVar2;
        rh rhVar3 = new rh(this, 4);
        this.L = rhVar3;
        rh rhVar4 = new rh(this, 5);
        this.M = rhVar4;
        rh rhVar5 = new rh(this, 6);
        this.N = rhVar5;
        rh rhVar6 = new rh(this, 8);
        this.O = rhVar6;
        rh rhVar7 = new rh(this, 9);
        this.P = rhVar7;
        rh rhVar8 = new rh(this, 7);
        this.Q = rhVar8;
        this.R = new rh[]{rhVar, rhVar3, rhVar2, rhVar4, rhVar5, rhVar8};
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        this.T = new boolean[2];
        this.aq = new int[]{1, 1};
        this.U = null;
        this.V = 0;
        this.W = 0;
        this.X = 0.0f;
        this.Y = -1;
        this.Z = 0;
        this.aa = 0;
        this.ab = 0;
        this.ae = 0.5f;
        this.af = 0.5f;
        this.ah = 0;
        this.ai = null;
        this.aj = 0;
        this.ak = 0;
        this.al = new float[]{-1.0f, -1.0f};
        this.am = new ri[]{null, null};
        this.an = new ri[]{null, null};
        this.ao = -1;
        this.ap = -1;
        arrayList.add(rhVar);
        arrayList.add(rhVar2);
        arrayList.add(rhVar3);
        arrayList.add(rhVar4);
        arrayList.add(rhVar6);
        arrayList.add(rhVar7);
        arrayList.add(rhVar8);
        arrayList.add(rhVar5);
    }

    private final boolean a(int i) {
        rh rhVar;
        rh rhVar2;
        rh[] rhVarArr = this.R;
        int i2 = i + i;
        rh rhVar3 = rhVarArr[i2];
        rh rhVar4 = rhVar3.e;
        if (rhVar4 != null && rhVar4.e != rhVar3 && (rhVar2 = (rhVar = rhVarArr[i2 + 1]).e) != null && rhVar2.e == rhVar) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0456 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x051f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:362:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c(qz qzVar, boolean z, boolean z2, boolean z3, boolean z4, rd rdVar, rd rdVar2, int i, boolean z5, rh rhVar, rh rhVar2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        int i10;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        int i13;
        int i14;
        int i15;
        rd rdVar3;
        rd rdVar4;
        rd rdVar5;
        rd rdVar6;
        boolean z14;
        int i16;
        boolean z15;
        rd b;
        rd b2;
        int i17;
        int i18;
        rh rhVar3;
        int i19;
        boolean z16;
        rd rdVar7;
        int i20;
        boolean z17;
        int i21;
        rd rdVar8;
        int i22;
        int i23;
        rd rdVar9;
        int i24;
        int i25;
        boolean z18;
        boolean z19;
        boolean z20;
        int i26;
        int i27;
        boolean z21;
        rd rdVar10;
        int i28;
        ri riVar;
        int i29;
        ri riVar2;
        ri riVar3;
        rd rdVar11;
        ri riVar4;
        int i30;
        boolean z22;
        int i31;
        boolean z23;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean z24;
        rd rdVar12;
        int i38;
        rd rdVar13;
        int i39 = i8;
        int i40 = i9;
        rd b3 = qzVar.b(rhVar);
        rd b4 = qzVar.b(rhVar2);
        rd b5 = qzVar.b(rhVar.e);
        rd b6 = qzVar.b(rhVar2.e);
        boolean h = rhVar.h();
        boolean h2 = rhVar2.h();
        boolean h3 = this.Q.h();
        int i41 = h2 ? (h ? 1 : 0) + 1 : h ? 1 : 0;
        if (h3) {
            i41++;
        }
        int i42 = true == z6 ? 3 : i6;
        int i43 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i43 == 0 || i43 == 1 || i43 != 2) {
            i10 = i42;
        } else {
            i10 = i42;
            if (i10 != 4) {
                z12 = true;
                i11 = this.k;
                if (i11 != -1 && z) {
                    this.k = -1;
                    i3 = i11;
                    z12 = false;
                }
                i12 = this.l;
                if (i12 != -1 || z) {
                    i12 = i3;
                } else {
                    this.l = -1;
                    z12 = false;
                }
                int i44 = this.ah;
                int i45 = i12;
                boolean z25 = i44 == 8;
                int i46 = i44 != 8 ? 0 : i45;
                if (z11) {
                    if (!h && !h2 && !h3) {
                        qzVar.f(b3, i2);
                    } else if (h && !h2) {
                        qzVar.m(b3, b5, rhVar.b(), 8);
                    }
                }
                z13 = z25 & z12;
                if (z13) {
                    if (z5) {
                        rdVar13 = b5;
                        qzVar.m(b4, b3, 0, 3);
                        if (i4 > 0) {
                            qzVar.g(b4, b3, i4, 8);
                        }
                        if (i5 < Integer.MAX_VALUE) {
                            qzVar.h(b4, b3, i5, 8);
                        }
                    } else {
                        rdVar13 = b5;
                        qzVar.m(b4, b3, i46, 8);
                    }
                    i15 = i41;
                    rdVar3 = b4;
                    rdVar5 = b6;
                    rdVar6 = rdVar13;
                    i16 = i10;
                    rdVar4 = b3;
                } else {
                    if (i41 != 2 && !z6) {
                        if (i10 != 1) {
                            i18 = i10 == 0 ? 0 : 1;
                        }
                        int max = Math.max(i39, i46);
                        if (i40 > 0) {
                            max = Math.min(i40, max);
                        }
                        qzVar.m(b4, b3, max, 8);
                        z15 = z4;
                        rdVar3 = b4;
                        rdVar4 = b3;
                        rdVar5 = b6;
                        rdVar6 = b5;
                        z14 = false;
                        int i47 = i41;
                        i16 = i18;
                        i15 = i47;
                        if (z11 || z8) {
                            boolean z26 = z15;
                            rd rdVar14 = rdVar3;
                            if (i15 < 2 && z2 && z26) {
                                qzVar.g(rdVar4, rdVar, 0, 8);
                                boolean z27 = z || this.N.e == null;
                                if (!z && (rhVar3 = this.N.e) != null) {
                                    ri riVar5 = rhVar3.d;
                                    if (riVar5.X == 0.0f) {
                                        return;
                                    }
                                    int[] iArr = riVar5.aq;
                                    if (iArr[0] != 3 || iArr[1] != 3) {
                                        return;
                                    }
                                } else if (!z27) {
                                    return;
                                }
                                qzVar.g(rdVar2, rdVar14, 0, 8);
                                return;
                            }
                            return;
                        }
                        if (h || h2 || h3) {
                            if (h && !h2) {
                                ri riVar6 = rhVar.e.d;
                                if (z2 && (riVar6 instanceof rf)) {
                                    z17 = z2;
                                    z16 = z15;
                                    rdVar7 = rdVar3;
                                    i19 = 0;
                                    i21 = 8;
                                    if (z17) {
                                    }
                                }
                            } else if (h || !h2) {
                                if (h && h2) {
                                    ri riVar7 = rhVar.e.d;
                                    ri riVar8 = rhVar2.e.d;
                                    ri riVar9 = this.U;
                                    int i48 = 6;
                                    if (z14) {
                                        if (i16 == 0) {
                                            if (i40 != 0 || i39 != 0) {
                                                i35 = i39;
                                                i36 = 5;
                                                i37 = 5;
                                                z24 = true;
                                                z19 = false;
                                                z20 = true;
                                            } else if (rdVar6.g && rdVar5.g) {
                                                qzVar.m(rdVar4, rdVar6, rhVar.b(), 8);
                                                qzVar.m(rdVar3, rdVar5, -rhVar2.b(), 8);
                                                return;
                                            } else {
                                                i36 = 8;
                                                i35 = 0;
                                                i37 = 8;
                                                z24 = false;
                                                z19 = true;
                                                z20 = false;
                                            }
                                            if ((riVar7 instanceof rf) || (riVar8 instanceof rf)) {
                                                i23 = i36;
                                                rdVar8 = rdVar2;
                                                i22 = i35;
                                                z16 = z15;
                                                z18 = z24;
                                                i25 = 4;
                                                i26 = i16;
                                                i27 = 6;
                                                if (z20 || rdVar6 != rdVar5 || riVar7 == riVar9) {
                                                    z21 = true;
                                                } else {
                                                    z20 = false;
                                                    z21 = false;
                                                }
                                                if (z18) {
                                                    if (!z14 && !z7 && !z9) {
                                                        if (rdVar6 == rdVar && rdVar5 == rdVar8) {
                                                            z17 = false;
                                                            i32 = 8;
                                                            z23 = false;
                                                            i31 = 8;
                                                            rdVar10 = rdVar4;
                                                            i29 = 4;
                                                            i28 = i26;
                                                            riVar2 = riVar8;
                                                            riVar = riVar9;
                                                            riVar3 = riVar7;
                                                            qzVar.d(rdVar4, rdVar6, rhVar.b(), f, rdVar5, rdVar3, rhVar2.b(), i31);
                                                            i23 = i32;
                                                            z21 = z23;
                                                        }
                                                    }
                                                    z17 = z2;
                                                    i31 = i27;
                                                    z23 = z21;
                                                    i32 = i23;
                                                    rdVar10 = rdVar4;
                                                    i29 = 4;
                                                    i28 = i26;
                                                    riVar2 = riVar8;
                                                    riVar = riVar9;
                                                    riVar3 = riVar7;
                                                    qzVar.d(rdVar4, rdVar6, rhVar.b(), f, rdVar5, rdVar3, rhVar2.b(), i31);
                                                    i23 = i32;
                                                    z21 = z23;
                                                } else {
                                                    rdVar10 = rdVar4;
                                                    i28 = i26;
                                                    riVar = riVar9;
                                                    i29 = 4;
                                                    riVar2 = riVar8;
                                                    riVar3 = riVar7;
                                                    z17 = z2;
                                                }
                                                if (this.ah != 8 && !rhVar2.g()) {
                                                    return;
                                                }
                                                if (z20) {
                                                    if (z17 && rdVar6 != rdVar5 && !z14 && ((riVar3 instanceof rf) || (riVar2 instanceof rf))) {
                                                        i23 = 6;
                                                    }
                                                    rdVar11 = rdVar10;
                                                    qzVar.g(rdVar11, rdVar6, rhVar.b(), i23);
                                                    qzVar.h(rdVar3, rdVar5, -rhVar2.b(), i23);
                                                } else {
                                                    rdVar11 = rdVar10;
                                                }
                                                if (z17 || !z10 || (riVar3 instanceof rf) || (riVar2 instanceof rf)) {
                                                    riVar4 = riVar;
                                                } else {
                                                    riVar4 = riVar;
                                                    if (riVar2 != riVar4) {
                                                        i30 = 6;
                                                        i23 = 6;
                                                        z21 = true;
                                                        if (z21) {
                                                            if (z19 && (!z9 || z3)) {
                                                                if (riVar3 != riVar4 && riVar2 != riVar4) {
                                                                    i48 = i30;
                                                                }
                                                                i48 = ((riVar3 instanceof rl) || (riVar2 instanceof rl)) ? 5 : 5;
                                                                if ((riVar3 instanceof rf) || (riVar2 instanceof rf)) {
                                                                    z22 = true;
                                                                    i48 = 5;
                                                                } else {
                                                                    z22 = true;
                                                                }
                                                                i30 = Math.max(z22 == z9 ? 5 : i48, i30);
                                                            }
                                                            if (z17) {
                                                                i30 = Math.min(i23, i30);
                                                                if (z6 && !z9 && (riVar3 == riVar4 || riVar2 == riVar4)) {
                                                                    i30 = i29;
                                                                }
                                                            }
                                                            qzVar.m(rdVar11, rdVar6, rhVar.b(), i30);
                                                            qzVar.m(rdVar3, rdVar5, -rhVar2.b(), i30);
                                                        }
                                                        if (z17) {
                                                            int b7 = rdVar6 == rdVar ? rhVar.b() : 0;
                                                            if (rdVar6 != rdVar) {
                                                                i20 = 5;
                                                                qzVar.g(rdVar11, rdVar, b7, 5);
                                                                if (z17 || !z14) {
                                                                    rdVar7 = rdVar3;
                                                                } else {
                                                                    rdVar7 = rdVar3;
                                                                    if (i4 == 0 && i22 == 0) {
                                                                        if (i28 == 3) {
                                                                            i19 = 0;
                                                                            qzVar.g(rdVar7, rdVar11, 0, 8);
                                                                        } else {
                                                                            i19 = 0;
                                                                            qzVar.g(rdVar7, rdVar11, 0, i20);
                                                                        }
                                                                    }
                                                                }
                                                                i19 = 0;
                                                            }
                                                        }
                                                        i20 = 5;
                                                        if (z17) {
                                                        }
                                                        rdVar7 = rdVar3;
                                                        i19 = 0;
                                                    }
                                                }
                                                i30 = i25;
                                                if (z21) {
                                                }
                                                if (z17) {
                                                }
                                                i20 = 5;
                                                if (z17) {
                                                }
                                                rdVar7 = rdVar3;
                                                i19 = 0;
                                            } else {
                                                i23 = i36;
                                                rdVar8 = rdVar2;
                                                z16 = z15;
                                                z18 = z24;
                                                i26 = i16;
                                                i27 = 6;
                                                i25 = i37;
                                                i22 = i35;
                                                if (z20) {
                                                }
                                                z21 = true;
                                                if (z18) {
                                                }
                                                if (this.ah != 8) {
                                                }
                                                if (z20) {
                                                }
                                                if (z17) {
                                                }
                                                riVar4 = riVar;
                                                i30 = i25;
                                                if (z21) {
                                                }
                                                if (z17) {
                                                }
                                                i20 = 5;
                                                if (z17) {
                                                }
                                                rdVar7 = rdVar3;
                                                i19 = 0;
                                            }
                                        } else if (i16 == 2) {
                                            if ((riVar7 instanceof rf) || (riVar8 instanceof rf)) {
                                                rdVar8 = rdVar2;
                                                i22 = i39;
                                                z16 = z15;
                                                i23 = 5;
                                            } else {
                                                rdVar8 = rdVar2;
                                                i22 = i39;
                                                z16 = z15;
                                                i23 = 5;
                                                i25 = 5;
                                                z18 = true;
                                                z19 = false;
                                                z20 = true;
                                                i26 = i16;
                                                i27 = 6;
                                                if (z20) {
                                                }
                                                z21 = true;
                                                if (z18) {
                                                }
                                                if (this.ah != 8) {
                                                }
                                                if (z20) {
                                                }
                                                if (z17) {
                                                }
                                                riVar4 = riVar;
                                                i30 = i25;
                                                if (z21) {
                                                }
                                                if (z17) {
                                                }
                                                i20 = 5;
                                                if (z17) {
                                                }
                                                rdVar7 = rdVar3;
                                                i19 = 0;
                                            }
                                        } else if (i16 == 1) {
                                            rdVar8 = rdVar2;
                                            i22 = i39;
                                            z16 = z15;
                                            i23 = 8;
                                        } else if (i16 == 3) {
                                            if (this.B == -1) {
                                                rdVar8 = rdVar2;
                                                i22 = i39;
                                                z16 = z15;
                                                i23 = 8;
                                                i27 = z9 ? z2 ? 5 : 4 : 8;
                                            } else {
                                                if (z6) {
                                                    if (i7 == 2 || i7 == 1) {
                                                        i33 = 5;
                                                        i34 = 4;
                                                    } else {
                                                        i33 = 8;
                                                        i34 = 5;
                                                    }
                                                    rdVar8 = rdVar2;
                                                    i22 = i39;
                                                    i23 = i33;
                                                    i25 = i34;
                                                    z16 = z15;
                                                    i27 = 6;
                                                    i26 = 3;
                                                } else if (i40 > 0) {
                                                    rdVar8 = rdVar2;
                                                    i22 = i39;
                                                    z16 = z15;
                                                    i27 = 6;
                                                    i23 = 5;
                                                } else {
                                                    if (i40 != 0 || i39 != 0) {
                                                        rdVar8 = rdVar2;
                                                        i22 = i39;
                                                        z16 = z15;
                                                        i27 = 6;
                                                        i23 = 5;
                                                        i26 = 3;
                                                    } else if (z9) {
                                                        i23 = (riVar7 == riVar9 || riVar8 == riVar9) ? 5 : 4;
                                                        rdVar8 = rdVar2;
                                                        z16 = z15;
                                                        i27 = 6;
                                                        i26 = 3;
                                                        i22 = 0;
                                                    } else {
                                                        rdVar8 = rdVar2;
                                                        z16 = z15;
                                                        i27 = 6;
                                                        i23 = 5;
                                                        i26 = 3;
                                                        i22 = 0;
                                                        i25 = 8;
                                                    }
                                                    i25 = 4;
                                                }
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                                if (z20) {
                                                }
                                                z21 = true;
                                                if (z18) {
                                                }
                                                if (this.ah != 8) {
                                                }
                                                if (z20) {
                                                }
                                                if (z17) {
                                                }
                                                riVar4 = riVar;
                                                i30 = i25;
                                                if (z21) {
                                                }
                                                if (z17) {
                                                }
                                                i20 = 5;
                                                if (z17) {
                                                }
                                                rdVar7 = rdVar3;
                                                i19 = 0;
                                            }
                                            i26 = 3;
                                            i25 = 5;
                                            z18 = true;
                                            z19 = true;
                                            z20 = true;
                                            if (z20) {
                                            }
                                            z21 = true;
                                            if (z18) {
                                            }
                                            if (this.ah != 8) {
                                            }
                                            if (z20) {
                                            }
                                            if (z17) {
                                            }
                                            riVar4 = riVar;
                                            i30 = i25;
                                            if (z21) {
                                            }
                                            if (z17) {
                                            }
                                            i20 = 5;
                                            if (z17) {
                                            }
                                            rdVar7 = rdVar3;
                                            i19 = 0;
                                        } else {
                                            i22 = i39;
                                            z16 = z15;
                                            i23 = 5;
                                            i25 = 4;
                                            z18 = false;
                                            z19 = false;
                                            z20 = false;
                                            rdVar8 = rdVar2;
                                            i26 = i16;
                                            i27 = 6;
                                            if (z20) {
                                            }
                                            z21 = true;
                                            if (z18) {
                                            }
                                            if (this.ah != 8) {
                                            }
                                            if (z20) {
                                            }
                                            if (z17) {
                                            }
                                            riVar4 = riVar;
                                            i30 = i25;
                                            if (z21) {
                                            }
                                            if (z17) {
                                            }
                                            i20 = 5;
                                            if (z17) {
                                            }
                                            rdVar7 = rdVar3;
                                            i19 = 0;
                                        }
                                        if (z17 && z16) {
                                            if (rhVar2.e != null) {
                                                i38 = rhVar2.b();
                                                rdVar12 = rdVar2;
                                            } else {
                                                rdVar12 = rdVar2;
                                                i38 = i19;
                                            }
                                            if (rdVar5 != rdVar12) {
                                                qzVar.g(rdVar12, rdVar7, i38, i21);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (rdVar6.g && rdVar5.g) {
                                        qzVar.d(rdVar4, rdVar6, rhVar.b(), f, rdVar5, rdVar3, rhVar2.b(), 8);
                                        if (z2 && z15) {
                                            if (rhVar2.e != null) {
                                                i24 = rhVar2.b();
                                                rdVar9 = rdVar2;
                                            } else {
                                                rdVar9 = rdVar2;
                                                i24 = 0;
                                            }
                                            if (rdVar5 != rdVar9) {
                                                qzVar.g(rdVar9, rdVar3, i24, 5);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else {
                                        rdVar8 = rdVar2;
                                        i22 = i39;
                                        z16 = z15;
                                        i23 = 5;
                                    }
                                    i25 = 4;
                                    z18 = true;
                                    z19 = false;
                                    z20 = true;
                                    i26 = i16;
                                    i27 = 6;
                                    if (z20) {
                                    }
                                    z21 = true;
                                    if (z18) {
                                    }
                                    if (this.ah != 8) {
                                    }
                                    if (z20) {
                                    }
                                    if (z17) {
                                    }
                                    riVar4 = riVar;
                                    i30 = i25;
                                    if (z21) {
                                    }
                                    if (z17) {
                                    }
                                    i20 = 5;
                                    if (z17) {
                                    }
                                    rdVar7 = rdVar3;
                                    i19 = 0;
                                } else {
                                    i19 = 0;
                                    z16 = z15;
                                    rdVar7 = rdVar3;
                                    i20 = 5;
                                    z17 = z2;
                                }
                                i21 = i20;
                                if (z17) {
                                    return;
                                }
                                return;
                            } else {
                                qzVar.m(rdVar3, rdVar5, -rhVar2.b(), 8);
                                if (z2) {
                                    qzVar.g(rdVar4, rdVar, 0, 5);
                                    z17 = z2;
                                    i19 = 0;
                                    z16 = z15;
                                    rdVar7 = rdVar3;
                                }
                            }
                            i21 = 5;
                            if (z17) {
                            }
                        }
                        z17 = z2;
                        z16 = z15;
                        rdVar7 = rdVar3;
                        i19 = 0;
                        i21 = 5;
                        if (z17) {
                        }
                    }
                    int i49 = i39 == -2 ? i46 : i39;
                    int i50 = i40 == -2 ? i46 : i40;
                    if (i46 > 0 && i10 != 1) {
                        i46 = 0;
                    }
                    if (i49 > 0) {
                        qzVar.g(b4, b3, i49, 8);
                        i46 = Math.max(i46, i49);
                    }
                    if (i50 > 0) {
                        i13 = 1;
                        if (z2 && i10 == 1) {
                            i17 = 1;
                        } else {
                            qzVar.h(b4, b3, i50, 8);
                            i17 = i10;
                        }
                        i46 = Math.min(i46, i50);
                        i14 = i17;
                    } else {
                        i13 = 1;
                        i14 = i10;
                    }
                    if (i10 == i13) {
                        if (z2) {
                            qzVar.m(b4, b3, i46, 8);
                        } else if (z8) {
                            qzVar.m(b4, b3, i46, 5);
                            qzVar.h(b4, b3, i46, 8);
                        } else {
                            qzVar.m(b4, b3, i46, 5);
                            qzVar.h(b4, b3, i46, 8);
                        }
                        i40 = i50;
                        i15 = i41;
                        rdVar3 = b4;
                        rdVar4 = b3;
                        i39 = i49;
                        rdVar5 = b6;
                        rdVar6 = b5;
                        i16 = i14;
                    } else if (i10 == 2) {
                        int i51 = rhVar.i;
                        if (i51 != 3 && i51 != 5) {
                            b = qzVar.b(this.U.K(2));
                            b2 = qzVar.b(this.U.K(4));
                        } else {
                            b = qzVar.b(this.U.K(3));
                            b2 = qzVar.b(this.U.K(5));
                        }
                        qy a = qzVar.a();
                        int i52 = i50;
                        i15 = i41;
                        rdVar5 = b6;
                        int i53 = i49;
                        rdVar6 = b5;
                        rdVar3 = b4;
                        rd rdVar15 = b;
                        rdVar4 = b3;
                        a.g(b4, b3, b2, rdVar15, f2);
                        qzVar.e(a);
                        i40 = i52;
                        i39 = i53;
                        z14 = !z2;
                        i16 = i14;
                        z15 = z4;
                        if (z11) {
                        }
                        boolean z262 = z15;
                        rd rdVar142 = rdVar3;
                        if (i15 < 2) {
                            return;
                        }
                        return;
                    } else {
                        int i54 = i50;
                        i15 = i41;
                        rdVar3 = b4;
                        rdVar4 = b3;
                        int i55 = i49;
                        rdVar5 = b6;
                        rdVar6 = b5;
                        i40 = i54;
                        i39 = i55;
                        z14 = z13;
                        i16 = i14;
                        z15 = true;
                        if (z11) {
                        }
                        boolean z2622 = z15;
                        rd rdVar1422 = rdVar3;
                        if (i15 < 2) {
                        }
                    }
                }
                z14 = z13;
                z15 = z4;
                if (z11) {
                }
                boolean z26222 = z15;
                rd rdVar14222 = rdVar3;
                if (i15 < 2) {
                }
            }
        }
        z12 = false;
        i11 = this.k;
        if (i11 != -1) {
            this.k = -1;
            i3 = i11;
            z12 = false;
        }
        i12 = this.l;
        if (i12 != -1) {
        }
        i12 = i3;
        int i442 = this.ah;
        int i452 = i12;
        if (i442 == 8) {
        }
        if (i442 != 8) {
        }
        if (z11) {
        }
        z13 = z25 & z12;
        if (z13) {
        }
        z14 = z13;
        z15 = z4;
        if (z11) {
        }
        boolean z262222 = z15;
        rd rdVar142222 = rdVar3;
        if (i15 < 2) {
        }
    }

    public final void A(int i) {
        if (i < 0) {
            this.ad = 0;
        } else {
            this.ad = i;
        }
    }

    public final void B(int i) {
        if (i < 0) {
            this.ac = 0;
        } else {
            this.ac = i;
        }
    }

    public final void C(int i) {
        this.V = i;
        int i2 = this.ac;
        if (i < i2) {
            this.V = i2;
        }
    }

    public void D(boolean z, boolean z2) {
        int i;
        int i2;
        rz rzVar = this.h;
        boolean z3 = z & rzVar.g;
        sa saVar = this.i;
        boolean z4 = z2 & saVar.g;
        int i3 = rzVar.h.f;
        int i4 = saVar.h.f;
        int i5 = rzVar.i.f;
        int i6 = saVar.i.f;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        if (z3) {
            this.Z = i3;
        }
        if (z4) {
            this.aa = i4;
        }
        if (this.ah == 8) {
            this.V = 0;
            this.W = 0;
            return;
        }
        if (z3) {
            int i8 = i5 - i3;
            if (this.aq[0] == 1 && i8 < (i2 = this.V)) {
                i8 = i2;
            }
            this.V = i8;
            int i9 = this.ac;
            if (i8 < i9) {
                this.V = i9;
            }
        }
        if (z4) {
            int i10 = i6 - i4;
            if (this.aq[1] == 1 && i10 < (i = this.W)) {
                i10 = i;
            }
            this.W = i10;
            int i11 = this.ad;
            if (i10 < i11) {
                this.W = i11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean E() {
        if (!(this instanceof ro) && !(this instanceof rl)) {
            return false;
        }
        return true;
    }

    public final boolean F(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            if (this.J.e != null) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (this.L.e != null) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i5 + i6 < 2) {
                return true;
            }
            return false;
        }
        if (this.K.e != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.M.e != null) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (this.N.e != null) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i2 + i3 + i4 < 2) {
            return true;
        }
        return false;
    }

    public final boolean G(int i, int i2) {
        rh rhVar;
        rh rhVar2;
        rh rhVar3;
        rh rhVar4;
        if (i == 0) {
            rh rhVar5 = this.J.e;
            if (rhVar5 != null && rhVar5.c && (rhVar4 = (rhVar3 = this.L).e) != null && rhVar4.c && (rhVar4.a() - rhVar3.b()) - (this.J.e.a() + this.J.b()) >= i2) {
                return true;
            }
            return false;
        }
        rh rhVar6 = this.K.e;
        if (rhVar6 != null && rhVar6.c && (rhVar2 = (rhVar = this.M).e) != null && rhVar2.c && (rhVar2.a() - rhVar.b()) - (this.K.e.a() + this.K.b()) >= i2) {
            return true;
        }
        return false;
    }

    public final boolean H() {
        rh rhVar = this.J;
        rh rhVar2 = rhVar.e;
        if (rhVar2 == null || rhVar2.e != rhVar) {
            rh rhVar3 = this.L;
            rh rhVar4 = rhVar3.e;
            if (rhVar4 != null && rhVar4.e == rhVar3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean I() {
        rh rhVar = this.K;
        rh rhVar2 = rhVar.e;
        if (rhVar2 == null || rhVar2.e != rhVar) {
            rh rhVar3 = this.M;
            rh rhVar4 = rhVar3.e;
            if (rhVar4 != null && rhVar4.e == rhVar3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (this.a && this.ah != 8) {
            return true;
        }
        return false;
    }

    public rh K(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return this.Q;
                        }
                        return this.N;
                    }
                    return this.M;
                }
                return this.L;
            }
            return this.K;
        }
        return this.J;
    }

    public final int L(int i) {
        if (i == 0) {
            return M();
        }
        return N();
    }

    public final int M() {
        return this.aq[0];
    }

    public final int N() {
        return this.aq[1];
    }

    public final void O(int i, ri riVar, int i2, int i3, int i4) {
        K(i).j(riVar.K(i2), i3, i4);
    }

    public final void P(int i) {
        this.aq[0] = i;
    }

    public final void Q(int i) {
        this.aq[1] = i;
    }

    public void R(boolean z) {
        int i;
        sa saVar;
        rz rzVar;
        int o = qz.o(this.J);
        int o2 = qz.o(this.K);
        int o3 = qz.o(this.L);
        int o4 = qz.o(this.M);
        if (z && (rzVar = this.h) != null) {
            ru ruVar = rzVar.h;
            if (ruVar.i) {
                ru ruVar2 = rzVar.i;
                if (ruVar2.i) {
                    o = ruVar.f;
                    o3 = ruVar2.f;
                }
            }
        }
        if (z && (saVar = this.i) != null) {
            ru ruVar3 = saVar.h;
            if (ruVar3.i) {
                ru ruVar4 = saVar.i;
                if (ruVar4.i) {
                    o2 = ruVar3.f;
                    o4 = ruVar4.f;
                }
            }
        }
        if (o3 - o < 0 || o4 - o2 < 0 || o == Integer.MIN_VALUE || o == Integer.MAX_VALUE || o2 == Integer.MIN_VALUE || o2 == Integer.MAX_VALUE || o3 == Integer.MIN_VALUE || o3 == Integer.MAX_VALUE || o4 == Integer.MIN_VALUE || o4 == Integer.MAX_VALUE) {
            o = 0;
            o2 = 0;
            o3 = 0;
            o4 = 0;
        }
        this.Z = o;
        this.aa = o2;
        if (this.ah == 8) {
            this.V = 0;
            this.W = 0;
            return;
        }
        int i2 = o3 - o;
        int[] iArr = this.aq;
        int i3 = iArr[0];
        if (i3 == 1) {
            int i4 = this.V;
            if (i2 < i4) {
                i2 = i4;
            }
            i3 = 1;
        }
        int i5 = o4 - o2;
        if (iArr[1] == 1 && i5 < (i = this.W)) {
            i5 = i;
        }
        this.V = i2;
        this.W = i5;
        int i6 = this.ad;
        if (i5 < i6) {
            this.W = i6;
        }
        int i7 = this.ac;
        if (i2 < i7) {
            this.V = i7;
        } else {
            i7 = i2;
        }
        int i8 = this.w;
        if (i8 > 0 && i3 == 3) {
            this.V = Math.min(i7, i8);
        }
        int i9 = this.z;
        if (i9 > 0 && this.aq[1] == 3) {
            this.W = Math.min(this.W, i9);
        }
        int i10 = this.V;
        if (i2 != i10) {
            this.k = i10;
        }
        int i11 = this.W;
        if (i5 != i11) {
            this.l = i11;
        }
    }

    public void S(iru iruVar) {
        this.J.i();
        this.K.i();
        this.L.i();
        this.M.i();
        this.N.i();
        this.Q.i();
        this.O.i();
        this.P.i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x02df, code lost:
        if (r6 == 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x040d, code lost:
        if (r6 == (-1)) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
        if (r50.m != false) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015c, code lost:
        if (r50.m != false) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0419 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(qz qzVar, boolean z) {
        boolean z2;
        boolean z3;
        ri riVar;
        ri riVar2;
        boolean z4;
        ri riVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z8;
        int i6;
        boolean z9;
        float f;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        boolean z12;
        char c;
        char c2;
        int i14;
        boolean z13;
        boolean z14;
        rd rdVar;
        rd rdVar2;
        rd rdVar3;
        rd rdVar4;
        rd rdVar5;
        boolean z15;
        int i15;
        int i16;
        int i17;
        ri riVar4;
        qz qzVar2;
        rd rdVar6;
        rd rdVar7;
        rd rdVar8;
        int i18;
        int i19;
        ri riVar5;
        rd rdVar9;
        ri riVar6;
        int i20;
        rh rhVar;
        boolean z16;
        int[] iArr;
        int i21;
        rd rdVar10;
        rd rdVar11;
        ri riVar7;
        rd rdVar12;
        ri riVar8;
        rd rdVar13;
        int[] iArr2;
        boolean z17;
        rz rzVar;
        ru ruVar;
        int i22;
        boolean H;
        boolean I;
        rz rzVar2;
        sa saVar;
        ru ruVar2;
        boolean z18;
        rd b = qzVar.b(this.J);
        rd b2 = qzVar.b(this.L);
        rd b3 = qzVar.b(this.K);
        rd b4 = qzVar.b(this.M);
        rd b5 = qzVar.b(this.N);
        ri riVar9 = this.U;
        if (riVar9 != null) {
            int[] iArr3 = riVar9.aq;
            if (iArr3[0] == 2) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (iArr3[1] == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i23 = this.r;
            if (i23 != 1) {
                if (i23 != 2) {
                    if (i23 != 3) {
                        z3 = z18;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = z18;
                z2 = false;
            }
            if (this.ah == 8) {
                int size = this.S.size();
                int i24 = 0;
                while (true) {
                    if (i24 < size) {
                        if (((rh) this.S.get(i24)).g()) {
                            break;
                        }
                        i24++;
                    } else {
                        boolean[] zArr = this.T;
                        if (!zArr[0] && !zArr[1]) {
                            return;
                        }
                    }
                }
            }
            if (!this.b) {
                qzVar.f(b, this.Z);
                qzVar.f(b2, this.Z + this.V);
                if (z3 && (riVar = this.U) != null) {
                    rh rhVar2 = this.J;
                    rj rjVar = (rj) riVar;
                    WeakReference weakReference = rjVar.aB;
                    if (weakReference == null || weakReference.get() == null || rhVar2.a() > ((rh) rjVar.aB.get()).a()) {
                        rjVar.aB = new WeakReference(rhVar2);
                    }
                    rh rhVar3 = this.L;
                    WeakReference weakReference2 = rjVar.aD;
                    if (weakReference2 == null || weakReference2.get() == null || rhVar3.a() > ((rh) rjVar.aD.get()).a()) {
                        rjVar.aD = new WeakReference(rhVar3);
                    }
                }
            }
            if (this.m) {
                qzVar.f(b3, this.aa);
                qzVar.f(b4, this.aa + this.W);
                if (this.N.g()) {
                    qzVar.f(b5, this.aa + this.ab);
                }
                if (z2 && (riVar2 = this.U) != null) {
                    rh rhVar4 = this.K;
                    rj rjVar2 = (rj) riVar2;
                    WeakReference weakReference3 = rjVar2.aA;
                    if (weakReference3 == null || weakReference3.get() == null || rhVar4.a() > ((rh) rjVar2.aA.get()).a()) {
                        rjVar2.aA = new WeakReference(rhVar4);
                    }
                    rh rhVar5 = this.M;
                    WeakReference weakReference4 = rjVar2.aC;
                    if (weakReference4 == null || weakReference4.get() == null || rhVar5.a() > ((rh) rjVar2.aC.get()).a()) {
                        rjVar2.aC = new WeakReference(rhVar5);
                    }
                }
            }
            if (this.b) {
            }
            if (z && (rzVar2 = this.h) != null && (saVar = this.i) != null) {
                ruVar2 = rzVar2.h;
                if (ruVar2.i && rzVar2.i.i && saVar.h.i && saVar.i.i) {
                    qzVar.f(b, ruVar2.f);
                    qzVar.f(b2, this.h.i.f);
                    qzVar.f(b3, this.i.h.f);
                    qzVar.f(b4, this.i.i.f);
                    qzVar.f(b5, this.i.a.f);
                    if (this.U != null) {
                        if (z3 && this.j[0] && !H()) {
                            qzVar.g(qzVar.b(this.U.L), b2, 0, 8);
                        }
                        if (z2 && this.j[1] && !I()) {
                            qzVar.g(qzVar.b(this.U.M), b4, 0, 8);
                        }
                    }
                    z4 = false;
                    riVar3 = this;
                    riVar3.b = z4;
                    riVar3.m = z4;
                }
            }
            if (this.U == null) {
                if (a(0)) {
                    ((rj) this.U).a(this, 0);
                    H = true;
                } else {
                    H = H();
                }
                if (a(1)) {
                    ((rj) this.U).a(this, 1);
                    I = true;
                } else {
                    I = I();
                }
                if (!H && z3 && this.ah != 8 && this.J.e == null && this.L.e == null) {
                    qzVar.g(qzVar.b(this.U.L), b2, 0, 1);
                }
                if (!I) {
                    if (z2) {
                        if (this.ah != 8 && this.K.e == null && this.M.e == null && this.N == null) {
                            qzVar.g(qzVar.b(this.U.M), b4, 0, 1);
                        }
                        z7 = H;
                        z6 = I;
                        z5 = true;
                    } else {
                        z7 = H;
                        z6 = I;
                        z5 = false;
                    }
                } else {
                    z5 = z2;
                    z7 = H;
                    z6 = I;
                }
            } else {
                z5 = z2;
                z6 = false;
                z7 = false;
            }
            i = this.V;
            i2 = this.ac;
            if (i >= i2) {
                i2 = i;
            }
            i3 = this.W;
            i4 = this.ad;
            if (i3 >= i4) {
                i4 = i3;
            }
            int[] iArr4 = this.aq;
            i5 = iArr4[0];
            if (i5 == 3) {
                z8 = true;
            } else {
                z8 = false;
            }
            i6 = iArr4[1];
            if (i6 == 3) {
                z9 = true;
            } else {
                z9 = false;
            }
            int i25 = this.Y;
            this.B = i25;
            f = this.X;
            this.C = f;
            int i26 = this.s;
            int i27 = i2;
            int i28 = this.t;
            if (f <= 0.0f) {
                i7 = i4;
                if (this.ah != 8) {
                    if (i5 == 3) {
                        if (i26 == 0) {
                            i5 = 3;
                            i26 = 3;
                        } else {
                            i5 = 3;
                        }
                    }
                    if (i6 == 3) {
                        if (i28 == 0) {
                            i28 = 3;
                            i6 = 3;
                        } else {
                            i6 = 3;
                        }
                    }
                    if (i5 == 3 && i6 == 3 && i26 == 3) {
                        if (i28 == 3) {
                            if (i25 == -1) {
                                if (z8 && !z9) {
                                    this.B = 0;
                                    if (!this.K.h() || !this.M.h()) {
                                        this.B = 1;
                                    }
                                    if (this.B == 1) {
                                        this.B = 0;
                                    }
                                } else {
                                    if (!z8 && z9) {
                                        this.B = 1;
                                        this.C = 1.0f / f;
                                    }
                                    if (this.B == 1 && (!this.J.h() || !this.L.h())) {
                                        this.B = 0;
                                    }
                                }
                            }
                            if (this.B == -1 && (!this.K.h() || !this.M.h() || !this.J.h() || !this.L.h())) {
                                if (this.K.h() && this.M.h()) {
                                    this.B = 0;
                                } else if (this.J.h() && this.L.h()) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                }
                            }
                            i9 = this.B;
                            if (i9 == -1) {
                                int i29 = this.v;
                                if (i29 > 0 && this.y == 0) {
                                    this.B = 0;
                                    i8 = i28;
                                    i10 = i26;
                                    i11 = i27;
                                    i12 = i7;
                                    i9 = 0;
                                    i25 = 0;
                                    z10 = true;
                                    int[] iArr5 = this.u;
                                    iArr5[0] = i10;
                                    iArr5[1] = i8;
                                    if (!z10) {
                                    }
                                    z11 = false;
                                    if (!z10) {
                                    }
                                    z12 = false;
                                    if (this.aq[0] != 2) {
                                    }
                                    c = 1;
                                    c2 = false;
                                    if (c == c2) {
                                    }
                                    z13 = !this.Q.h();
                                    boolean[] zArr2 = this.T;
                                    z14 = zArr2[0];
                                    boolean z19 = zArr2[c];
                                    rd rdVar14 = null;
                                    if (this.p != 2) {
                                    }
                                    rdVar = b5;
                                    rdVar2 = b4;
                                    rdVar3 = b2;
                                    rdVar4 = b;
                                    rdVar5 = b3;
                                    z15 = z3;
                                    if (!z) {
                                    }
                                    i18 = i17;
                                    if (riVar4.q == 2) {
                                    }
                                    rdVar10 = rdVar8;
                                    rdVar11 = rdVar7;
                                    if (z10) {
                                    }
                                    if (this.Q.h()) {
                                    }
                                    z4 = false;
                                    riVar3 = this;
                                    riVar3.b = z4;
                                    riVar3.m = z4;
                                } else if (i29 == 0 && this.y > 0) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                    i8 = i28;
                                    i10 = i26;
                                    i11 = i27;
                                    i12 = i7;
                                    i9 = 1;
                                    i25 = 1;
                                    z10 = true;
                                    int[] iArr52 = this.u;
                                    iArr52[0] = i10;
                                    iArr52[1] = i8;
                                    if (!z10) {
                                        if (i25 != 0) {
                                            i13 = -1;
                                        } else {
                                            i13 = -1;
                                        }
                                        z11 = true;
                                        if (!z10 && (i9 == 1 || i9 == i13)) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (this.aq[0] != 2 && (this instanceof rj)) {
                                            c = 1;
                                            c2 = true;
                                        } else {
                                            c = 1;
                                            c2 = false;
                                        }
                                        if (c == c2) {
                                            i14 = 0;
                                        } else {
                                            i14 = i11;
                                        }
                                        z13 = !this.Q.h();
                                        boolean[] zArr22 = this.T;
                                        z14 = zArr22[0];
                                        boolean z192 = zArr22[c];
                                        rd rdVar142 = null;
                                        if (this.p != 2 && !this.b) {
                                            if (z && (rzVar = this.h) != null) {
                                                ruVar = rzVar.h;
                                                if (ruVar.i && rzVar.i.i) {
                                                    qzVar.f(b, ruVar.f);
                                                    qzVar.f(b2, this.h.i.f);
                                                    if (this.U != null) {
                                                        if (z3) {
                                                            if (this.j[0] && !H()) {
                                                                qzVar.g(qzVar.b(this.U.L), b2, 0, 8);
                                                            }
                                                            rdVar = b5;
                                                            rdVar2 = b4;
                                                            rdVar3 = b2;
                                                            rdVar4 = b;
                                                            rdVar5 = b3;
                                                            z15 = true;
                                                        } else {
                                                            rdVar = b5;
                                                            rdVar2 = b4;
                                                            rdVar3 = b2;
                                                            rdVar4 = b;
                                                            rdVar5 = b3;
                                                            z15 = false;
                                                        }
                                                        if (!z) {
                                                            riVar4 = this;
                                                            sa saVar2 = riVar4.i;
                                                            if (saVar2 != null) {
                                                                ru ruVar3 = saVar2.h;
                                                                if (ruVar3.i && saVar2.i.i) {
                                                                    qzVar2 = qzVar;
                                                                    rdVar7 = rdVar5;
                                                                    qzVar2.f(rdVar7, ruVar3.f);
                                                                    rdVar8 = rdVar2;
                                                                    qzVar2.f(rdVar8, riVar4.i.i.f);
                                                                    rdVar6 = rdVar;
                                                                    qzVar2.f(rdVar6, riVar4.i.a.f);
                                                                    ri riVar10 = riVar4.U;
                                                                    if (riVar10 != null && !z6 && z5) {
                                                                        i17 = 1;
                                                                        if (riVar4.j[1]) {
                                                                            i15 = 8;
                                                                            i16 = 0;
                                                                            qzVar2.g(qzVar2.b(riVar10.M), rdVar8, 0, 8);
                                                                        } else {
                                                                            i15 = 8;
                                                                            i16 = 0;
                                                                        }
                                                                    } else {
                                                                        i15 = 8;
                                                                        i16 = 0;
                                                                        i17 = 1;
                                                                    }
                                                                    i18 = i16;
                                                                    if (riVar4.q == 2 || i18 == 0 || riVar4.m) {
                                                                        rdVar10 = rdVar8;
                                                                        rdVar11 = rdVar7;
                                                                    } else {
                                                                        if (riVar4.aq[i17] != 2 && (riVar4 instanceof rj)) {
                                                                            i19 = i17;
                                                                        } else {
                                                                            i19 = i16;
                                                                        }
                                                                        if (i17 == i19) {
                                                                            i12 = i16;
                                                                        }
                                                                        riVar5 = riVar4.U;
                                                                        if (riVar5 == null) {
                                                                            rdVar9 = qzVar2.b(riVar5.M);
                                                                        } else {
                                                                            rdVar9 = null;
                                                                        }
                                                                        riVar6 = riVar4.U;
                                                                        if (riVar6 != null) {
                                                                            rdVar142 = qzVar2.b(riVar6.K);
                                                                        }
                                                                        i20 = riVar4.ab;
                                                                        if (i20 <= 0 || riVar4.ah == i15) {
                                                                            rhVar = riVar4.N;
                                                                            if (rhVar.e == null) {
                                                                                qzVar2.m(rdVar6, rdVar7, i20, i15);
                                                                                qzVar2.m(rdVar6, qzVar2.b(riVar4.N.e), riVar4.N.b(), i15);
                                                                                if (z5) {
                                                                                    qzVar2.g(rdVar9, qzVar2.b(riVar4.M), i16, 5);
                                                                                }
                                                                                z16 = i16;
                                                                                boolean z20 = riVar4.j[i17];
                                                                                iArr = riVar4.aq;
                                                                                int i30 = iArr[i17];
                                                                                rh rhVar6 = riVar4.K;
                                                                                rh rhVar7 = riVar4.M;
                                                                                int i31 = riVar4.aa;
                                                                                int i32 = riVar4.ad;
                                                                                int i33 = riVar4.D[i17];
                                                                                float f2 = riVar4.af;
                                                                                if (iArr[i16] != 3) {
                                                                                    i21 = i17;
                                                                                } else {
                                                                                    i21 = i16;
                                                                                }
                                                                                rdVar10 = rdVar8;
                                                                                rdVar11 = rdVar7;
                                                                                c(qzVar, false, z5, z15, z20, rdVar142, rdVar9, i30, i19, rhVar6, rhVar7, i31, i12, i32, i33, f2, z12, i21, z6, z7, z192, i8, i10, riVar4.y, riVar4.z, riVar4.A, z16);
                                                                            } else if (riVar4.ah == i15) {
                                                                                qzVar2.m(rdVar6, rdVar7, rhVar.b(), i15);
                                                                            } else {
                                                                                qzVar2.m(rdVar6, rdVar7, i20, i15);
                                                                            }
                                                                        }
                                                                        z16 = z13;
                                                                        boolean z202 = riVar4.j[i17];
                                                                        iArr = riVar4.aq;
                                                                        int i302 = iArr[i17];
                                                                        rh rhVar62 = riVar4.K;
                                                                        rh rhVar72 = riVar4.M;
                                                                        int i312 = riVar4.aa;
                                                                        int i322 = riVar4.ad;
                                                                        int i332 = riVar4.D[i17];
                                                                        float f22 = riVar4.af;
                                                                        if (iArr[i16] != 3) {
                                                                        }
                                                                        rdVar10 = rdVar8;
                                                                        rdVar11 = rdVar7;
                                                                        c(qzVar, false, z5, z15, z202, rdVar142, rdVar9, i302, i19, rhVar62, rhVar72, i312, i12, i322, i332, f22, z12, i21, z6, z7, z192, i8, i10, riVar4.y, riVar4.z, riVar4.A, z16);
                                                                    }
                                                                    if (z10) {
                                                                        if (this.B == 1) {
                                                                            qzVar.n(rdVar10, rdVar11, rdVar3, rdVar4, this.C);
                                                                        } else {
                                                                            qzVar.n(rdVar3, rdVar4, rdVar10, rdVar11, this.C);
                                                                        }
                                                                    }
                                                                    if (this.Q.h()) {
                                                                        ri riVar11 = this.Q.e.d;
                                                                        int b6 = this.Q.b();
                                                                        rd b7 = qzVar.b(K(2));
                                                                        rd b8 = qzVar.b(K(3));
                                                                        rd b9 = qzVar.b(K(4));
                                                                        rd b10 = qzVar.b(K(5));
                                                                        rd b11 = qzVar.b(riVar11.K(2));
                                                                        rd b12 = qzVar.b(riVar11.K(3));
                                                                        rd b13 = qzVar.b(riVar11.K(4));
                                                                        rd b14 = qzVar.b(riVar11.K(5));
                                                                        qy a = qzVar.a();
                                                                        double d = b6;
                                                                        double radians = (float) Math.toRadians(this.E + 90.0f);
                                                                        a.j(b8, b10, b12, b14, (float) (Math.sin(radians) * d));
                                                                        qzVar.e(a);
                                                                        qy a2 = qzVar.a();
                                                                        a2.j(b7, b9, b11, b13, (float) (Math.cos(radians) * d));
                                                                        qzVar.e(a2);
                                                                    }
                                                                    z4 = false;
                                                                    riVar3 = this;
                                                                    riVar3.b = z4;
                                                                    riVar3.m = z4;
                                                                }
                                                            }
                                                            qzVar2 = qzVar;
                                                            rdVar6 = rdVar;
                                                            rdVar7 = rdVar5;
                                                            rdVar8 = rdVar2;
                                                            i15 = 8;
                                                            i16 = 0;
                                                            i17 = 1;
                                                        } else {
                                                            i15 = 8;
                                                            i16 = 0;
                                                            i17 = 1;
                                                            riVar4 = this;
                                                            qzVar2 = qzVar;
                                                            rdVar6 = rdVar;
                                                            rdVar7 = rdVar5;
                                                            rdVar8 = rdVar2;
                                                        }
                                                        i18 = i17;
                                                        if (riVar4.q == 2) {
                                                            if (riVar4.aq[i17] != 2) {
                                                            }
                                                            i19 = i16;
                                                            if (i17 == i19) {
                                                            }
                                                            riVar5 = riVar4.U;
                                                            if (riVar5 == null) {
                                                            }
                                                            riVar6 = riVar4.U;
                                                            if (riVar6 != null) {
                                                            }
                                                            i20 = riVar4.ab;
                                                            if (i20 <= 0) {
                                                            }
                                                            rhVar = riVar4.N;
                                                            if (rhVar.e == null) {
                                                            }
                                                        }
                                                        rdVar10 = rdVar8;
                                                        rdVar11 = rdVar7;
                                                        if (z10) {
                                                        }
                                                        if (this.Q.h()) {
                                                        }
                                                        z4 = false;
                                                        riVar3 = this;
                                                        riVar3.b = z4;
                                                        riVar3.m = z4;
                                                    }
                                                }
                                            }
                                            riVar7 = this.U;
                                            if (riVar7 == null) {
                                                rdVar12 = qzVar.b(riVar7.L);
                                            } else {
                                                rdVar12 = null;
                                            }
                                            riVar8 = this.U;
                                            if (riVar8 == null) {
                                                rdVar13 = qzVar.b(riVar8.J);
                                            } else {
                                                rdVar13 = null;
                                            }
                                            boolean z21 = this.j[0];
                                            iArr2 = this.aq;
                                            int i34 = iArr2[0];
                                            rh rhVar8 = this.J;
                                            rh rhVar9 = this.L;
                                            int i35 = this.Z;
                                            int i36 = this.ac;
                                            int i37 = this.D[0];
                                            float f3 = this.ae;
                                            if (iArr2[1] != 3) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            rdVar = b5;
                                            rdVar2 = b4;
                                            rdVar5 = b3;
                                            rdVar3 = b2;
                                            rdVar4 = b;
                                            c(qzVar, true, z3, z5, z21, rdVar13, rdVar12, i34, c2, rhVar8, rhVar9, i35, i14, i36, i37, f3, z11, z17, z7, z6, z14, i10, i8, this.v, this.w, this.x, z13);
                                            z15 = z3;
                                            if (!z) {
                                            }
                                            i18 = i17;
                                            if (riVar4.q == 2) {
                                            }
                                            rdVar10 = rdVar8;
                                            rdVar11 = rdVar7;
                                            if (z10) {
                                            }
                                            if (this.Q.h()) {
                                            }
                                            z4 = false;
                                            riVar3 = this;
                                            riVar3.b = z4;
                                            riVar3.m = z4;
                                        }
                                        rdVar = b5;
                                        rdVar2 = b4;
                                        rdVar3 = b2;
                                        rdVar4 = b;
                                        rdVar5 = b3;
                                        z15 = z3;
                                        if (!z) {
                                        }
                                        i18 = i17;
                                        if (riVar4.q == 2) {
                                        }
                                        rdVar10 = rdVar8;
                                        rdVar11 = rdVar7;
                                        if (z10) {
                                        }
                                        if (this.Q.h()) {
                                        }
                                        z4 = false;
                                        riVar3 = this;
                                        riVar3.b = z4;
                                        riVar3.m = z4;
                                    }
                                    i13 = -1;
                                    z11 = false;
                                    if (!z10) {
                                    }
                                    z12 = false;
                                    if (this.aq[0] != 2) {
                                    }
                                    c = 1;
                                    c2 = false;
                                    if (c == c2) {
                                    }
                                    z13 = !this.Q.h();
                                    boolean[] zArr222 = this.T;
                                    z14 = zArr222[0];
                                    boolean z1922 = zArr222[c];
                                    rd rdVar1422 = null;
                                    if (this.p != 2) {
                                        if (z) {
                                            ruVar = rzVar.h;
                                            if (ruVar.i) {
                                                qzVar.f(b, ruVar.f);
                                                qzVar.f(b2, this.h.i.f);
                                                if (this.U != null) {
                                                }
                                            }
                                        }
                                        riVar7 = this.U;
                                        if (riVar7 == null) {
                                        }
                                        riVar8 = this.U;
                                        if (riVar8 == null) {
                                        }
                                        boolean z212 = this.j[0];
                                        iArr2 = this.aq;
                                        int i342 = iArr2[0];
                                        rh rhVar82 = this.J;
                                        rh rhVar92 = this.L;
                                        int i352 = this.Z;
                                        int i362 = this.ac;
                                        int i372 = this.D[0];
                                        float f32 = this.ae;
                                        if (iArr2[1] != 3) {
                                        }
                                        rdVar = b5;
                                        rdVar2 = b4;
                                        rdVar5 = b3;
                                        rdVar3 = b2;
                                        rdVar4 = b;
                                        c(qzVar, true, z3, z5, z212, rdVar13, rdVar12, i342, c2, rhVar82, rhVar92, i352, i14, i362, i372, f32, z11, z17, z7, z6, z14, i10, i8, this.v, this.w, this.x, z13);
                                        z15 = z3;
                                        if (!z) {
                                        }
                                        i18 = i17;
                                        if (riVar4.q == 2) {
                                        }
                                        rdVar10 = rdVar8;
                                        rdVar11 = rdVar7;
                                        if (z10) {
                                        }
                                        if (this.Q.h()) {
                                        }
                                        z4 = false;
                                        riVar3 = this;
                                        riVar3.b = z4;
                                        riVar3.m = z4;
                                    }
                                    rdVar = b5;
                                    rdVar2 = b4;
                                    rdVar3 = b2;
                                    rdVar4 = b;
                                    rdVar5 = b3;
                                    z15 = z3;
                                    if (!z) {
                                    }
                                    i18 = i17;
                                    if (riVar4.q == 2) {
                                    }
                                    rdVar10 = rdVar8;
                                    rdVar11 = rdVar7;
                                    if (z10) {
                                    }
                                    if (this.Q.h()) {
                                    }
                                    z4 = false;
                                    riVar3 = this;
                                    riVar3.b = z4;
                                    riVar3.m = z4;
                                }
                            }
                            i25 = i9;
                            i8 = i28;
                            i10 = i26;
                            i11 = i27;
                            i12 = i7;
                            z10 = true;
                            int[] iArr522 = this.u;
                            iArr522[0] = i10;
                            iArr522[1] = i8;
                            if (!z10) {
                            }
                            z11 = false;
                            if (!z10) {
                            }
                            z12 = false;
                            if (this.aq[0] != 2) {
                            }
                            c = 1;
                            c2 = false;
                            if (c == c2) {
                            }
                            z13 = !this.Q.h();
                            boolean[] zArr2222 = this.T;
                            z14 = zArr2222[0];
                            boolean z19222 = zArr2222[c];
                            rd rdVar14222 = null;
                            if (this.p != 2) {
                            }
                            rdVar = b5;
                            rdVar2 = b4;
                            rdVar3 = b2;
                            rdVar4 = b;
                            rdVar5 = b3;
                            z15 = z3;
                            if (!z) {
                            }
                            i18 = i17;
                            if (riVar4.q == 2) {
                            }
                            rdVar10 = rdVar8;
                            rdVar11 = rdVar7;
                            if (z10) {
                            }
                            if (this.Q.h()) {
                            }
                            z4 = false;
                            riVar3 = this;
                            riVar3.b = z4;
                            riVar3.m = z4;
                        }
                        i22 = 3;
                    } else {
                        i22 = i26;
                    }
                    if (i5 == 3 && i22 == 3) {
                        this.B = 0;
                        int i38 = (int) (f * i3);
                        i8 = i28;
                        if (i6 != 3) {
                            i12 = i7;
                            i25 = 0;
                            z10 = false;
                            i10 = 4;
                        } else {
                            i10 = i26;
                            i12 = i7;
                            i25 = 0;
                            z10 = true;
                        }
                        i11 = i38;
                        i9 = 0;
                    } else if (i6 == 3 && i28 == 3) {
                        this.B = 1;
                        if (i25 == -1) {
                            f = 1.0f / f;
                            this.C = f;
                        }
                        int i39 = (int) (f * i);
                        if (i5 != 3) {
                            i12 = i39;
                            i10 = i26;
                            i11 = i27;
                            i9 = 1;
                            i25 = 1;
                            z10 = false;
                            i8 = 4;
                        } else {
                            i8 = i28;
                            i12 = i39;
                            i10 = i26;
                            i11 = i27;
                            i9 = 1;
                            i25 = 1;
                            z10 = true;
                        }
                    } else {
                        i8 = i28;
                        i9 = i25;
                        i10 = i26;
                        i11 = i27;
                        i12 = i7;
                        z10 = true;
                    }
                    int[] iArr5222 = this.u;
                    iArr5222[0] = i10;
                    iArr5222[1] = i8;
                    if (!z10) {
                    }
                    z11 = false;
                    if (!z10) {
                    }
                    z12 = false;
                    if (this.aq[0] != 2) {
                    }
                    c = 1;
                    c2 = false;
                    if (c == c2) {
                    }
                    z13 = !this.Q.h();
                    boolean[] zArr22222 = this.T;
                    z14 = zArr22222[0];
                    boolean z192222 = zArr22222[c];
                    rd rdVar142222 = null;
                    if (this.p != 2) {
                    }
                    rdVar = b5;
                    rdVar2 = b4;
                    rdVar3 = b2;
                    rdVar4 = b;
                    rdVar5 = b3;
                    z15 = z3;
                    if (!z) {
                    }
                    i18 = i17;
                    if (riVar4.q == 2) {
                    }
                    rdVar10 = rdVar8;
                    rdVar11 = rdVar7;
                    if (z10) {
                    }
                    if (this.Q.h()) {
                    }
                    z4 = false;
                    riVar3 = this;
                    riVar3.b = z4;
                    riVar3.m = z4;
                }
            } else {
                i7 = i4;
            }
            i8 = i28;
            i9 = i25;
            i10 = i26;
            i11 = i27;
            i12 = i7;
            z10 = false;
            int[] iArr52222 = this.u;
            iArr52222[0] = i10;
            iArr52222[1] = i8;
            if (!z10) {
            }
            z11 = false;
            if (!z10) {
            }
            z12 = false;
            if (this.aq[0] != 2) {
            }
            c = 1;
            c2 = false;
            if (c == c2) {
            }
            z13 = !this.Q.h();
            boolean[] zArr222222 = this.T;
            z14 = zArr222222[0];
            boolean z1922222 = zArr222222[c];
            rd rdVar1422222 = null;
            if (this.p != 2) {
            }
            rdVar = b5;
            rdVar2 = b4;
            rdVar3 = b2;
            rdVar4 = b;
            rdVar5 = b3;
            z15 = z3;
            if (!z) {
            }
            i18 = i17;
            if (riVar4.q == 2) {
            }
            rdVar10 = rdVar8;
            rdVar11 = rdVar7;
            if (z10) {
            }
            if (this.Q.h()) {
            }
            z4 = false;
            riVar3 = this;
            riVar3.b = z4;
            riVar3.m = z4;
        }
        z2 = false;
        z3 = false;
        if (this.ah == 8) {
        }
        if (!this.b) {
        }
        if (this.m) {
        }
        if (this.b) {
        }
        if (z) {
            ruVar2 = rzVar2.h;
            if (ruVar2.i) {
                qzVar.f(b, ruVar2.f);
                qzVar.f(b2, this.h.i.f);
                qzVar.f(b3, this.i.h.f);
                qzVar.f(b4, this.i.i.f);
                qzVar.f(b5, this.i.a.f);
                if (this.U != null) {
                }
                z4 = false;
                riVar3 = this;
                riVar3.b = z4;
                riVar3.m = z4;
            }
        }
        if (this.U == null) {
        }
        i = this.V;
        i2 = this.ac;
        if (i >= i2) {
        }
        i3 = this.W;
        i4 = this.ad;
        if (i3 >= i4) {
        }
        int[] iArr42 = this.aq;
        i5 = iArr42[0];
        if (i5 == 3) {
        }
        i6 = iArr42[1];
        if (i6 == 3) {
        }
        int i252 = this.Y;
        this.B = i252;
        f = this.X;
        this.C = f;
        int i262 = this.s;
        int i272 = i2;
        int i282 = this.t;
        if (f <= 0.0f) {
        }
        i8 = i282;
        i9 = i252;
        i10 = i262;
        i11 = i272;
        i12 = i7;
        z10 = false;
        int[] iArr522222 = this.u;
        iArr522222[0] = i10;
        iArr522222[1] = i8;
        if (!z10) {
        }
        z11 = false;
        if (!z10) {
        }
        z12 = false;
        if (this.aq[0] != 2) {
        }
        c = 1;
        c2 = false;
        if (c == c2) {
        }
        z13 = !this.Q.h();
        boolean[] zArr2222222 = this.T;
        z14 = zArr2222222[0];
        boolean z19222222 = zArr2222222[c];
        rd rdVar14222222 = null;
        if (this.p != 2) {
        }
        rdVar = b5;
        rdVar2 = b4;
        rdVar3 = b2;
        rdVar4 = b;
        rdVar5 = b3;
        z15 = z3;
        if (!z) {
        }
        i18 = i17;
        if (riVar4.q == 2) {
        }
        rdVar10 = rdVar8;
        rdVar11 = rdVar7;
        if (z10) {
        }
        if (this.Q.h()) {
        }
        z4 = false;
        riVar3 = this;
        riVar3.b = z4;
        riVar3.m = z4;
    }

    public boolean d() {
        if (this.ah != 8) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.b) {
            return true;
        }
        if (this.J.c && this.L.c) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.m) {
            return true;
        }
        if (this.K.c && this.M.c) {
            return true;
        }
        return false;
    }

    public final int g() {
        return l() + this.W;
    }

    public final int h() {
        if (this.ah == 8) {
            return 0;
        }
        return this.W;
    }

    public final int i() {
        return k() + this.V;
    }

    public final int j() {
        if (this.ah == 8) {
            return 0;
        }
        return this.V;
    }

    public final int k() {
        ri riVar = this.U;
        if (riVar != null) {
            return ((rj) riVar).ar + this.Z;
        }
        return this.Z;
    }

    public final int l() {
        ri riVar = this.U;
        if (riVar != null) {
            return ((rj) riVar).as + this.aa;
        }
        return this.aa;
    }

    public final ri m(int i) {
        rh rhVar;
        rh rhVar2;
        if (i == 0) {
            rh rhVar3 = this.L;
            rhVar2 = rhVar3.e;
            if (rhVar2 == null || rhVar2.e != rhVar3) {
                return null;
            }
        } else if (i != 1 || (rhVar2 = (rhVar = this.M).e) == null || rhVar2.e != rhVar) {
            return null;
        }
        return rhVar2.d;
    }

    public final ri n(int i) {
        rh rhVar;
        rh rhVar2;
        if (i == 0) {
            rh rhVar3 = this.J;
            rhVar2 = rhVar3.e;
            if (rhVar2 == null || rhVar2.e != rhVar3) {
                return null;
            }
        } else if (i != 1 || (rhVar2 = (rhVar = this.K).e) == null || rhVar2.e != rhVar) {
            return null;
        }
        return rhVar2.d;
    }

    public final sc o(int i) {
        if (i == 0) {
            return this.h;
        }
        if (i == 1) {
            return this.i;
        }
        return null;
    }

    public final void p(rj rjVar, qz qzVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (hashSet.contains(this)) {
                rn.a(rjVar, qzVar, this);
                hashSet.remove(this);
                b(qzVar, rjVar.W(64));
            } else {
                return;
            }
        }
        if (i == 0) {
            HashSet hashSet2 = this.J.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((rh) it.next()).d.p(rjVar, qzVar, hashSet, 0, true);
                }
            }
            HashSet hashSet3 = this.L.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((rh) it2.next()).d.p(rjVar, qzVar, hashSet, 0, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.K.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((rh) it3.next()).d.p(rjVar, qzVar, hashSet, 1, true);
            }
        }
        HashSet hashSet5 = this.M.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((rh) it4.next()).d.p(rjVar, qzVar, hashSet, 1, true);
            }
        }
        HashSet hashSet6 = this.N.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((rh) it5.next()).d.p(rjVar, qzVar, hashSet, 1, true);
            }
        }
    }

    public final void q(qz qzVar) {
        qzVar.b(this.J);
        qzVar.b(this.K);
        qzVar.b(this.L);
        qzVar.b(this.M);
        if (this.ab > 0) {
            qzVar.b(this.N);
        }
    }

    public final void r() {
        if (this.h == null) {
            this.h = new rz(this);
        }
        if (this.i == null) {
            this.i = new sa(this);
        }
    }

    public void s() {
        this.J.d();
        this.K.d();
        this.L.d();
        this.M.d();
        this.N.d();
        this.O.d();
        this.P.d();
        this.Q.d();
        this.U = null;
        this.E = Float.NaN;
        this.V = 0;
        this.W = 0;
        this.X = 0.0f;
        this.Y = -1;
        this.Z = 0;
        this.aa = 0;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0.5f;
        this.af = 0.5f;
        int[] iArr = this.aq;
        iArr[0] = 1;
        iArr[1] = 1;
        this.ag = null;
        this.ah = 0;
        this.aj = 0;
        this.ak = 0;
        float[] fArr = this.al;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.p = -1;
        this.q = -1;
        int[] iArr2 = this.D;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.s = 0;
        this.t = 0;
        this.x = 1.0f;
        this.A = 1.0f;
        this.w = Integer.MAX_VALUE;
        this.z = Integer.MAX_VALUE;
        this.v = 0;
        this.y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.j;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.a = true;
        int[] iArr3 = this.u;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.k = -1;
        this.l = -1;
    }

    public final void t() {
        this.b = false;
        this.m = false;
        this.n = false;
        this.o = false;
        int size = this.S.size();
        for (int i = 0; i < size; i++) {
            rh rhVar = (rh) this.S.get(i);
            rhVar.c = false;
            rhVar.b = 0;
        }
    }

    public String toString() {
        String str = "";
        StringBuilder sb = new StringBuilder("");
        if (this.ai != null) {
            str = "id: " + this.ai + " ";
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.Z);
        sb.append(", ");
        sb.append(this.aa);
        sb.append(") - (");
        sb.append(this.V);
        sb.append(" x ");
        sb.append(this.W);
        sb.append(")");
        return sb.toString();
    }

    public final void u(int i) {
        boolean z;
        this.ab = i;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
    }

    public final void v(int i, int i2) {
        if (this.b) {
            return;
        }
        this.J.e(i);
        this.L.e(i2);
        this.Z = i;
        this.V = i2 - i;
        this.b = true;
    }

    public final void w(int i, int i2) {
        if (this.m) {
            return;
        }
        this.K.e(i);
        this.M.e(i2);
        this.aa = i;
        this.W = i2 - i;
        if (this.F) {
            this.N.e(i + this.ab);
        }
        this.m = true;
    }

    public final void x(int i) {
        this.W = i;
        int i2 = this.ad;
        if (i < i2) {
            this.W = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void y(int i, boolean z) {
        this.T[i] = z;
    }

    public final void z(int i, int i2) {
        this.H = i;
        this.I = i2;
        this.a = false;
    }
}
