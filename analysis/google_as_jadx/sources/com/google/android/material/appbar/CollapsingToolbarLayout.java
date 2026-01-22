package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private int A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private int F;
    private boolean G;
    private pac H;
    public final kkt a;
    final kkt b;
    final kju c;
    Drawable d;
    int e;
    public xn f;
    private boolean g;
    private int h;
    private ViewGroup i;
    private View j;
    private View k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private final Rect q;
    private boolean r;
    private boolean s;
    private Drawable t;
    private int u;
    private boolean v;
    private ValueAnimator w;
    private long x;
    private final TimeInterpolator y;
    private final TimeInterpolator z;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static mnd g(View view) {
        mnd mndVar = (mnd) view.getTag(R.id.view_offset_helper);
        if (mndVar == null) {
            mnd mndVar2 = new mnd(view);
            view.setTag(R.id.view_offset_helper, mndVar2);
            return mndVar2;
        }
        return mndVar;
    }

    private static int h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return view.getMeasuredHeight();
    }

    private final void i(AppBarLayout appBarLayout) {
        if (o()) {
            appBarLayout.f = false;
        }
    }

    private final void j() {
        View view;
        if (!this.g) {
            return;
        }
        ViewGroup viewGroup = null;
        this.i = null;
        this.j = null;
        int i = this.h;
        if (i != -1) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
            this.i = viewGroup2;
            if (viewGroup2 != null) {
                ViewParent parent = viewGroup2.getParent();
                View view2 = viewGroup2;
                while (parent != this && parent != null) {
                    if (parent instanceof View) {
                        view2 = (View) parent;
                    }
                    parent = parent.getParent();
                    view2 = view2;
                }
                this.j = view2;
            }
        }
        if (this.i == null) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                    viewGroup = (ViewGroup) childAt;
                    break;
                }
            }
            this.i = viewGroup;
        }
        if (!this.r && (view = this.k) != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(this.k);
            }
        }
        if (this.r && this.i != null) {
            if (this.k == null) {
                this.k = new View(getContext());
            }
            if (this.k.getParent() == null) {
                this.i.addView(this.k, -1, -1);
            }
        }
        this.g = false;
    }

    private final void k(Drawable drawable, int i, int i2) {
        l(drawable, this.i, i, i2);
    }

    private final void l(Drawable drawable, View view, int i, int i2) {
        if (o() && view != null && this.r) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    private final void m(int i, int i2, int i3, int i4, boolean z) {
        View view;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z4;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z5;
        int i15;
        if (this.r && (view = this.k) != null) {
            if (view.isAttachedToWindow() && this.k.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.s = z2;
            if (!z2) {
                if (z) {
                    z3 = true;
                } else {
                    return;
                }
            } else {
                z3 = z;
            }
            int i16 = i4 - i2;
            int i17 = i3 - i;
            int layoutDirection = getLayoutDirection();
            View view2 = this.j;
            if (view2 == null) {
                view2 = this.i;
            }
            int a = a(view2);
            kku.a(this, this.k, this.q);
            ViewGroup viewGroup = this.i;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                i6 = toolbar.o;
                i7 = toolbar.p;
                i8 = toolbar.q;
                i5 = toolbar.r;
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                i6 = toolbar2.getTitleMarginStart();
                i7 = toolbar2.getTitleMarginEnd();
                i8 = toolbar2.getTitleMarginTop();
                i5 = toolbar2.getTitleMarginBottom();
            } else {
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
            }
            boolean isEmpty = TextUtils.isEmpty(this.b.p);
            if (layoutDirection == 1) {
                i9 = i7;
            } else {
                i9 = i6;
            }
            if (layoutDirection != 1) {
                i6 = i7;
            }
            if (isEmpty) {
                this.a.h(this.q.left + i9, this.q.top + a + i8, this.q.right - i6, (this.q.bottom + a) - i5);
            } else {
                this.a.h(this.q.left + i9, this.q.top + a + i8, this.q.right - i6, (int) (((this.q.bottom + a) - i5) - this.b.a()));
                this.b.h(this.q.left + i9, (int) (this.q.top + a + i8 + this.a.a()), this.q.right - i6, (this.q.bottom + a) - i5);
            }
            if (TextUtils.isEmpty(this.b.p)) {
                kkt kktVar = this.a;
                if (layoutDirection == 1) {
                    i14 = this.n;
                    z5 = true;
                } else {
                    i14 = this.l;
                    z5 = false;
                }
                int i18 = this.q.top + this.m;
                if (z5) {
                    i15 = this.l;
                } else {
                    i15 = this.n;
                }
                kktVar.l(i14, i18, i17 - i15, i16 - this.o);
                this.a.g(z3);
                return;
            }
            kkt kktVar2 = this.a;
            if (layoutDirection == 1) {
                i10 = this.n;
                z4 = true;
            } else {
                i10 = this.l;
                z4 = false;
            }
            int i19 = this.q.top + this.m;
            if (z4) {
                i11 = this.l;
            } else {
                i11 = this.n;
            }
            kktVar2.l(i10, i19, i17 - i11, (int) (((i16 - this.o) - this.b.b()) - this.p));
            kkt kktVar3 = this.b;
            if (z4) {
                i12 = this.n;
            } else {
                i12 = this.l;
            }
            float b = this.q.top + this.m + this.a.b();
            float f = this.p;
            if (z4) {
                i13 = this.l;
            } else {
                i13 = this.n;
            }
            kktVar3.l(i12, (int) (b + f), i17 - i13, i16 - this.o);
            this.a.g(z3);
            this.b.g(z3);
        }
    }

    private final void n() {
        CharSequence charSequence;
        if (this.i != null && this.r && TextUtils.isEmpty(this.a.p)) {
            ViewGroup viewGroup = this.i;
            if (viewGroup instanceof Toolbar) {
                charSequence = ((Toolbar) viewGroup).t;
            } else if (viewGroup instanceof android.widget.Toolbar) {
                charSequence = ((android.widget.Toolbar) viewGroup).getTitle();
            } else {
                charSequence = null;
            }
            e(charSequence);
        }
    }

    private final boolean o() {
        if (this.C == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(View view) {
        return ((getHeight() - g(view).b) - view.getHeight()) - ((khw) view.getLayoutParams()).bottomMargin;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 >= 0) {
            return i2 + this.D + this.F;
        }
        xn xnVar = this.f;
        if (xnVar != null) {
            i = xnVar.d();
        } else {
            i = 0;
        }
        int minimumHeight = getMinimumHeight();
        if (minimumHeight > 0) {
            return Math.min(minimumHeight + minimumHeight + i, getHeight());
        }
        return getHeight() / 3;
    }

    public final void c(Drawable drawable) {
        Drawable drawable2 = this.t;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.t = drawable3;
            if (drawable3 != null) {
                k(drawable3, getWidth(), getHeight());
                this.t.setCallback(this);
                this.t.setAlpha(this.u);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof khw;
    }

    public final void d(int i) {
        ViewGroup viewGroup;
        if (i != this.u) {
            if (this.t != null && (viewGroup = this.i) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.u = i;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        Drawable drawable;
        super.draw(canvas);
        j();
        if (this.i == null && (drawable = this.t) != null && this.u > 0) {
            drawable.mutate().setAlpha(this.u);
            this.t.draw(canvas);
        }
        if (this.r && this.s) {
            if (this.i != null && this.t != null && this.u > 0 && o()) {
                kkt kktVar = this.a;
                if (kktVar.b < kktVar.d) {
                    int save = canvas.save();
                    canvas.clipRect(this.t.getBounds(), Region.Op.DIFFERENCE);
                    this.a.d(canvas);
                    this.b.d(canvas);
                    canvas.restoreToCount(save);
                }
            }
            this.a.d(canvas);
            this.b.d(canvas);
        }
        if (this.d != null && this.u > 0) {
            xn xnVar = this.f;
            if (xnVar != null) {
                i = xnVar.d();
            } else {
                i = 0;
            }
            if (i > 0) {
                this.d.setBounds(0, -this.e, getWidth(), i - this.e);
                this.d.mutate().setAlpha(this.u);
                this.d.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.t;
        if (drawable != null && this.u > 0 && ((view2 = this.j) == null || view2 == this ? view == this.i : view == view2)) {
            l(drawable, view, getWidth(), getHeight());
            this.t.mutate().setAlpha(this.u);
            this.t.draw(canvas);
            z = true;
        } else {
            z = false;
        }
        if (super.drawChild(canvas, view, j) || z) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.d;
        boolean z2 = false;
        if (drawable != null && drawable.isStateful()) {
            z = drawable.setState(drawableState);
        } else {
            z = false;
        }
        Drawable drawable2 = this.t;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        kkt kktVar = this.a;
        if (kktVar != null) {
            kktVar.q = drawableState;
            ColorStateList colorStateList2 = kktVar.g;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = kktVar.f) != null && colorStateList.isStateful())) {
                kktVar.f();
                z2 = true;
            }
            z |= z2;
        }
        if (z) {
            invalidate();
        }
    }

    public final void e(CharSequence charSequence) {
        CharSequence charSequence2;
        this.a.s(charSequence);
        if (this.r) {
            charSequence2 = this.a.p;
        } else {
            charSequence2 = null;
        }
        setContentDescription(charSequence2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        boolean z;
        TimeInterpolator timeInterpolator;
        if (this.t != null || this.d != null) {
            int height = getHeight() + this.e;
            int b = b();
            boolean z2 = true;
            int i = 0;
            if (height < b) {
                z = true;
            } else {
                z = false;
            }
            if (!isLaidOut() || isInEditMode()) {
                z2 = false;
            }
            if (this.v != z) {
                if (height < b) {
                    i = 255;
                }
                if (z2) {
                    j();
                    ValueAnimator valueAnimator = this.w;
                    if (valueAnimator == null) {
                        ValueAnimator valueAnimator2 = new ValueAnimator();
                        this.w = valueAnimator2;
                        if (i > this.u) {
                            timeInterpolator = this.y;
                        } else {
                            timeInterpolator = this.z;
                        }
                        valueAnimator2.setInterpolator(timeInterpolator);
                        this.w.addUpdateListener(new khv(this));
                    } else if (valueAnimator.isRunning()) {
                        this.w.cancel();
                    }
                    this.w.setDuration(this.x);
                    this.w.setIntValues(this.u, i);
                    this.w.start();
                } else {
                    d(i);
                }
                this.v = z;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new khw();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            i(appBarLayout);
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.H == null) {
                this.H = new pac(this, null);
            }
            pac pacVar = this.H;
            if (appBarLayout.d == null) {
                appBarLayout.d = new ArrayList();
            }
            if (pacVar != null && !appBarLayout.d.contains(pacVar)) {
                appBarLayout.d.add(pacVar);
            }
            int i = wt.a;
            wl.i(this);
        }
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.a.e(configuration);
        if (this.B != configuration.orientation && this.G && this.a.b == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.b == 0) {
                    appBarLayout.b = 2;
                }
            }
        }
        this.B = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        List list;
        ViewParent parent = getParent();
        pac pacVar = this.H;
        if (pacVar != null && (parent instanceof AppBarLayout) && (list = ((AppBarLayout) parent).d) != null) {
            list.remove(pacVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xn xnVar = this.f;
        if (xnVar != null) {
            int d = xnVar.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < d) {
                    int i6 = wt.a;
                    childAt.offsetTopAndBottom(d);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            g(getChildAt(i7)).R();
        }
        m(i, i2, i3, i4, false);
        n();
        f();
        int childCount3 = getChildCount();
        for (int i8 = 0; i8 < childCount3; i8++) {
            g(getChildAt(i8)).Q();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        int i3;
        j();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        xn xnVar = this.f;
        if (xnVar != null) {
            i3 = xnVar.d();
        } else {
            i3 = 0;
        }
        if ((mode == 0 || this.E) && i3 > 0) {
            this.D = i3;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + i3, 1073741824));
        }
        if (this.G && this.a.r > 1) {
            n();
            m(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            kkt kktVar = this.a;
            int i4 = kktVar.h;
            if (i4 > 1) {
                this.F = Math.round(kktVar.b()) * (i4 - 1);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.F, 1073741824));
            } else {
                this.F = 0;
            }
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            View view = this.j;
            if (view != null && view != this) {
                setMinimumHeight(h(view));
            } else {
                setMinimumHeight(h(viewGroup));
            }
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.t;
        if (drawable != null) {
            k(drawable, i, i2);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        Drawable drawable = this.d;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (drawable != null && drawable.isVisible() != z) {
            this.d.setVisible(z, false);
        }
        Drawable drawable2 = this.t;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.t.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.t && drawable != this.d) {
            return false;
        }
        return true;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected final /* synthetic */ FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new khw();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new khw(getContext(), attributeSet);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(kpc.a(context, attributeSet, i, 2132018978), attributeSet, i);
        int a;
        int i2;
        TextUtils.TruncateAt truncateAt;
        this.g = true;
        this.q = new Rect();
        this.A = -1;
        this.D = 0;
        this.F = 0;
        Context context2 = getContext();
        this.B = getResources().getConfiguration().orientation;
        kkt kktVar = new kkt(this);
        this.a = kktVar;
        kktVar.t(khf.e);
        kktVar.u();
        kju kjuVar = new kju(context2);
        this.c = kjuVar;
        TypedArray b = kla.b(context2, attributeSet, kia.c, i, 2132018978);
        kktVar.o(b.getInt(10, 8388691));
        kktVar.k(b.getInt(3, 8388627));
        int dimensionPixelSize = b.getDimensionPixelSize(11, 0);
        this.o = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.m = dimensionPixelSize;
        this.l = dimensionPixelSize;
        if (b.hasValue(14)) {
            this.l = b.getDimensionPixelSize(14, 0);
        }
        if (b.hasValue(13)) {
            this.n = b.getDimensionPixelSize(13, 0);
        }
        if (b.hasValue(15)) {
            this.m = b.getDimensionPixelSize(15, 0);
        }
        if (b.hasValue(12)) {
            this.o = b.getDimensionPixelSize(12, 0);
        }
        if (b.hasValue(16)) {
            this.p = b.getDimensionPixelSize(16, 0);
        }
        this.r = b.getBoolean(28, true);
        e(b.getText(26));
        kktVar.m(2132018173);
        kktVar.i(2132018142);
        if (b.hasValue(17)) {
            kktVar.m(b.getResourceId(17, 0));
        }
        if (b.hasValue(4)) {
            kktVar.i(b.getResourceId(4, 0));
        }
        if (b.hasValue(30)) {
            int i3 = b.getInt(30, -1);
            if (i3 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i3 != 1) {
                truncateAt = i3 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
            } else {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            }
            kktVar.o = truncateAt;
            kktVar.f();
        }
        if (b.hasValue(18)) {
            kktVar.n(knj.l(context2, b, 18));
        }
        if (b.hasValue(5)) {
            kktVar.j(knj.l(context2, b, 5));
        }
        this.A = b.getDimensionPixelSize(23, -1);
        if (b.hasValue(21) && (i2 = b.getInt(21, 1)) != kktVar.r) {
            kktVar.r = i2;
            kktVar.f();
        }
        if (b.hasValue(29)) {
            kktVar.r(AnimationUtils.loadInterpolator(context2, b.getResourceId(29, 0)));
        }
        kkt kktVar2 = new kkt(this);
        this.b = kktVar2;
        kktVar2.t(khf.e);
        kktVar2.u();
        if (b.hasValue(25)) {
            kktVar2.s(b.getText(25));
        }
        kktVar2.o(b.getInt(7, 8388691));
        kktVar2.k(b.getInt(0, 8388627));
        kktVar2.m(2132018119);
        kktVar2.i(2132018140);
        if (b.hasValue(8)) {
            kktVar2.m(b.getResourceId(8, 0));
        }
        if (b.hasValue(1)) {
            kktVar2.i(b.getResourceId(1, 0));
        }
        if (b.hasValue(9)) {
            kktVar2.n(knj.l(context2, b, 9));
        }
        if (b.hasValue(2)) {
            kktVar2.j(knj.l(context2, b, 2));
        }
        if (b.hasValue(29)) {
            kktVar2.r(AnimationUtils.loadInterpolator(context2, b.getResourceId(29, 0)));
        }
        this.x = b.getInt(22, 600);
        this.y = kjt.l(context2, R.attr.motionEasingStandardInterpolator, khf.c);
        this.z = kjt.l(context2, R.attr.motionEasingStandardInterpolator, khf.d);
        c(b.getDrawable(6));
        Drawable drawable = b.getDrawable(24);
        Drawable drawable2 = this.d;
        ColorStateList colorStateList = null;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.d = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.d.setState(getDrawableState());
                }
                this.d.setLayoutDirection(getLayoutDirection());
                this.d.setVisible(getVisibility() == 0, false);
                this.d.setCallback(this);
                this.d.setAlpha(this.u);
            }
            postInvalidateOnAnimation();
        }
        this.C = b.getInt(27, 0);
        boolean o = o();
        kktVar.c = o;
        kktVar2.c = o;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            i((AppBarLayout) parent);
        }
        if (o && this.t == null) {
            Context context3 = getContext();
            TypedValue o2 = knj.o(context3, R.attr.colorSurfaceContainer);
            if (o2 != null) {
                if (o2.resourceId != 0) {
                    colorStateList = tx.c(context3, o2.resourceId);
                } else if (o2.data != 0) {
                    colorStateList = ColorStateList.valueOf(o2.data);
                }
            }
            if (colorStateList != null) {
                a = colorStateList.getDefaultColor();
            } else {
                a = kjuVar.a(kjuVar.b, getResources().getDimension(R.dimen.design_appbar_elevation));
            }
            c(new ColorDrawable(a));
        }
        this.h = b.getResourceId(31, -1);
        this.E = b.getBoolean(20, false);
        this.G = b.getBoolean(19, false);
        b.recycle();
        setWillNotDraw(false);
        khu khuVar = new khu(this);
        int i4 = wt.a;
        wn.i(this, khuVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new khw(layoutParams);
    }
}
