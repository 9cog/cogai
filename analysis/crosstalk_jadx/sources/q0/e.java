package q0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p0.e;
import q0.b;
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private p0.f f12722a;

    /* renamed from: d  reason: collision with root package name */
    private p0.f f12725d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12723b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12724c = true;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<m> f12726e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<k> f12727f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private b.InterfaceC0196b f12728g = null;

    /* renamed from: h  reason: collision with root package name */
    private b.a f12729h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    ArrayList<k> f12730i = new ArrayList<>();

    public e(p0.f fVar) {
        this.f12722a = fVar;
        this.f12725d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList<k> arrayList, k kVar) {
        m mVar = fVar.f12734d;
        if (mVar.f12759c == null) {
            p0.f fVar3 = this.f12722a;
            if (mVar == fVar3.f12431e || mVar == fVar3.f12433f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i11);
                arrayList.add(kVar);
            }
            mVar.f12759c = kVar;
            kVar.a(mVar);
            for (d dVar : mVar.f12764h.f12741k) {
                if (dVar instanceof f) {
                    a((f) dVar, i10, 0, fVar2, arrayList, kVar);
                }
            }
            for (d dVar2 : mVar.f12765i.f12741k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i10, 1, fVar2, arrayList, kVar);
                }
            }
            if (i10 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f12754k.f12741k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i10, 2, fVar2, arrayList, kVar);
                    }
                }
            }
            for (f fVar4 : mVar.f12764h.f12742l) {
                if (fVar4 == fVar2) {
                    kVar.f12748b = true;
                }
                a(fVar4, i10, 0, fVar2, arrayList, kVar);
            }
            for (f fVar5 : mVar.f12765i.f12742l) {
                if (fVar5 == fVar2) {
                    kVar.f12748b = true;
                }
                a(fVar5, i10, 1, fVar2, arrayList, kVar);
            }
            if (i10 == 1 && (mVar instanceof l)) {
                for (f fVar6 : ((l) mVar).f12754k.f12742l) {
                    a(fVar6, i10, 2, fVar2, arrayList, kVar);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
        if (r2.f12447m == 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b(p0.f fVar) {
        int i10;
        e.b bVar;
        int i11;
        e.b bVar2;
        e eVar;
        p0.e eVar2;
        e.b[] bVarArr;
        e.b bVar3;
        g gVar;
        int v9;
        e.b bVar4;
        e.b bVar5;
        Iterator<p0.e> it = fVar.f12513w0.iterator();
        while (it.hasNext()) {
            p0.e next = it.next();
            e.b[] bVarArr2 = next.M;
            e.b bVar6 = bVarArr2[0];
            e.b bVar7 = bVarArr2[1];
            if (next.O() != 8) {
                if (next.f12455q < 1.0f && bVar6 == e.b.MATCH_CONSTRAINT) {
                    next.f12445l = 2;
                }
                if (next.f12461t < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    next.f12447m = 2;
                }
                if (next.t() > 0.0f) {
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        next.f12445l = 3;
                    } else {
                        if (bVar7 != bVar8 || (bVar6 != e.b.WRAP_CONTENT && bVar6 != e.b.FIXED)) {
                            if (bVar6 == bVar8 && bVar7 == bVar8) {
                                if (next.f12445l == 0) {
                                    next.f12445l = 3;
                                }
                            }
                        }
                        next.f12447m = 3;
                    }
                }
                e.b bVar9 = e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && next.f12445l == 1 && (next.B.f12417d == null || next.D.f12417d == null)) {
                    bVar6 = e.b.WRAP_CONTENT;
                }
                e.b bVar10 = bVar6;
                if (bVar7 == bVar9 && next.f12447m == 1 && (next.C.f12417d == null || next.E.f12417d == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                e.b bVar11 = bVar7;
                j jVar = next.f12431e;
                jVar.f12760d = bVar10;
                int i12 = next.f12445l;
                jVar.f12757a = i12;
                l lVar = next.f12433f;
                lVar.f12760d = bVar11;
                int i13 = next.f12447m;
                lVar.f12757a = i13;
                e.b bVar12 = e.b.MATCH_PARENT;
                if ((bVar10 == bVar12 || bVar10 == e.b.FIXED || bVar10 == e.b.WRAP_CONTENT) && (bVar11 == bVar12 || bVar11 == e.b.FIXED || bVar11 == e.b.WRAP_CONTENT)) {
                    int P = next.P();
                    if (bVar10 == bVar12) {
                        i10 = (fVar.P() - next.B.f12418e) - next.D.f12418e;
                        bVar = e.b.FIXED;
                    } else {
                        i10 = P;
                        bVar = bVar10;
                    }
                    int v10 = next.v();
                    if (bVar11 == bVar12) {
                        i11 = (fVar.v() - next.C.f12418e) - next.E.f12418e;
                        bVar2 = e.b.FIXED;
                    } else {
                        i11 = v10;
                        bVar2 = bVar11;
                    }
                    eVar = this;
                    eVar2 = next;
                } else {
                    if (bVar10 == bVar9 && (bVar11 == (bVar5 = e.b.WRAP_CONTENT) || bVar11 == e.b.FIXED)) {
                        if (i12 == 3) {
                            if (bVar11 == bVar5) {
                                l(next, bVar5, 0, bVar5, 0);
                            }
                            i11 = next.v();
                            i10 = (int) ((i11 * next.Q) + 0.5f);
                            bVar2 = e.b.FIXED;
                            eVar = this;
                            eVar2 = next;
                            bVar = bVar2;
                        } else if (i12 == 1) {
                            l(next, bVar5, 0, bVar11, 0);
                            gVar = next.f12431e.f12761e;
                            v9 = next.P();
                            gVar.f12743m = v9;
                        } else if (i12 == 2) {
                            e.b bVar13 = fVar.M[0];
                            bVar5 = e.b.FIXED;
                            if (bVar13 == bVar5 || bVar13 == bVar12) {
                                i10 = (int) ((next.f12455q * fVar.P()) + 0.5f);
                                i11 = next.v();
                                eVar = this;
                                eVar2 = next;
                                bVar = bVar5;
                                bVar2 = bVar11;
                            }
                        } else {
                            p0.d[] dVarArr = next.J;
                            if (dVarArr[0].f12417d == null || dVarArr[1].f12417d == null) {
                                i10 = 0;
                                i11 = 0;
                                eVar = this;
                                eVar2 = next;
                                bVar = bVar5;
                                bVar2 = bVar11;
                            }
                        }
                    }
                    if (bVar11 == bVar9 && (bVar10 == (bVar4 = e.b.WRAP_CONTENT) || bVar10 == e.b.FIXED)) {
                        if (i13 == 3) {
                            if (bVar10 == bVar4) {
                                l(next, bVar4, 0, bVar4, 0);
                            }
                            i10 = next.P();
                            float f10 = next.Q;
                            if (next.u() == -1) {
                                f10 = 1.0f / f10;
                            }
                            i11 = (int) ((i10 * f10) + 0.5f);
                            bVar2 = e.b.FIXED;
                            eVar = this;
                            eVar2 = next;
                            bVar = bVar2;
                        } else if (i13 == 1) {
                            l(next, bVar10, 0, bVar4, 0);
                            gVar = next.f12433f.f12761e;
                            v9 = next.v();
                            gVar.f12743m = v9;
                        } else if (i13 == 2) {
                            e.b bVar14 = fVar.M[1];
                            e.b bVar15 = e.b.FIXED;
                            if (bVar14 == bVar15 || bVar14 == bVar12) {
                                float f11 = next.f12461t;
                                i10 = next.P();
                                eVar = this;
                                eVar2 = next;
                                bVar = bVar10;
                                bVar2 = bVar15;
                                i11 = (int) ((f11 * fVar.v()) + 0.5f);
                            }
                        } else {
                            p0.d[] dVarArr2 = next.J;
                            if (dVarArr2[2].f12417d == null || dVarArr2[3].f12417d == null) {
                                i10 = 0;
                                i11 = 0;
                                eVar = this;
                                eVar2 = next;
                                bVar = bVar4;
                                bVar2 = bVar11;
                            }
                        }
                    }
                    if (bVar10 == bVar9 && bVar11 == bVar9) {
                        if (i12 == 1 || i13 == 1) {
                            e.b bVar16 = e.b.WRAP_CONTENT;
                            l(next, bVar16, 0, bVar16, 0);
                            next.f12431e.f12761e.f12743m = next.P();
                            gVar = next.f12433f.f12761e;
                            v9 = next.v();
                            gVar.f12743m = v9;
                        } else if (i13 == 2 && i12 == 2 && ((bVar3 = (bVarArr = fVar.M)[0]) == (bVar2 = e.b.FIXED) || bVar3 == bVar2)) {
                            e.b bVar17 = bVarArr[1];
                            if (bVar17 == bVar2 || bVar17 == bVar2) {
                                float f12 = next.f12455q;
                                float f13 = next.f12461t;
                                i10 = (int) ((f12 * fVar.P()) + 0.5f);
                                i11 = (int) ((f13 * fVar.v()) + 0.5f);
                                eVar = this;
                                eVar2 = next;
                                bVar = bVar2;
                            }
                        }
                    }
                }
                eVar.l(eVar2, bVar, i10, bVar2, i11);
                next.f12431e.f12761e.d(next.P());
                next.f12433f.f12761e.d(next.v());
            }
            next.f12423a = true;
        }
        return false;
    }

    private int e(p0.f fVar, int i10) {
        int size = this.f12730i.size();
        long j10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            j10 = Math.max(j10, this.f12730i.get(i11).b(fVar, i10));
        }
        return (int) j10;
    }

    private void i(m mVar, int i10, ArrayList<k> arrayList) {
        for (d dVar : mVar.f12764h.f12741k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, mVar.f12765i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f12764h, i10, 0, mVar.f12765i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f12765i.f12741k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, mVar.f12764h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f12765i, i10, 1, mVar.f12764h, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((l) mVar).f12754k.f12741k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i10, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(p0.e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        b.a aVar = this.f12729h;
        aVar.f12710a = bVar;
        aVar.f12711b = bVar2;
        aVar.f12712c = i10;
        aVar.f12713d = i11;
        this.f12728g.b(eVar, aVar);
        eVar.E0(this.f12729h.f12714e);
        eVar.h0(this.f12729h.f12715f);
        eVar.g0(this.f12729h.f12717h);
        eVar.b0(this.f12729h.f12716g);
    }

    public void c() {
        d(this.f12726e);
        this.f12730i.clear();
        k.f12746h = 0;
        i(this.f12722a.f12431e, 0, this.f12730i);
        i(this.f12722a.f12433f, 1, this.f12730i);
        this.f12723b = false;
    }

    public void d(ArrayList<m> arrayList) {
        m hVar;
        arrayList.clear();
        this.f12725d.f12431e.f();
        this.f12725d.f12433f.f();
        arrayList.add(this.f12725d.f12431e);
        arrayList.add(this.f12725d.f12433f);
        Iterator<p0.e> it = this.f12725d.f12513w0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            p0.e next = it.next();
            if (next instanceof p0.h) {
                hVar = new h(next);
            } else {
                if (next.V()) {
                    if (next.f12427c == null) {
                        next.f12427c = new c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f12427c);
                } else {
                    arrayList.add(next.f12431e);
                }
                if (next.X()) {
                    if (next.f12429d == null) {
                        next.f12429d = new c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f12429d);
                } else {
                    arrayList.add(next.f12433f);
                }
                if (next instanceof p0.j) {
                    hVar = new i(next);
                }
            }
            arrayList.add(hVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<m> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        Iterator<m> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m next2 = it3.next();
            if (next2.f12758b != this.f12725d) {
                next2.d();
            }
        }
    }

    public boolean f(boolean z9) {
        boolean z10;
        boolean z11 = true;
        boolean z12 = z9 & true;
        if (this.f12723b || this.f12724c) {
            Iterator<p0.e> it = this.f12722a.f12513w0.iterator();
            while (it.hasNext()) {
                p0.e next = it.next();
                next.f12423a = false;
                next.f12431e.r();
                next.f12433f.q();
            }
            p0.f fVar = this.f12722a;
            fVar.f12423a = false;
            fVar.f12431e.r();
            this.f12722a.f12433f.q();
            this.f12724c = false;
        }
        if (b(this.f12725d)) {
            return false;
        }
        this.f12722a.F0(0);
        this.f12722a.G0(0);
        e.b s9 = this.f12722a.s(0);
        e.b s10 = this.f12722a.s(1);
        if (this.f12723b) {
            c();
        }
        int Q = this.f12722a.Q();
        int R = this.f12722a.R();
        this.f12722a.f12431e.f12764h.d(Q);
        this.f12722a.f12433f.f12764h.d(R);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (s9 == bVar || s10 == bVar) {
            if (z12) {
                Iterator<m> it2 = this.f12726e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (!it2.next().m()) {
                        z12 = false;
                        break;
                    }
                }
            }
            if (z12 && s9 == e.b.WRAP_CONTENT) {
                this.f12722a.l0(e.b.FIXED);
                p0.f fVar2 = this.f12722a;
                fVar2.E0(e(fVar2, 0));
                p0.f fVar3 = this.f12722a;
                fVar3.f12431e.f12761e.d(fVar3.P());
            }
            if (z12 && s10 == e.b.WRAP_CONTENT) {
                this.f12722a.A0(e.b.FIXED);
                p0.f fVar4 = this.f12722a;
                fVar4.h0(e(fVar4, 1));
                p0.f fVar5 = this.f12722a;
                fVar5.f12433f.f12761e.d(fVar5.v());
            }
        }
        p0.f fVar6 = this.f12722a;
        e.b bVar2 = fVar6.M[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int P = fVar6.P() + Q;
            this.f12722a.f12431e.f12765i.d(P);
            this.f12722a.f12431e.f12761e.d(P - Q);
            m();
            p0.f fVar7 = this.f12722a;
            e.b bVar4 = fVar7.M[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int v9 = fVar7.v() + R;
                this.f12722a.f12433f.f12765i.d(v9);
                this.f12722a.f12433f.f12761e.d(v9 - R);
            }
            m();
            z10 = true;
        } else {
            z10 = false;
        }
        Iterator<m> it3 = this.f12726e.iterator();
        while (it3.hasNext()) {
            m next2 = it3.next();
            if (next2.f12758b != this.f12722a || next2.f12763g) {
                next2.e();
            }
        }
        Iterator<m> it4 = this.f12726e.iterator();
        while (it4.hasNext()) {
            m next3 = it4.next();
            if (z10 || next3.f12758b != this.f12722a) {
                if (!next3.f12764h.f12740j || ((!next3.f12765i.f12740j && !(next3 instanceof h)) || (!next3.f12761e.f12740j && !(next3 instanceof c) && !(next3 instanceof h)))) {
                    z11 = false;
                    break;
                }
            }
        }
        this.f12722a.l0(s9);
        this.f12722a.A0(s10);
        return z11;
    }

    public boolean g(boolean z9) {
        if (this.f12723b) {
            Iterator<p0.e> it = this.f12722a.f12513w0.iterator();
            while (it.hasNext()) {
                p0.e next = it.next();
                next.f12423a = false;
                j jVar = next.f12431e;
                jVar.f12761e.f12740j = false;
                jVar.f12763g = false;
                jVar.r();
                l lVar = next.f12433f;
                lVar.f12761e.f12740j = false;
                lVar.f12763g = false;
                lVar.q();
            }
            p0.f fVar = this.f12722a;
            fVar.f12423a = false;
            j jVar2 = fVar.f12431e;
            jVar2.f12761e.f12740j = false;
            jVar2.f12763g = false;
            jVar2.r();
            l lVar2 = this.f12722a.f12433f;
            lVar2.f12761e.f12740j = false;
            lVar2.f12763g = false;
            lVar2.q();
            c();
        }
        if (b(this.f12725d)) {
            return false;
        }
        this.f12722a.F0(0);
        this.f12722a.G0(0);
        this.f12722a.f12431e.f12764h.d(0);
        this.f12722a.f12433f.f12764h.d(0);
        return true;
    }

    public boolean h(boolean z9, int i10) {
        boolean z10;
        e.b bVar;
        g gVar;
        int v9;
        boolean z11 = true;
        boolean z12 = z9 & true;
        e.b s9 = this.f12722a.s(0);
        e.b s10 = this.f12722a.s(1);
        int Q = this.f12722a.Q();
        int R = this.f12722a.R();
        if (z12 && (s9 == (bVar = e.b.WRAP_CONTENT) || s10 == bVar)) {
            Iterator<m> it = this.f12726e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m next = it.next();
                if (next.f12762f == i10 && !next.m()) {
                    z12 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z12 && s9 == e.b.WRAP_CONTENT) {
                    this.f12722a.l0(e.b.FIXED);
                    p0.f fVar = this.f12722a;
                    fVar.E0(e(fVar, 0));
                    p0.f fVar2 = this.f12722a;
                    gVar = fVar2.f12431e.f12761e;
                    v9 = fVar2.P();
                    gVar.d(v9);
                }
            } else if (z12 && s10 == e.b.WRAP_CONTENT) {
                this.f12722a.A0(e.b.FIXED);
                p0.f fVar3 = this.f12722a;
                fVar3.h0(e(fVar3, 1));
                p0.f fVar4 = this.f12722a;
                gVar = fVar4.f12433f.f12761e;
                v9 = fVar4.v();
                gVar.d(v9);
            }
        }
        p0.f fVar5 = this.f12722a;
        if (i10 == 0) {
            e.b bVar2 = fVar5.M[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int P = fVar5.P() + Q;
                this.f12722a.f12431e.f12765i.d(P);
                this.f12722a.f12431e.f12761e.d(P - Q);
                z10 = true;
            }
            z10 = false;
        } else {
            e.b bVar3 = fVar5.M[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int v10 = fVar5.v() + R;
                this.f12722a.f12433f.f12765i.d(v10);
                this.f12722a.f12433f.f12761e.d(v10 - R);
                z10 = true;
            }
            z10 = false;
        }
        m();
        Iterator<m> it2 = this.f12726e.iterator();
        while (it2.hasNext()) {
            m next2 = it2.next();
            if (next2.f12762f == i10 && (next2.f12758b != this.f12722a || next2.f12763g)) {
                next2.e();
            }
        }
        Iterator<m> it3 = this.f12726e.iterator();
        while (it3.hasNext()) {
            m next3 = it3.next();
            if (next3.f12762f == i10 && (z10 || next3.f12758b != this.f12722a)) {
                if (!next3.f12764h.f12740j || !next3.f12765i.f12740j || (!(next3 instanceof c) && !next3.f12761e.f12740j)) {
                    z11 = false;
                    break;
                }
            }
        }
        this.f12722a.l0(s9);
        this.f12722a.A0(s10);
        return z11;
    }

    public void j() {
        this.f12723b = true;
    }

    public void k() {
        this.f12724c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m() {
        g gVar;
        int P;
        g gVar2;
        int P2;
        g gVar3;
        Iterator<p0.e> it = this.f12722a.f12513w0.iterator();
        while (it.hasNext()) {
            p0.e next = it.next();
            if (!next.f12423a) {
                e.b[] bVarArr = next.M;
                boolean z9 = false;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i10 = next.f12445l;
                int i11 = next.f12447m;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z10 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z9 = true;
                }
                g gVar4 = next.f12431e.f12761e;
                boolean z11 = gVar4.f12740j;
                g gVar5 = next.f12433f.f12761e;
                boolean z12 = gVar5.f12740j;
                if (z11 && z12) {
                    e.b bVar4 = e.b.FIXED;
                    l(next, bVar4, gVar4.f12737g, bVar4, gVar5.f12737g);
                } else if (z11 && z9) {
                    l(next, e.b.FIXED, gVar4.f12737g, bVar3, gVar5.f12737g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        gVar2 = next.f12433f.f12761e;
                        P2 = next.v();
                        gVar2.f12743m = P2;
                        if (!next.f12423a) {
                            gVar3.d(next.n());
                        }
                    } else {
                        gVar = next.f12433f.f12761e;
                        P = next.v();
                        gVar.d(P);
                    }
                } else {
                    if (z12 && z10) {
                        l(next, bVar3, gVar4.f12737g, e.b.FIXED, gVar5.f12737g);
                        if (bVar == e.b.MATCH_CONSTRAINT) {
                            gVar2 = next.f12431e.f12761e;
                            P2 = next.P();
                            gVar2.f12743m = P2;
                        } else {
                            gVar = next.f12431e.f12761e;
                            P = next.P();
                            gVar.d(P);
                        }
                    }
                    if (!next.f12423a && (gVar3 = next.f12433f.f12755l) != null) {
                        gVar3.d(next.n());
                    }
                }
                next.f12423a = true;
                if (!next.f12423a) {
                }
            }
        }
    }

    public void n(b.InterfaceC0196b interfaceC0196b) {
        this.f12728g = interfaceC0196b;
    }
}
