package z1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r0;
import java.util.ArrayList;
import java.util.List;
import z1.l;
@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class e extends r0 {

    /* loaded from: classes.dex */
    class a extends l.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f16671a;

        a(Rect rect) {
            this.f16671a = rect;
        }
    }

    /* loaded from: classes.dex */
    class b implements l.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f16673a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f16674b;

        b(View view, ArrayList arrayList) {
            this.f16673a = view;
            this.f16674b = arrayList;
        }

        @Override // z1.l.f
        public void a(l lVar) {
        }

        @Override // z1.l.f
        public void b(l lVar) {
        }

        @Override // z1.l.f
        public void c(l lVar) {
            lVar.V(this);
            this.f16673a.setVisibility(8);
            int size = this.f16674b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f16674b.get(i10)).setVisibility(0);
            }
        }

        @Override // z1.l.f
        public void d(l lVar) {
        }

        @Override // z1.l.f
        public void e(l lVar) {
        }
    }

    /* loaded from: classes.dex */
    class c extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f16676a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f16677b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f16678c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ArrayList f16679d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f16680e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ArrayList f16681f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f16676a = obj;
            this.f16677b = arrayList;
            this.f16678c = obj2;
            this.f16679d = arrayList2;
            this.f16680e = obj3;
            this.f16681f = arrayList3;
        }

        @Override // z1.m, z1.l.f
        public void a(l lVar) {
            Object obj = this.f16676a;
            if (obj != null) {
                e.this.w(obj, this.f16677b, null);
            }
            Object obj2 = this.f16678c;
            if (obj2 != null) {
                e.this.w(obj2, this.f16679d, null);
            }
            Object obj3 = this.f16680e;
            if (obj3 != null) {
                e.this.w(obj3, this.f16681f, null);
            }
        }

        @Override // z1.l.f
        public void c(l lVar) {
            lVar.V(this);
        }
    }

    /* loaded from: classes.dex */
    class d extends l.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f16683a;

        d(Rect rect) {
            this.f16683a = rect;
        }
    }

    private static boolean v(l lVar) {
        return (r0.i(lVar.F()) && r0.i(lVar.G()) && r0.i(lVar.H())) ? false : true;
    }

    @Override // androidx.fragment.app.r0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((l) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.r0
    public void b(Object obj, ArrayList<View> arrayList) {
        l lVar = (l) obj;
        if (lVar == null) {
            return;
        }
        int i10 = 0;
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            int n02 = pVar.n0();
            while (i10 < n02) {
                b(pVar.m0(i10), arrayList);
                i10++;
            }
        } else if (v(lVar) || !r0.i(lVar.I())) {
        } else {
            int size = arrayList.size();
            while (i10 < size) {
                lVar.d(arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.r0
    public void c(ViewGroup viewGroup, Object obj) {
        n.a(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.r0
    public boolean e(Object obj) {
        return obj instanceof l;
    }

    @Override // androidx.fragment.app.r0
    public Object f(Object obj) {
        if (obj != null) {
            return ((l) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.r0
    public Object j(Object obj, Object obj2, Object obj3) {
        l lVar = (l) obj;
        l lVar2 = (l) obj2;
        l lVar3 = (l) obj3;
        if (lVar != null && lVar2 != null) {
            lVar = new p().k0(lVar).k0(lVar2).s0(1);
        } else if (lVar == null) {
            lVar = lVar2 != null ? lVar2 : null;
        }
        if (lVar3 != null) {
            p pVar = new p();
            if (lVar != null) {
                pVar.k0(lVar);
            }
            pVar.k0(lVar3);
            return pVar;
        }
        return lVar;
    }

    @Override // androidx.fragment.app.r0
    public Object k(Object obj, Object obj2, Object obj3) {
        p pVar = new p();
        if (obj != null) {
            pVar.k0((l) obj);
        }
        if (obj2 != null) {
            pVar.k0((l) obj2);
        }
        if (obj3 != null) {
            pVar.k0((l) obj3);
        }
        return pVar;
    }

    @Override // androidx.fragment.app.r0
    public void m(Object obj, View view, ArrayList<View> arrayList) {
        ((l) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.r0
    public void n(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((l) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.r0
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((l) obj).b0(new d(rect));
        }
    }

    @Override // androidx.fragment.app.r0
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((l) obj).b0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.r0
    public void s(Object obj, View view, ArrayList<View> arrayList) {
        p pVar = (p) obj;
        List<View> I = pVar.I();
        I.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            r0.d(I, arrayList.get(i10));
        }
        I.add(view);
        arrayList.add(view);
        b(pVar, arrayList);
    }

    @Override // androidx.fragment.app.r0
    public void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        p pVar = (p) obj;
        if (pVar != null) {
            pVar.I().clear();
            pVar.I().addAll(arrayList2);
            w(pVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.r0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        p pVar = new p();
        pVar.k0((l) obj);
        return pVar;
    }

    public void w(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        l lVar = (l) obj;
        int i10 = 0;
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            int n02 = pVar.n0();
            while (i10 < n02) {
                w(pVar.m0(i10), arrayList, arrayList2);
                i10++;
            }
        } else if (!v(lVar)) {
            List<View> I = lVar.I();
            if (I.size() == arrayList.size() && I.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size) {
                    lVar.d(arrayList2.get(i10));
                    i10++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    lVar.W(arrayList.get(size2));
                }
            }
        }
    }
}
