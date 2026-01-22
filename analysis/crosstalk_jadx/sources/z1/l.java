package z1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.core.view.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class l implements Cloneable {
    private static final int[] K = {2, 1, 3, 4};
    private static final g L = new a();
    private static ThreadLocal<l0.a<Animator, d>> M = new ThreadLocal<>();
    private e H;
    private l0.a<String, String> I;

    /* renamed from: x  reason: collision with root package name */
    private ArrayList<s> f16711x;

    /* renamed from: y  reason: collision with root package name */
    private ArrayList<s> f16712y;

    /* renamed from: e  reason: collision with root package name */
    private String f16692e = getClass().getName();

    /* renamed from: f  reason: collision with root package name */
    private long f16693f = -1;

    /* renamed from: g  reason: collision with root package name */
    long f16694g = -1;

    /* renamed from: h  reason: collision with root package name */
    private TimeInterpolator f16695h = null;

    /* renamed from: i  reason: collision with root package name */
    ArrayList<Integer> f16696i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    ArrayList<View> f16697j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private ArrayList<String> f16698k = null;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<Class<?>> f16699l = null;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<Integer> f16700m = null;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<View> f16701n = null;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<Class<?>> f16702o = null;

    /* renamed from: p  reason: collision with root package name */
    private ArrayList<String> f16703p = null;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<Integer> f16704q = null;

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<View> f16705r = null;

    /* renamed from: s  reason: collision with root package name */
    private ArrayList<Class<?>> f16706s = null;

    /* renamed from: t  reason: collision with root package name */
    private t f16707t = new t();

    /* renamed from: u  reason: collision with root package name */
    private t f16708u = new t();

    /* renamed from: v  reason: collision with root package name */
    p f16709v = null;

    /* renamed from: w  reason: collision with root package name */
    private int[] f16710w = K;

    /* renamed from: z  reason: collision with root package name */
    private ViewGroup f16713z = null;
    boolean A = false;
    ArrayList<Animator> B = new ArrayList<>();
    private int C = 0;
    private boolean D = false;
    private boolean E = false;
    private ArrayList<f> F = null;
    private ArrayList<Animator> G = new ArrayList<>();
    private g J = L;

    /* loaded from: classes.dex */
    static class a extends g {
        a() {
        }

        @Override // z1.g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l0.a f16714a;

        b(l0.a aVar) {
            this.f16714a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f16714a.remove(animator);
            l.this.B.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.B.add(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.v();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        View f16717a;

        /* renamed from: b  reason: collision with root package name */
        String f16718b;

        /* renamed from: c  reason: collision with root package name */
        s f16719c;

        /* renamed from: d  reason: collision with root package name */
        p0 f16720d;

        /* renamed from: e  reason: collision with root package name */
        l f16721e;

        d(View view, String str, l lVar, p0 p0Var, s sVar) {
            this.f16717a = view;
            this.f16718b = str;
            this.f16719c = sVar;
            this.f16720d = p0Var;
            this.f16721e = lVar;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(l lVar);

        void b(l lVar);

        void c(l lVar);

        void d(l lVar);

        void e(l lVar);
    }

    private static l0.a<Animator, d> D() {
        l0.a<Animator, d> aVar = M.get();
        if (aVar == null) {
            l0.a<Animator, d> aVar2 = new l0.a<>();
            M.set(aVar2);
            return aVar2;
        }
        return aVar;
    }

    private static boolean N(s sVar, s sVar2, String str) {
        Object obj = sVar.f16756a.get(str);
        Object obj2 = sVar2.f16756a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void O(l0.a<View, s> aVar, l0.a<View, s> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View valueAt = sparseArray.valueAt(i10);
            if (valueAt != null && M(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && M(view)) {
                s sVar = aVar.get(valueAt);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f16711x.add(sVar);
                    this.f16712y.add(sVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void P(l0.a<View, s> aVar, l0.a<View, s> aVar2) {
        s remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View i10 = aVar.i(size);
            if (i10 != null && M(i10) && (remove = aVar2.remove(i10)) != null && M(remove.f16757b)) {
                this.f16711x.add(aVar.k(size));
                this.f16712y.add(remove);
            }
        }
    }

    private void Q(l0.a<View, s> aVar, l0.a<View, s> aVar2, l0.d<View> dVar, l0.d<View> dVar2) {
        View h10;
        int q10 = dVar.q();
        for (int i10 = 0; i10 < q10; i10++) {
            View r9 = dVar.r(i10);
            if (r9 != null && M(r9) && (h10 = dVar2.h(dVar.k(i10))) != null && M(h10)) {
                s sVar = aVar.get(r9);
                s sVar2 = aVar2.get(h10);
                if (sVar != null && sVar2 != null) {
                    this.f16711x.add(sVar);
                    this.f16712y.add(sVar2);
                    aVar.remove(r9);
                    aVar2.remove(h10);
                }
            }
        }
    }

    private void R(l0.a<View, s> aVar, l0.a<View, s> aVar2, l0.a<String, View> aVar3, l0.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View m10 = aVar3.m(i10);
            if (m10 != null && M(m10) && (view = aVar4.get(aVar3.i(i10))) != null && M(view)) {
                s sVar = aVar.get(m10);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f16711x.add(sVar);
                    this.f16712y.add(sVar2);
                    aVar.remove(m10);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void S(t tVar, t tVar2) {
        l0.a<View, s> aVar = new l0.a<>(tVar.f16759a);
        l0.a<View, s> aVar2 = new l0.a<>(tVar2.f16759a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f16710w;
            if (i10 >= iArr.length) {
                e(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                P(aVar, aVar2);
            } else if (i11 == 2) {
                R(aVar, aVar2, tVar.f16762d, tVar2.f16762d);
            } else if (i11 == 3) {
                O(aVar, aVar2, tVar.f16760b, tVar2.f16760b);
            } else if (i11 == 4) {
                Q(aVar, aVar2, tVar.f16761c, tVar2.f16761c);
            }
            i10++;
        }
    }

    private void Y(Animator animator, l0.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            h(animator);
        }
    }

    private void e(l0.a<View, s> aVar, l0.a<View, s> aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            s m10 = aVar.m(i10);
            if (M(m10.f16757b)) {
                this.f16711x.add(m10);
                this.f16712y.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            s m11 = aVar2.m(i11);
            if (M(m11.f16757b)) {
                this.f16712y.add(m11);
                this.f16711x.add(null);
            }
        }
    }

    private static void f(t tVar, View view, s sVar) {
        tVar.f16759a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f16760b.indexOfKey(id) >= 0) {
                tVar.f16760b.put(id, null);
            } else {
                tVar.f16760b.put(id, view);
            }
        }
        String L2 = v0.L(view);
        if (L2 != null) {
            if (tVar.f16762d.containsKey(L2)) {
                tVar.f16762d.put(L2, null);
            } else {
                tVar.f16762d.put(L2, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f16761c.j(itemIdAtPosition) < 0) {
                    v0.A0(view, true);
                    tVar.f16761c.l(itemIdAtPosition, view);
                    return;
                }
                View h10 = tVar.f16761c.h(itemIdAtPosition);
                if (h10 != null) {
                    v0.A0(h10, false);
                    tVar.f16761c.l(itemIdAtPosition, null);
                }
            }
        }
    }

    private void k(View view, boolean z9) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f16700m;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f16701n;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f16702o;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f16702o.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z9) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f16758c.add(this);
                    l(sVar);
                    f(z9 ? this.f16707t : this.f16708u, view, sVar);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f16704q;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f16705r;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f16706s;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f16706s.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                k(viewGroup.getChildAt(i12), z9);
                            }
                        }
                    }
                }
            }
        }
    }

    public String A() {
        return this.f16692e;
    }

    public g B() {
        return this.J;
    }

    public o C() {
        return null;
    }

    public long E() {
        return this.f16693f;
    }

    public List<Integer> F() {
        return this.f16696i;
    }

    public List<String> G() {
        return this.f16698k;
    }

    public List<Class<?>> H() {
        return this.f16699l;
    }

    public List<View> I() {
        return this.f16697j;
    }

    public String[] J() {
        return null;
    }

    public s K(View view, boolean z9) {
        p pVar = this.f16709v;
        if (pVar != null) {
            return pVar.K(view, z9);
        }
        return (z9 ? this.f16707t : this.f16708u).f16759a.get(view);
    }

    public boolean L(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] J = J();
        if (J == null) {
            for (String str : sVar.f16756a.keySet()) {
                if (N(sVar, sVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : J) {
            if (!N(sVar, sVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean M(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f16700m;
        if (arrayList3 == null || !arrayList3.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList4 = this.f16701n;
            if (arrayList4 == null || !arrayList4.contains(view)) {
                ArrayList<Class<?>> arrayList5 = this.f16702o;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f16702o.get(i10).isInstance(view)) {
                            return false;
                        }
                    }
                }
                if (this.f16703p == null || v0.L(view) == null || !this.f16703p.contains(v0.L(view))) {
                    if ((this.f16696i.size() == 0 && this.f16697j.size() == 0 && (((arrayList = this.f16699l) == null || arrayList.isEmpty()) && ((arrayList2 = this.f16698k) == null || arrayList2.isEmpty()))) || this.f16696i.contains(Integer.valueOf(id)) || this.f16697j.contains(view)) {
                        return true;
                    }
                    ArrayList<String> arrayList6 = this.f16698k;
                    if (arrayList6 == null || !arrayList6.contains(v0.L(view))) {
                        if (this.f16699l != null) {
                            for (int i11 = 0; i11 < this.f16699l.size(); i11++) {
                                if (this.f16699l.get(i11).isInstance(view)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void T(View view) {
        if (this.E) {
            return;
        }
        l0.a<Animator, d> D = D();
        int size = D.size();
        p0 d10 = a0.d(view);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            d m10 = D.m(i10);
            if (m10.f16717a != null && d10.equals(m10.f16720d)) {
                z1.a.b(D.i(i10));
            }
        }
        ArrayList<f> arrayList = this.F;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.F.clone();
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((f) arrayList2.get(i11)).d(this);
            }
        }
        this.D = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(ViewGroup viewGroup) {
        d dVar;
        this.f16711x = new ArrayList<>();
        this.f16712y = new ArrayList<>();
        S(this.f16707t, this.f16708u);
        l0.a<Animator, d> D = D();
        int size = D.size();
        p0 d10 = a0.d(viewGroup);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator i11 = D.i(i10);
            if (i11 != null && (dVar = D.get(i11)) != null && dVar.f16717a != null && d10.equals(dVar.f16720d)) {
                s sVar = dVar.f16719c;
                View view = dVar.f16717a;
                s K2 = K(view, true);
                s z9 = z(view, true);
                if (K2 == null && z9 == null) {
                    z9 = this.f16708u.f16759a.get(view);
                }
                if (!(K2 == null && z9 == null) && dVar.f16721e.L(sVar, z9)) {
                    if (i11.isRunning() || i11.isStarted()) {
                        i11.cancel();
                    } else {
                        D.remove(i11);
                    }
                }
            }
        }
        u(viewGroup, this.f16707t, this.f16708u, this.f16711x, this.f16712y);
        Z();
    }

    public l V(f fVar) {
        ArrayList<f> arrayList = this.F;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.F.size() == 0) {
            this.F = null;
        }
        return this;
    }

    public l W(View view) {
        this.f16697j.remove(view);
        return this;
    }

    public void X(View view) {
        if (this.D) {
            if (!this.E) {
                l0.a<Animator, d> D = D();
                int size = D.size();
                p0 d10 = a0.d(view);
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    d m10 = D.m(i10);
                    if (m10.f16717a != null && d10.equals(m10.f16720d)) {
                        z1.a.c(D.i(i10));
                    }
                }
                ArrayList<f> arrayList = this.F;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.F.clone();
                    int size2 = arrayList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((f) arrayList2.get(i11)).b(this);
                    }
                }
            }
            this.D = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Z() {
        g0();
        l0.a<Animator, d> D = D();
        Iterator<Animator> it = this.G.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (D.containsKey(next)) {
                g0();
                Y(next, D);
            }
        }
        this.G.clear();
        v();
    }

    public l a0(long j10) {
        this.f16694g = j10;
        return this;
    }

    public void b0(e eVar) {
        this.H = eVar;
    }

    public l c(f fVar) {
        if (this.F == null) {
            this.F = new ArrayList<>();
        }
        this.F.add(fVar);
        return this;
    }

    public l c0(TimeInterpolator timeInterpolator) {
        this.f16695h = timeInterpolator;
        return this;
    }

    public l d(View view) {
        this.f16697j.add(view);
        return this;
    }

    public void d0(g gVar) {
        if (gVar == null) {
            gVar = L;
        }
        this.J = gVar;
    }

    public void e0(o oVar) {
    }

    public l f0(long j10) {
        this.f16693f = j10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g0() {
        if (this.C == 0) {
            ArrayList<f> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((f) arrayList2.get(i10)).a(this);
                }
            }
            this.E = false;
        }
        this.C++;
    }

    protected void h(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (E() >= 0) {
            animator.setStartDelay(E() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f16694g != -1) {
            str2 = str2 + "dur(" + this.f16694g + ") ";
        }
        if (this.f16693f != -1) {
            str2 = str2 + "dly(" + this.f16693f + ") ";
        }
        if (this.f16695h != null) {
            str2 = str2 + "interp(" + this.f16695h + ") ";
        }
        if (this.f16696i.size() > 0 || this.f16697j.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.f16696i.size() > 0) {
                for (int i10 = 0; i10 < this.f16696i.size(); i10++) {
                    if (i10 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f16696i.get(i10);
                }
            }
            if (this.f16697j.size() > 0) {
                for (int i11 = 0; i11 < this.f16697j.size(); i11++) {
                    if (i11 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f16697j.get(i11);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
        for (int size = this.B.size() - 1; size >= 0; size--) {
            this.B.get(size).cancel();
        }
        ArrayList<f> arrayList = this.F;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.F.clone();
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((f) arrayList2.get(i10)).e(this);
        }
    }

    public abstract void j(s sVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(s sVar) {
    }

    public abstract void n(s sVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(ViewGroup viewGroup, boolean z9) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        l0.a<String, String> aVar;
        q(z9);
        if ((this.f16696i.size() > 0 || this.f16697j.size() > 0) && (((arrayList = this.f16698k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f16699l) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f16696i.size(); i10++) {
                View findViewById = viewGroup.findViewById(this.f16696i.get(i10).intValue());
                if (findViewById != null) {
                    s sVar = new s(findViewById);
                    if (z9) {
                        n(sVar);
                    } else {
                        j(sVar);
                    }
                    sVar.f16758c.add(this);
                    l(sVar);
                    f(z9 ? this.f16707t : this.f16708u, findViewById, sVar);
                }
            }
            for (int i11 = 0; i11 < this.f16697j.size(); i11++) {
                View view = this.f16697j.get(i11);
                s sVar2 = new s(view);
                if (z9) {
                    n(sVar2);
                } else {
                    j(sVar2);
                }
                sVar2.f16758c.add(this);
                l(sVar2);
                f(z9 ? this.f16707t : this.f16708u, view, sVar2);
            }
        } else {
            k(viewGroup, z9);
        }
        if (z9 || (aVar = this.I) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.f16707t.f16762d.remove(this.I.i(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f16707t.f16762d.put(this.I.m(i13), view2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(boolean z9) {
        t tVar;
        if (z9) {
            this.f16707t.f16759a.clear();
            this.f16707t.f16760b.clear();
            tVar = this.f16707t;
        } else {
            this.f16708u.f16759a.clear();
            this.f16708u.f16760b.clear();
            tVar = this.f16708u;
        }
        tVar.f16761c.d();
    }

    @Override // 
    /* renamed from: r */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.G = new ArrayList<>();
            lVar.f16707t = new t();
            lVar.f16708u = new t();
            lVar.f16711x = null;
            lVar.f16712y = null;
            return lVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator t(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    public String toString() {
        return h0("");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        View view;
        Animator animator;
        s sVar;
        int i10;
        Animator animator2;
        s sVar2;
        l0.a<Animator, d> D = D();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            s sVar3 = arrayList.get(i11);
            s sVar4 = arrayList2.get(i11);
            if (sVar3 != null && !sVar3.f16758c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f16758c.contains(this)) {
                sVar4 = null;
            }
            if (sVar3 != null || sVar4 != null) {
                if (sVar3 == null || sVar4 == null || L(sVar3, sVar4)) {
                    Animator t9 = t(viewGroup, sVar3, sVar4);
                    if (t9 != null) {
                        if (sVar4 != null) {
                            View view2 = sVar4.f16757b;
                            String[] J = J();
                            if (J != null && J.length > 0) {
                                sVar2 = new s(view2);
                                s sVar5 = tVar2.f16759a.get(view2);
                                if (sVar5 != null) {
                                    int i12 = 0;
                                    while (i12 < J.length) {
                                        Map<String, Object> map = sVar2.f16756a;
                                        Animator animator3 = t9;
                                        String str = J[i12];
                                        map.put(str, sVar5.f16756a.get(str));
                                        i12++;
                                        t9 = animator3;
                                        J = J;
                                    }
                                }
                                Animator animator4 = t9;
                                int size2 = D.size();
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= size2) {
                                        animator2 = animator4;
                                        break;
                                    }
                                    d dVar = D.get(D.i(i13));
                                    if (dVar.f16719c != null && dVar.f16717a == view2 && dVar.f16718b.equals(A()) && dVar.f16719c.equals(sVar2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i13++;
                                }
                            } else {
                                animator2 = t9;
                                sVar2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            sVar = sVar2;
                        } else {
                            view = sVar3.f16757b;
                            animator = t9;
                            sVar = null;
                        }
                        if (animator != null) {
                            i10 = size;
                            D.put(animator, new d(view, A(), this, a0.d(viewGroup), sVar));
                            this.G.add(animator);
                            i11++;
                            size = i10;
                        }
                        i10 = size;
                        i11++;
                        size = i10;
                    }
                    i10 = size;
                    i11++;
                    size = i10;
                }
            }
            i10 = size;
            i11++;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator5 = this.G.get(sparseIntArray.keyAt(i14));
                animator5.setStartDelay((sparseIntArray.valueAt(i14) - Long.MAX_VALUE) + animator5.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        int i10 = this.C - 1;
        this.C = i10;
        if (i10 == 0) {
            ArrayList<f> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((f) arrayList2.get(i11)).c(this);
                }
            }
            for (int i12 = 0; i12 < this.f16707t.f16761c.q(); i12++) {
                View r9 = this.f16707t.f16761c.r(i12);
                if (r9 != null) {
                    v0.A0(r9, false);
                }
            }
            for (int i13 = 0; i13 < this.f16708u.f16761c.q(); i13++) {
                View r10 = this.f16708u.f16761c.r(i13);
                if (r10 != null) {
                    v0.A0(r10, false);
                }
            }
            this.E = true;
        }
    }

    public long w() {
        return this.f16694g;
    }

    public e x() {
        return this.H;
    }

    public TimeInterpolator y() {
        return this.f16695h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s z(View view, boolean z9) {
        p pVar = this.f16709v;
        if (pVar != null) {
            return pVar.z(view, z9);
        }
        ArrayList<s> arrayList = z9 ? this.f16711x : this.f16712y;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = -1;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            s sVar = arrayList.get(i11);
            if (sVar == null) {
                return null;
            }
            if (sVar.f16757b == view) {
                i10 = i11;
                break;
            }
            i11++;
        }
        if (i10 >= 0) {
            return (z9 ? this.f16712y : this.f16711x).get(i10);
        }
        return null;
    }
}
