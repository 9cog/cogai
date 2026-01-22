package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.l2;
import androidx.core.view.v0;
import com.google.android.material.internal.CheckableImageButton;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class a0 extends LinearLayout {

    /* renamed from: e  reason: collision with root package name */
    private final TextInputLayout f7956e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f7957f;

    /* renamed from: g  reason: collision with root package name */
    private CharSequence f7958g;

    /* renamed from: h  reason: collision with root package name */
    private final CheckableImageButton f7959h;

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f7960i;

    /* renamed from: j  reason: collision with root package name */
    private PorterDuff.Mode f7961j;

    /* renamed from: k  reason: collision with root package name */
    private int f7962k;

    /* renamed from: l  reason: collision with root package name */
    private ImageView.ScaleType f7963l;

    /* renamed from: m  reason: collision with root package name */
    private View.OnLongClickListener f7964m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f7965n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(TextInputLayout textInputLayout, l2 l2Var) {
        super(textInputLayout.getContext());
        this.f7956e = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(x3.h.design_text_input_start_icon, (ViewGroup) this, false);
        this.f7959h = checkableImageButton;
        u.e(checkableImageButton);
        d1 d1Var = new d1(getContext());
        this.f7957f = d1Var;
        j(l2Var);
        i(l2Var);
        addView(checkableImageButton);
        addView(d1Var);
    }

    private void C() {
        int i10 = (this.f7958g == null || this.f7965n) ? 8 : 0;
        setVisibility(this.f7959h.getVisibility() == 0 || i10 == 0 ? 0 : 8);
        this.f7957f.setVisibility(i10);
        this.f7956e.o0();
    }

    private void i(l2 l2Var) {
        this.f7957f.setVisibility(8);
        this.f7957f.setId(x3.f.textinput_prefix_text);
        this.f7957f.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        v0.t0(this.f7957f, 1);
        o(l2Var.n(x3.k.f16331z6, 0));
        int i10 = x3.k.A6;
        if (l2Var.s(i10)) {
            p(l2Var.c(i10));
        }
        n(l2Var.p(x3.k.f16323y6));
    }

    private void j(l2 l2Var) {
        if (o4.c.g(getContext())) {
            androidx.core.view.l.c((ViewGroup.MarginLayoutParams) this.f7959h.getLayoutParams(), 0);
        }
        u(null);
        v(null);
        int i10 = x3.k.G6;
        if (l2Var.s(i10)) {
            this.f7960i = o4.c.b(getContext(), l2Var, i10);
        }
        int i11 = x3.k.H6;
        if (l2Var.s(i11)) {
            this.f7961j = com.google.android.material.internal.s.i(l2Var.k(i11, -1), null);
        }
        int i12 = x3.k.D6;
        if (l2Var.s(i12)) {
            s(l2Var.g(i12));
            int i13 = x3.k.C6;
            if (l2Var.s(i13)) {
                r(l2Var.p(i13));
            }
            q(l2Var.a(x3.k.B6, true));
        }
        t(l2Var.f(x3.k.E6, getResources().getDimensionPixelSize(x3.d.mtrl_min_touch_target_size)));
        int i14 = x3.k.F6;
        if (l2Var.s(i14)) {
            w(u.b(l2Var.k(i14, -1)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(x0.n nVar) {
        View view;
        if (this.f7957f.getVisibility() == 0) {
            nVar.u0(this.f7957f);
            view = this.f7957f;
        } else {
            view = this.f7959h;
        }
        nVar.G0(view);
    }

    void B() {
        EditText editText = this.f7956e.f7911h;
        if (editText == null) {
            return;
        }
        v0.G0(this.f7957f, k() ? 0 : v0.I(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(x3.d.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence a() {
        return this.f7958g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f7957f.getTextColors();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return v0.I(this) + v0.I(this.f7957f) + (k() ? this.f7959h.getMeasuredWidth() + androidx.core.view.l.a((ViewGroup.MarginLayoutParams) this.f7959h.getLayoutParams()) : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextView d() {
        return this.f7957f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence e() {
        return this.f7959h.getContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable f() {
        return this.f7959h.getDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f7962k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageView.ScaleType h() {
        return this.f7963l;
    }

    boolean k() {
        return this.f7959h.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(boolean z9) {
        this.f7965n = z9;
        C();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        u.d(this.f7956e, this.f7959h, this.f7960i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(CharSequence charSequence) {
        this.f7958g = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f7957f.setText(charSequence);
        C();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(int i10) {
        androidx.core.widget.w.n(this.f7957f, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(ColorStateList colorStateList) {
        this.f7957f.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(boolean z9) {
        this.f7959h.setCheckable(z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f7959h.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(Drawable drawable) {
        this.f7959h.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f7956e, this.f7959h, this.f7960i, this.f7961j);
            z(true);
            m();
            return;
        }
        z(false);
        u(null);
        v(null);
        r(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f7962k) {
            this.f7962k = i10;
            u.g(this.f7959h, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(View.OnClickListener onClickListener) {
        u.h(this.f7959h, onClickListener, this.f7964m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(View.OnLongClickListener onLongClickListener) {
        this.f7964m = onLongClickListener;
        u.i(this.f7959h, onLongClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ImageView.ScaleType scaleType) {
        this.f7963l = scaleType;
        u.j(this.f7959h, scaleType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(ColorStateList colorStateList) {
        if (this.f7960i != colorStateList) {
            this.f7960i = colorStateList;
            u.a(this.f7956e, this.f7959h, colorStateList, this.f7961j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(PorterDuff.Mode mode) {
        if (this.f7961j != mode) {
            this.f7961j = mode;
            u.a(this.f7956e, this.f7959h, this.f7960i, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(boolean z9) {
        if (k() != z9) {
            this.f7959h.setVisibility(z9 ? 0 : 8);
            B();
            C();
        }
    }
}
