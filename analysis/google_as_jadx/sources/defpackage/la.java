package defpackage;

import android.os.Trace;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: la  reason: default package */
/* loaded from: classes.dex */
public final class la {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    int e;
    public final /* synthetic */ RecyclerView f;
    ud g;

    public la(RecyclerView recyclerView) {
        this.f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = 2;
    }

    public final int a(int i) {
        if (i >= 0 && i < this.f.K.a()) {
            RecyclerView recyclerView = this.f;
            if (!recyclerView.K.g) {
                return i;
            }
            return recyclerView.g.a(i);
        }
        throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + this.f.K.a() + this.f.j());
    }

    public final View b(int i) {
        return o(i, Long.MAX_VALUE).a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(lk lkVar, boolean z) {
        vu vuVar;
        RecyclerView.s(lkVar);
        RecyclerView recyclerView = this.f;
        View view = lkVar.a;
        lm lmVar = recyclerView.P;
        if (lmVar != null) {
            vu j = lmVar.j();
            if (j instanceof ll) {
                vuVar = (vu) ((ll) j).b.remove(view);
            } else {
                vuVar = null;
            }
            wt.g(view, vuVar);
        }
        if (z) {
            int size = this.f.o.size();
            for (int i = 0; i < size; i++) {
                ((lb) this.f.o.get(i)).a();
            }
            kp kpVar = this.f.m;
            if (kpVar != null) {
                kpVar.aX(lkVar);
            }
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2.K != null) {
                recyclerView2.U.k(lkVar);
            }
        }
        lkVar.r = null;
        lkVar.q = null;
        ud p = p();
        int i2 = lkVar.f;
        ArrayList arrayList = p.e(i2).a;
        int i3 = ((kz) ((SparseArray) p.c).get(i2)).b;
        if (arrayList.size() >= 5) {
            ws.d(lkVar.a);
            return;
        }
        lkVar.l();
        arrayList.add(lkVar);
    }

    public final void d() {
        this.a.clear();
        h();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Set, java.lang.Object] */
    public final void e() {
        RecyclerView recyclerView;
        kp kpVar;
        ud udVar = this.g;
        if (udVar != null && (kpVar = (recyclerView = this.f).m) != null && recyclerView.s) {
            udVar.b.add(kpVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set, java.lang.Object] */
    public final void f(kp kpVar, boolean z) {
        ud udVar = this.g;
        if (udVar != null) {
            udVar.b.remove(kpVar);
            if (udVar.b.size() == 0 && !z) {
                for (int i = 0; i < ((SparseArray) udVar.c).size(); i++) {
                    SparseArray sparseArray = (SparseArray) udVar.c;
                    ArrayList arrayList = ((kz) sparseArray.get(sparseArray.keyAt(i))).a;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ws.d(((lk) arrayList.get(i2)).a);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(View view) {
        lk g = RecyclerView.g(view);
        g.m = null;
        g.n = false;
        g.i();
        k(g);
    }

    public final void h() {
        int size = this.c.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i(size);
        }
        this.c.clear();
        if (RecyclerView.b) {
            this.f.J.b();
        }
    }

    public final void i(int i) {
        int i2 = RecyclerView.W;
        c((lk) this.c.get(i), true);
        this.c.remove(i);
    }

    public final void j(View view) {
        lk g = RecyclerView.g(view);
        if (g.x()) {
            this.f.removeDetachedView(view, false);
        }
        if (g.w()) {
            g.p();
        } else if (g.B()) {
            g.i();
        }
        k(g);
        if (this.f.E != null && !g.u()) {
            this.f.E.d(g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(lk lkVar) {
        boolean z;
        kp kpVar;
        boolean z2;
        boolean z3 = true;
        boolean z4 = false;
        if (!lkVar.w() && lkVar.a.getParent() == null) {
            if (!lkVar.x()) {
                if (!lkVar.A()) {
                    if ((lkVar.j & 16) == 0) {
                        View view = lkVar.a;
                        int i = wt.a;
                        if (view.hasTransientState()) {
                            z = true;
                            kpVar = this.f.m;
                            if (kpVar != null && z) {
                                kpVar.m(lkVar);
                            }
                            if (!lkVar.u()) {
                                if (this.e > 0 && !lkVar.q(526)) {
                                    int size = this.c.size();
                                    if (size >= this.e && size > 0) {
                                        i(0);
                                        size--;
                                    }
                                    if (RecyclerView.b && size > 0 && !this.f.J.d(lkVar.c)) {
                                        do {
                                            size--;
                                            if (size < 0) {
                                                break;
                                            }
                                        } while (this.f.J.d(((lk) this.c.get(size)).c));
                                        size++;
                                    }
                                    this.c.add(size, lkVar);
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    c(lkVar, true);
                                } else {
                                    z3 = false;
                                }
                                z4 = z2;
                            } else {
                                z3 = false;
                            }
                            this.f.U.k(lkVar);
                            if (z4 && !z3 && z) {
                                ws.d(lkVar.a);
                                lkVar.r = null;
                                lkVar.q = null;
                                return;
                            }
                            return;
                        }
                    }
                    z = false;
                    kpVar = this.f.m;
                    if (kpVar != null) {
                        kpVar.m(lkVar);
                    }
                    if (!lkVar.u()) {
                    }
                    this.f.U.k(lkVar);
                    if (z4) {
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(this.f.j()));
            }
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + lkVar + this.f.j());
        }
        StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
        sb.append(lkVar.w());
        sb.append(" isAttached:");
        if (lkVar.a.getParent() == null) {
            z3 = false;
        }
        sb.append(z3);
        sb.append(this.f.j());
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l(View view) {
        kt ktVar;
        lk g = RecyclerView.g(view);
        if (!g.q(12) && g.y() && (ktVar = this.f.E) != null && g.d().isEmpty() && ktVar.a && !g.t()) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            g.o(this, true);
            this.b.add(g);
            return;
        }
        if (g.t() && !g.v()) {
            RecyclerView recyclerView = this.f;
            if (!recyclerView.m.b) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.j()));
            }
        }
        g.o(this, false);
        this.a.add(g);
    }

    public final void m(lk lkVar) {
        if (lkVar.n) {
            this.b.remove(lkVar);
        } else {
            this.a.remove(lkVar);
        }
        lkVar.m = null;
        lkVar.n = false;
        lkVar.i();
    }

    public final void n() {
        int i;
        kw kwVar = this.f.n;
        if (kwVar != null) {
            i = kwVar.y;
        } else {
            i = 0;
        }
        this.e = i + 2;
        int size = this.c.size();
        while (true) {
            size--;
            if (size >= 0 && this.c.size() > this.e) {
                i(size);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f4, code lost:
        if (r8.e != r9.bb(r8.c)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0458, code lost:
        if ((r6 + r9) >= r20) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ba, code lost:
        if (r18.f.K.g == false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lk o(int i, long j) {
        boolean z;
        lk lkVar;
        boolean z2;
        boolean z3;
        boolean z4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        RecyclerView h;
        lk lkVar2;
        View view;
        lk lkVar3;
        int size;
        int a;
        if (i >= 0 && i < this.f.K.a()) {
            if (this.f.K.g) {
                ArrayList arrayList = this.b;
                if (arrayList != null && (size = arrayList.size()) != 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            lkVar = (lk) this.b.get(i2);
                            if (!lkVar.B() && lkVar.c() == i) {
                                lkVar.f(32);
                                break;
                            }
                            i2++;
                        } else {
                            RecyclerView recyclerView = this.f;
                            if (recyclerView.m.b && (a = recyclerView.g.a(i)) > 0 && a < this.f.m.b()) {
                                long bb = this.f.m.bb(a);
                                for (int i3 = 0; i3 < size; i3++) {
                                    lk lkVar4 = (lk) this.b.get(i3);
                                    if (!lkVar4.B() && lkVar4.e == bb) {
                                        lkVar4.f(32);
                                        lkVar = lkVar4;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (lkVar == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                lkVar = null;
                if (lkVar == null) {
                }
            } else {
                z = false;
                lkVar = null;
            }
            if (lkVar == null) {
                int size2 = this.a.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    lkVar3 = (lk) this.a.get(i4);
                    if (!lkVar3.B() && lkVar3.c() == i && !lkVar3.t() && (this.f.K.g || !lkVar3.v())) {
                        lkVar3.f(32);
                        break;
                    }
                }
                ik ikVar = this.f.h;
                int size3 = ikVar.b.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size3) {
                        view = (View) ikVar.b.get(i5);
                        pac pacVar = ikVar.e;
                        lk g = RecyclerView.g(view);
                        if (g.c() == i && !g.t() && !g.v()) {
                            break;
                        }
                        i5++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null) {
                    RecyclerView recyclerView2 = this.f;
                    lk g2 = RecyclerView.g(view);
                    ik ikVar2 = recyclerView2.h;
                    int I = ikVar2.e.I(view);
                    if (I >= 0) {
                        if (ikVar2.a.f(I)) {
                            ikVar2.a.b(I);
                            ikVar2.l(view);
                            int d = this.f.h.d(view);
                            if (d != -1) {
                                this.f.h.i(d);
                                l(view);
                                g2.f(8224);
                                lkVar = g2;
                            } else {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + g2 + this.f.j());
                            }
                        } else {
                            Objects.toString(view);
                            throw new RuntimeException("trying to unhide a view that was not hidden".concat(view.toString()));
                        }
                    } else {
                        Objects.toString(view);
                        throw new IllegalArgumentException("view is not a child, cannot hide ".concat(view.toString()));
                    }
                } else {
                    int size4 = this.c.size();
                    for (int i6 = 0; i6 < size4; i6++) {
                        lkVar3 = (lk) this.c.get(i6);
                        if (!lkVar3.t() && lkVar3.c() == i && !lkVar3.r()) {
                            this.c.remove(i6);
                            lkVar = lkVar3;
                        }
                    }
                    lkVar = null;
                }
                if (lkVar != null) {
                    if (!lkVar.v()) {
                        int i7 = lkVar.c;
                        if (i7 >= 0 && i7 < this.f.m.b()) {
                            RecyclerView recyclerView3 = this.f;
                            if (recyclerView3.K.g || recyclerView3.m.ba(lkVar.c) == lkVar.f) {
                                kp kpVar = this.f.m;
                                if (kpVar.b) {
                                }
                                z = true;
                            }
                            lkVar.f(4);
                            if (lkVar.w()) {
                                this.f.removeDetachedView(lkVar.a, false);
                                lkVar.p();
                            } else if (lkVar.B()) {
                                lkVar.i();
                            }
                            k(lkVar);
                            lkVar = null;
                        } else {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + lkVar + this.f.j());
                        }
                    }
                }
            }
            if (lkVar == null) {
                int a2 = this.f.g.a(i);
                if (a2 >= 0 && a2 < this.f.m.b()) {
                    int ba = this.f.m.ba(a2);
                    kp kpVar2 = this.f.m;
                    if (kpVar2.b) {
                        long bb2 = kpVar2.bb(a2);
                        int size5 = this.a.size() - 1;
                        while (true) {
                            if (size5 >= 0) {
                                lkVar = (lk) this.a.get(size5);
                                if (lkVar.e == bb2 && !lkVar.B()) {
                                    if (ba == lkVar.f) {
                                        lkVar.f(32);
                                        if (lkVar.v() && !this.f.K.g) {
                                            lkVar.m(2, 14);
                                        }
                                    } else {
                                        this.a.remove(size5);
                                        this.f.removeDetachedView(lkVar.a, false);
                                        g(lkVar.a);
                                    }
                                }
                                size5--;
                            } else {
                                int size6 = this.c.size() - 1;
                                while (true) {
                                    if (size6 < 0) {
                                        break;
                                    }
                                    lk lkVar5 = (lk) this.c.get(size6);
                                    if (lkVar5.e != bb2 || lkVar5.r()) {
                                        size6--;
                                    } else if (ba == lkVar5.f) {
                                        this.c.remove(size6);
                                        lkVar = lkVar5;
                                    } else {
                                        i(size6);
                                    }
                                }
                                lkVar = null;
                            }
                        }
                        if (lkVar != null) {
                            lkVar.c = a2;
                            z = true;
                        }
                    }
                    if (lkVar == null) {
                        kz kzVar = (kz) ((SparseArray) p().c).get(ba);
                        if (kzVar != null && !kzVar.a.isEmpty()) {
                            ArrayList arrayList2 = kzVar.a;
                            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                                if (!((lk) arrayList2.get(size7)).r()) {
                                    lkVar2 = (lk) arrayList2.remove(size7);
                                    break;
                                }
                            }
                        }
                        lkVar2 = null;
                        if (lkVar2 != null) {
                            lkVar2.l();
                        }
                        lkVar = lkVar2;
                    }
                    if (lkVar == null) {
                        int i8 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
                        long ak = RecyclerView.ak();
                        if (i8 != 0) {
                            long j2 = this.g.e(ba).c;
                            if (j2 != 0 && j2 + ak >= j) {
                                return null;
                            }
                        }
                        RecyclerView recyclerView4 = this.f;
                        kp kpVar3 = recyclerView4.m;
                        try {
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(ba)));
                            }
                            lk e = kpVar3.e(recyclerView4, ba);
                            if (e.a.getParent() == null) {
                                e.f = ba;
                                Trace.endSection();
                                if (RecyclerView.b && (h = RecyclerView.h(e.a)) != null) {
                                    e.b = new WeakReference(h);
                                }
                                kz e2 = this.g.e(ba);
                                e2.c = ud.f(e2.c, RecyclerView.ak() - ak);
                                lkVar = e;
                            } else {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                } else {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + a2 + ").state:" + this.f.K.a() + this.f.j());
                }
            }
            if (z && !this.f.K.g && lkVar.q(8192)) {
                lkVar.m(0, 8192);
                if (this.f.K.j) {
                    kt.j(lkVar);
                    lkVar.d();
                    this.f.aq(lkVar, kt.k(lkVar));
                }
            }
            if (this.f.K.g && lkVar.s()) {
                lkVar.g = i;
            } else if (!lkVar.s() || lkVar.z() || lkVar.t()) {
                int a3 = this.f.g.a(i);
                lkVar.r = null;
                lkVar.q = this.f;
                int i9 = lkVar.f;
                int i10 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
                long ak2 = RecyclerView.ak();
                if (i10 != 0) {
                    long j3 = this.g.e(i9).d;
                    if (j3 != 0) {
                    }
                }
                if (lkVar.x()) {
                    RecyclerView recyclerView5 = this.f;
                    recyclerView5.attachViewToParent(lkVar.a, recyclerView5.getChildCount(), lkVar.a.getLayoutParams());
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.f.m.n(lkVar, a3);
                if (z2) {
                    this.f.detachViewFromParent(lkVar.a);
                }
                kz e3 = this.g.e(lkVar.f);
                e3.d = ud.f(e3.d, RecyclerView.ak() - ak2);
                if (this.f.ag()) {
                    View view2 = lkVar.a;
                    if (view2.getImportantForAccessibility() == 0) {
                        z3 = true;
                        view2.setImportantForAccessibility(1);
                    } else {
                        z3 = true;
                    }
                    lm lmVar = this.f.P;
                    if (lmVar != null) {
                        vu j4 = lmVar.j();
                        if (j4 instanceof ll) {
                            ll llVar = (ll) j4;
                            vu b = wt.b(view2);
                            if (b != null && b != llVar) {
                                llVar.b.put(view2, b);
                            }
                        }
                        wt.g(view2, j4);
                    }
                } else {
                    z3 = true;
                }
                if (this.f.K.g) {
                    lkVar.g = i;
                }
                z4 = z3;
                layoutParams = lkVar.a.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams2 = this.f.generateDefaultLayoutParams();
                    lkVar.a.setLayoutParams(layoutParams2);
                } else if (!this.f.checkLayoutParams(layoutParams)) {
                    layoutParams2 = this.f.generateLayoutParams(layoutParams);
                    lkVar.a.setLayoutParams(layoutParams2);
                } else {
                    layoutParams2 = (kx) layoutParams;
                }
                kx kxVar = (kx) layoutParams2;
                kxVar.c = lkVar;
                kxVar.f = (z || !z4) ? false : false;
                return lkVar;
            }
            z4 = false;
            z3 = true;
            layoutParams = lkVar.a.getLayoutParams();
            if (layoutParams != null) {
            }
            kx kxVar2 = (kx) layoutParams2;
            kxVar2.c = lkVar;
            if (z) {
            }
            kxVar2.f = (z || !z4) ? false : false;
            return lkVar;
        }
        throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + this.f.K.a() + this.f.j());
    }

    public final ud p() {
        if (this.g == null) {
            this.g = new ud();
            e();
        }
        return this.g;
    }
}
