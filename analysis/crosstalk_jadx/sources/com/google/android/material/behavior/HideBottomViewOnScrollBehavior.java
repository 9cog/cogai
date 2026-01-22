package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m4.e;
/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: j  reason: collision with root package name */
    private static final int f7104j = x3.b.motionDurationLong2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f7105k = x3.b.motionDurationMedium4;

    /* renamed from: l  reason: collision with root package name */
    private static final int f7106l = x3.b.motionEasingEmphasizedInterpolator;

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<b> f7107a;

    /* renamed from: b  reason: collision with root package name */
    private int f7108b;

    /* renamed from: c  reason: collision with root package name */
    private int f7109c;

    /* renamed from: d  reason: collision with root package name */
    private TimeInterpolator f7110d;

    /* renamed from: e  reason: collision with root package name */
    private TimeInterpolator f7111e;

    /* renamed from: f  reason: collision with root package name */
    private int f7112f;

    /* renamed from: g  reason: collision with root package name */
    private int f7113g;

    /* renamed from: h  reason: collision with root package name */
    private int f7114h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPropertyAnimator f7115i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f7115i = null;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(View view, int i10);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f7107a = new LinkedHashSet<>();
        this.f7112f = 0;
        this.f7113g = 2;
        this.f7114h = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7107a = new LinkedHashSet<>();
        this.f7112f = 0;
        this.f7113g = 2;
        this.f7114h = 0;
    }

    private void F(V v9, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f7115i = v9.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void N(V v9, int i10) {
        this.f7113g = i10;
        Iterator<b> it = this.f7107a.iterator();
        while (it.hasNext()) {
            it.next().a(v9, this.f7113g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    public boolean G() {
        return this.f7113g == 1;
    }

    public boolean H() {
        return this.f7113g == 2;
    }

    public void I(V v9, int i10) {
        this.f7114h = i10;
        if (this.f7113g == 1) {
            v9.setTranslationY(this.f7112f + i10);
        }
    }

    public void J(V v9) {
        K(v9, true);
    }

    public void K(V v9, boolean z9) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7115i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v9.clearAnimation();
        }
        N(v9, 1);
        int i10 = this.f7112f + this.f7114h;
        if (z9) {
            F(v9, i10, this.f7109c, this.f7111e);
        } else {
            v9.setTranslationY(i10);
        }
    }

    public void L(V v9) {
        M(v9, true);
    }

    public void M(V v9, boolean z9) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7115i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v9.clearAnimation();
        }
        N(v9, 2);
        if (z9) {
            F(v9, 0, this.f7108b, this.f7110d);
        } else {
            v9.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        this.f7112f = v9.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v9.getLayoutParams()).bottomMargin;
        this.f7108b = e.f(v9.getContext(), f7104j, 225);
        this.f7109c = e.f(v9.getContext(), f7105k, 175);
        Context context = v9.getContext();
        int i11 = f7106l;
        this.f7110d = e.g(context, i11, y3.a.f16477d);
        this.f7111e = e.g(v9.getContext(), i11, y3.a.f16476c);
        return super.l(coordinatorLayout, v9, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            J(v9);
        } else if (i11 < 0) {
            L(v9);
        }
    }
}
