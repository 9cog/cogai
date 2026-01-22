package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.core.view.v0;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class v {
    private ColorStateList A;
    private Typeface B;

    /* renamed from: a  reason: collision with root package name */
    private final int f8039a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8040b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8041c;

    /* renamed from: d  reason: collision with root package name */
    private final TimeInterpolator f8042d;

    /* renamed from: e  reason: collision with root package name */
    private final TimeInterpolator f8043e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f8044f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f8045g;

    /* renamed from: h  reason: collision with root package name */
    private final TextInputLayout f8046h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f8047i;

    /* renamed from: j  reason: collision with root package name */
    private int f8048j;

    /* renamed from: k  reason: collision with root package name */
    private FrameLayout f8049k;

    /* renamed from: l  reason: collision with root package name */
    private Animator f8050l;

    /* renamed from: m  reason: collision with root package name */
    private final float f8051m;

    /* renamed from: n  reason: collision with root package name */
    private int f8052n;

    /* renamed from: o  reason: collision with root package name */
    private int f8053o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f8054p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f8055q;

    /* renamed from: r  reason: collision with root package name */
    private TextView f8056r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f8057s;

    /* renamed from: t  reason: collision with root package name */
    private int f8058t;

    /* renamed from: u  reason: collision with root package name */
    private int f8059u;

    /* renamed from: v  reason: collision with root package name */
    private ColorStateList f8060v;

    /* renamed from: w  reason: collision with root package name */
    private CharSequence f8061w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f8062x;

    /* renamed from: y  reason: collision with root package name */
    private TextView f8063y;

    /* renamed from: z  reason: collision with root package name */
    private int f8064z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8065a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f8066b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8067c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f8068d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f8065a = i10;
            this.f8066b = textView;
            this.f8067c = i11;
            this.f8068d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            v.this.f8052n = this.f8065a;
            v.this.f8050l = null;
            TextView textView = this.f8066b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f8067c == 1 && v.this.f8056r != null) {
                    v.this.f8056r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f8068d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f8068d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f8068d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f8068d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = v.this.f8046h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f8045g = context;
        this.f8046h = textInputLayout;
        this.f8051m = context.getResources().getDimensionPixelSize(x3.d.design_textinput_caption_translate_y);
        int i10 = x3.b.motionDurationShort4;
        this.f8039a = m4.e.f(context, i10, 217);
        this.f8040b = m4.e.f(context, x3.b.motionDurationMedium4, 167);
        this.f8041c = m4.e.f(context, i10, 167);
        int i11 = x3.b.motionEasingEmphasizedDecelerateInterpolator;
        this.f8042d = m4.e.g(context, i11, y3.a.f16477d);
        TimeInterpolator timeInterpolator = y3.a.f16474a;
        this.f8043e = m4.e.g(context, i11, timeInterpolator);
        this.f8044f = m4.e.g(context, x3.b.motionEasingLinearInterpolator, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView m10;
        TextView m11;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (m11 = m(i11)) != null) {
            m11.setVisibility(0);
            m11.setAlpha(1.0f);
        }
        if (i10 != 0 && (m10 = m(i10)) != null) {
            m10.setVisibility(4);
            if (i10 == 1) {
                m10.setText((CharSequence) null);
            }
        }
        this.f8052n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        return v0.V(this.f8046h) && this.f8046h.isEnabled() && !(this.f8053o == this.f8052n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    private void S(int i10, int i11, boolean z9) {
        if (i10 == i11) {
            return;
        }
        if (z9) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f8050l = animatorSet;
            ArrayList arrayList = new ArrayList();
            i(arrayList, this.f8062x, this.f8063y, 2, i10, i11);
            i(arrayList, this.f8055q, this.f8056r, 1, i10, i11);
            y3.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            D(i10, i11);
        }
        this.f8046h.p0();
        this.f8046h.u0(z9);
        this.f8046h.A0();
    }

    private boolean g() {
        return (this.f8047i == null || this.f8046h.getEditText() == null) ? false : true;
    }

    private void i(List<Animator> list, boolean z9, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z9) {
            return;
        }
        boolean z10 = false;
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator j10 = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                z10 = true;
            }
            if (z10) {
                j10.setStartDelay(this.f8041c);
            }
            list.add(j10);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator k10 = k(textView);
            k10.setStartDelay(this.f8041c);
            list.add(k10);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z9) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, z9 ? 1.0f : 0.0f);
        ofFloat.setDuration(z9 ? this.f8040b : this.f8041c);
        ofFloat.setInterpolator(z9 ? this.f8043e : this.f8044f);
        return ofFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, -this.f8051m, 0.0f);
        ofFloat.setDuration(this.f8039a);
        ofFloat.setInterpolator(this.f8042d);
        return ofFloat;
    }

    private TextView m(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return this.f8063y;
        }
        return this.f8056r;
    }

    private int v(boolean z9, int i10, int i11) {
        return z9 ? this.f8045g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean y(int i10) {
        return (i10 != 1 || this.f8056r == null || TextUtils.isEmpty(this.f8054p)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f8055q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B() {
        return this.f8062x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(TextView textView, int i10) {
        ViewGroup viewGroup;
        if (this.f8047i == null) {
            return;
        }
        if (!z(i10) || (viewGroup = this.f8049k) == null) {
            viewGroup = this.f8047i;
        }
        viewGroup.removeView(textView);
        int i11 = this.f8048j - 1;
        this.f8048j = i11;
        O(this.f8047i, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(int i10) {
        this.f8058t = i10;
        TextView textView = this.f8056r;
        if (textView != null) {
            v0.t0(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(CharSequence charSequence) {
        this.f8057s = charSequence;
        TextView textView = this.f8056r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z9) {
        if (this.f8055q == z9) {
            return;
        }
        h();
        if (z9) {
            d1 d1Var = new d1(this.f8045g);
            this.f8056r = d1Var;
            d1Var.setId(x3.f.textinput_error);
            this.f8056r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f8056r.setTypeface(typeface);
            }
            H(this.f8059u);
            I(this.f8060v);
            F(this.f8057s);
            E(this.f8058t);
            this.f8056r.setVisibility(4);
            e(this.f8056r, 0);
        } else {
            w();
            C(this.f8056r, 0);
            this.f8056r = null;
            this.f8046h.p0();
            this.f8046h.A0();
        }
        this.f8055q = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(int i10) {
        this.f8059u = i10;
        TextView textView = this.f8056r;
        if (textView != null) {
            this.f8046h.c0(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(ColorStateList colorStateList) {
        this.f8060v = colorStateList;
        TextView textView = this.f8056r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(int i10) {
        this.f8064z = i10;
        TextView textView = this.f8063y;
        if (textView != null) {
            androidx.core.widget.w.n(textView, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z9) {
        if (this.f8062x == z9) {
            return;
        }
        h();
        if (z9) {
            d1 d1Var = new d1(this.f8045g);
            this.f8063y = d1Var;
            d1Var.setId(x3.f.textinput_helper_text);
            this.f8063y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f8063y.setTypeface(typeface);
            }
            this.f8063y.setVisibility(4);
            v0.t0(this.f8063y, 1);
            J(this.f8064z);
            L(this.A);
            e(this.f8063y, 1);
            this.f8063y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f8063y, 1);
            this.f8063y = null;
            this.f8046h.p0();
            this.f8046h.A0();
        }
        this.f8062x = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f8063y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            M(this.f8056r, typeface);
            M(this.f8063y, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q(CharSequence charSequence) {
        h();
        this.f8054p = charSequence;
        this.f8056r.setText(charSequence);
        int i10 = this.f8052n;
        if (i10 != 1) {
            this.f8053o = 1;
        }
        S(i10, this.f8053o, P(this.f8056r, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(CharSequence charSequence) {
        h();
        this.f8061w = charSequence;
        this.f8063y.setText(charSequence);
        int i10 = this.f8052n;
        if (i10 != 2) {
            this.f8053o = 2;
        }
        S(i10, this.f8053o, P(this.f8063y, charSequence));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(TextView textView, int i10) {
        if (this.f8047i == null && this.f8049k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f8045g);
            this.f8047i = linearLayout;
            linearLayout.setOrientation(0);
            this.f8046h.addView(this.f8047i, -1, -2);
            this.f8049k = new FrameLayout(this.f8045g);
            this.f8047i.addView(this.f8049k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f8046h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f8049k.setVisibility(0);
            this.f8049k.addView(textView);
        } else {
            this.f8047i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f8047i.setVisibility(0);
        this.f8048j++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (g()) {
            EditText editText = this.f8046h.getEditText();
            boolean g10 = o4.c.g(this.f8045g);
            LinearLayout linearLayout = this.f8047i;
            int i10 = x3.d.material_helper_text_font_1_3_padding_horizontal;
            v0.G0(linearLayout, v(g10, i10, v0.I(editText)), v(g10, x3.d.material_helper_text_font_1_3_padding_top, this.f8045g.getResources().getDimensionPixelSize(x3.d.material_helper_text_default_padding_top)), v(g10, i10, v0.H(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f8050l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return y(this.f8053o);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f8058t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence o() {
        return this.f8057s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence p() {
        return this.f8054p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        TextView textView = this.f8056r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList r() {
        TextView textView = this.f8056r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence s() {
        return this.f8061w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View t() {
        return this.f8063y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int u() {
        TextView textView = this.f8063y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f8054p = null;
        h();
        if (this.f8052n == 1) {
            this.f8053o = (!this.f8062x || TextUtils.isEmpty(this.f8061w)) ? 0 : 2;
        }
        S(this.f8052n, this.f8053o, P(this.f8056r, ""));
    }

    void x() {
        h();
        int i10 = this.f8052n;
        if (i10 == 2) {
            this.f8053o = 0;
        }
        S(i10, this.f8053o, P(this.f8063y, ""));
    }

    boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
