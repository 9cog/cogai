package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.s;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.b;
import java.util.List;
/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a  reason: collision with root package name */
    private final int f7834a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7835b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7836c;

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f7837d;

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f7838e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f7839f;

    /* renamed from: g  reason: collision with root package name */
    private final ViewGroup f7840g;

    /* renamed from: h  reason: collision with root package name */
    protected final o f7841h;

    /* renamed from: i  reason: collision with root package name */
    private final com.google.android.material.snackbar.a f7842i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7843j;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f7844k;

    /* renamed from: l  reason: collision with root package name */
    private int f7845l;

    /* renamed from: m  reason: collision with root package name */
    private int f7846m;

    /* renamed from: n  reason: collision with root package name */
    private int f7847n;

    /* renamed from: o  reason: collision with root package name */
    private int f7848o;

    /* renamed from: p  reason: collision with root package name */
    private int f7849p;

    /* renamed from: q  reason: collision with root package name */
    private int f7850q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7851r;

    /* renamed from: s  reason: collision with root package name */
    private List<m<B>> f7852s;

    /* renamed from: t  reason: collision with root package name */
    private Behavior f7853t;

    /* renamed from: u  reason: collision with root package name */
    private final AccessibilityManager f7854u;

    /* renamed from: v  reason: collision with root package name */
    b.InterfaceC0097b f7855v;

    /* renamed from: w  reason: collision with root package name */
    private static final TimeInterpolator f7830w = y3.a.f16475b;

    /* renamed from: x  reason: collision with root package name */
    private static final TimeInterpolator f7831x = y3.a.f16474a;

    /* renamed from: y  reason: collision with root package name */
    private static final TimeInterpolator f7832y = y3.a.f16477d;
    private static final boolean A = false;
    private static final int[] B = {x3.b.snackbarStyle};
    private static final String C = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: z  reason: collision with root package name */
    static final Handler f7833z = new Handler(Looper.getMainLooper(), new h());

    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l  reason: collision with root package name */
        private final n f7856l = new n(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void Q(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f7856l.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f7856l.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f7856l.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7857a;

        a(int i10) {
            this.f7857a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.B(this.f7857a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f7841h.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f7841h.setScaleX(floatValue);
            BaseTransientBottomBar.this.f7841h.setScaleY(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.C();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f7842i.a(BaseTransientBottomBar.this.f7836c - BaseTransientBottomBar.this.f7834a, BaseTransientBottomBar.this.f7834a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f7862a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7863b;

        e(int i10) {
            this.f7863b = i10;
            this.f7862a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.A) {
                v0.c0(BaseTransientBottomBar.this.f7841h, intValue - this.f7862a);
            } else {
                BaseTransientBottomBar.this.f7841h.setTranslationY(intValue);
            }
            this.f7862a = intValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7865a;

        f(int i10) {
            this.f7865a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.B(this.f7865a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f7842i.b(0, BaseTransientBottomBar.this.f7835b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private int f7867a = 0;

        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.A) {
                v0.c0(BaseTransientBottomBar.this.f7841h, intValue - this.f7867a);
            } else {
                BaseTransientBottomBar.this.f7841h.setTranslationY(intValue);
            }
            this.f7867a = intValue;
        }
    }

    /* loaded from: classes.dex */
    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).H();
                return true;
            } else if (i10 != 1) {
                return false;
            } else {
                ((BaseTransientBottomBar) message.obj).v(message.arg1);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.B(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements SwipeDismissBehavior.c {
        j() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.p(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.b.c().k(BaseTransientBottomBar.this.f7855v);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.b.c().j(BaseTransientBottomBar.this.f7855v);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = BaseTransientBottomBar.this.f7841h;
            if (oVar == null) {
                return;
            }
            if (oVar.getParent() != null) {
                BaseTransientBottomBar.this.f7841h.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f7841h.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.J();
            } else {
                BaseTransientBottomBar.this.L();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l extends AnimatorListenerAdapter {
        l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.C();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class m<B> {
        public void a(B b10, int i10) {
        }

        public void b(B b10) {
        }
    }

    /* loaded from: classes.dex */
    public static class n {

        /* renamed from: a  reason: collision with root package name */
        private b.InterfaceC0097b f7873a;

        public n(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.M(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.N(0);
        }

        public boolean a(View view) {
            return view instanceof o;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.v(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.b.c().j(this.f7873a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.b.c().k(this.f7873a);
            }
        }

        public void c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f7873a = baseTransientBottomBar.f7855v;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class o extends FrameLayout {

        /* renamed from: p  reason: collision with root package name */
        private static final View.OnTouchListener f7874p = new a();

        /* renamed from: e  reason: collision with root package name */
        private BaseTransientBottomBar<?> f7875e;

        /* renamed from: f  reason: collision with root package name */
        r4.k f7876f;

        /* renamed from: g  reason: collision with root package name */
        private int f7877g;

        /* renamed from: h  reason: collision with root package name */
        private final float f7878h;

        /* renamed from: i  reason: collision with root package name */
        private final float f7879i;

        /* renamed from: j  reason: collision with root package name */
        private final int f7880j;

        /* renamed from: k  reason: collision with root package name */
        private final int f7881k;

        /* renamed from: l  reason: collision with root package name */
        private ColorStateList f7882l;

        /* renamed from: m  reason: collision with root package name */
        private PorterDuff.Mode f7883m;

        /* renamed from: n  reason: collision with root package name */
        private Rect f7884n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f7885o;

        /* loaded from: classes.dex */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public o(Context context, AttributeSet attributeSet) {
            super(v4.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, x3.k.G4);
            int i10 = x3.k.N4;
            if (obtainStyledAttributes.hasValue(i10)) {
                v0.z0(this, obtainStyledAttributes.getDimensionPixelSize(i10, 0));
            }
            this.f7877g = obtainStyledAttributes.getInt(x3.k.J4, 0);
            if (obtainStyledAttributes.hasValue(x3.k.P4) || obtainStyledAttributes.hasValue(x3.k.Q4)) {
                this.f7876f = r4.k.e(context2, attributeSet, 0, 0).m();
            }
            this.f7878h = obtainStyledAttributes.getFloat(x3.k.K4, 1.0f);
            setBackgroundTintList(o4.c.a(context2, obtainStyledAttributes, x3.k.L4));
            setBackgroundTintMode(s.i(obtainStyledAttributes.getInt(x3.k.M4, -1), PorterDuff.Mode.SRC_IN));
            this.f7879i = obtainStyledAttributes.getFloat(x3.k.I4, 1.0f);
            this.f7880j = obtainStyledAttributes.getDimensionPixelSize(x3.k.H4, -1);
            this.f7881k = obtainStyledAttributes.getDimensionPixelSize(x3.k.O4, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f7874p);
            setFocusable(true);
            if (getBackground() == null) {
                v0.v0(this, c());
            }
        }

        private Drawable c() {
            int l10 = g4.a.l(this, x3.b.colorSurface, x3.b.colorOnSurface, getBackgroundOverlayColorAlpha());
            r4.k kVar = this.f7876f;
            Drawable o10 = kVar != null ? BaseTransientBottomBar.o(l10, kVar) : BaseTransientBottomBar.n(l10, getResources());
            ColorStateList colorStateList = this.f7882l;
            Drawable r9 = androidx.core.graphics.drawable.a.r(o10);
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(r9, this.f7882l);
            }
            return r9;
        }

        private void d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f7884n = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f7875e = baseTransientBottomBar;
        }

        void b(ViewGroup viewGroup) {
            this.f7885o = true;
            viewGroup.addView(this);
            this.f7885o = false;
        }

        float getActionTextColorAlpha() {
            return this.f7879i;
        }

        int getAnimationMode() {
            return this.f7877g;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f7878h;
        }

        int getMaxInlineActionWidth() {
            return this.f7881k;
        }

        int getMaxWidth() {
            return this.f7880j;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f7875e;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.y();
            }
            v0.o0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f7875e;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.z();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
            super.onLayout(z9, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f7875e;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.A();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f7880j > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f7880j;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f7877g = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f7882l != null) {
                drawable = androidx.core.graphics.drawable.a.r(drawable.mutate());
                androidx.core.graphics.drawable.a.o(drawable, this.f7882l);
                androidx.core.graphics.drawable.a.p(drawable, this.f7883m);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f7882l = colorStateList;
            if (getBackground() != null) {
                Drawable r9 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.o(r9, colorStateList);
                androidx.core.graphics.drawable.a.p(r9, this.f7883m);
                if (r9 != getBackground()) {
                    super.setBackgroundDrawable(r9);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f7883m = mode;
            if (getBackground() != null) {
                Drawable r9 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.p(r9, mode);
                if (r9 != getBackground()) {
                    super.setBackgroundDrawable(r9);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f7885o || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            d((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f7875e;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.N();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f7874p);
            super.setOnClickListener(onClickListener);
        }
    }

    private void D() {
        this.f7848o = m();
        N();
    }

    private void E(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f7853t;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = s();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).Q(this);
        }
        swipeDismissBehavior.L(new j());
        fVar.o(swipeDismissBehavior);
        if (r() == null) {
            fVar.f3070g = 80;
        }
    }

    private boolean G() {
        return this.f7849p > 0 && !this.f7843j && x();
    }

    private void I() {
        if (F()) {
            k();
            return;
        }
        if (this.f7841h.getParent() != null) {
            this.f7841h.setVisibility(0);
        }
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ValueAnimator q10 = q(0.0f, 1.0f);
        ValueAnimator t9 = t(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(q10, t9);
        animatorSet.setDuration(this.f7834a);
        animatorSet.addListener(new l());
        animatorSet.start();
    }

    private void K(int i10) {
        ValueAnimator q10 = q(1.0f, 0.0f);
        q10.setDuration(this.f7835b);
        q10.addListener(new a(i10));
        q10.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        int u9 = u();
        if (A) {
            v0.c0(this.f7841h, u9);
        } else {
            this.f7841h.setTranslationY(u9);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(u9, 0);
        valueAnimator.setInterpolator(this.f7838e);
        valueAnimator.setDuration(this.f7836c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(u9));
        valueAnimator.start();
    }

    private void M(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, u());
        valueAnimator.setInterpolator(this.f7838e);
        valueAnimator.setDuration(this.f7836c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        String str;
        String str2;
        ViewGroup.LayoutParams layoutParams = this.f7841h.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            str = C;
            str2 = "Unable to update margins because layout params are not MarginLayoutParams";
        } else if (this.f7841h.f7884n != null) {
            if (this.f7841h.getParent() == null) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = this.f7841h.f7884n.bottom + (r() != null ? this.f7848o : this.f7845l);
            int i11 = this.f7841h.f7884n.left + this.f7846m;
            int i12 = this.f7841h.f7884n.right + this.f7847n;
            int i13 = this.f7841h.f7884n.top;
            boolean z9 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
            if (z9) {
                marginLayoutParams.bottomMargin = i10;
                marginLayoutParams.leftMargin = i11;
                marginLayoutParams.rightMargin = i12;
                marginLayoutParams.topMargin = i13;
                this.f7841h.requestLayout();
            }
            if ((z9 || this.f7850q != this.f7849p) && Build.VERSION.SDK_INT >= 29 && G()) {
                this.f7841h.removeCallbacks(this.f7844k);
                this.f7841h.post(this.f7844k);
                return;
            }
            return;
        } else {
            str = C;
            str2 = "Unable to update margins because original view margins are not set";
        }
        Log.w(str, str2);
    }

    private void l(int i10) {
        if (this.f7841h.getAnimationMode() == 1) {
            K(i10);
        } else {
            M(i10);
        }
    }

    private int m() {
        if (r() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        r().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f7840g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f7840g.getHeight()) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable n(int i10, Resources resources) {
        float dimension = resources.getDimension(x3.d.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r4.g o(int i10, r4.k kVar) {
        r4.g gVar = new r4.g(kVar);
        gVar.Y(ColorStateList.valueOf(i10));
        return gVar;
    }

    private ValueAnimator q(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f7837d);
        ofFloat.addUpdateListener(new b());
        return ofFloat;
    }

    private ValueAnimator t(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f7839f);
        ofFloat.addUpdateListener(new c());
        return ofFloat;
    }

    private int u() {
        int height = this.f7841h.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f7841h.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    private boolean x() {
        ViewGroup.LayoutParams layoutParams = this.f7841h.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    void A() {
        if (this.f7851r) {
            I();
            this.f7851r = false;
        }
    }

    void B(int i10) {
        com.google.android.material.snackbar.b.c().h(this.f7855v);
        List<m<B>> list = this.f7852s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f7852s.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f7841h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f7841h);
        }
    }

    void C() {
        com.google.android.material.snackbar.b.c().i(this.f7855v);
        List<m<B>> list = this.f7852s;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f7852s.get(size).b(this);
            }
        }
    }

    boolean F() {
        AccessibilityManager accessibilityManager = this.f7854u;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    final void H() {
        if (this.f7841h.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f7841h.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                E((CoordinatorLayout.f) layoutParams);
            }
            this.f7841h.b(this.f7840g);
            D();
            this.f7841h.setVisibility(4);
        }
        if (v0.V(this.f7841h)) {
            I();
        } else {
            this.f7851r = true;
        }
    }

    void k() {
        this.f7841h.post(new k());
    }

    protected void p(int i10) {
        com.google.android.material.snackbar.b.c().b(this.f7855v, i10);
    }

    public View r() {
        return null;
    }

    protected SwipeDismissBehavior<? extends View> s() {
        return new Behavior();
    }

    final void v(int i10) {
        if (F() && this.f7841h.getVisibility() == 0) {
            l(i10);
        } else {
            B(i10);
        }
    }

    public boolean w() {
        return com.google.android.material.snackbar.b.c().e(this.f7855v);
    }

    void y() {
        WindowInsets rootWindowInsets;
        Insets mandatorySystemGestureInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f7841h.getRootWindowInsets()) == null) {
            return;
        }
        mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
        this.f7849p = mandatorySystemGestureInsets.bottom;
        N();
    }

    void z() {
        if (w()) {
            f7833z.post(new i());
        }
    }
}
