package android.support.v7.widget;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements iq, wb, wc {
    private static final xn l;
    private static final Rect m;
    private xn A;
    private xn B;
    private xn C;
    private OverScroller D;
    private final Runnable E;
    private final Runnable F;
    private final gj G;
    private mm H;
    private final amq I;
    public int b;
    public ActionBarContainer c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public gh h;
    public ViewPropertyAnimator i;
    public final AnimatorListenerAdapter j;
    private int n;
    private ContentFrameLayout o;
    private Drawable p;
    private boolean q;
    private int r;
    private final Rect s;
    private final Rect t;
    private final Rect u;
    private final Rect v;
    private final Rect w;
    private boolean x;
    private boolean y;
    private xn z;
    private static final Rect k = new Rect();
    static final int[] a = {R.attr.actionBarSize, 16842841};

    static {
        xe xeVar = new xe();
        xeVar.c(um.b(0, 1, 0, 1));
        l = xeVar.a();
        m = new Rect();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    private final void v(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(a);
        boolean z = false;
        this.n = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.p = drawable;
        if (drawable == null) {
            z = true;
        }
        setWillNotDraw(z);
        obtainStyledAttributes.recycle();
        this.D = new OverScroller(context);
    }

    private static final boolean w(View view, Rect rect, boolean z) {
        boolean z2;
        gi giVar = (gi) view.getLayoutParams();
        if (giVar.leftMargin != rect.left) {
            giVar.leftMargin = rect.left;
            z2 = true;
        } else {
            z2 = false;
        }
        if (giVar.topMargin != rect.top) {
            giVar.topMargin = rect.top;
            z2 = true;
        }
        if (giVar.rightMargin != rect.right) {
            giVar.rightMargin = rect.right;
            z2 = true;
        }
        if (z && giVar.bottomMargin != rect.bottom) {
            giVar.bottomMargin = rect.bottom;
            return true;
        }
        return z2;
    }

    private static final boolean x(View view, Rect rect) {
        if (view.getPaddingLeft() == rect.left && view.getPaddingTop() == rect.top && view.getPaddingRight() == rect.right) {
            return false;
        }
        view.setPadding(rect.left, rect.top, rect.right, view.getPaddingBottom());
        return true;
    }

    @Override // defpackage.iq
    public final void a() {
        i();
        ActionMenuView actionMenuView = this.H.a.a;
        if (actionMenuView != null) {
            actionMenuView.h();
        }
    }

    public final void b() {
        removeCallbacks(this.E);
        removeCallbacks(this.F);
        ViewPropertyAnimator viewPropertyAnimator = this.i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // defpackage.iq
    public final void c(int i) {
        i();
        if (i != 2) {
            if (i != 5) {
                if (i != 109) {
                    return;
                }
                this.d = true;
                return;
            }
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
            return;
        }
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gi;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.p != null) {
            if (this.c.getVisibility() == 0) {
                i = (int) (this.c.getBottom() + this.c.getTranslationY() + 0.5f);
            } else {
                i = 0;
            }
            this.p.setBounds(0, i, getWidth(), this.p.getIntrinsicHeight() + i);
            this.p.draw(canvas);
        }
    }

    @Override // defpackage.wb
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.wc
    public final void f(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        e(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.wb
    public final void g(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new gi();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new gi(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.I.d();
    }

    @Override // defpackage.wb
    public final void h(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    final void i() {
        if (this.o == null) {
            this.o = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.c = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof Toolbar) {
                this.H = ((Toolbar) findViewById).y();
                return;
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(String.valueOf(findViewById.getClass().getSimpleName())));
        }
    }

    public final void j(int i) {
        b();
        this.c.setTranslationY(-Math.max(0, Math.min(i, this.c.getHeight())));
    }

    public final void k(boolean z) {
        if (z != this.q) {
            this.q = z;
            if (!z) {
                b();
                j(0);
            }
        }
    }

    @Override // defpackage.iq
    public final void l(Menu menu, fr frVar) {
        i();
        mm mmVar = this.H;
        if (mmVar.f == null) {
            mmVar.f = new gq(mmVar.a.getContext());
        }
        gq gqVar = mmVar.f;
        gqVar.e = frVar;
        Toolbar toolbar = mmVar.a;
        if (menu != null || toolbar.a != null) {
            toolbar.l();
            fg fgVar = toolbar.a.a;
            if (fgVar == menu) {
                return;
            }
            if (fgVar != null) {
                fgVar.m(toolbar.x);
                fgVar.m(toolbar.y);
            }
            if (toolbar.y == null) {
                toolbar.y = new mg(toolbar);
            }
            gqVar.o();
            if (menu != null) {
                fg fgVar2 = (fg) menu;
                fgVar2.h(gqVar, toolbar.j);
                fgVar2.h(toolbar.y, toolbar.j);
            } else {
                gqVar.b(toolbar.j, null);
                toolbar.y.b(toolbar.j, null);
                gqVar.i();
                toolbar.y.i();
            }
            toolbar.a.i(toolbar.k);
            toolbar.a.j(gqVar);
            toolbar.x = gqVar;
            toolbar.u();
        }
    }

    @Override // defpackage.iq
    public final void m() {
        i();
        this.H.e = true;
    }

    @Override // defpackage.iq
    public final void n(Window.Callback callback) {
        i();
        this.H.d = callback;
    }

    @Override // defpackage.iq
    public final void o(CharSequence charSequence) {
        i();
        this.H.f(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
        if (r4 != false) goto L24;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z;
        boolean z2;
        boolean x;
        boolean w;
        boolean z3;
        i();
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        int i = windowSystemUiVisibility & 256;
        int i2 = windowSystemUiVisibility & 1536;
        xn xnVar = l;
        int i3 = wt.a;
        wn.e(this.G, xnVar, this.w);
        boolean equals = this.w.equals(m);
        this.x = !equals;
        boolean z4 = true;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!equals && (!z || i2 == 0)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.y = z2;
        gh ghVar = this.h;
        if (ghVar != null) {
            if (!z && !z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ((ec) ghVar).j = z3;
        }
        xn n = xn.n(windowInsets, this);
        this.v.set(n.b(), n.d(), n.c(), n.a());
        ActionBarContainer actionBarContainer = this.c;
        Rect rect = this.v;
        if (this.y) {
            x = w(actionBarContainer, k, false);
            w = x(actionBarContainer, rect);
        } else {
            x = x(actionBarContainer, k);
            w = w(actionBarContainer, rect, false);
        }
        boolean z5 = w | x;
        wn.e(this, n, this.s);
        Rect rect2 = this.s;
        xn l2 = n.l(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.z = l2;
        if (!this.A.equals(l2)) {
            this.A = this.z;
        } else {
            z4 = z5;
        }
        if (!this.t.equals(this.s)) {
            this.t.set(this.s);
        }
        requestLayout();
        return n.i().k().j().e();
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        int i = wt.a;
        wl.i(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                gi giVar = (gi) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = giVar.leftMargin + paddingLeft;
                int i7 = giVar.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        um b;
        i();
        measureChildWithMargins(this.c, i, 0, i2, 0);
        gi giVar = (gi) this.c.getLayoutParams();
        int max = Math.max(0, this.c.getMeasuredWidth() + giVar.leftMargin + giVar.rightMargin);
        int max2 = Math.max(0, this.c.getMeasuredHeight() + giVar.topMargin + giVar.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.c.getMeasuredState());
        int i4 = wt.a;
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i3 = this.n;
            if (this.y) {
                i3 += this.v.top;
            }
        } else if (this.c.getVisibility() != 8) {
            i3 = this.c.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        this.u.set(this.s);
        xn xnVar = this.z;
        this.B = xnVar;
        if (!this.d && !z && this.x) {
            if (this.y) {
                Rect rect = this.u;
                rect.top = Math.max(rect.top, i3);
                Rect rect2 = this.u;
                rect2.bottom = Math.max(rect2.bottom, 0);
            } else {
                this.u.top += i3;
                Rect rect3 = this.u;
                rect3.bottom = rect3.bottom;
            }
            this.B = this.B.l(0, i3, 0, 0);
        } else {
            if (this.y) {
                b = um.b(xnVar.b(), Math.max(this.B.d(), i3), this.B.c(), Math.max(this.B.a(), 0));
            } else {
                b = um.b(xnVar.b(), this.B.d() + i3, this.B.c(), this.B.a());
            }
            xe xeVar = new xe(this.B);
            xeVar.c(b);
            this.B = xeVar.a();
        }
        w(this.o, this.u, true);
        if (!this.C.equals(this.B)) {
            xn xnVar2 = this.B;
            this.C = xnVar2;
            wt.c(this.o, xnVar2);
        }
        measureChildWithMargins(this.o, i, 0, i2, 0);
        gi giVar2 = (gi) this.o.getLayoutParams();
        int max3 = Math.max(max, this.o.getMeasuredWidth() + giVar2.leftMargin + giVar2.rightMargin);
        int max4 = Math.max(max2, this.o.getMeasuredHeight() + giVar2.topMargin + giVar2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.o.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (this.q && z) {
            this.D.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (this.D.getFinalY() > this.c.getHeight()) {
                b();
                this.F.run();
            } else {
                b();
                this.E.run();
            }
            this.f = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.r + i2;
        this.r = i5;
        j(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        ec ecVar;
        eq eqVar;
        int i2 = 0;
        this.I.e(i, 0);
        ActionBarContainer actionBarContainer = this.c;
        if (actionBarContainer != null) {
            i2 = -((int) actionBarContainer.getTranslationY());
        }
        this.r = i2;
        b();
        gh ghVar = this.h;
        if (ghVar != null && (eqVar = (ecVar = (ec) ghVar).l) != null) {
            eqVar.a();
            ecVar.l = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) != 0 && this.c.getVisibility() == 0) {
            return this.q;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (this.q && !this.f) {
            if (this.r <= this.c.getHeight()) {
                b();
                postDelayed(this.E, 600L);
                return;
            }
            b();
            postDelayed(this.F, 600L);
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i) {
        boolean z;
        boolean z2;
        super.onWindowSystemUiVisibilityChanged(i);
        i();
        int i2 = this.g ^ i;
        this.g = i;
        gh ghVar = this.h;
        if (ghVar != null) {
            if ((i & 256) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i3 = i & 4;
            ec ecVar = (ec) ghVar;
            ecVar.j = z2;
            if (i3 != 0 && z) {
                if (!ecVar.k) {
                    ecVar.k = true;
                    ecVar.i(true);
                }
            } else if (ecVar.k) {
                ecVar.k = false;
                ecVar.i(true);
            }
        }
        if ((i2 & 256) != 0 && this.h != null) {
            int i4 = wt.a;
            wl.i(this);
        }
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        gh ghVar = this.h;
        if (ghVar != null) {
            ((ec) ghVar).i = i;
        }
    }

    @Override // defpackage.iq
    public final boolean p() {
        ActionMenuView actionMenuView;
        i();
        Toolbar toolbar = this.H.a;
        if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.b) {
            return true;
        }
        return false;
    }

    @Override // defpackage.iq
    public final boolean q() {
        gq gqVar;
        i();
        ActionMenuView actionMenuView = this.H.a.a;
        if (actionMenuView != null && (gqVar = actionMenuView.c) != null && gqVar.k()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.iq
    public final boolean r() {
        gq gqVar;
        i();
        ActionMenuView actionMenuView = this.H.a.a;
        if (actionMenuView == null || (gqVar = actionMenuView.c) == null) {
            return false;
        }
        if (gqVar.k == null && !gqVar.l()) {
            return false;
        }
        return true;
    }

    @Override // defpackage.iq
    public final boolean s() {
        i();
        return this.H.a.w();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // defpackage.wb
    public final boolean t(View view, View view2, int i, int i2) {
        if (i2 == 0 && onStartNestedScroll(view, view2, i)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.iq
    public final boolean u() {
        i();
        return this.H.a.x();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        this.v = new Rect();
        this.w = new Rect();
        this.x = true;
        this.y = false;
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        this.z = xn.a;
        xn xnVar = xn.a;
        this.A = xnVar;
        this.B = xnVar;
        this.C = xnVar;
        this.j = new gf(this);
        this.E = new gg(this, 1);
        this.F = new gg(this, 0);
        v(context);
        this.I = new amq(null);
        gj gjVar = new gj(context);
        this.G = gjVar;
        addView(gjVar);
    }

    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new gi(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.wb
    public final void d(View view, int i, int i2, int[] iArr, int i3) {
    }
}
