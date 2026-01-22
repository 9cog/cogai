package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: kw  reason: default package */
/* loaded from: classes.dex */
public abstract class kw {
    public int A;
    public int B;
    public int C;
    public int D;
    public final abs E;
    public final abs F;
    private final mo a;
    private final mo b;
    ik r;
    public RecyclerView s;
    public lg t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public final boolean x;
    public int y;
    public boolean z;

    public kw() {
        ku kuVar = new ku(this, 1);
        this.a = kuVar;
        ku kuVar2 = new ku(this, 0);
        this.b = kuVar2;
        this.E = new abs(kuVar);
        this.F = new abs(kuVar2);
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = true;
    }

    public static boolean aW(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        } else if (size < i) {
            return false;
        } else {
            return true;
        }
    }

    public static int ak(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return Math.max(i2, i3);
            }
            return size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        if (r4 == 1073741824) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int am(int i, int i2, int i3, int i4, boolean z) {
        int max = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 != 0) {
                        }
                    }
                    i4 = max;
                }
                i2 = 0;
                i4 = 0;
            }
            i2 = 1073741824;
        } else {
            if (i4 < 0) {
                if (i4 != -1) {
                    if (i4 == -2) {
                        if (i2 != Integer.MIN_VALUE && i2 != 1073741824) {
                            i4 = max;
                            i2 = 0;
                        } else {
                            i4 = max;
                            i2 = Integer.MIN_VALUE;
                        }
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i4 = max;
            }
            i2 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static kv av(Context context, AttributeSet attributeSet, int i, int i2) {
        kv kvVar = new kv();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ef.a, i, i2);
        kvVar.a = obtainStyledAttributes.getInt(0, 1);
        kvVar.b = obtainStyledAttributes.getInt(10, 1);
        kvVar.c = obtainStyledAttributes.getBoolean(9, false);
        kvVar.d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return kvVar;
    }

    public static final int bb(View view) {
        return view.getBottom() + ((kx) view.getLayoutParams()).d.bottom;
    }

    public static final int bc(View view) {
        return view.getLeft() - ((kx) view.getLayoutParams()).d.left;
    }

    public static final int bd(View view) {
        Rect rect = ((kx) view.getLayoutParams()).d;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static final int be(View view) {
        Rect rect = ((kx) view.getLayoutParams()).d;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static final int bf(View view) {
        return view.getRight() + ((kx) view.getLayoutParams()).d.right;
    }

    public static final int bg(View view) {
        return view.getTop() - ((kx) view.getLayoutParams()).d.top;
    }

    public static final int bh(View view) {
        return ((kx) view.getLayoutParams()).a();
    }

    public static final void bj(View view, int i, int i2, int i3, int i4) {
        kx kxVar = (kx) view.getLayoutParams();
        Rect rect = kxVar.d;
        view.layout(i + rect.left + kxVar.leftMargin, i2 + rect.top + kxVar.topMargin, (i3 - rect.right) - kxVar.rightMargin, (i4 - rect.bottom) - kxVar.bottomMargin);
    }

    private final void c(View view, int i, boolean z) {
        lk g = RecyclerView.g(view);
        if (!z && !g.v()) {
            this.s.U.j(g);
        } else {
            this.s.U.g(g);
        }
        kx kxVar = (kx) view.getLayoutParams();
        if (!g.B() && !g.w()) {
            if (view.getParent() == this.s) {
                int d = this.r.d(view);
                if (i == -1) {
                    i = this.r.a();
                }
                if (d != -1) {
                    if (d != i) {
                        kw kwVar = this.s.n;
                        View ax = kwVar.ax(d);
                        if (ax != null) {
                            kwVar.aF(d);
                            kx kxVar2 = (kx) ax.getLayoutParams();
                            lk g2 = RecyclerView.g(ax);
                            if (g2.v()) {
                                kwVar.s.U.g(g2);
                            } else {
                                kwVar.s.U.j(g2);
                            }
                            kwVar.r.h(ax, i, kxVar2, g2.v());
                        } else {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + d + kwVar.s.toString());
                        }
                    }
                } else {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.s.indexOfChild(view) + this.s.j());
                }
            } else {
                this.r.g(view, i, false);
                kxVar.e = true;
                lg lgVar = this.t;
                if (lgVar != null && lgVar.e && lg.i(view) == lgVar.a) {
                    lgVar.f = view;
                }
            }
        } else {
            if (g.w()) {
                g.p();
            } else {
                g.i();
            }
            this.r.h(view, i, view.getLayoutParams(), false);
        }
        if (kxVar.f) {
            g.a.invalidate();
            kxVar.f = false;
        }
    }

    public int A(lh lhVar) {
        throw null;
    }

    public int B(lh lhVar) {
        throw null;
    }

    public int C(lh lhVar) {
        throw null;
    }

    public int D(lh lhVar) {
        throw null;
    }

    public int E(lh lhVar) {
        throw null;
    }

    public int F(lh lhVar) {
        throw null;
    }

    public Parcelable K() {
        throw null;
    }

    public View M(int i) {
        int al = al();
        for (int i2 = 0; i2 < al; i2++) {
            View ax = ax(i2);
            lk g = RecyclerView.g(ax);
            if (g != null && g.c() == i && !g.A() && (this.s.K.g || !g.v())) {
                return ax;
            }
        }
        return null;
    }

    public void N(String str) {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.r(str);
        }
    }

    public void Q(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.s;
        la laVar = recyclerView.e;
        lh lhVar = recyclerView.K;
        if (recyclerView != null && accessibilityEvent != null) {
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.s.canScrollVertically(-1) && !this.s.canScrollHorizontally(-1) && !this.s.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            kp kpVar = this.s.m;
            if (kpVar != null) {
                accessibilityEvent.setItemCount(kpVar.b());
            }
        }
    }

    public void R(Parcelable parcelable) {
        throw null;
    }

    public void S(int i) {
        throw null;
    }

    public boolean V() {
        throw null;
    }

    public boolean W() {
        throw null;
    }

    public boolean X() {
        throw null;
    }

    public boolean Z() {
        throw null;
    }

    public int a(la laVar, lh lhVar) {
        kp kpVar;
        RecyclerView recyclerView = this.s;
        if (recyclerView != null && (kpVar = recyclerView.m) != null && V()) {
            return kpVar.b();
        }
        return 1;
    }

    public final void aA(View view, int i) {
        c(view, i, true);
    }

    public final void aB(View view) {
        aC(view, -1);
    }

    public final void aC(View view, int i) {
        c(view, i, false);
    }

    public final void aD(View view, Rect rect) {
        RecyclerView recyclerView = this.s;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.d(view));
        }
    }

    public final void aE(la laVar) {
        int al = al();
        while (true) {
            al--;
            if (al >= 0) {
                View ax = ax(al);
                lk g = RecyclerView.g(ax);
                if (!g.A()) {
                    if (g.t() && !g.v() && !this.s.m.b) {
                        aO(al);
                        laVar.k(g);
                    } else {
                        aF(al);
                        laVar.l(ax);
                        this.s.U.j(g);
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void aF(int i) {
        ax(i);
        this.r.i(i);
    }

    public void aG(int i) {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            int a = recyclerView.h.a();
            for (int i2 = 0; i2 < a; i2++) {
                recyclerView.h.e(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void aH(int i) {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            int a = recyclerView.h.a();
            for (int i2 = 0; i2 < a; i2++) {
                recyclerView.h.e(i2).offsetTopAndBottom(i);
            }
        }
    }

    public final void aI(View view, xq xqVar) {
        lk g = RecyclerView.g(view);
        if (g != null && !g.v() && !this.r.k(g.a)) {
            RecyclerView recyclerView = this.s;
            n(recyclerView.e, recyclerView.K, view, xqVar);
        }
    }

    public final void aK(la laVar) {
        int al = al();
        while (true) {
            al--;
            if (al >= 0) {
                if (!RecyclerView.g(ax(al)).A()) {
                    aN(al, laVar);
                }
            } else {
                return;
            }
        }
    }

    public final void aL(la laVar) {
        int size = laVar.a.size();
        for (int i = size - 1; i >= 0; i--) {
            View view = ((lk) laVar.a.get(i)).a;
            lk g = RecyclerView.g(view);
            if (!g.A()) {
                g.n(false);
                if (g.x()) {
                    this.s.removeDetachedView(view, false);
                }
                kt ktVar = this.s.E;
                if (ktVar != null) {
                    ktVar.d(g);
                }
                g.n(true);
                laVar.g(view);
            }
        }
        laVar.a.clear();
        ArrayList arrayList = laVar.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (size > 0) {
            this.s.invalidate();
        }
    }

    public final void aM(View view, la laVar) {
        ik ikVar = this.r;
        int i = ikVar.c;
        if (i != 1) {
            if (i != 2) {
                try {
                    ikVar.c = 1;
                    ikVar.d = view;
                    int I = ikVar.e.I(view);
                    if (I >= 0) {
                        if (ikVar.a.g(I)) {
                            ikVar.l(view);
                        }
                        ikVar.e.L(I);
                    }
                    ikVar.c = 0;
                    ikVar.d = null;
                    laVar.j(view);
                    return;
                } catch (Throwable th) {
                    ikVar.c = 0;
                    ikVar.d = null;
                    throw th;
                }
            }
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
    }

    public final void aN(int i, la laVar) {
        View ax = ax(i);
        aO(i);
        laVar.j(ax);
    }

    public final void aO(int i) {
        if (ax(i) != null) {
            ik ikVar = this.r;
            int i2 = ikVar.c;
            if (i2 != 1) {
                if (i2 != 2) {
                    try {
                        int b = ikVar.b(i);
                        View J = ikVar.e.J(b);
                        if (J == null) {
                            return;
                        }
                        ikVar.c = 1;
                        ikVar.d = J;
                        if (ikVar.a.g(b)) {
                            ikVar.l(J);
                        }
                        ikVar.e.L(b);
                        return;
                    } finally {
                        ikVar.c = 0;
                        ikVar.d = null;
                    }
                }
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
    }

    public final void aP() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void aQ(RecyclerView recyclerView) {
        aR(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final void aR(int i, int i2) {
        this.C = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.A = mode;
        if (mode == 0 && !RecyclerView.a) {
            this.C = 0;
        }
        this.D = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.B = mode2;
        if (mode2 == 0 && !RecyclerView.a) {
            this.D = 0;
        }
    }

    public final void aS(int i, int i2) {
        RecyclerView.o(this.s, i, i2);
    }

    public final void aT(int i, int i2) {
        int al = al();
        if (al != 0) {
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < al; i7++) {
                View ax = ax(i7);
                Rect rect = this.s.k;
                RecyclerView.G(ax, rect);
                if (rect.left < i4) {
                    i4 = rect.left;
                }
                if (rect.right > i3) {
                    i3 = rect.right;
                }
                if (rect.top < i5) {
                    i5 = rect.top;
                }
                if (rect.bottom > i6) {
                    i6 = rect.bottom;
                }
            }
            this.s.k.set(i4, i5, i3, i6);
            q(this.s.k, i, i2);
            return;
        }
        this.s.w(i, i2);
    }

    public final void aU(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.s = null;
            this.r = null;
            this.C = 0;
            this.D = 0;
        } else {
            this.s = recyclerView;
            this.r = recyclerView.h;
            this.C = recyclerView.getWidth();
            this.D = recyclerView.getHeight();
        }
        this.A = 1073741824;
        this.B = 1073741824;
    }

    public final void aV(lg lgVar) {
        lg lgVar2 = this.t;
        if (lgVar2 != null && lgVar != lgVar2 && lgVar2.e) {
            lgVar2.c();
        }
        this.t = lgVar;
        RecyclerView recyclerView = this.s;
        recyclerView.H.d();
        if (lgVar.g) {
            Log.w("RecyclerView", "An instance of " + lgVar.getClass().getSimpleName() + " was started more than once. Each instance of" + lgVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        lgVar.b = recyclerView;
        lgVar.c = this;
        int i = lgVar.a;
        if (i != -1) {
            RecyclerView recyclerView2 = lgVar.b;
            recyclerView2.K.a = i;
            lgVar.e = true;
            lgVar.d = true;
            lgVar.f = recyclerView2.n.M(lgVar.a);
            lgVar.b.H.b();
            lgVar.g = true;
            return;
        }
        throw new IllegalArgumentException("Invalid target position");
    }

    public final boolean aX() {
        lg lgVar = this.t;
        if (lgVar != null && lgVar.e) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a8, code lost:
        if ((r8.bottom - r2) > r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ac, code lost:
        if (r2 != 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean aY(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int as = as();
        int au = au();
        int at = this.C - at();
        int ar = this.D - ar();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - as;
        int i2 = top - au;
        int i3 = height - ar;
        int i4 = 0;
        int min = Math.min(0, i);
        int i5 = width - at;
        int min2 = Math.min(0, i2);
        int max = Math.max(0, i5);
        int max2 = Math.max(0, i3);
        if (ao() == 1) {
            if (max != 0) {
                min = max;
            } else {
                min = Math.max(min, i5);
            }
        } else if (min == 0) {
            min = Math.min(i, max);
        }
        if (min2 == 0) {
            min2 = Math.min(i2, max2);
        }
        int i6 = new int[]{min, min2}[0];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int as2 = as();
                int au2 = au();
                int at2 = this.C - at();
                int ar2 = this.D - ar();
                Rect rect2 = this.s.k;
                RecyclerView.G(focusedChild, rect2);
                if (rect2.left - i6 < at2) {
                    if (rect2.right - i6 > as2) {
                        if (rect2.top - min2 < ar2) {
                        }
                    }
                }
            }
            return false;
        }
        if (i6 != 0) {
            i4 = i6;
        }
        if (z) {
            recyclerView.scrollBy(i4, min2);
        } else {
            recyclerView.an(i4, min2);
        }
        return true;
    }

    public final boolean aZ(View view, int i, int i2, kx kxVar) {
        if (!view.isLayoutRequested() && this.w && aW(view.getWidth(), i, kxVar.width) && aW(view.getHeight(), i2, kxVar.height)) {
            return false;
        }
        return true;
    }

    public boolean ab() {
        return false;
    }

    public void ac(int i, int i2, lh lhVar, jn jnVar) {
        throw null;
    }

    public void aj(RecyclerView recyclerView, int i) {
        throw null;
    }

    public final int al() {
        ik ikVar = this.r;
        if (ikVar != null) {
            return ikVar.a();
        }
        return 0;
    }

    public final int an() {
        kp kpVar;
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            kpVar = recyclerView.m;
        } else {
            kpVar = null;
        }
        if (kpVar != null) {
            return kpVar.b();
        }
        return 0;
    }

    public final int ao() {
        return this.s.getLayoutDirection();
    }

    public final int ap() {
        RecyclerView recyclerView = this.s;
        int i = wt.a;
        return recyclerView.getMinimumHeight();
    }

    public final int aq() {
        RecyclerView recyclerView = this.s;
        int i = wt.a;
        return recyclerView.getMinimumWidth();
    }

    public final int ar() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int as() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int at() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int au() {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public final View aw(View view) {
        View i;
        RecyclerView recyclerView = this.s;
        if (recyclerView == null || (i = recyclerView.i(view)) == null || this.r.k(i)) {
            return null;
        }
        return i;
    }

    public final View ax(int i) {
        ik ikVar = this.r;
        if (ikVar != null) {
            return ikVar.e(i);
        }
        return null;
    }

    public final View ay() {
        View focusedChild;
        RecyclerView recyclerView = this.s;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.r.k(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public final void az(View view) {
        aA(view, -1);
    }

    public int b(la laVar, lh lhVar) {
        kp kpVar;
        RecyclerView recyclerView = this.s;
        if (recyclerView != null && (kpVar = recyclerView.m) != null && W()) {
            return kpVar.b();
        }
        return 1;
    }

    public final void ba() {
        this.v = true;
    }

    public final void bi(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((kx) view.getLayoutParams()).d;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.s != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.s.l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void bl(int i, int i2) {
        this.s.w(i, i2);
    }

    public final void bm(Runnable runnable) {
        RecyclerView recyclerView = this.s;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(runnable);
        }
    }

    public final void bn(RecyclerView recyclerView) {
        this.v = false;
        ah(recyclerView);
    }

    public int d(int i, la laVar, lh lhVar) {
        throw null;
    }

    public int e(int i, la laVar, lh lhVar) {
        throw null;
    }

    public abstract kx f();

    public kx g(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof kx) {
            return new kx((kx) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new kx((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new kx(layoutParams);
    }

    public kx h(Context context, AttributeSet attributeSet) {
        return new kx(context, attributeSet);
    }

    public View j(View view, int i, la laVar, lh lhVar) {
        throw null;
    }

    public void m(la laVar, lh lhVar, xq xqVar) {
        if (this.s.canScrollVertically(-1) || this.s.canScrollHorizontally(-1)) {
            xqVar.g(8192);
            xqVar.t(true);
            xqVar.B();
        }
        if (this.s.canScrollVertically(1) || this.s.canScrollHorizontally(1)) {
            xqVar.g(4096);
            xqVar.t(true);
            xqVar.B();
        }
        xqVar.a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(b(laVar, lhVar), a(laVar, lhVar), false, 0));
    }

    public void n(la laVar, lh lhVar, View view, xq xqVar) {
        int i;
        int i2 = 0;
        if (W()) {
            i = bh(view);
        } else {
            i = 0;
        }
        if (V()) {
            i2 = bh(view);
        }
        xqVar.q(bdx.I(i, 1, i2, 1));
    }

    public void o(la laVar, lh lhVar) {
        throw null;
    }

    public void q(Rect rect, int i, int i2) {
        aS(ak(i, rect.width() + as() + at(), aq()), ak(i2, rect.height() + au() + ar(), ap()));
    }

    public boolean s(kx kxVar) {
        if (kxVar != null) {
            return true;
        }
        return false;
    }

    public boolean t(int i, Bundle bundle) {
        int i2;
        int as;
        float f;
        kp kpVar;
        RecyclerView recyclerView = this.s;
        la laVar = recyclerView.e;
        lh lhVar = recyclerView.K;
        if (recyclerView == null) {
            return false;
        }
        int i3 = this.D;
        int i4 = this.C;
        Rect rect = new Rect();
        if (this.s.getMatrix().isIdentity() && this.s.getGlobalVisibleRect(rect)) {
            i3 = rect.height();
            i4 = rect.width();
        }
        if (i != 4096) {
            if (i != 8192) {
                i2 = 0;
                as = 0;
            } else {
                if (this.s.canScrollVertically(-1)) {
                    i2 = -((i3 - au()) - ar());
                } else {
                    i2 = 0;
                }
                if (this.s.canScrollHorizontally(-1)) {
                    as = -((i4 - as()) - at());
                }
                as = 0;
            }
        } else {
            if (this.s.canScrollVertically(1)) {
                i2 = (i3 - au()) - ar();
            } else {
                i2 = 0;
            }
            if (this.s.canScrollHorizontally(1)) {
                as = (i4 - as()) - at();
            }
            as = 0;
        }
        if (i2 == 0) {
            if (as == 0) {
                return false;
            }
            i2 = 0;
        }
        if (bundle != null) {
            f = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
            if (f < 0.0f) {
                return false;
            }
        } else {
            f = 1.0f;
        }
        if (Float.compare(f, Float.POSITIVE_INFINITY) == 0) {
            RecyclerView recyclerView2 = this.s;
            if (recyclerView2.m == null) {
                return false;
            }
            if (i != 4096) {
                if (i == 8192) {
                    recyclerView2.X(0);
                    return true;
                }
            } else {
                recyclerView2.X(kpVar.b() - 1);
                return true;
            }
        } else {
            if (Float.compare(1.0f, f) != 0 && Float.compare(0.0f, f) != 0) {
                i2 = (int) (i2 * f);
                as = (int) (as * f);
            }
            this.s.ao(as, i2, true);
        }
        return true;
    }

    public boolean u() {
        throw null;
    }

    public void bk() {
    }

    public void x() {
    }

    public void aJ(int i) {
    }

    public void ah(RecyclerView recyclerView) {
    }

    public void p(lh lhVar) {
    }

    public void ad(int i, jn jnVar) {
    }

    public void w(int i, int i2) {
    }

    public void y(int i, int i2) {
    }

    public void z(int i, int i2) {
    }
}
