package p0;

import java.util.ArrayList;
import p0.d;
/* loaded from: classes.dex */
public class e {

    /* renamed from: v0  reason: collision with root package name */
    public static float f12422v0 = 0.5f;
    d I;
    public d[] J;
    protected ArrayList<d> K;
    private boolean[] L;
    public b[] M;
    public e N;
    int O;
    int P;
    public float Q;
    protected int R;
    protected int S;
    protected int T;
    int U;
    int V;
    protected int W;
    protected int X;
    int Y;
    protected int Z;

    /* renamed from: a0  reason: collision with root package name */
    protected int f12424a0;

    /* renamed from: b0  reason: collision with root package name */
    float f12426b0;

    /* renamed from: c  reason: collision with root package name */
    public q0.c f12427c;

    /* renamed from: c0  reason: collision with root package name */
    float f12428c0;

    /* renamed from: d  reason: collision with root package name */
    public q0.c f12429d;

    /* renamed from: d0  reason: collision with root package name */
    private Object f12430d0;

    /* renamed from: e0  reason: collision with root package name */
    private int f12432e0;

    /* renamed from: f0  reason: collision with root package name */
    private int f12434f0;

    /* renamed from: g0  reason: collision with root package name */
    private String f12436g0;

    /* renamed from: h0  reason: collision with root package name */
    private String f12438h0;

    /* renamed from: i0  reason: collision with root package name */
    boolean f12440i0;

    /* renamed from: j0  reason: collision with root package name */
    boolean f12442j0;

    /* renamed from: k0  reason: collision with root package name */
    boolean f12444k0;

    /* renamed from: l0  reason: collision with root package name */
    boolean f12446l0;

    /* renamed from: m0  reason: collision with root package name */
    int f12448m0;

    /* renamed from: n0  reason: collision with root package name */
    int f12450n0;

    /* renamed from: o0  reason: collision with root package name */
    boolean f12452o0;

    /* renamed from: p0  reason: collision with root package name */
    boolean f12454p0;

    /* renamed from: q0  reason: collision with root package name */
    public float[] f12456q0;

    /* renamed from: r0  reason: collision with root package name */
    protected e[] f12458r0;

    /* renamed from: s0  reason: collision with root package name */
    protected e[] f12460s0;

    /* renamed from: t0  reason: collision with root package name */
    e f12462t0;

    /* renamed from: u0  reason: collision with root package name */
    e f12464u0;

    /* renamed from: z  reason: collision with root package name */
    private boolean f12469z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f12423a = false;

    /* renamed from: b  reason: collision with root package name */
    public q0.m[] f12425b = new q0.m[2];

    /* renamed from: e  reason: collision with root package name */
    public q0.j f12431e = new q0.j(this);

    /* renamed from: f  reason: collision with root package name */
    public q0.l f12433f = new q0.l(this);

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f12435g = {true, true};

    /* renamed from: h  reason: collision with root package name */
    public int[] f12437h = {0, 0, 0, 0};

    /* renamed from: i  reason: collision with root package name */
    boolean f12439i = false;

    /* renamed from: j  reason: collision with root package name */
    public int f12441j = -1;

    /* renamed from: k  reason: collision with root package name */
    public int f12443k = -1;

    /* renamed from: l  reason: collision with root package name */
    public int f12445l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f12447m = 0;

    /* renamed from: n  reason: collision with root package name */
    public int[] f12449n = new int[2];

    /* renamed from: o  reason: collision with root package name */
    public int f12451o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f12453p = 0;

    /* renamed from: q  reason: collision with root package name */
    public float f12455q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    public int f12457r = 0;

    /* renamed from: s  reason: collision with root package name */
    public int f12459s = 0;

    /* renamed from: t  reason: collision with root package name */
    public float f12461t = 1.0f;

    /* renamed from: u  reason: collision with root package name */
    int f12463u = -1;

    /* renamed from: v  reason: collision with root package name */
    float f12465v = 1.0f;

    /* renamed from: w  reason: collision with root package name */
    private int[] f12466w = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: x  reason: collision with root package name */
    private float f12467x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private boolean f12468y = false;
    private boolean A = false;
    public d B = new d(this, d.b.LEFT);
    public d C = new d(this, d.b.TOP);
    public d D = new d(this, d.b.RIGHT);
    public d E = new d(this, d.b.BOTTOM);
    d F = new d(this, d.b.BASELINE);
    d G = new d(this, d.b.CENTER_X);
    d H = new d(this, d.b.CENTER_Y);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12470a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f12471b;

        static {
            int[] iArr = new int[b.values().length];
            f12471b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12471b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12471b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12471b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f12470a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12470a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12470a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12470a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12470a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12470a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12470a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12470a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12470a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.I = dVar;
        this.J = new d[]{this.B, this.D, this.C, this.E, this.F, dVar};
        this.K = new ArrayList<>();
        this.L = new boolean[2];
        b bVar = b.FIXED;
        this.M = new b[]{bVar, bVar};
        this.N = null;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        float f10 = f12422v0;
        this.f12426b0 = f10;
        this.f12428c0 = f10;
        this.f12432e0 = 0;
        this.f12434f0 = 0;
        this.f12436g0 = null;
        this.f12438h0 = null;
        this.f12444k0 = false;
        this.f12446l0 = false;
        this.f12448m0 = 0;
        this.f12450n0 = 0;
        this.f12456q0 = new float[]{-1.0f, -1.0f};
        this.f12458r0 = new e[]{null, null};
        this.f12460s0 = new e[]{null, null};
        this.f12462t0 = null;
        this.f12464u0 = null;
        d();
    }

    private boolean U(int i10) {
        d dVar;
        d dVar2;
        int i11 = i10 * 2;
        d[] dVarArr = this.J;
        d dVar3 = dVarArr[i11];
        d dVar4 = dVar3.f12417d;
        return (dVar4 == null || dVar4.f12417d == dVar3 || (dVar2 = (dVar = dVarArr[i11 + 1]).f12417d) == null || dVar2.f12417d != dVar) ? false : true;
    }

    private void d() {
        this.K.add(this.B);
        this.K.add(this.C);
        this.K.add(this.D);
        this.K.add(this.E);
        this.K.add(this.G);
        this.K.add(this.H);
        this.K.add(this.I);
        this.K.add(this.F);
    }

    /* JADX WARN: Code restructure failed: missing block: B:293:0x0433, code lost:
        if (r1[r22] == r4) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0313 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0403 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(o0.d dVar, boolean z9, boolean z10, boolean z11, boolean z12, o0.i iVar, o0.i iVar2, b bVar, boolean z13, d dVar2, d dVar3, int i10, int i11, int i12, int i13, float f10, boolean z14, boolean z15, boolean z16, boolean z17, int i14, int i15, int i16, int i17, float f11, boolean z18) {
        int i18;
        boolean z19;
        int i19;
        o0.i iVar3;
        int i20;
        int i21;
        int i22;
        o0.i iVar4;
        o0.i iVar5;
        o0.i iVar6;
        int i23;
        int i24;
        boolean z20;
        boolean z21;
        o0.i q10;
        e eVar;
        d.b bVar2;
        o0.i iVar7;
        o0.i iVar8;
        o0.i iVar9;
        o0.i iVar10;
        int i25;
        int i26;
        char c10;
        int i27;
        d dVar4;
        int i28;
        boolean z22;
        int i29;
        boolean z23;
        boolean z24;
        int i30;
        boolean z25;
        boolean z26;
        o0.i iVar11;
        e eVar2;
        e eVar3;
        o0.i iVar12;
        int i31;
        int i32;
        e eVar4;
        o0.i iVar13;
        e eVar5;
        o0.i iVar14;
        int i33;
        int i34;
        boolean z27;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z28;
        int i39;
        int i40;
        int i41;
        int i42;
        boolean z29;
        o0.i iVar15;
        int i43;
        o0.i q11 = dVar.q(dVar2);
        o0.i q12 = dVar.q(dVar3);
        o0.i q13 = dVar.q(dVar2.g());
        o0.i q14 = dVar.q(dVar3.g());
        o0.d.w();
        boolean j10 = dVar2.j();
        boolean j11 = dVar3.j();
        boolean j12 = this.I.j();
        int i44 = j11 ? (j10 ? 1 : 0) + 1 : j10 ? 1 : 0;
        if (j12) {
            i44++;
        }
        int i45 = z14 ? 3 : i14;
        int i46 = a.f12471b[bVar.ordinal()];
        if (i46 == 1 || i46 == 2 || i46 == 3 || i46 != 4) {
            i18 = i45;
        } else {
            i18 = i45;
            if (i18 != 4) {
                z19 = true;
                if (this.f12434f0 != 8) {
                    i19 = 0;
                    z19 = false;
                } else {
                    i19 = i11;
                }
                if (z18) {
                    if (!j10 && !j11 && !j12) {
                        dVar.f(q11, i10);
                    } else if (j10 && !j11) {
                        iVar3 = q14;
                        i20 = 8;
                        dVar.e(q11, q13, dVar2.c(), 8);
                        if (!z19) {
                            if (z13) {
                                dVar.e(q12, q11, 0, 3);
                                if (i12 > 0) {
                                    dVar.h(q12, q11, i12, 8);
                                }
                                if (i13 < Integer.MAX_VALUE) {
                                    dVar.j(q12, q11, i13, 8);
                                }
                            } else {
                                dVar.e(q12, q11, i19, i20);
                            }
                            i24 = i16;
                            i21 = i17;
                            iVar4 = q13;
                            iVar5 = q12;
                        } else if (i44 != 2 && !z14 && (i18 == 1 || i18 == 0)) {
                            int max = Math.max(i16, i19);
                            if (i17 > 0) {
                                max = Math.min(i17, max);
                            }
                            dVar.e(q12, q11, max, 8);
                            z21 = z12;
                            i24 = i16;
                            i21 = i17;
                            iVar4 = q13;
                            iVar5 = q12;
                            iVar6 = iVar3;
                            z20 = false;
                            i23 = i44;
                            if (!z18) {
                            }
                            if (i27 < i26) {
                                return;
                            }
                            return;
                        } else {
                            int i47 = i16 == -2 ? i19 : i16;
                            i21 = i17 == -2 ? i19 : i17;
                            if (i19 > 0 && i18 != 1) {
                                i19 = 0;
                            }
                            if (i47 > 0) {
                                dVar.h(q12, q11, i47, 8);
                                i19 = Math.max(i19, i47);
                            }
                            if (i21 > 0) {
                                if ((z10 && i18 == 1) ? false : true) {
                                    i22 = 8;
                                    dVar.j(q12, q11, i21, 8);
                                } else {
                                    i22 = 8;
                                }
                                i19 = Math.min(i19, i21);
                            } else {
                                i22 = 8;
                            }
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    d.b h10 = dVar2.h();
                                    d.b bVar3 = d.b.TOP;
                                    if (h10 == bVar3 || dVar2.h() == d.b.BOTTOM) {
                                        q10 = dVar.q(this.N.m(bVar3));
                                        eVar = this.N;
                                        bVar2 = d.b.BOTTOM;
                                    } else {
                                        q10 = dVar.q(this.N.m(d.b.LEFT));
                                        eVar = this.N;
                                        bVar2 = d.b.RIGHT;
                                    }
                                    int i48 = i47;
                                    iVar6 = iVar3;
                                    iVar4 = q13;
                                    i23 = i44;
                                    iVar5 = q12;
                                    dVar.d(dVar.r().k(q12, q11, dVar.q(eVar.m(bVar2)), q10, f11));
                                    z21 = z12;
                                    i24 = i48;
                                    z20 = false;
                                } else {
                                    iVar4 = q13;
                                    iVar5 = q12;
                                    int i49 = i47;
                                    iVar6 = iVar3;
                                    i23 = i44;
                                    i24 = i49;
                                    z20 = z19;
                                    z21 = true;
                                }
                                if (!z18) {
                                    iVar7 = iVar2;
                                    iVar8 = iVar5;
                                    iVar9 = q11;
                                    iVar10 = iVar;
                                    i25 = 8;
                                    i26 = 2;
                                    c10 = 1;
                                    i27 = i23;
                                } else if (!z15) {
                                    if ((j10 || j11 || j12) && (!j10 || j11)) {
                                        if (!j10 && j11) {
                                            dVar.e(iVar5, iVar6, -dVar3.c(), 8);
                                            if (z10) {
                                                dVar.h(q11, iVar, 0, 5);
                                            }
                                        } else if (j10 && j11) {
                                            e eVar6 = dVar2.f12417d.f12415b;
                                            e eVar7 = dVar3.f12417d.f12415b;
                                            e G = G();
                                            int i50 = 6;
                                            if (z20) {
                                                if (i18 == 0) {
                                                    if (i21 == 0 && i24 == 0) {
                                                        i41 = 8;
                                                        i42 = 8;
                                                        z29 = false;
                                                        z23 = true;
                                                    } else {
                                                        i41 = 5;
                                                        i42 = 5;
                                                        z29 = true;
                                                        z23 = false;
                                                    }
                                                    if ((eVar6 instanceof p0.a) || (eVar7 instanceof p0.a)) {
                                                        i30 = i41;
                                                        z24 = z29;
                                                        i28 = 6;
                                                        z22 = false;
                                                        i29 = 4;
                                                    } else {
                                                        i30 = i41;
                                                        z24 = z29;
                                                        i28 = 6;
                                                        z22 = false;
                                                        i29 = i42;
                                                    }
                                                } else {
                                                    if (i18 == 1) {
                                                        i28 = 6;
                                                        z22 = true;
                                                        i29 = 4;
                                                        z23 = false;
                                                    } else if (i18 != 3) {
                                                        i28 = 6;
                                                        z22 = false;
                                                        i29 = 4;
                                                        z23 = false;
                                                        z24 = false;
                                                        i30 = 5;
                                                    } else if (this.f12463u == -1) {
                                                        i28 = z16 ? z10 ? 5 : 4 : 8;
                                                        z22 = true;
                                                        i29 = 5;
                                                        z23 = true;
                                                    } else {
                                                        if (z14) {
                                                            if (i15 != 2 && i15 != 1) {
                                                                z28 = false;
                                                                if (z28) {
                                                                    i39 = 8;
                                                                    i40 = 5;
                                                                } else {
                                                                    i39 = 5;
                                                                    i40 = 4;
                                                                }
                                                                i30 = i39;
                                                                i29 = i40;
                                                                i28 = 6;
                                                                z22 = true;
                                                            }
                                                            z28 = true;
                                                            if (z28) {
                                                            }
                                                            i30 = i39;
                                                            i29 = i40;
                                                            i28 = 6;
                                                            z22 = true;
                                                        } else {
                                                            if (i21 > 0) {
                                                                i28 = 6;
                                                                z22 = true;
                                                                i29 = 5;
                                                            } else if (i21 != 0 || i24 != 0) {
                                                                i28 = 6;
                                                                z22 = true;
                                                                i29 = 4;
                                                            } else if (z16) {
                                                                i30 = (eVar6 == G || eVar7 == G) ? 5 : 4;
                                                                i28 = 6;
                                                                z22 = true;
                                                                i29 = 4;
                                                            } else {
                                                                i28 = 6;
                                                                z22 = true;
                                                                i29 = 8;
                                                            }
                                                            z23 = true;
                                                        }
                                                        z23 = true;
                                                        z24 = true;
                                                    }
                                                    z24 = true;
                                                    i30 = 8;
                                                }
                                                if (z22 || iVar4 != iVar6 || eVar6 == G) {
                                                    z25 = z22;
                                                    z26 = true;
                                                } else {
                                                    z25 = false;
                                                    z26 = false;
                                                }
                                                if (z24) {
                                                    iVar11 = iVar5;
                                                    eVar2 = G;
                                                    eVar3 = eVar6;
                                                    iVar12 = q11;
                                                    i31 = i18;
                                                    i32 = 8;
                                                    eVar4 = eVar7;
                                                } else {
                                                    iVar11 = iVar5;
                                                    eVar2 = G;
                                                    i31 = i18;
                                                    eVar4 = eVar7;
                                                    i32 = 8;
                                                    eVar3 = eVar6;
                                                    iVar12 = q11;
                                                    dVar.c(q11, iVar4, dVar2.c(), f10, iVar6, iVar11, dVar3.c(), this.f12434f0 == 8 ? 4 : i28);
                                                }
                                                if (this.f12434f0 != i32) {
                                                    return;
                                                }
                                                if (z25) {
                                                    if (!z10 || iVar4 == iVar6 || z20) {
                                                        eVar5 = eVar3;
                                                    } else {
                                                        eVar5 = eVar3;
                                                        if ((eVar5 instanceof p0.a) || (eVar4 instanceof p0.a)) {
                                                            i38 = 6;
                                                            iVar14 = iVar12;
                                                            dVar.h(iVar14, iVar4, dVar2.c(), i38);
                                                            iVar13 = iVar11;
                                                            dVar.j(iVar13, iVar6, -dVar3.c(), i38);
                                                            i30 = i38;
                                                        }
                                                    }
                                                    i38 = i30;
                                                    iVar14 = iVar12;
                                                    dVar.h(iVar14, iVar4, dVar2.c(), i38);
                                                    iVar13 = iVar11;
                                                    dVar.j(iVar13, iVar6, -dVar3.c(), i38);
                                                    i30 = i38;
                                                } else {
                                                    iVar13 = iVar11;
                                                    eVar5 = eVar3;
                                                    iVar14 = iVar12;
                                                }
                                                if (!z10 || !z17 || (eVar5 instanceof p0.a) || (eVar4 instanceof p0.a)) {
                                                    i33 = i29;
                                                    i34 = i30;
                                                    z27 = z26;
                                                } else {
                                                    z27 = true;
                                                    i33 = 6;
                                                    i34 = 6;
                                                }
                                                if (z27) {
                                                    if (!z23 || (z16 && !z11)) {
                                                        i37 = i33;
                                                    } else {
                                                        if (eVar5 != eVar2 && eVar4 != eVar2) {
                                                            i50 = i33;
                                                        }
                                                        i50 = ((eVar5 instanceof h) || (eVar4 instanceof h)) ? 5 : 5;
                                                        i37 = Math.max(z16 ? 5 : ((eVar5 instanceof p0.a) || (eVar4 instanceof p0.a)) ? 5 : 5, i33);
                                                    }
                                                    if (z10) {
                                                        i37 = Math.min(i34, i37);
                                                        if (z14 && !z16 && (eVar5 == eVar2 || eVar4 == eVar2)) {
                                                            i37 = 4;
                                                        }
                                                    }
                                                    dVar.e(iVar14, iVar4, dVar2.c(), i37);
                                                    dVar.e(iVar13, iVar6, -dVar3.c(), i37);
                                                }
                                                if (z10) {
                                                    i35 = 8;
                                                    int c11 = iVar == iVar4 ? dVar2.c() : 0;
                                                    if (iVar4 != iVar) {
                                                        dVar.h(iVar14, iVar, c11, 5);
                                                    }
                                                } else {
                                                    i35 = 8;
                                                }
                                                if (z10 && z20 && i12 == 0 && i24 == 0) {
                                                    if (z20 && i31 == 3) {
                                                        i36 = 0;
                                                    } else {
                                                        i36 = 0;
                                                        i35 = 5;
                                                    }
                                                    dVar.h(iVar13, iVar14, i36, i35);
                                                }
                                                if (z10 || !z21) {
                                                    return;
                                                }
                                                if (dVar3.f12417d != null) {
                                                    i43 = dVar3.c();
                                                    iVar15 = iVar2;
                                                } else {
                                                    iVar15 = iVar2;
                                                    i43 = 0;
                                                }
                                                if (iVar6 != iVar15) {
                                                    dVar.h(iVar15, iVar13, i43, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            i28 = 6;
                                            z22 = true;
                                            i29 = 4;
                                            z23 = false;
                                            z24 = true;
                                            i30 = 5;
                                            if (z22) {
                                            }
                                            z25 = z22;
                                            z26 = true;
                                            if (z24) {
                                            }
                                            if (this.f12434f0 != i32) {
                                            }
                                        }
                                    }
                                    iVar13 = iVar5;
                                    if (z10) {
                                        return;
                                    }
                                    return;
                                } else {
                                    iVar7 = iVar2;
                                    iVar8 = iVar5;
                                    iVar9 = q11;
                                    iVar10 = iVar;
                                    i27 = i23;
                                    i25 = 8;
                                    i26 = 2;
                                    c10 = 1;
                                }
                                if (i27 < i26 && z10 && z21) {
                                    dVar.h(iVar9, iVar10, 0, i25);
                                    char c12 = (z9 || this.F.f12417d == null) ? (char) 1 : (char) 0;
                                    if (z9 || (dVar4 = this.F.f12417d) == null) {
                                        c10 = c12;
                                    } else {
                                        e eVar8 = dVar4.f12415b;
                                        if (eVar8.Q != 0.0f) {
                                            b[] bVarArr = eVar8.M;
                                            b bVar4 = bVarArr[0];
                                            b bVar5 = b.MATCH_CONSTRAINT;
                                            if (bVar4 == bVar5) {
                                            }
                                        }
                                        c10 = 0;
                                    }
                                    if (c10 != 0) {
                                        dVar.h(iVar7, iVar8, 0, i25);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (z10) {
                                dVar.e(q12, q11, i19, i22);
                            } else {
                                dVar.e(q12, q11, i19, 5);
                                dVar.j(q12, q11, i19, i22);
                            }
                            iVar4 = q13;
                            iVar5 = q12;
                            i24 = i47;
                        }
                        z20 = z19;
                        iVar6 = iVar3;
                        z21 = z12;
                        i23 = i44;
                        if (!z18) {
                        }
                        if (i27 < i26) {
                        }
                    }
                }
                iVar3 = q14;
                i20 = 8;
                if (!z19) {
                }
                z20 = z19;
                iVar6 = iVar3;
                z21 = z12;
                i23 = i44;
                if (!z18) {
                }
                if (i27 < i26) {
                }
            }
        }
        z19 = false;
        if (this.f12434f0 != 8) {
        }
        if (z18) {
        }
        iVar3 = q14;
        i20 = 8;
        if (!z19) {
        }
        z20 = z19;
        iVar6 = iVar3;
        z21 = z12;
        i23 = i44;
        if (!z18) {
        }
        if (i27 < i26) {
        }
    }

    public int A(int i10) {
        if (i10 == 0) {
            return P();
        }
        if (i10 == 1) {
            return v();
        }
        return 0;
    }

    public void A0(b bVar) {
        this.M[1] = bVar;
    }

    public int B() {
        return this.f12466w[1];
    }

    public void B0(int i10, int i11, int i12, float f10) {
        this.f12447m = i10;
        this.f12457r = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f12459s = i12;
        this.f12461t = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f12447m = 2;
    }

    public int C() {
        return this.f12466w[0];
    }

    public void C0(float f10) {
        this.f12456q0[1] = f10;
    }

    public int D() {
        return this.f12424a0;
    }

    public void D0(int i10) {
        this.f12434f0 = i10;
    }

    public int E() {
        return this.Z;
    }

    public void E0(int i10) {
        this.O = i10;
        int i11 = this.Z;
        if (i10 < i11) {
            this.O = i11;
        }
    }

    public e F(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.E).f12417d) != null && dVar2.f12417d == dVar) {
                return dVar2.f12415b;
            }
            return null;
        }
        d dVar3 = this.D;
        d dVar4 = dVar3.f12417d;
        if (dVar4 == null || dVar4.f12417d != dVar3) {
            return null;
        }
        return dVar4.f12415b;
    }

    public void F0(int i10) {
        this.S = i10;
    }

    public e G() {
        return this.N;
    }

    public void G0(int i10) {
        this.T = i10;
    }

    public e H(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.C).f12417d) != null && dVar2.f12417d == dVar) {
                return dVar2.f12415b;
            }
            return null;
        }
        d dVar3 = this.B;
        d dVar4 = dVar3.f12417d;
        if (dVar4 == null || dVar4.f12417d != dVar3) {
            return null;
        }
        return dVar4.f12415b;
    }

    public void H0(boolean z9, boolean z10, boolean z11, boolean z12) {
        if (this.f12463u == -1) {
            if (z11 && !z12) {
                this.f12463u = 0;
            } else if (!z11 && z12) {
                this.f12463u = 1;
                if (this.R == -1) {
                    this.f12465v = 1.0f / this.f12465v;
                }
            }
        }
        if (this.f12463u == 0 && (!this.C.j() || !this.E.j())) {
            this.f12463u = 1;
        } else if (this.f12463u == 1 && (!this.B.j() || !this.D.j())) {
            this.f12463u = 0;
        }
        if (this.f12463u == -1 && (!this.C.j() || !this.E.j() || !this.B.j() || !this.D.j())) {
            if (this.C.j() && this.E.j()) {
                this.f12463u = 0;
            } else if (this.B.j() && this.D.j()) {
                this.f12465v = 1.0f / this.f12465v;
                this.f12463u = 1;
            }
        }
        if (this.f12463u == -1) {
            int i10 = this.f12451o;
            if (i10 > 0 && this.f12457r == 0) {
                this.f12463u = 0;
            } else if (i10 != 0 || this.f12457r <= 0) {
            } else {
                this.f12465v = 1.0f / this.f12465v;
                this.f12463u = 1;
            }
        }
    }

    public int I() {
        return Q() + this.O;
    }

    public void I0(boolean z9, boolean z10) {
        int i10;
        int i11;
        boolean k10 = z9 & this.f12431e.k();
        boolean k11 = z10 & this.f12433f.k();
        q0.j jVar = this.f12431e;
        int i12 = jVar.f12764h.f12737g;
        q0.l lVar = this.f12433f;
        int i13 = lVar.f12764h.f12737g;
        int i14 = jVar.f12765i.f12737g;
        int i15 = lVar.f12765i.f12737g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (k10) {
            this.S = i12;
        }
        if (k11) {
            this.T = i13;
        }
        if (this.f12434f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        if (k10) {
            if (this.M[0] == b.FIXED && i17 < (i11 = this.O)) {
                i17 = i11;
            }
            this.O = i17;
            int i19 = this.Z;
            if (i17 < i19) {
                this.O = i19;
            }
        }
        if (k11) {
            if (this.M[1] == b.FIXED && i18 < (i10 = this.P)) {
                i18 = i10;
            }
            this.P = i18;
            int i20 = this.f12424a0;
            if (i18 < i20) {
                this.P = i20;
            }
        }
    }

    public q0.m J(int i10) {
        if (i10 == 0) {
            return this.f12431e;
        }
        if (i10 == 1) {
            return this.f12433f;
        }
        return null;
    }

    public void J0(o0.d dVar) {
        int x9 = dVar.x(this.B);
        int x10 = dVar.x(this.C);
        int x11 = dVar.x(this.D);
        int x12 = dVar.x(this.E);
        q0.j jVar = this.f12431e;
        q0.f fVar = jVar.f12764h;
        if (fVar.f12740j) {
            q0.f fVar2 = jVar.f12765i;
            if (fVar2.f12740j) {
                x9 = fVar.f12737g;
                x11 = fVar2.f12737g;
            }
        }
        q0.l lVar = this.f12433f;
        q0.f fVar3 = lVar.f12764h;
        if (fVar3.f12740j) {
            q0.f fVar4 = lVar.f12765i;
            if (fVar4.f12740j) {
                x10 = fVar3.f12737g;
                x12 = fVar4.f12737g;
            }
        }
        int i10 = x12 - x10;
        if (x11 - x9 < 0 || i10 < 0 || x9 == Integer.MIN_VALUE || x9 == Integer.MAX_VALUE || x10 == Integer.MIN_VALUE || x10 == Integer.MAX_VALUE || x11 == Integer.MIN_VALUE || x11 == Integer.MAX_VALUE || x12 == Integer.MIN_VALUE || x12 == Integer.MAX_VALUE) {
            x12 = 0;
            x9 = 0;
            x10 = 0;
            x11 = 0;
        }
        f0(x9, x10, x11, x12);
    }

    public float K() {
        return this.f12428c0;
    }

    public int L() {
        return this.f12450n0;
    }

    public b M() {
        return this.M[1];
    }

    public int N() {
        int i10 = this.B != null ? 0 + this.C.f12418e : 0;
        return this.D != null ? i10 + this.E.f12418e : i10;
    }

    public int O() {
        return this.f12434f0;
    }

    public int P() {
        if (this.f12434f0 == 8) {
            return 0;
        }
        return this.O;
    }

    public int Q() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.S : ((f) eVar).C0 + this.S;
    }

    public int R() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.T : ((f) eVar).D0 + this.T;
    }

    public boolean S() {
        return this.f12468y;
    }

    public void T(d.b bVar, e eVar, d.b bVar2, int i10, int i11) {
        m(bVar).b(eVar.m(bVar2), i10, i11, true);
    }

    public boolean V() {
        d dVar = this.B;
        d dVar2 = dVar.f12417d;
        if (dVar2 == null || dVar2.f12417d != dVar) {
            d dVar3 = this.D;
            d dVar4 = dVar3.f12417d;
            return dVar4 != null && dVar4.f12417d == dVar3;
        }
        return true;
    }

    public boolean W() {
        return this.f12469z;
    }

    public boolean X() {
        d dVar = this.C;
        d dVar2 = dVar.f12417d;
        if (dVar2 == null || dVar2.f12417d != dVar) {
            d dVar3 = this.E;
            d dVar4 = dVar3.f12417d;
            return dVar4 != null && dVar4.f12417d == dVar3;
        }
        return true;
    }

    public void Y() {
        this.B.l();
        this.C.l();
        this.D.l();
        this.E.l();
        this.F.l();
        this.G.l();
        this.H.l();
        this.I.l();
        this.N = null;
        this.f12467x = 0.0f;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f12424a0 = 0;
        float f10 = f12422v0;
        this.f12426b0 = f10;
        this.f12428c0 = f10;
        b[] bVarArr = this.M;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f12430d0 = null;
        this.f12432e0 = 0;
        this.f12434f0 = 0;
        this.f12438h0 = null;
        this.f12440i0 = false;
        this.f12442j0 = false;
        this.f12448m0 = 0;
        this.f12450n0 = 0;
        this.f12452o0 = false;
        this.f12454p0 = false;
        float[] fArr = this.f12456q0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f12441j = -1;
        this.f12443k = -1;
        int[] iArr = this.f12466w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f12445l = 0;
        this.f12447m = 0;
        this.f12455q = 1.0f;
        this.f12461t = 1.0f;
        this.f12453p = Integer.MAX_VALUE;
        this.f12459s = Integer.MAX_VALUE;
        this.f12451o = 0;
        this.f12457r = 0;
        this.f12439i = false;
        this.f12463u = -1;
        this.f12465v = 1.0f;
        this.f12444k0 = false;
        this.f12446l0 = false;
        boolean[] zArr = this.f12435g;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.L;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void Z() {
        e G = G();
        if (G != null && (G instanceof f) && ((f) G()).W0()) {
            return;
        }
        int size = this.K.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.K.get(i10).l();
        }
    }

    public void a0(o0.c cVar) {
        this.B.m(cVar);
        this.C.m(cVar);
        this.D.m(cVar);
        this.E.m(cVar);
        this.F.m(cVar);
        this.I.m(cVar);
        this.G.m(cVar);
        this.H.m(cVar);
    }

    public void b0(int i10) {
        this.Y = i10;
        this.f12468y = i10 > 0;
    }

    public void c0(Object obj) {
        this.f12430d0 = obj;
    }

    public void d0(String str) {
        this.f12436g0 = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return (this instanceof l) || (this instanceof h);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0085 -> B:40:0x0086). Please submit an issue!!! */
    public void e0(String str) {
        float f10;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.Q = 0.0f;
            return;
        }
        int i11 = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i12 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase("W")) {
                i11 = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i11 = 1;
            }
            i12 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i12);
            if (substring2.length() > 0) {
                f10 = Float.parseFloat(substring2);
            }
            f10 = 0.0f;
        } else {
            String substring3 = str.substring(i12, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f10 = i11 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f10 = 0.0f;
        }
        i10 = (f10 > i10 ? 1 : (f10 == i10 ? 0 : -1));
        if (i10 > 0) {
            this.Q = f10;
            this.R = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(o0.d dVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        b bVar;
        boolean z16;
        o0.i iVar;
        o0.i iVar2;
        o0.i iVar3;
        o0.i iVar4;
        o0.i iVar5;
        boolean z17;
        q0.f fVar;
        o0.d dVar2;
        o0.i iVar6;
        o0.i iVar7;
        o0.i iVar8;
        int i14;
        int i15;
        int i16;
        boolean z18;
        o0.i iVar9;
        o0.i iVar10;
        e eVar;
        o0.d dVar3;
        o0.i iVar11;
        o0.i iVar12;
        o0.i iVar13;
        o0.i iVar14;
        boolean z19;
        int i17;
        int i18;
        boolean V;
        boolean X;
        e eVar2 = this;
        o0.i q10 = dVar.q(eVar2.B);
        o0.i q11 = dVar.q(eVar2.D);
        o0.i q12 = dVar.q(eVar2.C);
        o0.i q13 = dVar.q(eVar2.E);
        o0.i q14 = dVar.q(eVar2.F);
        boolean z20 = o0.d.f12208r;
        q0.j jVar = eVar2.f12431e;
        q0.f fVar2 = jVar.f12764h;
        if (fVar2.f12740j && jVar.f12765i.f12740j) {
            q0.l lVar = eVar2.f12433f;
            if (lVar.f12764h.f12740j && lVar.f12765i.f12740j) {
                dVar.f(q10, fVar2.f12737g);
                dVar.f(q11, eVar2.f12431e.f12765i.f12737g);
                dVar.f(q12, eVar2.f12433f.f12764h.f12737g);
                dVar.f(q13, eVar2.f12433f.f12765i.f12737g);
                dVar.f(q14, eVar2.f12433f.f12754k.f12737g);
                e eVar3 = eVar2.N;
                if (eVar3 != null) {
                    boolean z21 = eVar3 != null && eVar3.M[0] == b.WRAP_CONTENT;
                    boolean z22 = eVar3 != null && eVar3.M[1] == b.WRAP_CONTENT;
                    if (z21 && eVar2.f12435g[0] && !V()) {
                        dVar.h(dVar.q(eVar2.N.D), q11, 0, 8);
                    }
                    if (z22 && eVar2.f12435g[1] && !X()) {
                        dVar.h(dVar.q(eVar2.N.E), q13, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e eVar4 = eVar2.N;
        if (eVar4 != null) {
            boolean z23 = eVar4 != null && eVar4.M[0] == b.WRAP_CONTENT;
            z9 = eVar4 != null && eVar4.M[1] == b.WRAP_CONTENT;
            if (eVar2.U(0)) {
                ((f) eVar2.N).N0(eVar2, 0);
                V = true;
            } else {
                V = V();
            }
            if (eVar2.U(1)) {
                ((f) eVar2.N).N0(eVar2, 1);
                X = true;
            } else {
                X = X();
            }
            if (!V && z23 && eVar2.f12434f0 != 8 && eVar2.B.f12417d == null && eVar2.D.f12417d == null) {
                dVar.h(dVar.q(eVar2.N.D), q11, 0, 1);
            }
            if (!X && z9 && eVar2.f12434f0 != 8 && eVar2.C.f12417d == null && eVar2.E.f12417d == null && eVar2.F == null) {
                dVar.h(dVar.q(eVar2.N.E), q13, 0, 1);
            }
            z10 = z23;
            z12 = V;
            z11 = X;
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        int i19 = eVar2.O;
        int i20 = eVar2.Z;
        if (i19 >= i20) {
            i20 = i19;
        }
        int i21 = eVar2.P;
        int i22 = eVar2.f12424a0;
        if (i21 >= i22) {
            i22 = i21;
        }
        b[] bVarArr = eVar2.M;
        b bVar2 = bVarArr[0];
        b bVar3 = b.MATCH_CONSTRAINT;
        boolean z24 = bVar2 != bVar3;
        b bVar4 = bVarArr[1];
        boolean z25 = bVar4 != bVar3;
        int i23 = eVar2.R;
        eVar2.f12463u = i23;
        int i24 = i20;
        float f10 = eVar2.Q;
        eVar2.f12465v = f10;
        int i25 = i22;
        int i26 = eVar2.f12445l;
        int i27 = eVar2.f12447m;
        if (f10 <= 0.0f || eVar2.f12434f0 == 8) {
            i10 = i27;
            i11 = i26;
            i12 = i24;
            i13 = i25;
            z13 = false;
        } else {
            if (bVar2 == bVar3 && i26 == 0) {
                i26 = 3;
            }
            if (bVar4 == bVar3 && i27 == 0) {
                i27 = 3;
            }
            if (bVar2 == bVar3 && bVar4 == bVar3 && i26 == 3 && i27 == 3) {
                eVar2.H0(z10, z9, z24, z25);
            } else if (bVar2 == bVar3 && i26 == 3) {
                eVar2.f12463u = 0;
                i12 = (int) (f10 * i21);
                i10 = i27;
                if (bVar4 != bVar3) {
                    i13 = i25;
                    z13 = false;
                    i11 = 4;
                } else {
                    i11 = i26;
                    i13 = i25;
                    z13 = true;
                }
            } else if (bVar4 == bVar3 && i27 == 3) {
                eVar2.f12463u = 1;
                if (i23 == -1) {
                    eVar2.f12465v = 1.0f / f10;
                }
                i13 = (int) (eVar2.f12465v * i19);
                if (bVar2 != bVar3) {
                    i11 = i26;
                    i12 = i24;
                    z13 = false;
                    i10 = 4;
                } else {
                    i10 = i27;
                    i11 = i26;
                    i12 = i24;
                    z13 = true;
                }
            }
            i10 = i27;
            i11 = i26;
            i12 = i24;
            i13 = i25;
            z13 = true;
        }
        int[] iArr = eVar2.f12449n;
        iArr[0] = i11;
        iArr[1] = i10;
        eVar2.f12439i = z13;
        if (z13 && ((i18 = eVar2.f12463u) == 0 || i18 == -1)) {
            z14 = true;
            b bVar5 = eVar2.M[0];
            b bVar6 = b.WRAP_CONTENT;
            boolean z26 = bVar5 != bVar6 && (eVar2 instanceof f);
            int i28 = !z26 ? 0 : i12;
            boolean z27 = !eVar2.I.j();
            boolean[] zArr = eVar2.L;
            boolean z28 = zArr[0];
            boolean z29 = zArr[1];
            if (eVar2.f12441j == 2) {
                q0.j jVar2 = eVar2.f12431e;
                q0.f fVar3 = jVar2.f12764h;
                if (fVar3.f12740j && jVar2.f12765i.f12740j) {
                    dVar.f(q10, fVar3.f12737g);
                    dVar.f(q11, eVar2.f12431e.f12765i.f12737g);
                    if (eVar2.N != null && z10 && eVar2.f12435g[0] && !V()) {
                        dVar.h(dVar.q(eVar2.N.D), q11, 0, 8);
                    }
                    z15 = z9;
                    bVar = bVar6;
                    z16 = z13;
                    z17 = z10;
                    iVar4 = q11;
                    iVar5 = q10;
                    iVar = q14;
                    iVar2 = q13;
                    iVar3 = q12;
                    q0.l lVar2 = eVar2.f12433f;
                    fVar = lVar2.f12764h;
                    if (fVar.f12740j || !lVar2.f12765i.f12740j) {
                        dVar2 = dVar;
                        iVar6 = iVar;
                        iVar7 = iVar2;
                        iVar8 = iVar3;
                        i14 = 8;
                        i15 = 0;
                        i16 = 1;
                        z18 = true;
                    } else {
                        dVar2 = dVar;
                        iVar8 = iVar3;
                        dVar2.f(iVar8, fVar.f12737g);
                        iVar7 = iVar2;
                        dVar2.f(iVar7, eVar2.f12433f.f12765i.f12737g);
                        iVar6 = iVar;
                        dVar2.f(iVar6, eVar2.f12433f.f12754k.f12737g);
                        e eVar5 = eVar2.N;
                        if (eVar5 == null || z11 || !z15) {
                            i14 = 8;
                            i15 = 0;
                            i16 = 1;
                        } else {
                            i16 = 1;
                            if (eVar2.f12435g[1]) {
                                i14 = 8;
                                i15 = 0;
                                dVar2.h(dVar2.q(eVar5.E), iVar7, 0, 8);
                            } else {
                                i14 = 8;
                                i15 = 0;
                            }
                        }
                        z18 = false;
                    }
                    if (eVar2.f12443k == 2 ? false : z18) {
                        boolean z30 = eVar2.M[i16] == bVar && (eVar2 instanceof f);
                        if (z30) {
                            i13 = 0;
                        }
                        boolean z31 = z16 && ((i17 = eVar2.f12463u) == i16 || i17 == -1);
                        e eVar6 = eVar2.N;
                        o0.i q15 = eVar6 != null ? dVar2.q(eVar6.E) : null;
                        e eVar7 = eVar2.N;
                        o0.i q16 = eVar7 != null ? dVar2.q(eVar7.C) : null;
                        if (eVar2.Y > 0 || eVar2.f12434f0 == i14) {
                            dVar2.e(iVar6, iVar8, n(), i14);
                            d dVar4 = eVar2.F.f12417d;
                            if (dVar4 != null) {
                                dVar2.e(iVar6, dVar2.q(dVar4), i15, i14);
                                if (z15) {
                                    dVar2.h(q15, dVar2.q(eVar2.E), i15, 5);
                                }
                                z19 = false;
                                boolean z32 = z17;
                                iVar9 = iVar7;
                                iVar10 = iVar8;
                                h(dVar, false, z15, z32, eVar2.f12435g[i16], q16, q15, eVar2.M[i16], z30, eVar2.C, eVar2.E, eVar2.T, i13, eVar2.f12424a0, eVar2.f12466w[i16], eVar2.f12428c0, z31, z11, z12, z29, i10, i11, eVar2.f12457r, eVar2.f12459s, eVar2.f12461t, z19);
                            } else if (eVar2.f12434f0 == i14) {
                                dVar2.e(iVar6, iVar8, i15, i14);
                            }
                        }
                        z19 = z27;
                        boolean z322 = z17;
                        iVar9 = iVar7;
                        iVar10 = iVar8;
                        h(dVar, false, z15, z322, eVar2.f12435g[i16], q16, q15, eVar2.M[i16], z30, eVar2.C, eVar2.E, eVar2.T, i13, eVar2.f12424a0, eVar2.f12466w[i16], eVar2.f12428c0, z31, z11, z12, z29, i10, i11, eVar2.f12457r, eVar2.f12459s, eVar2.f12461t, z19);
                    } else {
                        iVar9 = iVar7;
                        iVar10 = iVar8;
                    }
                    if (z16) {
                        int i29 = 8;
                        eVar = this;
                        int i30 = eVar.f12463u;
                        float f11 = eVar.f12465v;
                        if (i30 == 1) {
                            dVar3 = dVar;
                            iVar11 = iVar9;
                            iVar12 = iVar10;
                            iVar13 = iVar4;
                            iVar14 = iVar5;
                        } else {
                            i29 = 8;
                            dVar3 = dVar;
                            iVar11 = iVar4;
                            iVar12 = iVar5;
                            iVar13 = iVar9;
                            iVar14 = iVar10;
                        }
                        dVar3.k(iVar11, iVar12, iVar13, iVar14, f11, i29);
                    } else {
                        eVar = this;
                    }
                    if (eVar.I.j()) {
                        dVar.b(eVar, eVar.I.g().e(), (float) Math.toRadians(eVar.f12467x + 90.0f), eVar.I.c());
                        return;
                    }
                    return;
                }
                e eVar8 = eVar2.N;
                o0.i q17 = eVar8 != null ? dVar.q(eVar8.D) : null;
                e eVar9 = eVar2.N;
                z17 = z10;
                iVar4 = q11;
                iVar5 = q10;
                z15 = z9;
                iVar = q14;
                iVar2 = q13;
                iVar3 = q12;
                bVar = bVar6;
                z16 = z13;
                h(dVar, true, z17, z15, eVar2.f12435g[0], eVar9 != null ? dVar.q(eVar9.B) : null, q17, eVar2.M[0], z26, eVar2.B, eVar2.D, eVar2.S, i28, eVar2.Z, eVar2.f12466w[0], eVar2.f12426b0, z14, z12, z11, z28, i11, i10, eVar2.f12451o, eVar2.f12453p, eVar2.f12455q, z27);
            } else {
                z15 = z9;
                bVar = bVar6;
                z16 = z13;
                iVar = q14;
                iVar2 = q13;
                iVar3 = q12;
                iVar4 = q11;
                iVar5 = q10;
                z17 = z10;
            }
            eVar2 = this;
            q0.l lVar22 = eVar2.f12433f;
            fVar = lVar22.f12764h;
            if (fVar.f12740j) {
            }
            dVar2 = dVar;
            iVar6 = iVar;
            iVar7 = iVar2;
            iVar8 = iVar3;
            i14 = 8;
            i15 = 0;
            i16 = 1;
            z18 = true;
            if (eVar2.f12443k == 2 ? false : z18) {
            }
            if (z16) {
            }
            if (eVar.I.j()) {
            }
        }
        z14 = false;
        b bVar52 = eVar2.M[0];
        b bVar62 = b.WRAP_CONTENT;
        if (bVar52 != bVar62) {
        }
        if (!z26) {
        }
        boolean z272 = !eVar2.I.j();
        boolean[] zArr2 = eVar2.L;
        boolean z282 = zArr2[0];
        boolean z292 = zArr2[1];
        if (eVar2.f12441j == 2) {
        }
        eVar2 = this;
        q0.l lVar222 = eVar2.f12433f;
        fVar = lVar222.f12764h;
        if (fVar.f12740j) {
        }
        dVar2 = dVar;
        iVar6 = iVar;
        iVar7 = iVar2;
        iVar8 = iVar3;
        i14 = 8;
        i15 = 0;
        i16 = 1;
        z18 = true;
        if (eVar2.f12443k == 2 ? false : z18) {
        }
        if (z16) {
        }
        if (eVar.I.j()) {
        }
    }

    public void f0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.S = i10;
        this.T = i11;
        if (this.f12434f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        b[] bVarArr = this.M;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.O)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.P)) {
            i17 = i14;
        }
        this.O = i16;
        this.P = i17;
        int i18 = this.f12424a0;
        if (i17 < i18) {
            this.P = i18;
        }
        int i19 = this.Z;
        if (i16 < i19) {
            this.O = i19;
        }
    }

    public boolean g() {
        return this.f12434f0 != 8;
    }

    public void g0(boolean z9) {
        this.f12468y = z9;
    }

    public void h0(int i10) {
        this.P = i10;
        int i11 = this.f12424a0;
        if (i10 < i11) {
            this.P = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x018e, code lost:
        if (r11.j() != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b7, code lost:
        if (r11.j() != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
        r9.l();
        r11.l();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(d.b bVar, e eVar, d.b bVar2, int i10) {
        d d10;
        d m10;
        d m11;
        d.b bVar3;
        d.b bVar4;
        d m12;
        boolean z9;
        d.b bVar5;
        d.b bVar6 = d.b.CENTER;
        if (bVar == bVar6) {
            d.b bVar7 = d.b.LEFT;
            if (bVar2 == bVar6) {
                d m13 = m(bVar7);
                d.b bVar8 = d.b.RIGHT;
                d m14 = m(bVar8);
                d.b bVar9 = d.b.TOP;
                d m15 = m(bVar9);
                d.b bVar10 = d.b.BOTTOM;
                d m16 = m(bVar10);
                boolean z10 = true;
                if ((m13 == null || !m13.j()) && (m14 == null || !m14.j())) {
                    i(bVar7, eVar, bVar7, 0);
                    i(bVar8, eVar, bVar8, 0);
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((m15 == null || !m15.j()) && (m16 == null || !m16.j())) {
                    i(bVar9, eVar, bVar9, 0);
                    i(bVar10, eVar, bVar10, 0);
                } else {
                    z10 = false;
                }
                if (!z9 || !z10) {
                    if (z9) {
                        bVar5 = d.b.CENTER_X;
                    } else if (!z10) {
                        return;
                    } else {
                        bVar5 = d.b.CENTER_Y;
                    }
                    m(bVar5).a(eVar.m(bVar5), 0);
                    return;
                }
                m11 = m(bVar6);
                m12 = eVar.m(bVar6);
            } else {
                if (bVar2 == bVar7 || bVar2 == d.b.RIGHT) {
                    i(bVar7, eVar, bVar2, 0);
                    i(d.b.RIGHT, eVar, bVar2, 0);
                } else {
                    d.b bVar11 = d.b.TOP;
                    if (bVar2 != bVar11 && bVar2 != d.b.BOTTOM) {
                        return;
                    }
                    i(bVar11, eVar, bVar2, 0);
                    i(d.b.BOTTOM, eVar, bVar2, 0);
                }
                m11 = m(bVar6);
                m12 = eVar.m(bVar2);
            }
        } else {
            d.b bVar12 = d.b.CENTER_X;
            if (bVar == bVar12 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
                d m17 = m(bVar4);
                m12 = eVar.m(bVar2);
                d m18 = m(d.b.RIGHT);
                m17.a(m12, 0);
                m18.a(m12, 0);
                m11 = m(bVar12);
            } else {
                d.b bVar13 = d.b.CENTER_Y;
                if (bVar == bVar13 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
                    d m19 = eVar.m(bVar2);
                    m(bVar3).a(m19, 0);
                    m(d.b.BOTTOM).a(m19, 0);
                    m(bVar13).a(m19, 0);
                    return;
                }
                if (bVar == bVar12 && bVar2 == bVar12) {
                    d.b bVar14 = d.b.LEFT;
                    m(bVar14).a(eVar.m(bVar14), 0);
                    d.b bVar15 = d.b.RIGHT;
                    m(bVar15).a(eVar.m(bVar15), 0);
                    m11 = m(bVar12);
                } else if (bVar != bVar13 || bVar2 != bVar13) {
                    d m20 = m(bVar);
                    d m21 = eVar.m(bVar2);
                    if (m20.k(m21)) {
                        d.b bVar16 = d.b.BASELINE;
                        if (bVar == bVar16) {
                            d m22 = m(d.b.TOP);
                            d m23 = m(d.b.BOTTOM);
                            if (m22 != null) {
                                m22.l();
                            }
                            if (m23 != null) {
                                m23.l();
                            }
                            i10 = 0;
                        } else if (bVar == d.b.TOP || bVar == d.b.BOTTOM) {
                            d m24 = m(bVar16);
                            if (m24 != null) {
                                m24.l();
                            }
                            d m25 = m(bVar6);
                            if (m25.g() != m21) {
                                m25.l();
                            }
                            d10 = m(bVar).d();
                            m10 = m(bVar13);
                        } else if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                            d m26 = m(bVar6);
                            if (m26.g() != m21) {
                                m26.l();
                            }
                            d10 = m(bVar).d();
                            m10 = m(bVar12);
                        }
                        m20.a(m21, i10);
                        return;
                    }
                    return;
                } else {
                    d.b bVar17 = d.b.TOP;
                    m(bVar17).a(eVar.m(bVar17), 0);
                    d.b bVar18 = d.b.BOTTOM;
                    m(bVar18).a(eVar.m(bVar18), 0);
                    m11 = m(bVar13);
                }
                m12 = eVar.m(bVar2);
            }
        }
        m11.a(m12, 0);
    }

    public void i0(float f10) {
        this.f12426b0 = f10;
    }

    public void j(d dVar, d dVar2, int i10) {
        if (dVar.e() == this) {
            i(dVar.h(), dVar2.e(), dVar2.h(), i10);
        }
    }

    public void j0(int i10) {
        this.f12448m0 = i10;
    }

    public void k(e eVar, float f10, int i10) {
        d.b bVar = d.b.CENTER;
        T(bVar, eVar, bVar, i10, 0);
        this.f12467x = f10;
    }

    public void k0(int i10, int i11) {
        this.S = i10;
        int i12 = i11 - i10;
        this.O = i12;
        int i13 = this.Z;
        if (i12 < i13) {
            this.O = i13;
        }
    }

    public void l(o0.d dVar) {
        dVar.q(this.B);
        dVar.q(this.C);
        dVar.q(this.D);
        dVar.q(this.E);
        if (this.Y > 0) {
            dVar.q(this.F);
        }
    }

    public void l0(b bVar) {
        this.M[0] = bVar;
    }

    public d m(d.b bVar) {
        switch (a.f12470a[bVar.ordinal()]) {
            case 1:
                return this.B;
            case 2:
                return this.C;
            case 3:
                return this.D;
            case 4:
                return this.E;
            case 5:
                return this.F;
            case 6:
                return this.I;
            case 7:
                return this.G;
            case 8:
                return this.H;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void m0(int i10, int i11, int i12, float f10) {
        this.f12445l = i10;
        this.f12451o = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f12453p = i12;
        this.f12455q = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f12445l = 2;
    }

    public int n() {
        return this.Y;
    }

    public void n0(float f10) {
        this.f12456q0[0] = f10;
    }

    public float o(int i10) {
        if (i10 == 0) {
            return this.f12426b0;
        }
        if (i10 == 1) {
            return this.f12428c0;
        }
        return -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o0(int i10, boolean z9) {
        this.L[i10] = z9;
    }

    public int p() {
        return R() + this.P;
    }

    public void p0(boolean z9) {
        this.f12469z = z9;
    }

    public Object q() {
        return this.f12430d0;
    }

    public void q0(boolean z9) {
        this.A = z9;
    }

    public String r() {
        return this.f12436g0;
    }

    public void r0(int i10) {
        this.f12466w[1] = i10;
    }

    public b s(int i10) {
        if (i10 == 0) {
            return y();
        }
        if (i10 == 1) {
            return M();
        }
        return null;
    }

    public void s0(int i10) {
        this.f12466w[0] = i10;
    }

    public float t() {
        return this.Q;
    }

    public void t0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f12424a0 = i10;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f12438h0 != null) {
            str = "type: " + this.f12438h0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f12436g0 != null) {
            str2 = "id: " + this.f12436g0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.S);
        sb.append(", ");
        sb.append(this.T);
        sb.append(") - (");
        sb.append(this.O);
        sb.append(" x ");
        sb.append(this.P);
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        return this.R;
    }

    public void u0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.Z = i10;
    }

    public int v() {
        if (this.f12434f0 == 8) {
            return 0;
        }
        return this.P;
    }

    public void v0(int i10, int i11) {
        this.S = i10;
        this.T = i11;
    }

    public float w() {
        return this.f12426b0;
    }

    public void w0(e eVar) {
        this.N = eVar;
    }

    public int x() {
        return this.f12448m0;
    }

    public void x0(float f10) {
        this.f12428c0 = f10;
    }

    public b y() {
        return this.M[0];
    }

    public void y0(int i10) {
        this.f12450n0 = i10;
    }

    public int z() {
        d dVar = this.B;
        int i10 = dVar != null ? 0 + dVar.f12418e : 0;
        d dVar2 = this.D;
        return dVar2 != null ? i10 + dVar2.f12418e : i10;
    }

    public void z0(int i10, int i11) {
        this.T = i10;
        int i12 = i11 - i10;
        this.P = i12;
        int i13 = this.f12424a0;
        if (i12 < i13) {
            this.P = i13;
        }
    }
}
