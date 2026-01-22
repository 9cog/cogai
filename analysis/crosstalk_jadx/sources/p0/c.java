package p0;

import java.util.ArrayList;
import p0.e;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected e f12392a;

    /* renamed from: b  reason: collision with root package name */
    protected e f12393b;

    /* renamed from: c  reason: collision with root package name */
    protected e f12394c;

    /* renamed from: d  reason: collision with root package name */
    protected e f12395d;

    /* renamed from: e  reason: collision with root package name */
    protected e f12396e;

    /* renamed from: f  reason: collision with root package name */
    protected e f12397f;

    /* renamed from: g  reason: collision with root package name */
    protected e f12398g;

    /* renamed from: h  reason: collision with root package name */
    protected ArrayList<e> f12399h;

    /* renamed from: i  reason: collision with root package name */
    protected int f12400i;

    /* renamed from: j  reason: collision with root package name */
    protected int f12401j;

    /* renamed from: k  reason: collision with root package name */
    protected float f12402k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    int f12403l;

    /* renamed from: m  reason: collision with root package name */
    int f12404m;

    /* renamed from: n  reason: collision with root package name */
    int f12405n;

    /* renamed from: o  reason: collision with root package name */
    boolean f12406o;

    /* renamed from: p  reason: collision with root package name */
    private int f12407p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f12408q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f12409r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f12410s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f12411t;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f12412u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f12413v;

    public c(e eVar, int i10, boolean z9) {
        this.f12392a = eVar;
        this.f12407p = i10;
        this.f12408q = z9;
    }

    private void b() {
        int i10 = this.f12407p * 2;
        e eVar = this.f12392a;
        boolean z9 = true;
        this.f12406o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f12400i++;
            e[] eVarArr = eVar.f12460s0;
            int i11 = this.f12407p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f12458r0[i11] = null;
            if (eVar.O() != 8) {
                this.f12403l++;
                e.b s9 = eVar.s(this.f12407p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (s9 != bVar) {
                    this.f12404m += eVar.A(this.f12407p);
                }
                int c10 = this.f12404m + eVar.J[i10].c();
                this.f12404m = c10;
                int i12 = i10 + 1;
                this.f12404m = c10 + eVar.J[i12].c();
                int c11 = this.f12405n + eVar.J[i10].c();
                this.f12405n = c11;
                this.f12405n = c11 + eVar.J[i12].c();
                if (this.f12393b == null) {
                    this.f12393b = eVar;
                }
                this.f12395d = eVar;
                e.b[] bVarArr = eVar.M;
                int i13 = this.f12407p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f12449n[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f12401j++;
                        float f10 = eVar.f12456q0[i13];
                        if (f10 > 0.0f) {
                            this.f12402k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f12409r = true;
                            } else {
                                this.f12410s = true;
                            }
                            if (this.f12399h == null) {
                                this.f12399h = new ArrayList<>();
                            }
                            this.f12399h.add(eVar);
                        }
                        if (this.f12397f == null) {
                            this.f12397f = eVar;
                        }
                        e eVar4 = this.f12398g;
                        if (eVar4 != null) {
                            eVar4.f12458r0[this.f12407p] = eVar;
                        }
                        this.f12398g = eVar;
                    }
                    if (this.f12407p != 0 ? !(eVar.f12447m == 0 && eVar.f12457r == 0 && eVar.f12459s == 0) : !(eVar.f12445l == 0 && eVar.f12451o == 0 && eVar.f12453p == 0)) {
                        this.f12406o = false;
                    }
                    if (eVar.Q != 0.0f) {
                        this.f12406o = false;
                        this.f12412u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f12460s0[this.f12407p] = eVar;
            }
            d dVar = eVar.J[i10 + 1].f12417d;
            if (dVar != null) {
                e eVar5 = dVar.f12415b;
                d dVar2 = eVar5.J[i10].f12417d;
                if (dVar2 != null && dVar2.f12415b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f12393b;
        if (eVar6 != null) {
            this.f12404m -= eVar6.J[i10].c();
        }
        e eVar7 = this.f12395d;
        if (eVar7 != null) {
            this.f12404m -= eVar7.J[i10 + 1].c();
        }
        this.f12394c = eVar;
        if (this.f12407p == 0 && this.f12408q) {
            this.f12396e = eVar;
        } else {
            this.f12396e = this.f12392a;
        }
        this.f12411t = (this.f12410s && this.f12409r) ? false : false;
    }

    private static boolean c(e eVar, int i10) {
        int i11;
        return eVar.O() != 8 && eVar.M[i10] == e.b.MATCH_CONSTRAINT && ((i11 = eVar.f12449n[i10]) == 0 || i11 == 3);
    }

    public void a() {
        if (!this.f12413v) {
            b();
        }
        this.f12413v = true;
    }
}
