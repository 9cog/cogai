package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.m;
import androidx.core.view.g3;
import com.google.android.libraries.barhopper.RecognitionOptions;
@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements k1, androidx.core.view.i0, androidx.core.view.j0 {
    static final int[] J = {h.a.f9116b, 16842841};
    private g3 A;
    private g3 B;
    private d C;
    private OverScroller D;
    ViewPropertyAnimator E;
    final AnimatorListenerAdapter F;
    private final Runnable G;
    private final Runnable H;
    private final androidx.core.view.k0 I;

    /* renamed from: e  reason: collision with root package name */
    private int f888e;

    /* renamed from: f  reason: collision with root package name */
    private int f889f;

    /* renamed from: g  reason: collision with root package name */
    private ContentFrameLayout f890g;

    /* renamed from: h  reason: collision with root package name */
    ActionBarContainer f891h;

    /* renamed from: i  reason: collision with root package name */
    private l1 f892i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f893j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f894k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f895l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f896m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f897n;

    /* renamed from: o  reason: collision with root package name */
    boolean f898o;

    /* renamed from: p  reason: collision with root package name */
    private int f899p;

    /* renamed from: q  reason: collision with root package name */
    private int f900q;

    /* renamed from: r  reason: collision with root package name */
    private final Rect f901r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f902s;

    /* renamed from: t  reason: collision with root package name */
    private final Rect f903t;

    /* renamed from: u  reason: collision with root package name */
    private final Rect f904u;

    /* renamed from: v  reason: collision with root package name */
    private final Rect f905v;

    /* renamed from: w  reason: collision with root package name */
    private final Rect f906w;

    /* renamed from: x  reason: collision with root package name */
    private final Rect f907x;

    /* renamed from: y  reason: collision with root package name */
    private g3 f908y;

    /* renamed from: z  reason: collision with root package name */
    private g3 f909z;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = null;
            actionBarOverlayLayout.f898o = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = null;
            actionBarOverlayLayout.f898o = false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = actionBarOverlayLayout.f891h.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.F);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = actionBarOverlayLayout.f891h.animate().translationY(-ActionBarOverlayLayout.this.f891h.getHeight()).setListener(ActionBarOverlayLayout.this.F);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();

        void c(boolean z9);

        void d();

        void e();

        void onWindowVisibilityChanged(int i10);
    }

    /* loaded from: classes.dex */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f889f = 0;
        this.f901r = new Rect();
        this.f902s = new Rect();
        this.f903t = new Rect();
        this.f904u = new Rect();
        this.f905v = new Rect();
        this.f906w = new Rect();
        this.f907x = new Rect();
        g3 g3Var = g3.f3602b;
        this.f908y = g3Var;
        this.f909z = g3Var;
        this.A = g3Var;
        this.B = g3Var;
        this.F = new a();
        this.G = new b();
        this.H = new c();
        p(context);
        this.I = new androidx.core.view.k0(this);
    }

    private void b() {
        o();
        this.H.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean k(View view, Rect rect, boolean z9, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        e eVar = (e) view.getLayoutParams();
        if (z9) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z13 = true;
                if (z10) {
                    int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    int i13 = rect.top;
                    if (i12 != i13) {
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                        z13 = true;
                    }
                }
                if (z12) {
                    int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
                    int i15 = rect.right;
                    if (i14 != i15) {
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                        z13 = true;
                    }
                }
                if (z11) {
                    int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    int i17 = rect.bottom;
                    if (i16 != i17) {
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                        return true;
                    }
                }
                return z13;
            }
        }
        z13 = false;
        if (z10) {
        }
        if (z12) {
        }
        if (z11) {
        }
        return z13;
    }

    private l1 n(View view) {
        if (view instanceof l1) {
            return (l1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void p(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(J);
        this.f888e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f893j = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f894k = context.getApplicationInfo().targetSdkVersion < 19;
        this.D = new OverScroller(context);
    }

    private void r() {
        o();
        postDelayed(this.H, 600L);
    }

    private void s() {
        o();
        postDelayed(this.G, 600L);
    }

    private void u() {
        o();
        this.G.run();
    }

    private boolean v(float f10) {
        this.D.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.D.getFinalY() > this.f891h.getHeight();
    }

    @Override // androidx.appcompat.widget.k1
    public void a(Menu menu, m.a aVar) {
        t();
        this.f892i.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.k1
    public boolean c() {
        t();
        return this.f892i.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.k1
    public void d() {
        t();
        this.f892i.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f893j == null || this.f894k) {
            return;
        }
        int bottom = this.f891h.getVisibility() == 0 ? (int) (this.f891h.getBottom() + this.f891h.getTranslationY() + 0.5f) : 0;
        this.f893j.setBounds(0, bottom, getWidth(), this.f893j.getIntrinsicHeight() + bottom);
        this.f893j.draw(canvas);
    }

    @Override // androidx.appcompat.widget.k1
    public boolean e() {
        t();
        return this.f892i.e();
    }

    @Override // androidx.appcompat.widget.k1
    public boolean f() {
        t();
        return this.f892i.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.k1
    public boolean g() {
        t();
        return this.f892i.g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f891h;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.I.a();
    }

    public CharSequence getTitle() {
        t();
        return this.f892i.getTitle();
    }

    @Override // androidx.appcompat.widget.k1
    public boolean h() {
        t();
        return this.f892i.h();
    }

    @Override // androidx.appcompat.widget.k1
    public void i(int i10) {
        t();
        if (i10 == 2) {
            this.f892i.v();
        } else if (i10 == 5) {
            this.f892i.w();
        } else if (i10 != 109) {
        } else {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.k1
    public void j() {
        t();
        this.f892i.i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: l */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void o() {
        removeCallbacks(this.G);
        removeCallbacks(this.H);
        ViewPropertyAnimator viewPropertyAnimator = this.E;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        t();
        g3 v9 = g3.v(windowInsets, this);
        boolean k10 = k(this.f891h, new Rect(v9.i(), v9.k(), v9.j(), v9.h()), true, true, false, true);
        androidx.core.view.v0.h(this, v9, this.f901r);
        Rect rect = this.f901r;
        g3 l10 = v9.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f908y = l10;
        boolean z9 = true;
        if (!this.f909z.equals(l10)) {
            this.f909z = this.f908y;
            k10 = true;
        }
        if (this.f902s.equals(this.f901r)) {
            z9 = k10;
        } else {
            this.f902s.set(this.f901r);
        }
        if (z9) {
            requestLayout();
        }
        return v9.a().c().b().t();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p(getContext());
        androidx.core.view.v0.o0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        g3 a10;
        t();
        measureChildWithMargins(this.f891h, i10, 0, i11, 0);
        e eVar = (e) this.f891h.getLayoutParams();
        int max = Math.max(0, this.f891h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f891h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f891h.getMeasuredState());
        boolean z9 = (androidx.core.view.v0.N(this) & RecognitionOptions.QR_CODE) != 0;
        if (z9) {
            measuredHeight = this.f888e;
            if (this.f896m && this.f891h.getTabContainer() != null) {
                measuredHeight += this.f888e;
            }
        } else {
            measuredHeight = this.f891h.getVisibility() != 8 ? this.f891h.getMeasuredHeight() : 0;
        }
        this.f903t.set(this.f901r);
        g3 g3Var = this.f908y;
        this.A = g3Var;
        if (this.f895l || z9) {
            a10 = new g3.b(this.A).d(androidx.core.graphics.b.b(g3Var.i(), this.A.k() + measuredHeight, this.A.j(), this.A.h() + 0)).a();
        } else {
            Rect rect = this.f903t;
            rect.top += measuredHeight;
            rect.bottom += 0;
            a10 = g3Var.l(0, measuredHeight, 0, 0);
        }
        this.A = a10;
        k(this.f890g, this.f903t, true, true, true, true);
        if (!this.B.equals(this.A)) {
            g3 g3Var2 = this.A;
            this.B = g3Var2;
            androidx.core.view.v0.i(this.f890g, g3Var2);
        }
        measureChildWithMargins(this.f890g, i10, 0, i11, 0);
        e eVar2 = (e) this.f890g.getLayoutParams();
        int max3 = Math.max(max, this.f890g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f890g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f890g.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z9) {
        if (this.f897n && z9) {
            if (v(f11)) {
                b();
            } else {
                u();
            }
            this.f898o = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // androidx.core.view.i0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f899p + i11;
        this.f899p = i14;
        setActionBarHideOffset(i14);
    }

    @Override // androidx.core.view.i0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.j0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.I.b(view, view2, i10);
        this.f899p = getActionBarHideOffset();
        o();
        d dVar = this.C;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // androidx.core.view.i0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f891h.getVisibility() != 0) {
            return false;
        }
        return this.f897n;
    }

    @Override // androidx.core.view.i0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f897n && !this.f898o) {
            if (this.f899p <= this.f891h.getHeight()) {
                s();
            } else {
                r();
            }
        }
        d dVar = this.C;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // androidx.core.view.i0
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        t();
        int i11 = this.f900q ^ i10;
        this.f900q = i10;
        boolean z9 = (i10 & 4) == 0;
        boolean z10 = (i10 & RecognitionOptions.QR_CODE) != 0;
        d dVar = this.C;
        if (dVar != null) {
            dVar.c(!z10);
            if (z9 || !z10) {
                this.C.a();
            } else {
                this.C.d();
            }
        }
        if ((i11 & RecognitionOptions.QR_CODE) == 0 || this.C == null) {
            return;
        }
        androidx.core.view.v0.o0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f889f = i10;
        d dVar = this.C;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i10);
        }
    }

    public boolean q() {
        return this.f895l;
    }

    public void setActionBarHideOffset(int i10) {
        o();
        this.f891h.setTranslationY(-Math.max(0, Math.min(i10, this.f891h.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.C = dVar;
        if (getWindowToken() != null) {
            this.C.onWindowVisibilityChanged(this.f889f);
            int i10 = this.f900q;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                androidx.core.view.v0.o0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z9) {
        this.f896m = z9;
    }

    public void setHideOnContentScrollEnabled(boolean z9) {
        if (z9 != this.f897n) {
            this.f897n = z9;
            if (z9) {
                return;
            }
            o();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        t();
        this.f892i.setIcon(i10);
    }

    public void setIcon(Drawable drawable) {
        t();
        this.f892i.setIcon(drawable);
    }

    public void setLogo(int i10) {
        t();
        this.f892i.n(i10);
    }

    public void setOverlayMode(boolean z9) {
        this.f895l = z9;
        this.f894k = z9 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z9) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.k1
    public void setWindowCallback(Window.Callback callback) {
        t();
        this.f892i.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.k1
    public void setWindowTitle(CharSequence charSequence) {
        t();
        this.f892i.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void t() {
        if (this.f890g == null) {
            this.f890g = (ContentFrameLayout) findViewById(h.f.f9192b);
            this.f891h = (ActionBarContainer) findViewById(h.f.f9193c);
            this.f892i = n(findViewById(h.f.f9191a));
        }
    }
}
