package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.as.R;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements sz {
    public boolean a;
    public int b;
    public xn c;
    public List d;
    public boolean e;
    public boolean f;
    public final List g;
    public Drawable h;
    public Integer i;
    private int j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private int o;
    private WeakReference p;
    private final boolean q;
    private ValueAnimator r;
    private ValueAnimator.AnimatorUpdateListener s;
    private final long t;
    private final TimeInterpolator u;
    private int[] v;
    private final float w;
    private Behavior x;

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public class BaseBehavior extends khy {
        public int a;
        public kjt b;
        private int d;
        private ValueAnimator e;
        private khr f;
        private WeakReference g;

        public BaseBehavior() {
        }

        public static final View am(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (((td) childAt.getLayoutParams()).a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private final void as(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int i = wt.a;
            if (wr.a(coordinatorLayout) != null) {
                return;
            }
            wt.g(coordinatorLayout, new khp(this, appBarLayout, coordinatorLayout));
        }

        private final void at(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int e = appBarLayout.e() + appBarLayout.getPaddingTop();
            int ag = ag() - e;
            int childCount = appBarLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = appBarLayout.getChildAt(i);
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    khs khsVar = (khs) childAt.getLayoutParams();
                    if (au(khsVar.a, 32)) {
                        top -= khsVar.topMargin;
                        bottom += khsVar.bottomMargin;
                    }
                    int i2 = -ag;
                    if (top <= i2 && bottom >= i2) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                View childAt2 = appBarLayout.getChildAt(i);
                khs khsVar2 = (khs) childAt2.getLayoutParams();
                int i3 = khsVar2.a;
                if ((i3 & 17) == 17) {
                    int i4 = -childAt2.getTop();
                    int i5 = -childAt2.getBottom();
                    if (i == 0 && appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                        i4 -= appBarLayout.e();
                    }
                    if (au(i3, 2)) {
                        i5 += childAt2.getMinimumHeight();
                    } else if (au(i3, 5)) {
                        int minimumHeight = childAt2.getMinimumHeight() + i5;
                        if (ag < minimumHeight) {
                            i4 = minimumHeight;
                        } else {
                            i5 = minimumHeight;
                        }
                    }
                    if (au(i3, 32)) {
                        i4 += khsVar2.topMargin;
                        i5 -= khsVar2.bottomMargin;
                    }
                    if (ag < (i5 + i4) / 2) {
                        i4 = i5;
                    }
                    av(coordinatorLayout, appBarLayout, ta.D(i4 + e, -appBarLayout.f(), 0));
                }
            }
        }

        private static boolean au(int i, int i2) {
            if ((i & i2) == i2) {
                return true;
            }
            return false;
        }

        private final void av(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int height;
            float abs = Math.abs(ag() - i);
            float abs2 = Math.abs(0.0f);
            if (abs2 > 0.0f) {
                height = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                height = (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            int ag = ag();
            if (ag == i) {
                ValueAnimator valueAnimator = this.e;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.e.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.e;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.e = valueAnimator3;
                valueAnimator3.setInterpolator(khf.e);
                this.e.addUpdateListener(new kho(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.e.setDuration(Math.min(height, 600));
            this.e.setIntValues(ag, i);
            this.e.start();
        }

        private static final View aw(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof wa) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static final void ax(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            List list;
            View view;
            boolean z2;
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                list = null;
                if (i3 < childCount) {
                    view = appBarLayout.getChildAt(i3);
                    if (abs >= view.getTop() && abs <= view.getBottom()) {
                        break;
                    }
                    i3++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                int i4 = ((khs) view.getLayoutParams()).a;
                if ((i4 & 1) != 0) {
                    int minimumHeight = view.getMinimumHeight();
                    z2 = true;
                    if (i2 > 0) {
                    }
                }
            }
            z2 = false;
            if (appBarLayout.f) {
                z2 = appBarLayout.m(aw(coordinatorLayout));
            }
            boolean l = appBarLayout.l(z2);
            if (!z) {
                if (l) {
                    ArrayList k = coordinatorLayout.h.k(appBarLayout);
                    if (k != null) {
                        list = new ArrayList(k);
                    }
                    if (list == null) {
                        list = Collections.emptyList();
                    }
                    int size = list.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ta taVar = ((td) ((View) list.get(i5)).getLayoutParams()).a;
                        if (taVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) taVar).d == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        @Override // defpackage.khy
        public final /* bridge */ /* synthetic */ int ae(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return (-appBarLayout.c()) + appBarLayout.e();
        }

        @Override // defpackage.khy
        public final /* synthetic */ int af(View view) {
            return ((AppBarLayout) view).f();
        }

        @Override // defpackage.khy
        public final int ag() {
            return aq() + this.a;
        }

        @Override // defpackage.khy
        public final /* bridge */ /* synthetic */ int ah(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            int i4;
            int i5;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int ag = ag();
            int i6 = 0;
            if (i2 != 0 && ag >= i2 && ag <= i3) {
                int D = ta.D(i, i2, i3);
                if (ag != D) {
                    if (appBarLayout.a) {
                        int abs = Math.abs(D);
                        int childCount = appBarLayout.getChildCount();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= childCount) {
                                break;
                            }
                            View childAt = appBarLayout.getChildAt(i7);
                            khs khsVar = (khs) childAt.getLayoutParams();
                            Interpolator interpolator = khsVar.b;
                            if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i8 = khsVar.a;
                                    if ((i8 & 1) != 0) {
                                        i5 = childAt.getHeight() + khsVar.topMargin + khsVar.bottomMargin;
                                        if ((i8 & 2) != 0) {
                                            i5 -= childAt.getMinimumHeight();
                                        }
                                    } else {
                                        i5 = 0;
                                    }
                                    if (childAt.getFitsSystemWindows()) {
                                        i5 -= appBarLayout.e();
                                    }
                                    if (i5 > 0) {
                                        float f = i5;
                                        i4 = Integer.signum(D) * (childAt.getTop() + Math.round(f * interpolator.getInterpolation((abs - childAt.getTop()) / f)));
                                    }
                                }
                            } else {
                                i7++;
                            }
                        }
                    }
                    i4 = D;
                    boolean ar = ar(i4);
                    int i9 = ag - D;
                    this.a = D - i4;
                    int i10 = 1;
                    if (ar) {
                        for (int i11 = 0; i11 < appBarLayout.getChildCount(); i11++) {
                            khs khsVar2 = (khs) appBarLayout.getChildAt(i11).getLayoutParams();
                            icq icqVar = khsVar2.c;
                            if (icqVar != null && (khsVar2.a & 1) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i11);
                                Rect rect = (Rect) icqVar.b;
                                childAt2.getDrawingRect(rect);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                rect.offset(0, -appBarLayout.e());
                                float abs2 = ((Rect) icqVar.b).top - Math.abs(aq());
                                if (abs2 <= 0.0f) {
                                    float C = 1.0f - ta.C(Math.abs(abs2 / ((Rect) icqVar.b).height()), 0.0f, 1.0f);
                                    float height = (-abs2) - ((((Rect) icqVar.b).height() * 0.3f) * (1.0f - (C * C)));
                                    childAt2.setTranslationY(height);
                                    childAt2.getDrawingRect((Rect) icqVar.a);
                                    ((Rect) icqVar.a).offset(0, (int) (-height));
                                    if (height >= ((Rect) icqVar.a).height()) {
                                        childAt2.setAlpha(0.0f);
                                    } else {
                                        childAt2.setAlpha(1.0f);
                                    }
                                    childAt2.setClipBounds((Rect) icqVar.a);
                                } else {
                                    childAt2.setClipBounds(null);
                                    childAt2.setTranslationY(0.0f);
                                    childAt2.setAlpha(1.0f);
                                }
                            }
                        }
                    } else if (appBarLayout.a) {
                        coordinatorLayout.b(appBarLayout);
                    }
                    appBarLayout.h(aq());
                    if (D < ag) {
                        i10 = -1;
                    }
                    ax(coordinatorLayout, appBarLayout, D, i10, false);
                    i6 = i9;
                }
            } else {
                this.a = 0;
            }
            as(coordinatorLayout, appBarLayout);
            return i6;
        }

        final khr ai(Parcelable parcelable, AppBarLayout appBarLayout) {
            boolean z;
            boolean z2;
            int aq = aq();
            int childCount = appBarLayout.getChildCount();
            boolean z3 = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + aq;
                if (childAt.getTop() + aq <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = yo.c;
                    }
                    khr khrVar = new khr(parcelable);
                    if (aq == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    khrVar.b = z;
                    if (!z && (-aq) >= appBarLayout.f()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    khrVar.a = z2;
                    khrVar.e = i;
                    if (bottom == childAt.getMinimumHeight() + appBarLayout.e()) {
                        z3 = true;
                    }
                    khrVar.g = z3;
                    khrVar.f = bottom / childAt.getHeight();
                    return khrVar;
                }
            }
            return null;
        }

        @Override // defpackage.khy
        public final /* bridge */ /* synthetic */ void aj(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            at(coordinatorLayout, appBarLayout);
            if (appBarLayout.f) {
                appBarLayout.l(appBarLayout.m(aw(coordinatorLayout)));
            }
        }

        final void ak(khr khrVar, boolean z) {
            if (this.f != null && !z) {
                return;
            }
            this.f = khrVar;
        }

        @Override // defpackage.khy
        public final /* bridge */ /* synthetic */ boolean al(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.b != null) {
                if (appBarLayout.getResources().getConfiguration().orientation == 2) {
                    return true;
                }
            } else {
                WeakReference weakReference = this.g;
                if (weakReference == null) {
                    return true;
                }
                View view2 = (View) weakReference.get();
                if (view2 != null && view2.isShown() && !view2.canScrollVertically(-1)) {
                    return true;
                }
            }
            return false;
        }

        public final void an(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int[] iArr) {
            int i2;
            int i3;
            if (i != 0) {
                if (i < 0) {
                    i2 = -appBarLayout.f();
                    i3 = appBarLayout.b() + i2;
                } else {
                    i2 = -appBarLayout.f();
                    i3 = 0;
                }
                int i4 = i2;
                int i5 = i3;
                if (i4 != i5) {
                    iArr[1] = ao(coordinatorLayout, appBarLayout, i, i4, i5);
                }
            }
            if (appBarLayout.f) {
                appBarLayout.l(appBarLayout.m(view));
            }
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ void c(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.d == 0 || i == 1) {
                at(coordinatorLayout, appBarLayout);
                if (appBarLayout.f) {
                    appBarLayout.l(appBarLayout.m(view2));
                }
            }
            this.g = new WeakReference(view2);
        }

        @Override // defpackage.kib, defpackage.ta
        public final /* bridge */ /* synthetic */ boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
            int round;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.e(coordinatorLayout, appBarLayout, i);
            int i2 = appBarLayout.b;
            khr khrVar = this.f;
            if (khrVar != null && (i2 & 8) == 0) {
                if (khrVar.a) {
                    ap(coordinatorLayout, appBarLayout, -appBarLayout.f());
                } else if (khrVar.b) {
                    ap(coordinatorLayout, appBarLayout, 0);
                } else {
                    View childAt = appBarLayout.getChildAt(khrVar.e);
                    int i3 = -childAt.getBottom();
                    if (this.f.g) {
                        round = childAt.getMinimumHeight() + appBarLayout.e();
                    } else {
                        round = Math.round(childAt.getHeight() * this.f.f);
                    }
                    ap(coordinatorLayout, appBarLayout, i3 + round);
                }
            } else if (i2 != 0) {
                int i4 = i2 & 4;
                if ((i2 & 2) != 0) {
                    int i5 = -appBarLayout.f();
                    if (i4 != 0) {
                        av(coordinatorLayout, appBarLayout, i5);
                    } else {
                        ap(coordinatorLayout, appBarLayout, i5);
                    }
                } else if ((i2 & 1) != 0) {
                    if (i4 != 0) {
                        av(coordinatorLayout, appBarLayout, 0);
                    } else {
                        ap(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.b = 0;
            this.f = null;
            ar(ta.D(aq(), -appBarLayout.f(), 0));
            ax(coordinatorLayout, appBarLayout, aq(), 0, true);
            appBarLayout.h(aq());
            as(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((td) appBarLayout.getLayoutParams()).height != -2) {
                return false;
            }
            coordinatorLayout.m(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int[] iArr, int i2) {
            an(coordinatorLayout, (AppBarLayout) view, view2, i, iArr);
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ void n(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i3 < 0) {
                iArr[1] = ao(coordinatorLayout, appBarLayout, i3, -appBarLayout.c(), 0);
            }
            if (i3 == 0) {
                as(coordinatorLayout, appBarLayout);
            }
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ void o(View view, Parcelable parcelable) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (parcelable instanceof khr) {
                ak((khr) parcelable, true);
                Parcelable parcelable2 = this.f.d;
                return;
            }
            this.f = null;
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ Parcelable p(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            khr ai = ai(absSavedState, (AppBarLayout) view);
            if (ai == null) {
                return absSavedState;
            }
            return ai;
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ boolean q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z = false;
            if ((i & 2) != 0 && (appBarLayout.f || appBarLayout.e || (appBarLayout.f() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()))) {
                z = true;
            }
            if (z && (valueAnimator = this.e) != null) {
                valueAnimator.cancel();
            }
            this.g = null;
            this.d = i2;
            return z;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public class Behavior extends BaseBehavior {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: PG */
    /* loaded from: classes.dex */
    public class ScrollingViewBehavior extends khz {
        public ScrollingViewBehavior() {
        }

        static final AppBarLayout ah(List list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = (View) list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // defpackage.khz
        public final float ae(View view) {
            int i;
            int i2;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int f = appBarLayout.f();
                int b = appBarLayout.b();
                ta taVar = ((td) appBarLayout.getLayoutParams()).a;
                if (taVar instanceof BaseBehavior) {
                    i = ((BaseBehavior) taVar).ag();
                } else {
                    i = 0;
                }
                if ((b == 0 || f + i > b) && (i2 = f - b) != 0) {
                    return (i / i2) + 1.0f;
                }
                return 0.0f;
            }
            return 0.0f;
        }

        @Override // defpackage.khz
        public final int af(View view) {
            return ((AppBarLayout) view).f();
        }

        @Override // defpackage.khz
        public final /* bridge */ /* synthetic */ View ag(List list) {
            return ah(list);
        }

        @Override // defpackage.kib, defpackage.ta
        public /* bridge */ /* synthetic */ boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
            super.e(coordinatorLayout, view, i);
            return true;
        }

        @Override // defpackage.ta
        public final boolean f(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout ah = ah(coordinatorLayout.a(view));
            if (ah != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.a;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    ah.j(false, !z);
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.ta
        public final boolean h(View view) {
            return view instanceof AppBarLayout;
        }

        @Override // defpackage.ta
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ta taVar = ((td) view2.getLayoutParams()).a;
            if (taVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) taVar).a) + this.c) - ai(view2);
                int i = wt.a;
                view.offsetTopAndBottom(bottom);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f) {
                    appBarLayout.l(appBarLayout.m(view));
                }
            }
        }

        @Override // defpackage.ta
        public final void j(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                wt.g(coordinatorLayout, null);
            }
        }

        @Override // defpackage.ta
        public final /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            int i4;
            xn xnVar;
            int i5 = view.getLayoutParams().height;
            if (i5 != -1) {
                if (i5 != -2) {
                    return false;
                }
                i5 = -2;
            }
            View ag = ag(coordinatorLayout.a(view));
            if (ag == null) {
                return false;
            }
            int size = View.MeasureSpec.getSize(i3);
            if (size > 0) {
                if (ag.getFitsSystemWindows() && (xnVar = coordinatorLayout.e) != null) {
                    size += xnVar.d() + xnVar.a();
                }
            } else {
                size = coordinatorLayout.getHeight();
            }
            int af = size + af(ag);
            int measuredHeight = ag.getMeasuredHeight();
            if (ak()) {
                view.setTranslationY(-measuredHeight);
            } else {
                view.setTranslationY(0.0f);
                af -= measuredHeight;
            }
            if (i5 == -1) {
                i4 = 1073741824;
            } else {
                i4 = Integer.MIN_VALUE;
            }
            coordinatorLayout.m(view, i, i2, View.MeasureSpec.makeMeasureSpec(af, i4));
            return true;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kia.f);
            this.d = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    protected static final khs n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new khs((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new khs((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new khs(layoutParams);
    }

    private final void o() {
        Behavior behavior = this.x;
        khr khrVar = null;
        if (behavior != null && this.k != -1 && this.b == 0) {
            khrVar = behavior.ai(yo.c, this);
        }
        this.k = -1;
        this.l = -1;
        this.m = -1;
        if (khrVar != null) {
            this.x.ak(khrVar, false);
        }
    }

    private final void p(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        if (true != z) {
            i = 2;
        } else {
            i = 1;
        }
        int i3 = 0;
        if (true != z2) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        int i4 = i | i2;
        if (true == z3) {
            i3 = 8;
        }
        this.b = i4 | i3;
        requestLayout();
    }

    private final void q(float f, float f2) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.r = ofFloat;
        ofFloat.setDuration(this.t);
        this.r.setInterpolator(this.u);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.s;
        if (animatorUpdateListener != null) {
            this.r.addUpdateListener(animatorUpdateListener);
        }
        this.r.start();
    }

    private final boolean r() {
        if (this.h != null && e() > 0) {
            return true;
        }
        return false;
    }

    private final boolean s() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sz
    public final ta a() {
        Behavior behavior = new Behavior();
        this.x = behavior;
        return behavior;
    }

    public final int b() {
        int i;
        int minimumHeight;
        int i2 = this.l;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                khs khsVar = (khs) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = khsVar.a;
                if ((i4 & 5) == 5) {
                    int i5 = khsVar.topMargin + khsVar.bottomMargin;
                    if ((i4 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if ((i4 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        i = i5 + measuredHeight;
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            i = Math.min(i, measuredHeight - e());
                        }
                        i3 += i;
                    }
                    i = i5 + minimumHeight;
                    if (childCount == 0) {
                        i = Math.min(i, measuredHeight - e());
                    }
                    i3 += i;
                } else if (i3 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i3);
        this.l = max;
        return max;
    }

    final int c() {
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                khs khsVar = (khs) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + khsVar.topMargin + khsVar.bottomMargin;
                int i4 = khsVar.a;
                if ((i4 & 1) == 0) {
                    break;
                }
                i3 += measuredHeight;
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.m = max;
        return max;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof khs;
    }

    public final int d() {
        int e = e();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            if (childCount > 0) {
                minimumHeight = getChildAt(childCount - 1).getMinimumHeight();
            } else {
                minimumHeight = 0;
            }
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return minimumHeight + minimumHeight + e;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (r()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.j);
            this.h.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.h;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    final int e() {
        xn xnVar = this.c;
        if (xnVar != null) {
            return xnVar.d();
        }
        return 0;
    }

    public final int f() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                khs khsVar = (khs) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = khsVar.a;
                if ((i4 & 1) == 0) {
                    break;
                }
                i3 += measuredHeight + khsVar.topMargin + khsVar.bottomMargin;
                if (i2 == 0) {
                    if (childAt.getFitsSystemWindows()) {
                        i3 -= e();
                    }
                    i2 = 0;
                }
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.k = max;
        return max;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g */
    public final khs generateLayoutParams(AttributeSet attributeSet) {
        return new khs(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new khs();
    }

    final void h(int i) {
        int i2;
        this.j = i;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        List list = this.d;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                pac pacVar = (pac) this.d.get(i3);
                if (pacVar != null) {
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) pacVar.a;
                    collapsingToolbarLayout.e = i;
                    xn xnVar = collapsingToolbarLayout.f;
                    if (xnVar != null) {
                        i2 = xnVar.d();
                    } else {
                        i2 = 0;
                    }
                    int childCount = ((CollapsingToolbarLayout) pacVar.a).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = ((CollapsingToolbarLayout) pacVar.a).getChildAt(i4);
                        khw khwVar = (khw) childAt.getLayoutParams();
                        mnd g = CollapsingToolbarLayout.g(childAt);
                        int i5 = khwVar.a;
                        if (i5 != 1) {
                            if (i5 == 2) {
                                g.S(Math.round((-i) * khwVar.b));
                            }
                        } else {
                            g.S(ta.D(-i, 0, ((CollapsingToolbarLayout) pacVar.a).a(childAt)));
                        }
                    }
                    ((CollapsingToolbarLayout) pacVar.a).f();
                    CollapsingToolbarLayout collapsingToolbarLayout2 = (CollapsingToolbarLayout) pacVar.a;
                    if (collapsingToolbarLayout2.d != null && i2 > 0) {
                        collapsingToolbarLayout2.postInvalidateOnAnimation();
                    }
                    CollapsingToolbarLayout collapsingToolbarLayout3 = (CollapsingToolbarLayout) pacVar.a;
                    int height = collapsingToolbarLayout3.getHeight();
                    int minimumHeight = height - collapsingToolbarLayout3.getMinimumHeight();
                    int b = height - ((CollapsingToolbarLayout) pacVar.a).b();
                    int i6 = minimumHeight - i2;
                    float f = b;
                    float f2 = i6;
                    float f3 = f / f2;
                    ((CollapsingToolbarLayout) pacVar.a).a.q(Math.min(1.0f, f3));
                    CollapsingToolbarLayout collapsingToolbarLayout4 = (CollapsingToolbarLayout) pacVar.a;
                    kkt kktVar = collapsingToolbarLayout4.a;
                    kktVar.e = collapsingToolbarLayout4.e + i6;
                    kktVar.p(Math.abs(i) / f2);
                    ((CollapsingToolbarLayout) pacVar.a).b.q(Math.min(1.0f, f3));
                    CollapsingToolbarLayout collapsingToolbarLayout5 = (CollapsingToolbarLayout) pacVar.a;
                    kkt kktVar2 = collapsingToolbarLayout5.b;
                    kktVar2.e = collapsingToolbarLayout5.e + i6;
                    kktVar2.p(Math.abs(i) / f2);
                }
            }
        }
    }

    public final void i(boolean z) {
        j(z, isLaidOut());
    }

    public final void j(boolean z, boolean z2) {
        p(z, z2, true);
    }

    public final void k() {
        setWillNotDraw(!r());
    }

    final boolean l(boolean z) {
        float f;
        float f2;
        if (this.e != z) {
            this.e = z;
            refreshDrawableState();
            if (!(getBackground() instanceof knm)) {
                return true;
            }
            float f3 = 0.0f;
            if (this.q) {
                if (true != z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                if (true == z) {
                    f3 = 1.0f;
                }
                q(f2, f3);
                return true;
            } else if (!this.f) {
                return true;
            } else {
                if (z) {
                    f = 0.0f;
                } else {
                    f = this.w;
                }
                if (z) {
                    f3 = this.w;
                }
                q(f, f3);
                return true;
            }
        }
        return false;
    }

    final boolean m(View view) {
        int i;
        View view2;
        View view3 = null;
        if (this.p == null && (i = this.o) != -1) {
            if (view != null) {
                view2 = view.findViewById(i);
            } else {
                view2 = null;
            }
            if (view2 == null && (getParent() instanceof ViewGroup)) {
                view2 = ((ViewGroup) getParent()).findViewById(this.o);
            }
            if (view2 != null) {
                this.p = new WeakReference(view2);
            }
        }
        WeakReference weakReference = this.p;
        if (weakReference != null) {
            view3 = (View) weakReference.get();
        }
        if (view3 != null) {
            view = view3;
        }
        if (view == null) {
            return false;
        }
        if (!view.canScrollVertically(-1) && view.getScrollY() <= 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        knj.f(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final int[] onCreateDrawableState(int i) {
        int i2;
        boolean z;
        int i3;
        if (this.v == null) {
            this.v = new int[4];
        }
        int[] iArr = this.v;
        int length = iArr.length;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 4);
        boolean z2 = this.n;
        if (true != z2) {
            i2 = -2130969892;
        } else {
            i2 = R.attr.state_liftable;
        }
        boolean z3 = false;
        iArr[0] = i2;
        int i4 = -2130969893;
        if (z2) {
            if (this.e) {
                i4 = R.attr.state_lifted;
            }
            z = true;
        } else {
            z = false;
            z3 = true;
        }
        iArr[1] = i4;
        if (true != z3) {
            i3 = R.attr.state_collapsible;
        } else {
            i3 = -2130969888;
        }
        iArr[2] = i3;
        int i5 = -2130969887;
        if (z && this.e) {
            i5 = R.attr.state_collapsed;
        }
        iArr[3] = i5;
        return mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getFitsSystemWindows() && s()) {
            int e = e();
            int childCount = getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = getChildAt(childCount);
                int i5 = wt.a;
                childAt.offsetTopAndBottom(e);
            }
        }
        o();
        boolean z2 = false;
        this.a = false;
        int childCount2 = getChildCount();
        int i6 = 0;
        while (true) {
            if (i6 >= childCount2) {
                break;
            } else if (((khs) getChildAt(i6).getLayoutParams()).b != null) {
                this.a = true;
                break;
            } else {
                i6++;
            }
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), e());
        }
        if (!this.f) {
            int childCount3 = getChildCount();
            for (int i7 = 0; i7 < childCount3; i7++) {
                int i8 = ((khs) getChildAt(i7).getLayoutParams()).a;
                if ((i8 & 1) != 1 || (i8 & 10) == 0) {
                }
            }
            if (this.n == z2) {
                this.n = z2;
                refreshDrawableState();
                return;
            }
            return;
        }
        z2 = true;
        if (this.n == z2) {
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && getFitsSystemWindows() && s()) {
            int measuredHeight = getMeasuredHeight();
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    measuredHeight += e();
                }
            } else {
                measuredHeight = ta.D(getMeasuredHeight() + e(), 0, View.MeasureSpec.getSize(i2));
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        o();
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        knj.e(this, f);
    }

    @Override // android.widget.LinearLayout
    public final void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(1);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        Drawable drawable = this.h;
        if (drawable != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.h) {
            return false;
        }
        return true;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected final /* synthetic */ LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new khs();
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(kpc.a(context, attributeSet, i, 2132018975), attributeSet, i);
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.b = 0;
        this.g = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            int[] iArr = kic.a;
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        int[] iArr2 = kic.a;
        Context context3 = getContext();
        TypedArray b = kla.b(context3, attributeSet, kic.a, i, 2132018975);
        try {
            if (b.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, b.getResourceId(0, 0)));
            }
            b.recycle();
            TypedArray b2 = kla.b(context2, attributeSet, kia.a, i, 2132018975);
            setBackground(b2.getDrawable(0));
            final ColorStateList l = knj.l(context2, b2, 6);
            this.q = l != null;
            final ColorStateList b3 = kjt.b(getBackground());
            if (b3 != null) {
                final knm knmVar = new knm();
                knmVar.m(b3);
                if (l != null) {
                    final Integer k = kjt.k(getContext(), R.attr.colorSurface);
                    this.s = new ValueAnimator.AnimatorUpdateListener() { // from class: khl
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num;
                            int i2 = kjt.i(b3.getDefaultColor(), l.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                            ColorStateList valueOf = ColorStateList.valueOf(i2);
                            knm knmVar2 = knmVar;
                            knmVar2.m(valueOf);
                            AppBarLayout appBarLayout = AppBarLayout.this;
                            if (appBarLayout.h != null && (num = appBarLayout.i) != null && num.equals(k)) {
                                appBarLayout.h.setTint(i2);
                            }
                            if (!appBarLayout.g.isEmpty()) {
                                for (kht khtVar : appBarLayout.g) {
                                    if (knmVar2.a.d != null) {
                                        khtVar.a();
                                    }
                                }
                            }
                        }
                    };
                    setBackground(knmVar);
                } else {
                    knmVar.j(context2);
                    this.s = new ValueAnimator.AnimatorUpdateListener() { // from class: khm
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            knmVar.l(floatValue);
                            AppBarLayout appBarLayout = AppBarLayout.this;
                            Drawable drawable = appBarLayout.h;
                            if (drawable instanceof knm) {
                                ((knm) drawable).l(floatValue);
                            }
                            for (kht khtVar : appBarLayout.g) {
                                khtVar.a();
                            }
                        }
                    };
                    setBackground(knmVar);
                }
            }
            this.t = knj.n(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.u = kjt.l(context2, R.attr.motionEasingStandardInterpolator, khf.a);
            if (b2.hasValue(4)) {
                p(b2.getBoolean(4, false), false, false);
            }
            if (b2.hasValue(3)) {
                kic.a(this, b2.getDimensionPixelSize(3, 0));
            }
            if (b2.hasValue(2)) {
                setKeyboardNavigationCluster(b2.getBoolean(2, false));
            }
            if (b2.hasValue(1)) {
                setTouchscreenBlocksFocus(b2.getBoolean(1, false));
            }
            this.w = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f = b2.getBoolean(5, false);
            this.o = b2.getResourceId(7, -1);
            Drawable drawable = b2.getDrawable(8);
            Drawable drawable2 = this.h;
            if (drawable2 != drawable) {
                Integer num = null;
                if (drawable2 != null) {
                    drawable2.setCallback(null);
                }
                Drawable mutate = drawable != null ? drawable.mutate() : null;
                this.h = mutate;
                if (mutate instanceof knm) {
                    num = Integer.valueOf(((knm) mutate).g);
                } else {
                    ColorStateList b4 = kjt.b(mutate);
                    if (b4 != null) {
                        num = Integer.valueOf(b4.getDefaultColor());
                    }
                }
                this.i = num;
                Drawable drawable3 = this.h;
                if (drawable3 != null) {
                    if (drawable3.isStateful()) {
                        this.h.setState(getDrawableState());
                    }
                    this.h.setLayoutDirection(getLayoutDirection());
                    this.h.setVisible(getVisibility() == 0, false);
                    this.h.setCallback(this);
                }
                k();
                postInvalidateOnAnimation();
            }
            b2.recycle();
            khn khnVar = new khn(this);
            int i2 = wt.a;
            wn.i(this, khnVar);
        } catch (Throwable th) {
            b.recycle();
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return n(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return n(layoutParams);
    }
}
