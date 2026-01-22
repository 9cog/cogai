package o0;

import java.util.Arrays;
import java.util.HashMap;
import o0.i;
import p0.d;
/* loaded from: classes.dex */
public class d {

    /* renamed from: q  reason: collision with root package name */
    private static int f12207q = 1000;

    /* renamed from: r  reason: collision with root package name */
    public static boolean f12208r = true;

    /* renamed from: s  reason: collision with root package name */
    public static long f12209s;

    /* renamed from: t  reason: collision with root package name */
    public static long f12210t;

    /* renamed from: c  reason: collision with root package name */
    private a f12213c;

    /* renamed from: f  reason: collision with root package name */
    o0.b[] f12216f;

    /* renamed from: m  reason: collision with root package name */
    final c f12223m;

    /* renamed from: p  reason: collision with root package name */
    private a f12226p;

    /* renamed from: a  reason: collision with root package name */
    int f12211a = 0;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, i> f12212b = null;

    /* renamed from: d  reason: collision with root package name */
    private int f12214d = 32;

    /* renamed from: e  reason: collision with root package name */
    private int f12215e = 32;

    /* renamed from: g  reason: collision with root package name */
    public boolean f12217g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f12218h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean[] f12219i = new boolean[32];

    /* renamed from: j  reason: collision with root package name */
    int f12220j = 1;

    /* renamed from: k  reason: collision with root package name */
    int f12221k = 0;

    /* renamed from: l  reason: collision with root package name */
    private int f12222l = 32;

    /* renamed from: n  reason: collision with root package name */
    private i[] f12224n = new i[f12207q];

    /* renamed from: o  reason: collision with root package name */
    private int f12225o = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends o0.b {
        public b(c cVar) {
            this.f12201e = new j(this, cVar);
        }
    }

    public d() {
        this.f12216f = null;
        this.f12216f = new o0.b[32];
        C();
        c cVar = new c();
        this.f12223m = cVar;
        this.f12213c = new h(cVar);
        this.f12226p = f12208r ? new b(cVar) : new o0.b(cVar);
    }

    private final int B(a aVar, boolean z9) {
        for (int i10 = 0; i10 < this.f12220j; i10++) {
            this.f12219i[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f12220j * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f12219i[aVar.getKey().f12243c] = true;
            }
            i b10 = aVar.b(this, this.f12219i);
            if (b10 != null) {
                boolean[] zArr = this.f12219i;
                int i12 = b10.f12243c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (b10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f12221k; i14++) {
                    o0.b bVar = this.f12216f[i14];
                    if (bVar.f12197a.f12250j != i.a.UNRESTRICTED && !bVar.f12202f && bVar.t(b10)) {
                        float j10 = bVar.f12201e.j(b10);
                        if (j10 < 0.0f) {
                            float f11 = (-bVar.f12198b) / j10;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    o0.b bVar2 = this.f12216f[i13];
                    bVar2.f12197a.f12244d = -1;
                    bVar2.y(b10);
                    i iVar = bVar2.f12197a;
                    iVar.f12244d = i13;
                    iVar.g(bVar2);
                }
            } else {
                z10 = true;
            }
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f12208r) {
            while (true) {
                o0.b[] bVarArr = this.f12216f;
                if (i10 >= bVarArr.length) {
                    return;
                }
                o0.b bVar = bVarArr[i10];
                if (bVar != null) {
                    this.f12223m.f12203a.a(bVar);
                }
                this.f12216f[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                o0.b[] bVarArr2 = this.f12216f;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                o0.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    this.f12223m.f12204b.a(bVar2);
                }
                this.f12216f[i10] = null;
                i10++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i b10 = this.f12223m.f12205c.b();
        if (b10 == null) {
            b10 = new i(aVar, str);
        } else {
            b10.d();
        }
        b10.f(aVar, str);
        int i10 = this.f12225o;
        int i11 = f12207q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f12207q = i12;
            this.f12224n = (i[]) Arrays.copyOf(this.f12224n, i12);
        }
        i[] iVarArr = this.f12224n;
        int i13 = this.f12225o;
        this.f12225o = i13 + 1;
        iVarArr[i13] = b10;
        return b10;
    }

    private final void l(o0.b bVar) {
        o0.b bVar2;
        f<o0.b> fVar;
        if (f12208r) {
            bVar2 = this.f12216f[this.f12221k];
            if (bVar2 != null) {
                fVar = this.f12223m.f12203a;
                fVar.a(bVar2);
            }
        } else {
            bVar2 = this.f12216f[this.f12221k];
            if (bVar2 != null) {
                fVar = this.f12223m.f12204b;
                fVar.a(bVar2);
            }
        }
        o0.b[] bVarArr = this.f12216f;
        int i10 = this.f12221k;
        bVarArr[i10] = bVar;
        i iVar = bVar.f12197a;
        iVar.f12244d = i10;
        this.f12221k = i10 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i10 = 0; i10 < this.f12221k; i10++) {
            o0.b bVar = this.f12216f[i10];
            bVar.f12197a.f12246f = bVar.f12198b;
        }
    }

    public static o0.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        float f10;
        boolean z9;
        int i10 = 0;
        while (true) {
            f10 = 0.0f;
            if (i10 >= this.f12221k) {
                z9 = false;
                break;
            }
            o0.b bVar = this.f12216f[i10];
            if (bVar.f12197a.f12250j != i.a.UNRESTRICTED && bVar.f12198b < 0.0f) {
                z9 = true;
                break;
            }
            i10++;
        }
        if (z9) {
            boolean z10 = false;
            int i11 = 0;
            while (!z10) {
                i11++;
                float f11 = Float.MAX_VALUE;
                int i12 = 0;
                int i13 = -1;
                int i14 = -1;
                int i15 = 0;
                while (i12 < this.f12221k) {
                    o0.b bVar2 = this.f12216f[i12];
                    if (bVar2.f12197a.f12250j != i.a.UNRESTRICTED && !bVar2.f12202f && bVar2.f12198b < f10) {
                        int i16 = 1;
                        while (i16 < this.f12220j) {
                            i iVar = this.f12223m.f12206d[i16];
                            float j10 = bVar2.f12201e.j(iVar);
                            if (j10 > f10) {
                                for (int i17 = 0; i17 < 9; i17++) {
                                    float f12 = iVar.f12248h[i17] / j10;
                                    if ((f12 < f11 && i17 == i15) || i17 > i15) {
                                        i15 = i17;
                                        f11 = f12;
                                        i13 = i12;
                                        i14 = i16;
                                    }
                                }
                            }
                            i16++;
                            f10 = 0.0f;
                        }
                    }
                    i12++;
                    f10 = 0.0f;
                }
                if (i13 != -1) {
                    o0.b bVar3 = this.f12216f[i13];
                    bVar3.f12197a.f12244d = -1;
                    bVar3.y(this.f12223m.f12206d[i14]);
                    i iVar2 = bVar3.f12197a;
                    iVar2.f12244d = i13;
                    iVar2.g(bVar3);
                } else {
                    z10 = true;
                }
                if (i11 > this.f12220j / 2) {
                    z10 = true;
                }
                f10 = 0.0f;
            }
            return i11;
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f12214d * 2;
        this.f12214d = i10;
        this.f12216f = (o0.b[]) Arrays.copyOf(this.f12216f, i10);
        c cVar = this.f12223m;
        cVar.f12206d = (i[]) Arrays.copyOf(cVar.f12206d, this.f12214d);
        int i11 = this.f12214d;
        this.f12219i = new boolean[i11];
        this.f12215e = i11;
        this.f12222l = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f12223m;
            i[] iVarArr = cVar.f12206d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.d();
            }
            i10++;
        }
        cVar.f12205c.c(this.f12224n, this.f12225o);
        this.f12225o = 0;
        Arrays.fill(this.f12223m.f12206d, (Object) null);
        HashMap<String, i> hashMap = this.f12212b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f12211a = 0;
        this.f12213c.clear();
        this.f12220j = 1;
        for (int i11 = 0; i11 < this.f12221k; i11++) {
            this.f12216f[i11].f12199c = false;
        }
        C();
        this.f12221k = 0;
        this.f12226p = f12208r ? new b(this.f12223m) : new o0.b(this.f12223m);
    }

    public void b(p0.e eVar, p0.e eVar2, float f10, int i10) {
        d.b bVar = d.b.LEFT;
        i q10 = q(eVar.m(bVar));
        d.b bVar2 = d.b.TOP;
        i q11 = q(eVar.m(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i q12 = q(eVar.m(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i q13 = q(eVar.m(bVar4));
        i q14 = q(eVar2.m(bVar));
        i q15 = q(eVar2.m(bVar2));
        i q16 = q(eVar2.m(bVar3));
        i q17 = q(eVar2.m(bVar4));
        o0.b r9 = r();
        double d10 = f10;
        double d11 = i10;
        r9.q(q11, q13, q15, q17, (float) (Math.sin(d10) * d11));
        d(r9);
        o0.b r10 = r();
        r10.q(q10, q12, q14, q16, (float) (Math.cos(d10) * d11));
        d(r10);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        o0.b r9 = r();
        r9.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            r9.d(this, i12);
        }
        d(r9);
    }

    public void d(o0.b bVar) {
        i w9;
        if (bVar == null) {
            return;
        }
        boolean z9 = true;
        if (this.f12221k + 1 >= this.f12222l || this.f12220j + 1 >= this.f12215e) {
            y();
        }
        boolean z10 = false;
        if (!bVar.f12202f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i p10 = p();
                bVar.f12197a = p10;
                l(bVar);
                this.f12226p.c(bVar);
                B(this.f12226p, true);
                if (p10.f12244d == -1) {
                    if (bVar.f12197a == p10 && (w9 = bVar.w(p10)) != null) {
                        bVar.y(w9);
                    }
                    if (!bVar.f12202f) {
                        bVar.f12197a.g(bVar);
                    }
                    this.f12221k--;
                }
            } else {
                z9 = false;
            }
            if (!bVar.s()) {
                return;
            }
            z10 = z9;
        }
        if (z10) {
            return;
        }
        l(bVar);
    }

    public o0.b e(i iVar, i iVar2, int i10, int i11) {
        if (i11 == 8 && iVar2.f12247g && iVar.f12244d == -1) {
            iVar.e(this, iVar2.f12246f + i10);
            return null;
        }
        o0.b r9 = r();
        r9.n(iVar, iVar2, i10);
        if (i11 != 8) {
            r9.d(this, i11);
        }
        d(r9);
        return r9;
    }

    public void f(i iVar, int i10) {
        o0.b r9;
        int i11 = iVar.f12244d;
        if (i11 == -1) {
            iVar.e(this, i10);
            return;
        }
        if (i11 != -1) {
            o0.b bVar = this.f12216f[i11];
            if (!bVar.f12202f) {
                if (bVar.f12201e.b() == 0) {
                    bVar.f12202f = true;
                } else {
                    r9 = r();
                    r9.m(iVar, i10);
                }
            }
            bVar.f12198b = i10;
            return;
        }
        r9 = r();
        r9.i(iVar, i10);
        d(r9);
    }

    public void g(i iVar, i iVar2, int i10, boolean z9) {
        o0.b r9 = r();
        i t9 = t();
        t9.f12245e = 0;
        r9.o(iVar, iVar2, t9, i10);
        d(r9);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        o0.b r9 = r();
        i t9 = t();
        t9.f12245e = 0;
        r9.o(iVar, iVar2, t9, i10);
        if (i11 != 8) {
            m(r9, (int) (r9.f12201e.j(t9) * (-1.0f)), i11);
        }
        d(r9);
    }

    public void i(i iVar, i iVar2, int i10, boolean z9) {
        o0.b r9 = r();
        i t9 = t();
        t9.f12245e = 0;
        r9.p(iVar, iVar2, t9, i10);
        d(r9);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        o0.b r9 = r();
        i t9 = t();
        t9.f12245e = 0;
        r9.p(iVar, iVar2, t9, i10);
        if (i11 != 8) {
            m(r9, (int) (r9.f12201e.j(t9) * (-1.0f)), i11);
        }
        d(r9);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        o0.b r9 = r();
        r9.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            r9.d(this, i10);
        }
        d(r9);
    }

    void m(o0.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f12220j + 1 >= this.f12215e) {
            y();
        }
        i a10 = a(i.a.ERROR, str);
        int i11 = this.f12211a + 1;
        this.f12211a = i11;
        this.f12220j++;
        a10.f12243c = i11;
        a10.f12245e = i10;
        this.f12223m.f12206d[i11] = a10;
        this.f12213c.a(a10);
        return a10;
    }

    public i p() {
        if (this.f12220j + 1 >= this.f12215e) {
            y();
        }
        i a10 = a(i.a.SLACK, null);
        int i10 = this.f12211a + 1;
        this.f12211a = i10;
        this.f12220j++;
        a10.f12243c = i10;
        this.f12223m.f12206d[i10] = a10;
        return a10;
    }

    public i q(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f12220j + 1 >= this.f12215e) {
            y();
        }
        if (obj instanceof p0.d) {
            p0.d dVar = (p0.d) obj;
            iVar = dVar.f();
            if (iVar == null) {
                dVar.m(this.f12223m);
                iVar = dVar.f();
            }
            int i10 = iVar.f12243c;
            if (i10 == -1 || i10 > this.f12211a || this.f12223m.f12206d[i10] == null) {
                if (i10 != -1) {
                    iVar.d();
                }
                int i11 = this.f12211a + 1;
                this.f12211a = i11;
                this.f12220j++;
                iVar.f12243c = i11;
                iVar.f12250j = i.a.UNRESTRICTED;
                this.f12223m.f12206d[i11] = iVar;
            }
        }
        return iVar;
    }

    public o0.b r() {
        o0.b b10;
        if (f12208r) {
            b10 = this.f12223m.f12203a.b();
            if (b10 == null) {
                b10 = new b(this.f12223m);
                f12210t++;
            }
            b10.z();
        } else {
            b10 = this.f12223m.f12204b.b();
            if (b10 == null) {
                b10 = new o0.b(this.f12223m);
                f12209s++;
            }
            b10.z();
        }
        i.b();
        return b10;
    }

    public i t() {
        if (this.f12220j + 1 >= this.f12215e) {
            y();
        }
        i a10 = a(i.a.SLACK, null);
        int i10 = this.f12211a + 1;
        this.f12211a = i10;
        this.f12220j++;
        a10.f12243c = i10;
        this.f12223m.f12206d[i10] = a10;
        return a10;
    }

    public c v() {
        return this.f12223m;
    }

    public int x(Object obj) {
        i f10 = ((p0.d) obj).f();
        if (f10 != null) {
            return (int) (f10.f12246f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f12217g || this.f12218h) {
            boolean z9 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= this.f12221k) {
                    z9 = true;
                    break;
                } else if (!this.f12216f[i10].f12202f) {
                    break;
                } else {
                    i10++;
                }
            }
            if (z9) {
                n();
                return;
            }
        }
        A(this.f12213c);
    }
}
