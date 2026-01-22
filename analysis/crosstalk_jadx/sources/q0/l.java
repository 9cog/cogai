package q0;

import p0.d;
import p0.e;
import q0.f;
import q0.m;
/* loaded from: classes.dex */
public class l extends m {

    /* renamed from: k  reason: collision with root package name */
    public f f12754k;

    /* renamed from: l  reason: collision with root package name */
    g f12755l;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12756a;

        static {
            int[] iArr = new int[m.b.values().length];
            f12756a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12756a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12756a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(p0.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f12754k = fVar;
        this.f12755l = null;
        this.f12764h.f12735e = f.a.TOP;
        this.f12765i.f12735e = f.a.BOTTOM;
        fVar.f12735e = f.a.BASELINE;
        this.f12762f = 1;
    }

    @Override // q0.m, q0.d
    public void a(d dVar) {
        int i10;
        float t9;
        int i11 = a.f12756a[this.f12766j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            p0.e eVar = this.f12758b;
            n(dVar, eVar.C, eVar.E, 1);
            return;
        }
        g gVar = this.f12761e;
        if (gVar.f12733c && !gVar.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT) {
            p0.e eVar2 = this.f12758b;
            int i12 = eVar2.f12447m;
            if (i12 == 2) {
                p0.e G = eVar2.G();
                if (G != null) {
                    g gVar2 = G.f12433f.f12761e;
                    if (gVar2.f12740j) {
                        i10 = (int) ((gVar2.f12737g * this.f12758b.f12461t) + 0.5f);
                        this.f12761e.d(i10);
                    }
                }
            } else if (i12 == 3 && eVar2.f12431e.f12761e.f12740j) {
                int u9 = eVar2.u();
                if (u9 != -1) {
                    if (u9 == 0) {
                        p0.e eVar3 = this.f12758b;
                        t9 = eVar3.f12431e.f12761e.f12737g * eVar3.t();
                        i10 = (int) (t9 + 0.5f);
                        this.f12761e.d(i10);
                    } else if (u9 != 1) {
                        i10 = 0;
                        this.f12761e.d(i10);
                    }
                }
                p0.e eVar4 = this.f12758b;
                t9 = eVar4.f12431e.f12761e.f12737g / eVar4.t();
                i10 = (int) (t9 + 0.5f);
                this.f12761e.d(i10);
            }
        }
        f fVar = this.f12764h;
        if (fVar.f12733c) {
            f fVar2 = this.f12765i;
            if (fVar2.f12733c) {
                if (fVar.f12740j && fVar2.f12740j && this.f12761e.f12740j) {
                    return;
                }
                if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT) {
                    p0.e eVar5 = this.f12758b;
                    if (eVar5.f12445l == 0 && !eVar5.X()) {
                        int i13 = this.f12764h.f12742l.get(0).f12737g;
                        f fVar3 = this.f12764h;
                        int i14 = i13 + fVar3.f12736f;
                        int i15 = this.f12765i.f12742l.get(0).f12737g + this.f12765i.f12736f;
                        fVar3.d(i14);
                        this.f12765i.d(i15);
                        this.f12761e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT && this.f12757a == 1 && this.f12764h.f12742l.size() > 0 && this.f12765i.f12742l.size() > 0) {
                    int i16 = (this.f12765i.f12742l.get(0).f12737g + this.f12765i.f12736f) - (this.f12764h.f12742l.get(0).f12737g + this.f12764h.f12736f);
                    g gVar3 = this.f12761e;
                    int i17 = gVar3.f12743m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f12761e.f12740j && this.f12764h.f12742l.size() > 0 && this.f12765i.f12742l.size() > 0) {
                    f fVar4 = this.f12764h.f12742l.get(0);
                    f fVar5 = this.f12765i.f12742l.get(0);
                    int i18 = fVar4.f12737g + this.f12764h.f12736f;
                    int i19 = fVar5.f12737g + this.f12765i.f12736f;
                    float K = this.f12758b.K();
                    if (fVar4 == fVar5) {
                        i18 = fVar4.f12737g;
                        i19 = fVar5.f12737g;
                        K = 0.5f;
                    }
                    this.f12764h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f12761e.f12737g) * K)));
                    this.f12765i.d(this.f12764h.f12737g + this.f12761e.f12737g);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02d9, code lost:
        if (r10.f12758b.S() != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02db, code lost:
        r0 = r10.f12754k;
        r1 = r10.f12764h;
        r2 = r10.f12755l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x032e, code lost:
        if (r0.f12760d == r1) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x035e, code lost:
        if (r10.f12758b.S() != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03d3, code lost:
        if (r0.f12760d == r1) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03d5, code lost:
        r0.f12761e.f12741k.add(r10.f12761e);
        r10.f12761e.f12742l.add(r10.f12758b.f12431e.f12761e);
        r10.f12761e.f12731a = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    @Override // q0.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        p0.e G;
        j jVar;
        f fVar;
        f fVar2;
        g gVar;
        m mVar;
        f fVar3;
        f fVar4;
        int i10;
        p0.e G2;
        p0.e eVar = this.f12758b;
        if (eVar.f12423a) {
            this.f12761e.d(eVar.v());
        }
        if (!this.f12761e.f12740j) {
            this.f12760d = this.f12758b.M();
            if (this.f12758b.S()) {
                this.f12755l = new q0.a(this);
            }
            e.b bVar = this.f12760d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (G2 = this.f12758b.G()) != null && G2.M() == e.b.FIXED) {
                    int v9 = (G2.v() - this.f12758b.C.c()) - this.f12758b.E.c();
                    b(this.f12764h, G2.f12433f.f12764h, this.f12758b.C.c());
                    b(this.f12765i, G2.f12433f.f12765i, -this.f12758b.E.c());
                    this.f12761e.d(v9);
                    return;
                } else if (this.f12760d == e.b.FIXED) {
                    this.f12761e.d(this.f12758b.v());
                }
            }
        } else if (this.f12760d == e.b.MATCH_PARENT && (G = this.f12758b.G()) != null && G.M() == e.b.FIXED) {
            b(this.f12764h, G.f12433f.f12764h, this.f12758b.C.c());
            b(this.f12765i, G.f12433f.f12765i, -this.f12758b.E.c());
            return;
        }
        g gVar2 = this.f12761e;
        boolean z9 = gVar2.f12740j;
        if (z9) {
            p0.e eVar2 = this.f12758b;
            if (eVar2.f12423a) {
                p0.d[] dVarArr = eVar2.J;
                p0.d dVar = dVarArr[2];
                p0.d dVar2 = dVar.f12417d;
                if (dVar2 != null && dVarArr[3].f12417d != null) {
                    if (eVar2.X()) {
                        this.f12764h.f12736f = this.f12758b.J[2].c();
                        this.f12765i.f12736f = -this.f12758b.J[3].c();
                    } else {
                        f h10 = h(this.f12758b.J[2]);
                        if (h10 != null) {
                            b(this.f12764h, h10, this.f12758b.J[2].c());
                        }
                        f h11 = h(this.f12758b.J[3]);
                        if (h11 != null) {
                            b(this.f12765i, h11, -this.f12758b.J[3].c());
                        }
                        this.f12764h.f12732b = true;
                        this.f12765i.f12732b = true;
                    }
                    if (!this.f12758b.S()) {
                        return;
                    }
                } else if (dVar2 != null) {
                    f h12 = h(dVar);
                    if (h12 == null) {
                        return;
                    }
                    b(this.f12764h, h12, this.f12758b.J[2].c());
                    b(this.f12765i, this.f12764h, this.f12761e.f12737g);
                    if (!this.f12758b.S()) {
                        return;
                    }
                } else {
                    p0.d dVar3 = dVarArr[3];
                    if (dVar3.f12417d != null) {
                        f h13 = h(dVar3);
                        if (h13 != null) {
                            b(this.f12765i, h13, -this.f12758b.J[3].c());
                            b(this.f12764h, this.f12765i, -this.f12761e.f12737g);
                        }
                        if (!this.f12758b.S()) {
                            return;
                        }
                    } else {
                        p0.d dVar4 = dVarArr[4];
                        if (dVar4.f12417d != null) {
                            f h14 = h(dVar4);
                            if (h14 != null) {
                                b(this.f12754k, h14, 0);
                                b(this.f12764h, this.f12754k, -this.f12758b.n());
                                fVar3 = this.f12765i;
                                fVar4 = this.f12764h;
                                i10 = this.f12761e.f12737g;
                                b(fVar3, fVar4, i10);
                                return;
                            }
                            return;
                        } else if ((eVar2 instanceof p0.i) || eVar2.G() == null || this.f12758b.m(d.b.CENTER).f12417d != null) {
                            return;
                        } else {
                            b(this.f12764h, this.f12758b.G().f12433f.f12764h, this.f12758b.R());
                            b(this.f12765i, this.f12764h, this.f12761e.f12737g);
                            if (!this.f12758b.S()) {
                                return;
                            }
                        }
                    }
                }
                fVar3 = this.f12754k;
                fVar4 = this.f12764h;
                i10 = this.f12758b.n();
                b(fVar3, fVar4, i10);
                return;
            }
        }
        if (z9 || this.f12760d != e.b.MATCH_CONSTRAINT) {
            gVar2.b(this);
        } else {
            p0.e eVar3 = this.f12758b;
            int i11 = eVar3.f12447m;
            if (i11 == 2) {
                p0.e G3 = eVar3.G();
                if (G3 != null) {
                    mVar = G3.f12433f;
                    g gVar3 = mVar.f12761e;
                    this.f12761e.f12742l.add(gVar3);
                    gVar3.f12741k.add(this.f12761e);
                    g gVar4 = this.f12761e;
                    gVar4.f12732b = true;
                    gVar4.f12741k.add(this.f12764h);
                    this.f12761e.f12741k.add(this.f12765i);
                }
            } else if (i11 == 3 && !eVar3.X()) {
                p0.e eVar4 = this.f12758b;
                if (eVar4.f12445l != 3) {
                    mVar = eVar4.f12431e;
                    g gVar32 = mVar.f12761e;
                    this.f12761e.f12742l.add(gVar32);
                    gVar32.f12741k.add(this.f12761e);
                    g gVar42 = this.f12761e;
                    gVar42.f12732b = true;
                    gVar42.f12741k.add(this.f12764h);
                    this.f12761e.f12741k.add(this.f12765i);
                }
            }
        }
        p0.e eVar5 = this.f12758b;
        p0.d[] dVarArr2 = eVar5.J;
        p0.d dVar5 = dVarArr2[2];
        p0.d dVar6 = dVar5.f12417d;
        if (dVar6 == null || dVarArr2[3].f12417d == null) {
            if (dVar6 != null) {
                f h15 = h(dVar5);
                if (h15 != null) {
                    b(this.f12764h, h15, this.f12758b.J[2].c());
                    c(this.f12765i, this.f12764h, 1, this.f12761e);
                    if (this.f12758b.S()) {
                        c(this.f12754k, this.f12764h, 1, this.f12755l);
                    }
                    e.b bVar2 = this.f12760d;
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (bVar2 == bVar3 && this.f12758b.t() > 0.0f) {
                        jVar = this.f12758b.f12431e;
                    }
                }
            } else {
                p0.d dVar7 = dVarArr2[3];
                if (dVar7.f12417d != null) {
                    f h16 = h(dVar7);
                    if (h16 != null) {
                        b(this.f12765i, h16, -this.f12758b.J[3].c());
                        c(this.f12764h, this.f12765i, -1, this.f12761e);
                    }
                } else {
                    p0.d dVar8 = dVarArr2[4];
                    if (dVar8.f12417d != null) {
                        f h17 = h(dVar8);
                        if (h17 != null) {
                            b(this.f12754k, h17, 0);
                            c(this.f12764h, this.f12754k, -1, this.f12755l);
                            fVar = this.f12765i;
                            fVar2 = this.f12764h;
                            gVar = this.f12761e;
                        }
                    } else if (!(eVar5 instanceof p0.i) && eVar5.G() != null) {
                        b(this.f12764h, this.f12758b.G().f12433f.f12764h, this.f12758b.R());
                        c(this.f12765i, this.f12764h, 1, this.f12761e);
                        if (this.f12758b.S()) {
                            c(this.f12754k, this.f12764h, 1, this.f12755l);
                        }
                        e.b bVar4 = this.f12760d;
                        e.b bVar5 = e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar5 && this.f12758b.t() > 0.0f) {
                            jVar = this.f12758b.f12431e;
                        }
                    }
                }
            }
            if (this.f12761e.f12742l.size() != 0) {
                this.f12761e.f12733c = true;
                return;
            }
            return;
        } else if (eVar5.X()) {
            this.f12764h.f12736f = this.f12758b.J[2].c();
            this.f12765i.f12736f = -this.f12758b.J[3].c();
        } else {
            f h18 = h(this.f12758b.J[2]);
            f h19 = h(this.f12758b.J[3]);
            h18.b(this);
            h19.b(this);
            this.f12766j = m.b.CENTER;
        }
        c(fVar, fVar2, 1, gVar);
        if (this.f12761e.f12742l.size() != 0) {
        }
    }

    @Override // q0.m
    public void e() {
        f fVar = this.f12764h;
        if (fVar.f12740j) {
            this.f12758b.G0(fVar.f12737g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public void f() {
        this.f12759c = null;
        this.f12764h.c();
        this.f12765i.c();
        this.f12754k.c();
        this.f12761e.c();
        this.f12763g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // q0.m
    public boolean m() {
        return this.f12760d != e.b.MATCH_CONSTRAINT || this.f12758b.f12447m == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        this.f12763g = false;
        this.f12764h.c();
        this.f12764h.f12740j = false;
        this.f12765i.c();
        this.f12765i.f12740j = false;
        this.f12754k.c();
        this.f12754k.f12740j = false;
        this.f12761e.f12740j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f12758b.r();
    }
}
