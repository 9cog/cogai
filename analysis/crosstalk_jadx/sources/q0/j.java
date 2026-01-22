package q0;

import java.util.List;
import p0.d;
import p0.e;
import q0.f;
import q0.m;
/* loaded from: classes.dex */
public class j extends m {

    /* renamed from: k  reason: collision with root package name */
    private static int[] f12744k = new int[2];

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12745a;

        static {
            int[] iArr = new int[m.b.values().length];
            f12745a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12745a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12745a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(p0.e eVar) {
        super(eVar);
        this.f12764h.f12735e = f.a.LEFT;
        this.f12765i.f12735e = f.a.RIGHT;
        this.f12762f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else if (i14 != 1) {
                return;
            } else {
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0295, code lost:
        if (r14 != 1) goto L130;
     */
    @Override // q0.m, q0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i10;
        int g10;
        int g11;
        float f10;
        g gVar;
        int g12;
        int g13;
        float f11;
        float t9;
        int i11 = a.f12745a[this.f12766j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            p0.e eVar = this.f12758b;
            n(dVar, eVar.B, eVar.D, 0);
            return;
        }
        if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT) {
            p0.e eVar2 = this.f12758b;
            int i12 = eVar2.f12445l;
            if (i12 == 2) {
                p0.e G = eVar2.G();
                if (G != null) {
                    g gVar2 = G.f12431e.f12761e;
                    if (gVar2.f12740j) {
                        i10 = (int) ((gVar2.f12737g * this.f12758b.f12455q) + 0.5f);
                        this.f12761e.d(i10);
                    }
                }
            } else if (i12 == 3) {
                int i13 = eVar2.f12447m;
                if (i13 == 0 || i13 == 3) {
                    l lVar = eVar2.f12433f;
                    f fVar = lVar.f12764h;
                    f fVar2 = lVar.f12765i;
                    boolean z9 = eVar2.B.f12417d != null;
                    boolean z10 = eVar2.C.f12417d != null;
                    boolean z11 = eVar2.D.f12417d != null;
                    boolean z12 = eVar2.E.f12417d != null;
                    int u9 = eVar2.u();
                    if (z9 && z10 && z11 && z12) {
                        float t10 = this.f12758b.t();
                        if (fVar.f12740j && fVar2.f12740j) {
                            f fVar3 = this.f12764h;
                            if (fVar3.f12733c && this.f12765i.f12733c) {
                                q(f12744k, fVar3.f12742l.get(0).f12737g + this.f12764h.f12736f, this.f12765i.f12742l.get(0).f12737g - this.f12765i.f12736f, fVar.f12737g + fVar.f12736f, fVar2.f12737g - fVar2.f12736f, t10, u9);
                                this.f12761e.d(f12744k[0]);
                                this.f12758b.f12433f.f12761e.d(f12744k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f12764h;
                        if (fVar4.f12740j) {
                            f fVar5 = this.f12765i;
                            if (fVar5.f12740j) {
                                if (!fVar.f12733c || !fVar2.f12733c) {
                                    return;
                                }
                                q(f12744k, fVar4.f12737g + fVar4.f12736f, fVar5.f12737g - fVar5.f12736f, fVar.f12742l.get(0).f12737g + fVar.f12736f, fVar2.f12742l.get(0).f12737g - fVar2.f12736f, t10, u9);
                                this.f12761e.d(f12744k[0]);
                                this.f12758b.f12433f.f12761e.d(f12744k[1]);
                            }
                        }
                        f fVar6 = this.f12764h;
                        if (!fVar6.f12733c || !this.f12765i.f12733c || !fVar.f12733c || !fVar2.f12733c) {
                            return;
                        }
                        q(f12744k, fVar6.f12742l.get(0).f12737g + this.f12764h.f12736f, this.f12765i.f12742l.get(0).f12737g - this.f12765i.f12736f, fVar.f12742l.get(0).f12737g + fVar.f12736f, fVar2.f12742l.get(0).f12737g - fVar2.f12736f, t10, u9);
                        this.f12761e.d(f12744k[0]);
                        gVar = this.f12758b.f12433f.f12761e;
                        g10 = f12744k[1];
                    } else if (z9 && z11) {
                        if (!this.f12764h.f12733c || !this.f12765i.f12733c) {
                            return;
                        }
                        float t11 = this.f12758b.t();
                        int i14 = this.f12764h.f12742l.get(0).f12737g + this.f12764h.f12736f;
                        int i15 = this.f12765i.f12742l.get(0).f12737g - this.f12765i.f12736f;
                        if (u9 == -1 || u9 == 0) {
                            g12 = g(i15 - i14, 0);
                            int i16 = (int) ((g12 * t11) + 0.5f);
                            g13 = g(i16, 1);
                            if (i16 != g13) {
                                f11 = g13 / t11;
                                g12 = (int) (f11 + 0.5f);
                            }
                            this.f12761e.d(g12);
                            this.f12758b.f12433f.f12761e.d(g13);
                        } else if (u9 == 1) {
                            g12 = g(i15 - i14, 0);
                            int i17 = (int) ((g12 / t11) + 0.5f);
                            g13 = g(i17, 1);
                            if (i17 != g13) {
                                f11 = g13 * t11;
                                g12 = (int) (f11 + 0.5f);
                            }
                            this.f12761e.d(g12);
                            this.f12758b.f12433f.f12761e.d(g13);
                        }
                    } else if (z10 && z12) {
                        if (!fVar.f12733c || !fVar2.f12733c) {
                            return;
                        }
                        float t12 = this.f12758b.t();
                        int i18 = fVar.f12742l.get(0).f12737g + fVar.f12736f;
                        int i19 = fVar2.f12742l.get(0).f12737g - fVar2.f12736f;
                        if (u9 != -1) {
                            if (u9 == 0) {
                                g10 = g(i19 - i18, 1);
                                int i20 = (int) ((g10 * t12) + 0.5f);
                                g11 = g(i20, 0);
                                if (i20 != g11) {
                                    f10 = g11 / t12;
                                    g10 = (int) (f10 + 0.5f);
                                }
                                this.f12761e.d(g11);
                                gVar = this.f12758b.f12433f.f12761e;
                            }
                        }
                        g10 = g(i19 - i18, 1);
                        int i21 = (int) ((g10 / t12) + 0.5f);
                        g11 = g(i21, 0);
                        if (i21 != g11) {
                            f10 = g11 * t12;
                            g10 = (int) (f10 + 0.5f);
                        }
                        this.f12761e.d(g11);
                        gVar = this.f12758b.f12433f.f12761e;
                    }
                    gVar.d(g10);
                } else {
                    int u10 = eVar2.u();
                    if (u10 != -1) {
                        if (u10 == 0) {
                            p0.e eVar3 = this.f12758b;
                            t9 = eVar3.f12433f.f12761e.f12737g / eVar3.t();
                            i10 = (int) (t9 + 0.5f);
                            this.f12761e.d(i10);
                        } else if (u10 != 1) {
                            i10 = 0;
                            this.f12761e.d(i10);
                        }
                    }
                    p0.e eVar4 = this.f12758b;
                    t9 = eVar4.f12433f.f12761e.f12737g * eVar4.t();
                    i10 = (int) (t9 + 0.5f);
                    this.f12761e.d(i10);
                }
            }
        }
        f fVar7 = this.f12764h;
        if (fVar7.f12733c) {
            f fVar8 = this.f12765i;
            if (fVar8.f12733c) {
                if (fVar7.f12740j && fVar8.f12740j && this.f12761e.f12740j) {
                    return;
                }
                if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT) {
                    p0.e eVar5 = this.f12758b;
                    if (eVar5.f12445l == 0 && !eVar5.V()) {
                        int i22 = this.f12764h.f12742l.get(0).f12737g;
                        f fVar9 = this.f12764h;
                        int i23 = i22 + fVar9.f12736f;
                        int i24 = this.f12765i.f12742l.get(0).f12737g + this.f12765i.f12736f;
                        fVar9.d(i23);
                        this.f12765i.d(i24);
                        this.f12761e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT && this.f12757a == 1 && this.f12764h.f12742l.size() > 0 && this.f12765i.f12742l.size() > 0) {
                    int min = Math.min((this.f12765i.f12742l.get(0).f12737g + this.f12765i.f12736f) - (this.f12764h.f12742l.get(0).f12737g + this.f12764h.f12736f), this.f12761e.f12743m);
                    p0.e eVar6 = this.f12758b;
                    int i25 = eVar6.f12453p;
                    int max = Math.max(eVar6.f12451o, min);
                    if (i25 > 0) {
                        max = Math.min(i25, max);
                    }
                    this.f12761e.d(max);
                }
                if (this.f12761e.f12740j) {
                    f fVar10 = this.f12764h.f12742l.get(0);
                    f fVar11 = this.f12765i.f12742l.get(0);
                    int i26 = fVar10.f12737g + this.f12764h.f12736f;
                    int i27 = fVar11.f12737g + this.f12765i.f12736f;
                    float w9 = this.f12758b.w();
                    if (fVar10 == fVar11) {
                        i26 = fVar10.f12737g;
                        i27 = fVar11.f12737g;
                        w9 = 0.5f;
                    }
                    this.f12764h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f12761e.f12737g) * w9)));
                    this.f12765i.d(this.f12764h.f12737g + this.f12761e.f12737g);
                }
            }
        }
    }

    @Override // q0.m
    void d() {
        p0.e G;
        f fVar;
        f fVar2;
        int Q;
        f fVar3;
        p0.d dVar;
        List<d> list;
        d dVar2;
        f fVar4;
        f fVar5;
        f fVar6;
        int Q2;
        f fVar7;
        f fVar8;
        int i10;
        p0.e G2;
        p0.e eVar = this.f12758b;
        if (eVar.f12423a) {
            this.f12761e.d(eVar.P());
        }
        if (this.f12761e.f12740j) {
            e.b bVar = this.f12760d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((G = this.f12758b.G()) != null && G.y() == e.b.FIXED) || G.y() == bVar2)) {
                b(this.f12764h, G.f12431e.f12764h, this.f12758b.B.c());
                b(this.f12765i, G.f12431e.f12765i, -this.f12758b.D.c());
                return;
            }
        } else {
            e.b y9 = this.f12758b.y();
            this.f12760d = y9;
            if (y9 != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (y9 == bVar3 && (((G2 = this.f12758b.G()) != null && G2.y() == e.b.FIXED) || G2.y() == bVar3)) {
                    int P = (G2.P() - this.f12758b.B.c()) - this.f12758b.D.c();
                    b(this.f12764h, G2.f12431e.f12764h, this.f12758b.B.c());
                    b(this.f12765i, G2.f12431e.f12765i, -this.f12758b.D.c());
                    this.f12761e.d(P);
                    return;
                } else if (this.f12760d == e.b.FIXED) {
                    this.f12761e.d(this.f12758b.P());
                }
            }
        }
        g gVar = this.f12761e;
        if (gVar.f12740j) {
            p0.e eVar2 = this.f12758b;
            if (eVar2.f12423a) {
                p0.d[] dVarArr = eVar2.J;
                p0.d dVar3 = dVarArr[0];
                p0.d dVar4 = dVar3.f12417d;
                if (dVar4 != null && dVarArr[1].f12417d != null) {
                    if (eVar2.V()) {
                        this.f12764h.f12736f = this.f12758b.J[0].c();
                        fVar3 = this.f12765i;
                        dVar = this.f12758b.J[1];
                        fVar3.f12736f = -dVar.c();
                        return;
                    }
                    f h10 = h(this.f12758b.J[0]);
                    if (h10 != null) {
                        b(this.f12764h, h10, this.f12758b.J[0].c());
                    }
                    f h11 = h(this.f12758b.J[1]);
                    if (h11 != null) {
                        b(this.f12765i, h11, -this.f12758b.J[1].c());
                    }
                    this.f12764h.f12732b = true;
                    this.f12765i.f12732b = true;
                    return;
                }
                if (dVar4 != null) {
                    fVar5 = h(dVar3);
                    if (fVar5 == null) {
                        return;
                    }
                    fVar6 = this.f12764h;
                    Q2 = this.f12758b.J[0].c();
                } else {
                    p0.d dVar5 = dVarArr[1];
                    if (dVar5.f12417d != null) {
                        f h12 = h(dVar5);
                        if (h12 != null) {
                            b(this.f12765i, h12, -this.f12758b.J[1].c());
                            fVar7 = this.f12764h;
                            fVar8 = this.f12765i;
                            i10 = -this.f12761e.f12737g;
                            b(fVar7, fVar8, i10);
                            return;
                        }
                        return;
                    } else if ((eVar2 instanceof p0.i) || eVar2.G() == null || this.f12758b.m(d.b.CENTER).f12417d != null) {
                        return;
                    } else {
                        fVar5 = this.f12758b.G().f12431e.f12764h;
                        fVar6 = this.f12764h;
                        Q2 = this.f12758b.Q();
                    }
                }
                b(fVar6, fVar5, Q2);
                fVar7 = this.f12765i;
                fVar8 = this.f12764h;
                i10 = this.f12761e.f12737g;
                b(fVar7, fVar8, i10);
                return;
            }
        }
        if (this.f12760d == e.b.MATCH_CONSTRAINT) {
            p0.e eVar3 = this.f12758b;
            int i11 = eVar3.f12445l;
            if (i11 == 2) {
                p0.e G3 = eVar3.G();
                if (G3 != null) {
                    g gVar2 = G3.f12433f.f12761e;
                    this.f12761e.f12742l.add(gVar2);
                    gVar2.f12741k.add(this.f12761e);
                    g gVar3 = this.f12761e;
                    gVar3.f12732b = true;
                    gVar3.f12741k.add(this.f12764h);
                    list = this.f12761e.f12741k;
                    dVar2 = this.f12765i;
                    list.add(dVar2);
                }
            } else if (i11 == 3) {
                if (eVar3.f12447m == 3) {
                    this.f12764h.f12731a = this;
                    this.f12765i.f12731a = this;
                    l lVar = eVar3.f12433f;
                    lVar.f12764h.f12731a = this;
                    lVar.f12765i.f12731a = this;
                    gVar.f12731a = this;
                    if (eVar3.X()) {
                        this.f12761e.f12742l.add(this.f12758b.f12433f.f12761e);
                        this.f12758b.f12433f.f12761e.f12741k.add(this.f12761e);
                        l lVar2 = this.f12758b.f12433f;
                        lVar2.f12761e.f12731a = this;
                        this.f12761e.f12742l.add(lVar2.f12764h);
                        this.f12761e.f12742l.add(this.f12758b.f12433f.f12765i);
                        this.f12758b.f12433f.f12764h.f12741k.add(this.f12761e);
                        list = this.f12758b.f12433f.f12765i.f12741k;
                        dVar2 = this.f12761e;
                        list.add(dVar2);
                    } else if (this.f12758b.V()) {
                        this.f12758b.f12433f.f12761e.f12742l.add(this.f12761e);
                        list = this.f12761e.f12741k;
                        dVar2 = this.f12758b.f12433f.f12761e;
                        list.add(dVar2);
                    } else {
                        fVar4 = this.f12758b.f12433f.f12761e;
                    }
                } else {
                    g gVar4 = eVar3.f12433f.f12761e;
                    gVar.f12742l.add(gVar4);
                    gVar4.f12741k.add(this.f12761e);
                    this.f12758b.f12433f.f12764h.f12741k.add(this.f12761e);
                    this.f12758b.f12433f.f12765i.f12741k.add(this.f12761e);
                    g gVar5 = this.f12761e;
                    gVar5.f12732b = true;
                    gVar5.f12741k.add(this.f12764h);
                    this.f12761e.f12741k.add(this.f12765i);
                    this.f12764h.f12742l.add(this.f12761e);
                    fVar4 = this.f12765i;
                }
                list = fVar4.f12742l;
                dVar2 = this.f12761e;
                list.add(dVar2);
            }
            fVar3.f12736f = -dVar.c();
            return;
        }
        p0.e eVar4 = this.f12758b;
        p0.d[] dVarArr2 = eVar4.J;
        p0.d dVar6 = dVarArr2[0];
        p0.d dVar7 = dVar6.f12417d;
        if (dVar7 != null && dVarArr2[1].f12417d != null) {
            if (eVar4.V()) {
                this.f12764h.f12736f = this.f12758b.J[0].c();
                fVar3 = this.f12765i;
                dVar = this.f12758b.J[1];
                fVar3.f12736f = -dVar.c();
                return;
            }
            f h13 = h(this.f12758b.J[0]);
            f h14 = h(this.f12758b.J[1]);
            h13.b(this);
            h14.b(this);
            this.f12766j = m.b.CENTER;
            return;
        }
        if (dVar7 != null) {
            fVar = h(dVar6);
            if (fVar == null) {
                return;
            }
            fVar2 = this.f12764h;
            Q = this.f12758b.J[0].c();
        } else {
            p0.d dVar8 = dVarArr2[1];
            if (dVar8.f12417d != null) {
                f h15 = h(dVar8);
                if (h15 != null) {
                    b(this.f12765i, h15, -this.f12758b.J[1].c());
                    c(this.f12764h, this.f12765i, -1, this.f12761e);
                    return;
                }
                return;
            } else if ((eVar4 instanceof p0.i) || eVar4.G() == null) {
                return;
            } else {
                fVar = this.f12758b.G().f12431e.f12764h;
                fVar2 = this.f12764h;
                Q = this.f12758b.Q();
            }
        }
        b(fVar2, fVar, Q);
        c(this.f12765i, this.f12764h, 1, this.f12761e);
    }

    @Override // q0.m
    public void e() {
        f fVar = this.f12764h;
        if (fVar.f12740j) {
            this.f12758b.F0(fVar.f12737g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void f() {
        this.f12759c = null;
        this.f12764h.c();
        this.f12765i.c();
        this.f12761e.c();
        this.f12763g = false;
    }

    @Override // q0.m
    boolean m() {
        return this.f12760d != e.b.MATCH_CONSTRAINT || this.f12758b.f12445l == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f12763g = false;
        this.f12764h.c();
        this.f12764h.f12740j = false;
        this.f12765i.c();
        this.f12765i.f12740j = false;
        this.f12761e.f12740j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f12758b.r();
    }
}
