package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.v0;
import x0.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q extends t {

    /* renamed from: s  reason: collision with root package name */
    private static final boolean f7990s = true;

    /* renamed from: e  reason: collision with root package name */
    private final int f7991e;

    /* renamed from: f  reason: collision with root package name */
    private final int f7992f;

    /* renamed from: g  reason: collision with root package name */
    private final TimeInterpolator f7993g;

    /* renamed from: h  reason: collision with root package name */
    private AutoCompleteTextView f7994h;

    /* renamed from: i  reason: collision with root package name */
    private final View.OnClickListener f7995i;

    /* renamed from: j  reason: collision with root package name */
    private final View.OnFocusChangeListener f7996j;

    /* renamed from: k  reason: collision with root package name */
    private final c.a f7997k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7998l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f7999m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f8000n;

    /* renamed from: o  reason: collision with root package name */
    private long f8001o;

    /* renamed from: p  reason: collision with root package name */
    private AccessibilityManager f8002p;

    /* renamed from: q  reason: collision with root package name */
    private ValueAnimator f8003q;

    /* renamed from: r  reason: collision with root package name */
    private ValueAnimator f8004r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            q.this.r();
            q.this.f8004r.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(s sVar) {
        super(sVar);
        this.f7995i = new View.OnClickListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.this.J(view);
            }
        };
        this.f7996j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z9) {
                q.this.K(view, z9);
            }
        };
        this.f7997k = new c.a() { // from class: com.google.android.material.textfield.l
            @Override // x0.c.a
            public final void onTouchExplorationStateChanged(boolean z9) {
                q.this.L(z9);
            }
        };
        this.f8001o = Long.MAX_VALUE;
        Context context = sVar.getContext();
        int i10 = x3.b.motionDurationShort3;
        this.f7992f = m4.e.f(context, i10, 67);
        this.f7991e = m4.e.f(sVar.getContext(), i10, 50);
        this.f7993g = m4.e.g(sVar.getContext(), x3.b.motionEasingLinearInterpolator, y3.a.f16474a);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f7993g);
        ofFloat.setDuration(i10);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.this.I(valueAnimator);
            }
        });
        return ofFloat;
    }

    private void F() {
        this.f8004r = E(this.f7992f, 0.0f, 1.0f);
        ValueAnimator E = E(this.f7991e, 1.0f, 0.0f);
        this.f8003q = E;
        E.addListener(new a());
    }

    private boolean G() {
        long currentTimeMillis = System.currentTimeMillis() - this.f8001o;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        boolean isPopupShowing = this.f7994h.isPopupShowing();
        O(isPopupShowing);
        this.f7999m = isPopupShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        this.f8038d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view, boolean z9) {
        this.f7998l = z9;
        r();
        if (z9) {
            return;
        }
        O(false);
        this.f7999m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(boolean z9) {
        AutoCompleteTextView autoCompleteTextView = this.f7994h;
        if (autoCompleteTextView == null || r.a(autoCompleteTextView)) {
            return;
        }
        v0.B0(this.f8038d, z9 ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (G()) {
                this.f7999m = false;
            }
            Q();
            R();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        R();
        O(false);
    }

    private void O(boolean z9) {
        if (this.f8000n != z9) {
            this.f8000n = z9;
            this.f8004r.cancel();
            this.f8003q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void P() {
        this.f7994h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.o
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean M;
                M = q.this.M(view, motionEvent);
                return M;
            }
        });
        if (f7990s) {
            this.f7994h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.p
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    q.this.N();
                }
            });
        }
        this.f7994h.setThreshold(0);
    }

    private void Q() {
        if (this.f7994h == null) {
            return;
        }
        if (G()) {
            this.f7999m = false;
        }
        if (this.f7999m) {
            this.f7999m = false;
            return;
        }
        if (f7990s) {
            O(!this.f8000n);
        } else {
            this.f8000n = !this.f8000n;
            r();
        }
        if (!this.f8000n) {
            this.f7994h.dismissDropDown();
            return;
        }
        this.f7994h.requestFocus();
        this.f7994h.showDropDown();
    }

    private void R() {
        this.f7999m = true;
        this.f8001o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.t
    public void a(Editable editable) {
        if (this.f8002p.isTouchExplorationEnabled() && r.a(this.f7994h) && !this.f8038d.hasFocus()) {
            this.f7994h.dismissDropDown();
        }
        this.f7994h.post(new Runnable() { // from class: com.google.android.material.textfield.n
            @Override // java.lang.Runnable
            public final void run() {
                q.this.H();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int c() {
        return x3.i.exposed_dropdown_menu_content_description;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public int d() {
        return f7990s ? x3.e.mtrl_dropdown_arrow : x3.e.mtrl_ic_arrow_drop_down;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnFocusChangeListener e() {
        return this.f7996j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public View.OnClickListener f() {
        return this.f7995i;
    }

    @Override // com.google.android.material.textfield.t
    public c.a h() {
        return this.f7997k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean i(int i10) {
        return i10 != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean k() {
        return this.f7998l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean m() {
        return this.f8000n;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f7994h = D(editText);
        P();
        this.f8035a.setErrorIconDrawable((Drawable) null);
        if (!r.a(editText) && this.f8002p.isTouchExplorationEnabled()) {
            v0.B0(this.f8038d, 2);
        }
        this.f8035a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.t
    public void o(View view, x0.n nVar) {
        if (!r.a(this.f7994h)) {
            nVar.j0(Spinner.class.getName());
        }
        if (nVar.U()) {
            nVar.t0(null);
        }
    }

    @Override // com.google.android.material.textfield.t
    @SuppressLint({"WrongConstant"})
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f8002p.isEnabled() || r.a(this.f7994h)) {
            return;
        }
        boolean z9 = accessibilityEvent.getEventType() == 32768 && this.f8000n && !this.f7994h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z9) {
            Q();
            R();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public void s() {
        F();
        this.f8002p = (AccessibilityManager) this.f8037c.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    public boolean t() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.t
    @SuppressLint({"ClickableViewAccessibility"})
    public void u() {
        AutoCompleteTextView autoCompleteTextView = this.f7994h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f7990s) {
                this.f7994h.setOnDismissListener(null);
            }
        }
    }
}
