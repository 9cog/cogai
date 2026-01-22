package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.v0;
import java.util.ArrayList;
import java.util.Iterator;
import r4.n;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {
    static final TimeInterpolator C = y3.a.f16476c;
    private static final int D = x3.b.motionDurationLong2;
    private static final int E = x3.b.motionEasingEmphasizedInterpolator;
    private static final int F = x3.b.motionDurationMedium1;
    private static final int G = x3.b.motionEasingEmphasizedAccelerateInterpolator;
    static final int[] H = {16842919, 16842910};
    static final int[] I = {16843623, 16842908, 16842910};
    static final int[] J = {16842908, 16842910};
    static final int[] K = {16843623, 16842910};
    static final int[] L = {16842910};
    static final int[] M = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;

    /* renamed from: a  reason: collision with root package name */
    r4.k f7580a;

    /* renamed from: b  reason: collision with root package name */
    r4.g f7581b;

    /* renamed from: c  reason: collision with root package name */
    Drawable f7582c;

    /* renamed from: d  reason: collision with root package name */
    Drawable f7583d;

    /* renamed from: e  reason: collision with root package name */
    boolean f7584e;

    /* renamed from: g  reason: collision with root package name */
    float f7586g;

    /* renamed from: h  reason: collision with root package name */
    float f7587h;

    /* renamed from: i  reason: collision with root package name */
    float f7588i;

    /* renamed from: j  reason: collision with root package name */
    int f7589j;

    /* renamed from: k  reason: collision with root package name */
    private final com.google.android.material.internal.k f7590k;

    /* renamed from: l  reason: collision with root package name */
    private Animator f7591l;

    /* renamed from: m  reason: collision with root package name */
    private y3.h f7592m;

    /* renamed from: n  reason: collision with root package name */
    private y3.h f7593n;

    /* renamed from: o  reason: collision with root package name */
    private float f7594o;

    /* renamed from: q  reason: collision with root package name */
    private int f7596q;

    /* renamed from: s  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f7598s;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f7599t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<j> f7600u;

    /* renamed from: v  reason: collision with root package name */
    final FloatingActionButton f7601v;

    /* renamed from: w  reason: collision with root package name */
    final q4.b f7602w;

    /* renamed from: f  reason: collision with root package name */
    boolean f7585f = true;

    /* renamed from: p  reason: collision with root package name */
    private float f7595p = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    private int f7597r = 0;

    /* renamed from: x  reason: collision with root package name */
    private final Rect f7603x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    private final RectF f7604y = new RectF();

    /* renamed from: z  reason: collision with root package name */
    private final RectF f7605z = new RectF();
    private final Matrix A = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0093a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7606a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f7607b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f7608c;

        C0093a(boolean z9, k kVar) {
            this.f7607b = z9;
            this.f7608c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7606a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f7597r = 0;
            a.this.f7591l = null;
            if (this.f7606a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.f7601v;
            boolean z9 = this.f7607b;
            floatingActionButton.b(z9 ? 8 : 4, z9);
            k kVar = this.f7608c;
            if (kVar != null) {
                kVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f7601v.b(0, this.f7607b);
            a.this.f7597r = 1;
            a.this.f7591l = animator;
            this.f7606a = false;
        }
    }

    /* loaded from: classes.dex */
    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f7610a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f7611b;

        b(boolean z9, k kVar) {
            this.f7610a = z9;
            this.f7611b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f7597r = 0;
            a.this.f7591l = null;
            k kVar = this.f7611b;
            if (kVar != null) {
                kVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f7601v.b(0, this.f7610a);
            a.this.f7597r = 2;
            a.this.f7591l = animator;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends y3.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            a.this.f7595p = f10;
            return super.a(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f7614a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f7615b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f7616c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f7617d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f7618e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ float f7619f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ float f7620g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Matrix f7621h;

        d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f7614a = f10;
            this.f7615b = f11;
            this.f7616c = f12;
            this.f7617d = f13;
            this.f7618e = f14;
            this.f7619f = f15;
            this.f7620g = f16;
            this.f7621h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f7601v.setAlpha(y3.a.b(this.f7614a, this.f7615b, 0.0f, 0.2f, floatValue));
            a.this.f7601v.setScaleX(y3.a.a(this.f7616c, this.f7617d, floatValue));
            a.this.f7601v.setScaleY(y3.a.a(this.f7618e, this.f7617d, floatValue));
            a.this.f7595p = y3.a.a(this.f7619f, this.f7620g, floatValue);
            a.this.h(y3.a.a(this.f7619f, this.f7620g, floatValue), this.f7621h);
            a.this.f7601v.setImageMatrix(this.f7621h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements TypeEvaluator<Float> {

        /* renamed from: a  reason: collision with root package name */
        FloatEvaluator f7623a = new FloatEvaluator();

        e() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f10, Float f11, Float f12) {
            float floatValue = this.f7623a.evaluate(f10, (Number) f11, (Number) f12).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.G();
            return true;
        }
    }

    /* loaded from: classes.dex */
    private class g extends m {
        g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            return 0.0f;
        }
    }

    /* loaded from: classes.dex */
    private class h extends m {
        h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            a aVar = a.this;
            return aVar.f7586g + aVar.f7587h;
        }
    }

    /* loaded from: classes.dex */
    private class i extends m {
        i() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            a aVar = a.this;
            return aVar.f7586g + aVar.f7588i;
        }
    }

    /* loaded from: classes.dex */
    interface j {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    interface k {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    private class l extends m {
        l() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.m
        protected float a() {
            return a.this.f7586g;
        }
    }

    /* loaded from: classes.dex */
    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7630a;

        /* renamed from: b  reason: collision with root package name */
        private float f7631b;

        /* renamed from: c  reason: collision with root package name */
        private float f7632c;

        private m() {
        }

        /* synthetic */ m(a aVar, C0093a c0093a) {
            this();
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.e0((int) this.f7632c);
            this.f7630a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f7630a) {
                r4.g gVar = a.this.f7581b;
                this.f7631b = gVar == null ? 0.0f : gVar.u();
                this.f7632c = a();
                this.f7630a = true;
            }
            a aVar = a.this;
            float f10 = this.f7631b;
            aVar.e0((int) (f10 + ((this.f7632c - f10) * valueAnimator.getAnimatedFraction())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(FloatingActionButton floatingActionButton, q4.b bVar) {
        this.f7601v = floatingActionButton;
        this.f7602w = bVar;
        com.google.android.material.internal.k kVar = new com.google.android.material.internal.k();
        this.f7590k = kVar;
        kVar.a(H, k(new i()));
        kVar.a(I, k(new h()));
        kVar.a(J, k(new h()));
        kVar.a(K, k(new h()));
        kVar.a(L, k(new l()));
        kVar.a(M, k(new g()));
        this.f7594o = floatingActionButton.getRotation();
    }

    private boolean Y() {
        return v0.V(this.f7601v) && !this.f7601v.isInEditMode();
    }

    private void f0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f7601v.getDrawable();
        if (drawable == null || this.f7596q == 0) {
            return;
        }
        RectF rectF = this.f7604y;
        RectF rectF2 = this.f7605z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f7596q;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f7596q;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    private AnimatorSet i(y3.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7601v, View.ALPHA, f10);
        hVar.e("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7601v, View.SCALE_X, f11);
        hVar.e("scale").a(ofFloat2);
        f0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f7601v, View.SCALE_Y, f11);
        hVar.e("scale").a(ofFloat3);
        f0(ofFloat3);
        arrayList.add(ofFloat3);
        h(f12, this.A);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f7601v, new y3.f(), new c(), new Matrix(this.A));
        hVar.e("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        y3.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d(this.f7601v.getAlpha(), f10, this.f7601v.getScaleX(), f11, this.f7601v.getScaleY(), this.f7595p, f12, new Matrix(this.A)));
        arrayList.add(ofFloat);
        y3.b.a(animatorSet, arrayList);
        animatorSet.setDuration(m4.e.f(this.f7601v.getContext(), i10, this.f7601v.getContext().getResources().getInteger(x3.g.material_motion_duration_long_1)));
        animatorSet.setInterpolator(m4.e.g(this.f7601v.getContext(), i11, y3.a.f16475b));
        return animatorSet;
    }

    private ValueAnimator k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.B == null) {
            this.B = new f();
        }
        return this.B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        r4.g gVar = this.f7581b;
        if (gVar != null) {
            r4.h.f(this.f7601v, gVar);
        }
        if (J()) {
            this.f7601v.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        ViewTreeObserver viewTreeObserver = this.f7601v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(int[] iArr) {
        throw null;
    }

    void E(float f10, float f11, float f12) {
        throw null;
    }

    void F(Rect rect) {
        q4.b bVar;
        Drawable drawable;
        w0.h.l(this.f7583d, "Didn't initialize content background");
        if (X()) {
            drawable = new InsetDrawable(this.f7583d, rect.left, rect.top, rect.right, rect.bottom);
            bVar = this.f7602w;
        } else {
            bVar = this.f7602w;
            drawable = this.f7583d;
        }
        bVar.b(drawable);
    }

    void G() {
        float rotation = this.f7601v.getRotation();
        if (this.f7594o != rotation) {
            this.f7594o = rotation;
            b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        ArrayList<j> arrayList = this.f7600u;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        ArrayList<j> arrayList = this.f7600u;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    boolean J() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(ColorStateList colorStateList) {
        r4.g gVar = this.f7581b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(PorterDuff.Mode mode) {
        r4.g gVar = this.f7581b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void M(float f10) {
        if (this.f7586g != f10) {
            this.f7586g = f10;
            E(f10, this.f7587h, this.f7588i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z9) {
        this.f7584e = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void O(y3.h hVar) {
        this.f7593n = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void P(float f10) {
        if (this.f7587h != f10) {
            this.f7587h = f10;
            E(this.f7586g, f10, this.f7588i);
        }
    }

    final void Q(float f10) {
        this.f7595p = f10;
        Matrix matrix = this.A;
        h(f10, matrix);
        this.f7601v.setImageMatrix(matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void R(int i10) {
        if (this.f7596q != i10) {
            this.f7596q = i10;
            c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void S(float f10) {
        if (this.f7588i != f10) {
            this.f7588i = f10;
            E(this.f7586g, this.f7587h, f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(ColorStateList colorStateList) {
        Drawable drawable = this.f7582c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, p4.b.b(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(boolean z9) {
        this.f7585f = z9;
        d0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void V(r4.k kVar) {
        this.f7580a = kVar;
        r4.g gVar = this.f7581b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Drawable drawable = this.f7582c;
        if (drawable instanceof n) {
            ((n) drawable).setShapeAppearanceModel(kVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void W(y3.h hVar) {
        this.f7592m = hVar;
    }

    boolean X() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean Z() {
        return !this.f7584e || this.f7601v.getSizeDimension() >= this.f7589j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(k kVar, boolean z9) {
        if (y()) {
            return;
        }
        Animator animator = this.f7591l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z10 = this.f7592m == null;
        if (!Y()) {
            this.f7601v.b(0, z9);
            this.f7601v.setAlpha(1.0f);
            this.f7601v.setScaleY(1.0f);
            this.f7601v.setScaleX(1.0f);
            Q(1.0f);
            if (kVar != null) {
                kVar.a();
                return;
            }
            return;
        }
        if (this.f7601v.getVisibility() != 0) {
            this.f7601v.setAlpha(0.0f);
            this.f7601v.setScaleY(z10 ? 0.4f : 0.0f);
            this.f7601v.setScaleX(z10 ? 0.4f : 0.0f);
            Q(z10 ? 0.4f : 0.0f);
        }
        y3.h hVar = this.f7592m;
        AnimatorSet i10 = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f, D, E);
        i10.addListener(new b(z9, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f7598s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                i10.addListener(it.next());
            }
        }
        i10.start();
    }

    void b0() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c0() {
        Q(this.f7595p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d0() {
        Rect rect = this.f7603x;
        r(rect);
        F(rect);
        this.f7602w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f7599t == null) {
            this.f7599t = new ArrayList<>();
        }
        this.f7599t.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(float f10) {
        r4.g gVar = this.f7581b;
        if (gVar != null) {
            gVar.X(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Animator.AnimatorListener animatorListener) {
        if (this.f7598s == null) {
            this.f7598s = new ArrayList<>();
        }
        this.f7598s.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(j jVar) {
        if (this.f7600u == null) {
            this.f7600u = new ArrayList<>();
        }
        this.f7600u.add(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Drawable l() {
        return this.f7583d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float m() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f7584e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final y3.h o() {
        return this.f7593n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float p() {
        return this.f7587h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(Rect rect) {
        int v9 = v();
        float m10 = this.f7585f ? m() + this.f7588i : 0.0f;
        int max = Math.max(v9, (int) Math.ceil(m10));
        int max2 = Math.max(v9, (int) Math.ceil(m10 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float s() {
        return this.f7588i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r4.k t() {
        return this.f7580a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final y3.h u() {
        return this.f7592m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int v() {
        if (this.f7584e) {
            return Math.max((this.f7589j - this.f7601v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(k kVar, boolean z9) {
        if (x()) {
            return;
        }
        Animator animator = this.f7591l;
        if (animator != null) {
            animator.cancel();
        }
        if (!Y()) {
            this.f7601v.b(z9 ? 8 : 4, z9);
            if (kVar != null) {
                kVar.b();
                return;
            }
            return;
        }
        y3.h hVar = this.f7593n;
        AnimatorSet i10 = hVar != null ? i(hVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f, F, G);
        i10.addListener(new C0093a(z9, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f7599t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                i10.addListener(it.next());
            }
        }
        i10.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        return this.f7601v.getVisibility() == 0 ? this.f7597r == 1 : this.f7597r != 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return this.f7601v.getVisibility() != 0 ? this.f7597r == 2 : this.f7597r != 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        throw null;
    }
}
