package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.l2;
import androidx.core.view.v0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import x0.c;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class s extends LinearLayout {
    private final TextInputLayout.f A;

    /* renamed from: e  reason: collision with root package name */
    final TextInputLayout f8006e;

    /* renamed from: f  reason: collision with root package name */
    private final FrameLayout f8007f;

    /* renamed from: g  reason: collision with root package name */
    private final CheckableImageButton f8008g;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f8009h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f8010i;

    /* renamed from: j  reason: collision with root package name */
    private View.OnLongClickListener f8011j;

    /* renamed from: k  reason: collision with root package name */
    private final CheckableImageButton f8012k;

    /* renamed from: l  reason: collision with root package name */
    private final d f8013l;

    /* renamed from: m  reason: collision with root package name */
    private int f8014m;

    /* renamed from: n  reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.g> f8015n;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f8016o;

    /* renamed from: p  reason: collision with root package name */
    private PorterDuff.Mode f8017p;

    /* renamed from: q  reason: collision with root package name */
    private int f8018q;

    /* renamed from: r  reason: collision with root package name */
    private ImageView.ScaleType f8019r;

    /* renamed from: s  reason: collision with root package name */
    private View.OnLongClickListener f8020s;

    /* renamed from: t  reason: collision with root package name */
    private CharSequence f8021t;

    /* renamed from: u  reason: collision with root package name */
    private final TextView f8022u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f8023v;

    /* renamed from: w  reason: collision with root package name */
    private EditText f8024w;

    /* renamed from: x  reason: collision with root package name */
    private final AccessibilityManager f8025x;

    /* renamed from: y  reason: collision with root package name */
    private c.a f8026y;

    /* renamed from: z  reason: collision with root package name */
    private final TextWatcher f8027z;

    /* loaded from: classes.dex */
    class a extends com.google.android.material.internal.o {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            s.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.o, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            s.this.m().b(charSequence, i10, i11, i12);
        }
    }

    /* loaded from: classes.dex */
    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            if (s.this.f8024w == textInputLayout.getEditText()) {
                return;
            }
            if (s.this.f8024w != null) {
                s.this.f8024w.removeTextChangedListener(s.this.f8027z);
                if (s.this.f8024w.getOnFocusChangeListener() == s.this.m().e()) {
                    s.this.f8024w.setOnFocusChangeListener(null);
                }
            }
            s.this.f8024w = textInputLayout.getEditText();
            if (s.this.f8024w != null) {
                s.this.f8024w.addTextChangedListener(s.this.f8027z);
            }
            s.this.m().n(s.this.f8024w);
            s sVar = s.this;
            sVar.h0(sVar.m());
        }
    }

    /* loaded from: classes.dex */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            s.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            s.this.M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<t> f8031a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private final s f8032b;

        /* renamed from: c  reason: collision with root package name */
        private final int f8033c;

        /* renamed from: d  reason: collision with root package name */
        private final int f8034d;

        d(s sVar, l2 l2Var) {
            this.f8032b = sVar;
            this.f8033c = l2Var.n(x3.k.T5, 0);
            this.f8034d = l2Var.n(x3.k.f16267r6, 0);
        }

        private t b(int i10) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                return new q(this.f8032b);
                            }
                            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
                        }
                        return new f(this.f8032b);
                    }
                    return new z(this.f8032b, this.f8034d);
                }
                return new x(this.f8032b);
            }
            return new g(this.f8032b);
        }

        t c(int i10) {
            t tVar = this.f8031a.get(i10);
            if (tVar == null) {
                t b10 = b(i10);
                this.f8031a.append(i10, b10);
                return b10;
            }
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(TextInputLayout textInputLayout, l2 l2Var) {
        super(textInputLayout.getContext());
        this.f8014m = 0;
        this.f8015n = new LinkedHashSet<>();
        this.f8027z = new a();
        b bVar = new b();
        this.A = bVar;
        this.f8025x = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f8006e = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f8007f = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton i10 = i(this, from, x3.f.text_input_error_icon);
        this.f8008g = i10;
        CheckableImageButton i11 = i(frameLayout, from, x3.f.text_input_end_icon);
        this.f8012k = i11;
        this.f8013l = new d(this, l2Var);
        d1 d1Var = new d1(getContext());
        this.f8022u = d1Var;
        C(l2Var);
        B(l2Var);
        D(l2Var);
        frameLayout.addView(i11);
        addView(d1Var);
        addView(frameLayout);
        addView(i10);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(l2 l2Var) {
        int i10 = x3.k.f16275s6;
        if (!l2Var.s(i10)) {
            int i11 = x3.k.X5;
            if (l2Var.s(i11)) {
                this.f8016o = o4.c.b(getContext(), l2Var, i11);
            }
            int i12 = x3.k.Y5;
            if (l2Var.s(i12)) {
                this.f8017p = com.google.android.material.internal.s.i(l2Var.k(i12, -1), null);
            }
        }
        int i13 = x3.k.V5;
        if (l2Var.s(i13)) {
            U(l2Var.k(i13, 0));
            int i14 = x3.k.S5;
            if (l2Var.s(i14)) {
                Q(l2Var.p(i14));
            }
            O(l2Var.a(x3.k.R5, true));
        } else if (l2Var.s(i10)) {
            int i15 = x3.k.f16283t6;
            if (l2Var.s(i15)) {
                this.f8016o = o4.c.b(getContext(), l2Var, i15);
            }
            int i16 = x3.k.f16291u6;
            if (l2Var.s(i16)) {
                this.f8017p = com.google.android.material.internal.s.i(l2Var.k(i16, -1), null);
            }
            U(l2Var.a(i10, false) ? 1 : 0);
            Q(l2Var.p(x3.k.f16259q6));
        }
        T(l2Var.f(x3.k.U5, getResources().getDimensionPixelSize(x3.d.mtrl_min_touch_target_size)));
        int i17 = x3.k.W5;
        if (l2Var.s(i17)) {
            X(u.b(l2Var.k(i17, -1)));
        }
    }

    private void C(l2 l2Var) {
        int i10 = x3.k.f16155d6;
        if (l2Var.s(i10)) {
            this.f8009h = o4.c.b(getContext(), l2Var, i10);
        }
        int i11 = x3.k.f16163e6;
        if (l2Var.s(i11)) {
            this.f8010i = com.google.android.material.internal.s.i(l2Var.k(i11, -1), null);
        }
        int i12 = x3.k.f16147c6;
        if (l2Var.s(i12)) {
            c0(l2Var.g(i12));
        }
        this.f8008g.setContentDescription(getResources().getText(x3.i.error_icon_content_description));
        v0.B0(this.f8008g, 2);
        this.f8008g.setClickable(false);
        this.f8008g.setPressable(false);
        this.f8008g.setFocusable(false);
    }

    private void D(l2 l2Var) {
        this.f8022u.setVisibility(8);
        this.f8022u.setId(x3.f.textinput_suffix_text);
        this.f8022u.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        v0.t0(this.f8022u, 1);
        q0(l2Var.n(x3.k.J6, 0));
        int i10 = x3.k.K6;
        if (l2Var.s(i10)) {
            r0(l2Var.c(i10));
        }
        p0(l2Var.p(x3.k.I6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        c.a aVar = this.f8026y;
        if (aVar == null || (accessibilityManager = this.f8025x) == null) {
            return;
        }
        x0.c.b(accessibilityManager, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f8026y == null || this.f8025x == null || !v0.U(this)) {
            return;
        }
        x0.c.a(this.f8025x, this.f8026y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(t tVar) {
        if (this.f8024w == null) {
            return;
        }
        if (tVar.e() != null) {
            this.f8024w.setOnFocusChangeListener(tVar.e());
        }
        if (tVar.g() != null) {
            this.f8012k.setOnFocusChangeListener(tVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(x3.h.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i10);
        u.e(checkableImageButton);
        if (o4.c.g(getContext())) {
            androidx.core.view.l.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator<TextInputLayout.g> it = this.f8015n.iterator();
        while (it.hasNext()) {
            it.next().a(this.f8006e, i10);
        }
    }

    private void s0(t tVar) {
        tVar.s();
        this.f8026y = tVar.h();
        g();
    }

    private int t(t tVar) {
        int i10 = this.f8013l.f8033c;
        return i10 == 0 ? tVar.d() : i10;
    }

    private void t0(t tVar) {
        M();
        this.f8026y = null;
        tVar.u();
    }

    private void u0(boolean z9) {
        if (!z9 || n() == null) {
            u.a(this.f8006e, this.f8012k, this.f8016o, this.f8017p);
            return;
        }
        Drawable mutate = androidx.core.graphics.drawable.a.r(n()).mutate();
        androidx.core.graphics.drawable.a.n(mutate, this.f8006e.getErrorCurrentTextColors());
        this.f8012k.setImageDrawable(mutate);
    }

    private void v0() {
        this.f8007f.setVisibility((this.f8012k.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility(F() || G() || ((this.f8021t == null || this.f8023v) ? '\b' : (char) 0) == 0 ? 0 : 8);
    }

    private void w0() {
        this.f8008g.setVisibility(s() != null && this.f8006e.N() && this.f8006e.d0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f8006e.o0();
    }

    private void y0() {
        int visibility = this.f8022u.getVisibility();
        int i10 = (this.f8021t == null || this.f8023v) ? 8 : 0;
        if (visibility != i10) {
            m().q(i10 == 0);
        }
        v0();
        this.f8022u.setVisibility(i10);
        this.f8006e.o0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f8014m != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        return A() && this.f8012k.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean F() {
        return this.f8007f.getVisibility() == 0 && this.f8012k.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean G() {
        return this.f8008g.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(boolean z9) {
        this.f8023v = z9;
        y0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f8006e.d0());
        }
    }

    void J() {
        u.d(this.f8006e, this.f8012k, this.f8016o);
    }

    void K() {
        u.d(this.f8006e, this.f8008g, this.f8009h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(boolean z9) {
        boolean z10;
        boolean isActivated;
        boolean isChecked;
        t m10 = m();
        boolean z11 = true;
        if (!m10.l() || (isChecked = this.f8012k.isChecked()) == m10.m()) {
            z10 = false;
        } else {
            this.f8012k.setChecked(!isChecked);
            z10 = true;
        }
        if (!m10.j() || (isActivated = this.f8012k.isActivated()) == m10.k()) {
            z11 = z10;
        } else {
            N(!isActivated);
        }
        if (z9 || z11) {
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(boolean z9) {
        this.f8012k.setActivated(z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void O(boolean z9) {
        this.f8012k.setCheckable(z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(int i10) {
        Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f8012k.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(int i10) {
        S(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(Drawable drawable) {
        this.f8012k.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f8006e, this.f8012k, this.f8016o, this.f8017p);
            J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f8018q) {
            this.f8018q = i10;
            u.g(this.f8012k, i10);
            u.g(this.f8008g, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(int i10) {
        if (this.f8014m == i10) {
            return;
        }
        t0(m());
        int i11 = this.f8014m;
        this.f8014m = i10;
        j(i11);
        a0(i10 != 0);
        t m10 = m();
        R(t(m10));
        P(m10.c());
        O(m10.l());
        if (!m10.i(this.f8006e.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f8006e.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        s0(m10);
        V(m10.f());
        EditText editText = this.f8024w;
        if (editText != null) {
            m10.n(editText);
            h0(m10);
        }
        u.a(this.f8006e, this.f8012k, this.f8016o, this.f8017p);
        L(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(View.OnClickListener onClickListener) {
        u.h(this.f8012k, onClickListener, this.f8020s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(View.OnLongClickListener onLongClickListener) {
        this.f8020s = onLongClickListener;
        u.i(this.f8012k, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(ImageView.ScaleType scaleType) {
        this.f8019r = scaleType;
        u.j(this.f8012k, scaleType);
        u.j(this.f8008g, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(ColorStateList colorStateList) {
        if (this.f8016o != colorStateList) {
            this.f8016o = colorStateList;
            u.a(this.f8006e, this.f8012k, colorStateList, this.f8017p);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(PorterDuff.Mode mode) {
        if (this.f8017p != mode) {
            this.f8017p = mode;
            u.a(this.f8006e, this.f8012k, this.f8016o, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(boolean z9) {
        if (F() != z9) {
            this.f8012k.setVisibility(z9 ? 0 : 8);
            v0();
            x0();
            this.f8006e.o0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(int i10) {
        c0(i10 != 0 ? i.a.b(getContext(), i10) : null);
        K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(Drawable drawable) {
        this.f8008g.setImageDrawable(drawable);
        w0();
        u.a(this.f8006e, this.f8008g, this.f8009h, this.f8010i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(View.OnClickListener onClickListener) {
        u.h(this.f8008g, onClickListener, this.f8011j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e0(View.OnLongClickListener onLongClickListener) {
        this.f8011j = onLongClickListener;
        u.i(this.f8008g, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f0(ColorStateList colorStateList) {
        if (this.f8009h != colorStateList) {
            this.f8009h = colorStateList;
            u.a(this.f8006e, this.f8008g, colorStateList, this.f8010i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g0(PorterDuff.Mode mode) {
        if (this.f8010i != mode) {
            this.f8010i = mode;
            u.a(this.f8006e, this.f8008g, this.f8009h, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.f8012k.performClick();
        this.f8012k.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i0(int i10) {
        j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j0(CharSequence charSequence) {
        this.f8012k.setContentDescription(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton k() {
        if (G()) {
            return this.f8008g;
        }
        if (A() && F()) {
            return this.f8012k;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k0(int i10) {
        l0(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence l() {
        return this.f8012k.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l0(Drawable drawable) {
        this.f8012k.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t m() {
        return this.f8013l.c(this.f8014m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m0(boolean z9) {
        if (z9 && this.f8014m != 1) {
            U(1);
        } else if (z9) {
        } else {
            U(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable n() {
        return this.f8012k.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n0(ColorStateList colorStateList) {
        this.f8016o = colorStateList;
        u.a(this.f8006e, this.f8012k, colorStateList, this.f8017p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o() {
        return this.f8018q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o0(PorterDuff.Mode mode) {
        this.f8017p = mode;
        u.a(this.f8006e, this.f8012k, this.f8016o, mode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        return this.f8014m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0(CharSequence charSequence) {
        this.f8021t = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f8022u.setText(charSequence);
        y0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType q() {
        return this.f8019r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q0(int i10) {
        androidx.core.widget.w.n(this.f8022u, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton r() {
        return this.f8012k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r0(ColorStateList colorStateList) {
        this.f8022u.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable s() {
        return this.f8008g.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence u() {
        return this.f8012k.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable v() {
        return this.f8012k.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w() {
        return this.f8021t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList x() {
        return this.f8022u.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x0() {
        if (this.f8006e.f7911h == null) {
            return;
        }
        v0.G0(this.f8022u, getContext().getResources().getDimensionPixelSize(x3.d.material_input_text_to_prefix_suffix_padding), this.f8006e.f7911h.getPaddingTop(), (F() || G()) ? 0 : v0.H(this.f8006e.f7911h), this.f8006e.f7911h.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int y() {
        return v0.H(this) + v0.H(this.f8022u) + ((F() || G()) ? this.f8012k.getMeasuredWidth() + androidx.core.view.l.b((ViewGroup.MarginLayoutParams) this.f8012k.getLayoutParams()) : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView z() {
        return this.f8022u;
    }
}
