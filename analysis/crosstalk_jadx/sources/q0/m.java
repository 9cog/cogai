package q0;

import p0.d;
import p0.e;
/* loaded from: classes.dex */
public abstract class m implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f12757a;

    /* renamed from: b  reason: collision with root package name */
    p0.e f12758b;

    /* renamed from: c  reason: collision with root package name */
    k f12759c;

    /* renamed from: d  reason: collision with root package name */
    protected e.b f12760d;

    /* renamed from: e  reason: collision with root package name */
    g f12761e = new g(this);

    /* renamed from: f  reason: collision with root package name */
    public int f12762f = 0;

    /* renamed from: g  reason: collision with root package name */
    boolean f12763g = false;

    /* renamed from: h  reason: collision with root package name */
    public f f12764h = new f(this);

    /* renamed from: i  reason: collision with root package name */
    public f f12765i = new f(this);

    /* renamed from: j  reason: collision with root package name */
    protected b f12766j = b.NONE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12767a;

        static {
            int[] iArr = new int[d.b.values().length];
            f12767a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12767a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12767a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12767a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12767a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(p0.e eVar) {
        this.f12758b = eVar;
    }

    private void l(int i10, int i11) {
        g gVar;
        int g10;
        int i12 = this.f12757a;
        if (i12 != 0) {
            if (i12 == 1) {
                int g11 = g(this.f12761e.f12743m, i10);
                gVar = this.f12761e;
                g10 = Math.min(g11, i11);
                gVar.d(g10);
            } else if (i12 != 2) {
                if (i12 != 3) {
                    return;
                }
                p0.e eVar = this.f12758b;
                m mVar = eVar.f12431e;
                e.b bVar = mVar.f12760d;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && mVar.f12757a == 3) {
                    l lVar = eVar.f12433f;
                    if (lVar.f12760d == bVar2 && lVar.f12757a == 3) {
                        return;
                    }
                }
                if (i10 == 0) {
                    mVar = eVar.f12433f;
                }
                if (mVar.f12761e.f12740j) {
                    float t9 = eVar.t();
                    this.f12761e.d(i10 == 1 ? (int) ((mVar.f12761e.f12737g / t9) + 0.5f) : (int) ((t9 * mVar.f12761e.f12737g) + 0.5f));
                    return;
                }
                return;
            } else {
                p0.e G = this.f12758b.G();
                if (G == null) {
                    return;
                }
                g gVar2 = (i10 == 0 ? G.f12431e : G.f12433f).f12761e;
                if (!gVar2.f12740j) {
                    return;
                }
                p0.e eVar2 = this.f12758b;
                i11 = (int) ((gVar2.f12737g * (i10 == 0 ? eVar2.f12455q : eVar2.f12461t)) + 0.5f);
            }
        }
        gVar = this.f12761e;
        g10 = g(i11, i10);
        gVar.d(g10);
    }

    @Override // q0.d
    public void a(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(f fVar, f fVar2, int i10) {
        fVar.f12742l.add(fVar2);
        fVar.f12736f = i10;
        fVar2.f12741k.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f12742l.add(fVar2);
        fVar.f12742l.add(this.f12761e);
        fVar.f12738h = i10;
        fVar.f12739i = gVar;
        fVar2.f12741k.add(fVar);
        gVar.f12741k.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int g(int i10, int i11) {
        int max;
        if (i11 == 0) {
            p0.e eVar = this.f12758b;
            int i12 = eVar.f12453p;
            max = Math.max(eVar.f12451o, i10);
            if (i12 > 0) {
                max = Math.min(i12, i10);
            }
            if (max == i10) {
                return i10;
            }
        } else {
            p0.e eVar2 = this.f12758b;
            int i13 = eVar2.f12459s;
            max = Math.max(eVar2.f12457r, i10);
            if (i13 > 0) {
                max = Math.min(i13, i10);
            }
            if (max == i10) {
                return i10;
            }
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final f h(p0.d dVar) {
        m mVar;
        m mVar2;
        p0.d dVar2 = dVar.f12417d;
        if (dVar2 == null) {
            return null;
        }
        p0.e eVar = dVar2.f12415b;
        int i10 = a.f12767a[dVar2.f12416c.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                mVar2 = eVar.f12431e;
            } else if (i10 == 3) {
                mVar = eVar.f12433f;
            } else if (i10 == 4) {
                return eVar.f12433f.f12754k;
            } else {
                if (i10 != 5) {
                    return null;
                }
                mVar2 = eVar.f12433f;
            }
            return mVar2.f12765i;
        }
        mVar = eVar.f12431e;
        return mVar.f12764h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final f i(p0.d dVar, int i10) {
        p0.d dVar2 = dVar.f12417d;
        if (dVar2 == null) {
            return null;
        }
        p0.e eVar = dVar2.f12415b;
        m mVar = i10 == 0 ? eVar.f12431e : eVar.f12433f;
        int i11 = a.f12767a[dVar2.f12416c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f12765i;
        }
        return mVar.f12764h;
    }

    public long j() {
        g gVar = this.f12761e;
        if (gVar.f12740j) {
            return gVar.f12737g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f12763g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean m();

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(d dVar, p0.d dVar2, p0.d dVar3, int i10) {
        f fVar;
        f h10 = h(dVar2);
        f h11 = h(dVar3);
        if (h10.f12740j && h11.f12740j) {
            int c10 = h10.f12737g + dVar2.c();
            int c11 = h11.f12737g - dVar3.c();
            int i11 = c11 - c10;
            if (!this.f12761e.f12740j && this.f12760d == e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f12761e;
            if (gVar.f12740j) {
                if (gVar.f12737g == i11) {
                    this.f12764h.d(c10);
                    fVar = this.f12765i;
                } else {
                    p0.e eVar = this.f12758b;
                    float w9 = i10 == 0 ? eVar.w() : eVar.K();
                    if (h10 == h11) {
                        c10 = h10.f12737g;
                        c11 = h11.f12737g;
                        w9 = 0.5f;
                    }
                    this.f12764h.d((int) (c10 + 0.5f + (((c11 - c10) - this.f12761e.f12737g) * w9)));
                    fVar = this.f12765i;
                    c11 = this.f12764h.f12737g + this.f12761e.f12737g;
                }
                fVar.d(c11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(d dVar) {
    }
}
