package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x3.j;
import y3.k;
/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* renamed from: b0  reason: collision with root package name */
    private Integer f7137b0;

    /* renamed from: c0  reason: collision with root package name */
    private final r4.g f7138c0;

    /* renamed from: d0  reason: collision with root package name */
    private Animator f7139d0;

    /* renamed from: e0  reason: collision with root package name */
    private Animator f7140e0;

    /* renamed from: f0  reason: collision with root package name */
    private int f7141f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f7142g0;

    /* renamed from: h0  reason: collision with root package name */
    private int f7143h0;

    /* renamed from: i0  reason: collision with root package name */
    private final int f7144i0;

    /* renamed from: j0  reason: collision with root package name */
    private int f7145j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f7146k0;

    /* renamed from: l0  reason: collision with root package name */
    private final boolean f7147l0;

    /* renamed from: m0  reason: collision with root package name */
    private boolean f7148m0;

    /* renamed from: n0  reason: collision with root package name */
    private int f7149n0;

    /* renamed from: o0  reason: collision with root package name */
    private ArrayList<g> f7150o0;

    /* renamed from: p0  reason: collision with root package name */
    private int f7151p0;

    /* renamed from: q0  reason: collision with root package name */
    private boolean f7152q0;

    /* renamed from: r0  reason: collision with root package name */
    private boolean f7153r0;

    /* renamed from: s0  reason: collision with root package name */
    private Behavior f7154s0;

    /* renamed from: t0  reason: collision with root package name */
    private int f7155t0;

    /* renamed from: u0  reason: collision with root package name */
    private int f7156u0;

    /* renamed from: v0  reason: collision with root package name */
    private int f7157v0;

    /* renamed from: w0  reason: collision with root package name */
    AnimatorListenerAdapter f7158w0;

    /* renamed from: x0  reason: collision with root package name */
    k<FloatingActionButton> f7159x0;

    /* renamed from: y0  reason: collision with root package name */
    private static final int f7135y0 = j.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: z0  reason: collision with root package name */
    private static final int f7136z0 = x3.b.motionDurationLong2;
    private static final int A0 = x3.b.motionEasingEmphasizedInterpolator;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m  reason: collision with root package name */
        private final Rect f7160m;

        /* renamed from: n  reason: collision with root package name */
        private WeakReference<BottomAppBar> f7161n;

        /* renamed from: o  reason: collision with root package name */
        private int f7162o;

        /* renamed from: p  reason: collision with root package name */
        private final View.OnLayoutChangeListener f7163p;

        /* loaded from: classes.dex */
        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f7161n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.j(Behavior.this.f7160m);
                    int height2 = Behavior.this.f7160m.height();
                    bottomAppBar.H0(height2);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f7160m)));
                    height = height2;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f7162o == 0) {
                    if (bottomAppBar.f7143h0 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(x3.d.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (s.g(view)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f7144i0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f7144i0;
                    }
                }
                bottomAppBar.F0();
            }
        }

        public Behavior() {
            this.f7163p = new a();
            this.f7160m = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7163p = new a();
            this.f7160m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: R */
        public boolean l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f7161n = new WeakReference<>(bottomAppBar);
            View v02 = bottomAppBar.v0();
            if (v02 != null && !v0.V(v02)) {
                BottomAppBar.K0(bottomAppBar, v02);
                this.f7162o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) v02.getLayoutParams())).bottomMargin;
                if (v02 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) v02;
                    if (bottomAppBar.f7143h0 == 0 && bottomAppBar.f7147l0) {
                        v0.z0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(x3.a.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(x3.a.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.n0(floatingActionButton);
                }
                v02.addOnLayoutChangeListener(this.f7163p);
                bottomAppBar.F0();
            }
            coordinatorLayout.C(bottomAppBar, i10);
            return super.l(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: S */
        public boolean A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.A(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.s0();
            BottomAppBar.this.f7139d0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends FloatingActionButton.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7166a;

        /* loaded from: classes.dex */
        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.s0();
            }
        }

        b(int i10) {
            this.f7166a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.x0(this.f7166a));
            floatingActionButton.s(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.s0();
            BottomAppBar.this.f7152q0 = false;
            BottomAppBar.this.f7140e0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7170a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f7171b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f7172c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f7173d;

        d(ActionMenuView actionMenuView, int i10, boolean z9) {
            this.f7171b = actionMenuView;
            this.f7172c = i10;
            this.f7173d = z9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7170a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f7170a) {
                return;
            }
            boolean z9 = BottomAppBar.this.f7151p0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.D0(bottomAppBar.f7151p0);
            BottomAppBar.this.J0(this.f7171b, this.f7172c, this.f7173d, z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ActionMenuView f7175e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f7176f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ boolean f7177g;

        e(ActionMenuView actionMenuView, int i10, boolean z9) {
            this.f7175e = actionMenuView;
            this.f7176f = i10;
            this.f7177g = z9;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f7175e;
            actionMenuView.setTranslationX(BottomAppBar.this.w0(actionMenuView, this.f7176f, this.f7177g));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f7158w0.onAnimationStart(animator);
            FloatingActionButton u02 = BottomAppBar.this.u0();
            if (u02 != null) {
                u02.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends c1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        int f7180g;

        /* renamed from: h  reason: collision with root package name */
        boolean f7181h;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7180g = parcel.readInt();
            this.f7181h = parcel.readInt() != 0;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7180g);
            parcel.writeInt(this.f7181h ? 1 : 0);
        }
    }

    private void A0(int i10, boolean z9) {
        if (!v0.V(this)) {
            this.f7152q0 = false;
            D0(this.f7151p0);
            return;
        }
        Animator animator = this.f7140e0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!y0()) {
            i10 = 0;
            z9 = false;
        }
        r0(i10, z9, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f7140e0 = animatorSet;
        animatorSet.addListener(new c());
        this.f7140e0.start();
    }

    private void B0(int i10) {
        if (this.f7141f0 == i10 || !v0.V(this)) {
            return;
        }
        Animator animator = this.f7139d0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f7142g0 == 1) {
            q0(i10, arrayList);
        } else {
            p0(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(m4.e.g(getContext(), A0, y3.a.f16474a));
        this.f7139d0 = animatorSet;
        animatorSet.addListener(new a());
        this.f7139d0.start();
    }

    private Drawable C0(Drawable drawable) {
        if (drawable == null || this.f7137b0 == null) {
            return drawable;
        }
        Drawable r9 = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(r9, this.f7137b0.intValue());
        return r9;
    }

    private void E0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f7140e0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (y0()) {
            I0(actionMenuView, this.f7141f0, this.f7153r0);
        } else {
            I0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        getTopEdgeTreatment().r(getFabTranslationX());
        this.f7138c0.Z((this.f7153r0 && y0() && this.f7143h0 == 1) ? 1.0f : 0.0f);
        View v02 = v0();
        if (v02 != null) {
            v02.setTranslationY(getFabTranslationY());
            v02.setTranslationX(getFabTranslationX());
        }
    }

    private void I0(ActionMenuView actionMenuView, int i10, boolean z9) {
        J0(actionMenuView, i10, z9, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(ActionMenuView actionMenuView, int i10, boolean z9, boolean z10) {
        e eVar = new e(actionMenuView, i10, z9);
        if (z10) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void K0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f3067d = 17;
        int i10 = bottomAppBar.f7143h0;
        if (i10 == 1) {
            fVar.f3067d = 17 | 48;
        }
        if (i10 == 0) {
            fVar.f3067d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f7155t0;
    }

    private int getFabAlignmentAnimationDuration() {
        return m4.e.f(getContext(), f7136z0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return x0(this.f7141f0);
    }

    private float getFabTranslationY() {
        if (this.f7143h0 == 1) {
            return -getTopEdgeTreatment().e();
        }
        View v02 = v0();
        return v02 != null ? (-((getMeasuredHeight() + getBottomInset()) - v02.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f7157v0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f7156u0;
    }

    private com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.f7138c0.C().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.f7158w0);
        floatingActionButton.f(new f());
        floatingActionButton.g(this.f7159x0);
    }

    private void o0() {
        Animator animator = this.f7140e0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f7139d0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void q0(int i10, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u0(), "translationX", x0(i10));
        ofFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(ofFloat);
    }

    private void r0(int i10, boolean z9, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        ofFloat.setDuration(0.8f * fabAlignmentAnimationDuration);
        if (Math.abs(actionMenuView.getTranslationX() - w0(actionMenuView, i10, z9)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
                return;
            }
            return;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
        ofFloat2.setDuration(fabAlignmentAnimationDuration * 0.2f);
        ofFloat2.addListener(new d(actionMenuView, i10, z9));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat2, ofFloat);
        list.add(animatorSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0() {
        ArrayList<g> arrayList;
        int i10 = this.f7149n0 - 1;
        this.f7149n0 = i10;
        if (i10 != 0 || (arrayList = this.f7150o0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        ArrayList<g> arrayList;
        int i10 = this.f7149n0;
        this.f7149n0 = i10 + 1;
        if (i10 != 0 || (arrayList = this.f7150o0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton u0() {
        View v02 = v0();
        if (v02 instanceof FloatingActionButton) {
            return (FloatingActionButton) v02;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View v0() {
        if (getParent() instanceof CoordinatorLayout) {
            for (View view : ((CoordinatorLayout) getParent()).m(this)) {
                if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                    return view;
                }
                while (r0.hasNext()) {
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float x0(int i10) {
        boolean g10 = s.g(this);
        if (i10 == 1) {
            View v02 = v0();
            return ((getMeasuredWidth() / 2) - ((g10 ? this.f7157v0 : this.f7156u0) + ((this.f7145j0 == -1 || v02 == null) ? this.f7144i0 : (v02.getMeasuredWidth() / 2) + this.f7145j0))) * (g10 ? -1 : 1);
        }
        return 0.0f;
    }

    private boolean y0() {
        FloatingActionButton u02 = u0();
        return u02 != null && u02.p();
    }

    public void D0(int i10) {
        if (i10 != 0) {
            this.f7151p0 = 0;
            getMenu().clear();
            x(i10);
        }
    }

    public void G0(int i10, int i11) {
        this.f7151p0 = i11;
        this.f7152q0 = true;
        A0(i10, this.f7153r0);
        B0(i10);
        this.f7141f0 = i10;
    }

    boolean H0(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().j()) {
            getTopEdgeTreatment().q(f10);
            this.f7138c0.invalidateSelf();
            return true;
        }
        return false;
    }

    public ColorStateList getBackgroundTint() {
        return this.f7138c0.G();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f7154s0 == null) {
            this.f7154s0 = new Behavior();
        }
        return this.f7154s0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().e();
    }

    public int getFabAlignmentMode() {
        return this.f7141f0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f7145j0;
    }

    public int getFabAnchorMode() {
        return this.f7143h0;
    }

    public int getFabAnimationMode() {
        return this.f7142g0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().h();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().i();
    }

    public boolean getHideOnScroll() {
        return this.f7148m0;
    }

    public int getMenuAlignmentMode() {
        return this.f7146k0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        r4.h.f(this, this.f7138c0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        if (z9) {
            o0();
            F0();
            final View v02 = v0();
            if (v02 != null && v0.V(v02)) {
                v02.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        v02.requestLayout();
                    }
                });
            }
        }
        E0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        this.f7141f0 = hVar.f7180g;
        this.f7153r0 = hVar.f7181h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f7180g = this.f7141f0;
        hVar.f7181h = this.f7153r0;
        return hVar;
    }

    protected void p0(int i10, List<Animator> list) {
        FloatingActionButton u02 = u0();
        if (u02 == null || u02.o()) {
            return;
        }
        t0();
        u02.m(new b(i10));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        androidx.core.graphics.drawable.a.o(this.f7138c0, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().k(f10);
            this.f7138c0.invalidateSelf();
            F0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.f7138c0.X(f10);
        getBehavior().I(this, this.f7138c0.B() - this.f7138c0.A());
    }

    public void setFabAlignmentMode(int i10) {
        G0(i10, 0);
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f7145j0 != i10) {
            this.f7145j0 = i10;
            F0();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f7143h0 = i10;
        F0();
        View v02 = v0();
        if (v02 != null) {
            K0(this, v02);
            v02.requestLayout();
            this.f7138c0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f7142g0 = i10;
    }

    void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f()) {
            getTopEdgeTreatment().l(f10);
            this.f7138c0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().n(f10);
            this.f7138c0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().p(f10);
            this.f7138c0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z9) {
        this.f7148m0 = z9;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f7146k0 != i10) {
            this.f7146k0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                I0(actionMenuView, this.f7141f0, y0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(C0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f7137b0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    protected int w0(ActionMenuView actionMenuView, int i10, boolean z9) {
        int i11 = 0;
        if (this.f7146k0 == 1 || (i10 == 1 && z9)) {
            boolean g10 = s.g(this);
            int measuredWidth = g10 ? getMeasuredWidth() : 0;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f396a & 8388615) == 8388611) {
                    measuredWidth = g10 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
                }
            }
            int right = g10 ? actionMenuView.getRight() : actionMenuView.getLeft();
            int i13 = g10 ? this.f7156u0 : -this.f7157v0;
            if (getNavigationIcon() == null) {
                int dimensionPixelOffset = getResources().getDimensionPixelOffset(x3.d.m3_bottomappbar_horizontal_padding);
                i11 = g10 ? dimensionPixelOffset : -dimensionPixelOffset;
            }
            return measuredWidth - ((right + i13) + i11);
        }
        return 0;
    }
}
