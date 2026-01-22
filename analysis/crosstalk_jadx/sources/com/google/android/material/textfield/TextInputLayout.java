package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.m1;
import androidx.core.view.v0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import r4.k;
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int F0 = x3.j.Widget_Design_TextInputLayout;
    private static final int[][] G0 = {new int[]{16842919}, new int[0]};
    private z1.d A;
    private boolean A0;
    private z1.d B;
    private ValueAnimator B0;
    private ColorStateList C;
    private boolean C0;
    private ColorStateList D;
    private boolean D0;
    private ColorStateList E;
    private boolean E0;
    private ColorStateList F;
    private boolean G;
    private CharSequence H;
    private boolean I;
    private r4.g J;
    private r4.g K;
    private StateListDrawable L;
    private boolean M;
    private r4.g N;
    private r4.g O;
    private r4.k P;
    private boolean Q;
    private final int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;

    /* renamed from: a0  reason: collision with root package name */
    private int f7901a0;

    /* renamed from: b0  reason: collision with root package name */
    private int f7902b0;

    /* renamed from: c0  reason: collision with root package name */
    private final Rect f7903c0;

    /* renamed from: d0  reason: collision with root package name */
    private final Rect f7904d0;

    /* renamed from: e  reason: collision with root package name */
    private final FrameLayout f7905e;

    /* renamed from: e0  reason: collision with root package name */
    private final RectF f7906e0;

    /* renamed from: f  reason: collision with root package name */
    private final a0 f7907f;

    /* renamed from: f0  reason: collision with root package name */
    private Typeface f7908f0;

    /* renamed from: g  reason: collision with root package name */
    private final s f7909g;

    /* renamed from: g0  reason: collision with root package name */
    private Drawable f7910g0;

    /* renamed from: h  reason: collision with root package name */
    EditText f7911h;

    /* renamed from: h0  reason: collision with root package name */
    private int f7912h0;

    /* renamed from: i  reason: collision with root package name */
    private CharSequence f7913i;

    /* renamed from: i0  reason: collision with root package name */
    private final LinkedHashSet<f> f7914i0;

    /* renamed from: j  reason: collision with root package name */
    private int f7915j;

    /* renamed from: j0  reason: collision with root package name */
    private Drawable f7916j0;

    /* renamed from: k  reason: collision with root package name */
    private int f7917k;

    /* renamed from: k0  reason: collision with root package name */
    private int f7918k0;

    /* renamed from: l  reason: collision with root package name */
    private int f7919l;

    /* renamed from: l0  reason: collision with root package name */
    private Drawable f7920l0;

    /* renamed from: m  reason: collision with root package name */
    private int f7921m;

    /* renamed from: m0  reason: collision with root package name */
    private ColorStateList f7922m0;

    /* renamed from: n  reason: collision with root package name */
    private final v f7923n;

    /* renamed from: n0  reason: collision with root package name */
    private ColorStateList f7924n0;

    /* renamed from: o  reason: collision with root package name */
    boolean f7925o;

    /* renamed from: o0  reason: collision with root package name */
    private int f7926o0;

    /* renamed from: p  reason: collision with root package name */
    private int f7927p;

    /* renamed from: p0  reason: collision with root package name */
    private int f7928p0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f7929q;

    /* renamed from: q0  reason: collision with root package name */
    private int f7930q0;

    /* renamed from: r  reason: collision with root package name */
    private e f7931r;

    /* renamed from: r0  reason: collision with root package name */
    private ColorStateList f7932r0;

    /* renamed from: s  reason: collision with root package name */
    private TextView f7933s;

    /* renamed from: s0  reason: collision with root package name */
    private int f7934s0;

    /* renamed from: t  reason: collision with root package name */
    private int f7935t;

    /* renamed from: t0  reason: collision with root package name */
    private int f7936t0;

    /* renamed from: u  reason: collision with root package name */
    private int f7937u;

    /* renamed from: u0  reason: collision with root package name */
    private int f7938u0;

    /* renamed from: v  reason: collision with root package name */
    private CharSequence f7939v;

    /* renamed from: v0  reason: collision with root package name */
    private int f7940v0;

    /* renamed from: w  reason: collision with root package name */
    private boolean f7941w;

    /* renamed from: w0  reason: collision with root package name */
    private int f7942w0;

    /* renamed from: x  reason: collision with root package name */
    private TextView f7943x;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f7944x0;

    /* renamed from: y  reason: collision with root package name */
    private ColorStateList f7945y;

    /* renamed from: y0  reason: collision with root package name */
    final com.google.android.material.internal.a f7946y0;

    /* renamed from: z  reason: collision with root package name */
    private int f7947z;

    /* renamed from: z0  reason: collision with root package name */
    private boolean f7948z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u0(!textInputLayout.D0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f7925o) {
                textInputLayout2.k0(editable);
            }
            if (TextInputLayout.this.f7941w) {
                TextInputLayout.this.y0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f7909g.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f7946y0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class d extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final TextInputLayout f7952d;

        public d(TextInputLayout textInputLayout) {
            this.f7952d = textInputLayout;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
            if (r3 != null) goto L44;
         */
        @Override // androidx.core.view.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void g(View view, x0.n nVar) {
            super.g(view, nVar);
            EditText editText = this.f7952d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f7952d.getHint();
            CharSequence error = this.f7952d.getError();
            CharSequence placeholderText = this.f7952d.getPlaceholderText();
            int counterMaxLength = this.f7952d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f7952d.getCounterOverflowDescription();
            boolean z9 = !TextUtils.isEmpty(text);
            boolean z10 = !TextUtils.isEmpty(hint);
            boolean z11 = !this.f7952d.P();
            boolean z12 = !TextUtils.isEmpty(error);
            boolean z13 = z12 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z10 ? hint.toString() : "";
            this.f7952d.f7907f.A(nVar);
            if (z9) {
                nVar.F0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                nVar.F0(charSequence);
                if (z11 && placeholderText != null) {
                    placeholderText = charSequence + ", " + ((Object) placeholderText);
                    nVar.F0(placeholderText);
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    nVar.t0(charSequence);
                } else {
                    if (z9) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    nVar.F0(charSequence);
                }
                nVar.C0(!z9);
            }
            nVar.v0((text == null || text.length() != counterMaxLength) ? -1 : -1);
            if (z13) {
                if (!z12) {
                    error = counterOverflowDescription;
                }
                nVar.p0(error);
            }
            View t9 = this.f7952d.f7923n.t();
            if (t9 != null) {
                nVar.u0(t9);
            }
            this.f7952d.f7909g.m().o(view, nVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f7952d.f7909g.m().p(view, accessibilityEvent);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        int a(Editable editable);
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(TextInputLayout textInputLayout, int i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends c1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        CharSequence f7953g;

        /* renamed from: h  reason: collision with root package name */
        boolean f7954h;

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

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7953g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f7954h = parcel.readInt() == 1;
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f7953g) + "}";
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f7953g, parcel, i10);
            parcel.writeInt(this.f7954h ? 1 : 0);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.textInputStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r9), attributeSet, i10);
        ?? r32;
        int colorForState;
        int i11 = F0;
        this.f7915j = -1;
        this.f7917k = -1;
        this.f7919l = -1;
        this.f7921m = -1;
        this.f7923n = new v(this);
        this.f7931r = new e() { // from class: com.google.android.material.textfield.f0
            @Override // com.google.android.material.textfield.TextInputLayout.e
            public final int a(Editable editable) {
                int T;
                T = TextInputLayout.T(editable);
                return T;
            }
        };
        this.f7903c0 = new Rect();
        this.f7904d0 = new Rect();
        this.f7906e0 = new RectF();
        this.f7914i0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f7946y0 = aVar;
        this.E0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f7905e = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = y3.a.f16474a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        int[] iArr = x3.k.f16258q5;
        int i12 = x3.k.N5;
        int i13 = x3.k.L5;
        int i14 = x3.k.f16171f6;
        int i15 = x3.k.f16211k6;
        int i16 = x3.k.f16243o6;
        l2 j10 = com.google.android.material.internal.p.j(context2, attributeSet, iArr, i10, i11, i12, i13, i14, i15, i16);
        a0 a0Var = new a0(this, j10);
        this.f7907f = a0Var;
        this.G = j10.a(x3.k.f16235n6, true);
        setHint(j10.p(x3.k.f16298v5));
        this.A0 = j10.a(x3.k.f16227m6, true);
        this.f7948z0 = j10.a(x3.k.f16187h6, true);
        int i17 = x3.k.f16314x5;
        if (j10.s(i17)) {
            setMinEms(j10.k(i17, -1));
        } else {
            int i18 = x3.k.f16290u5;
            if (j10.s(i18)) {
                setMinWidth(j10.f(i18, -1));
            }
        }
        int i19 = x3.k.f16306w5;
        if (j10.s(i19)) {
            setMaxEms(j10.k(i19, -1));
        } else {
            int i20 = x3.k.f16282t5;
            if (j10.s(i20)) {
                setMaxWidth(j10.f(i20, -1));
            }
        }
        this.P = r4.k.e(context2, attributeSet, i10, i11).m();
        this.R = context2.getResources().getDimensionPixelOffset(x3.d.mtrl_textinput_box_label_cutout_padding);
        this.T = j10.e(x3.k.A5, 0);
        this.V = j10.f(x3.k.H5, context2.getResources().getDimensionPixelSize(x3.d.mtrl_textinput_box_stroke_width_default));
        this.W = j10.f(x3.k.I5, context2.getResources().getDimensionPixelSize(x3.d.mtrl_textinput_box_stroke_width_focused));
        this.U = this.V;
        float d10 = j10.d(x3.k.E5, -1.0f);
        float d11 = j10.d(x3.k.D5, -1.0f);
        float d12 = j10.d(x3.k.B5, -1.0f);
        float d13 = j10.d(x3.k.C5, -1.0f);
        k.b v9 = this.P.v();
        if (d10 >= 0.0f) {
            v9.A(d10);
        }
        if (d11 >= 0.0f) {
            v9.E(d11);
        }
        if (d12 >= 0.0f) {
            v9.w(d12);
        }
        if (d13 >= 0.0f) {
            v9.s(d13);
        }
        this.P = v9.m();
        ColorStateList b10 = o4.c.b(context2, j10, x3.k.f16322y5);
        if (b10 != null) {
            int defaultColor = b10.getDefaultColor();
            this.f7934s0 = defaultColor;
            this.f7902b0 = defaultColor;
            if (b10.isStateful()) {
                this.f7936t0 = b10.getColorForState(new int[]{-16842910}, -1);
                this.f7938u0 = b10.getColorForState(new int[]{16842908, 16842910}, -1);
                colorForState = b10.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                this.f7938u0 = this.f7934s0;
                ColorStateList a10 = i.a.a(context2, x3.c.mtrl_filled_background_color);
                this.f7936t0 = a10.getColorForState(new int[]{-16842910}, -1);
                colorForState = a10.getColorForState(new int[]{16843623}, -1);
            }
            this.f7940v0 = colorForState;
        } else {
            this.f7902b0 = 0;
            this.f7934s0 = 0;
            this.f7936t0 = 0;
            this.f7938u0 = 0;
            this.f7940v0 = 0;
        }
        int i21 = x3.k.f16274s5;
        if (j10.s(i21)) {
            ColorStateList c10 = j10.c(i21);
            this.f7924n0 = c10;
            this.f7922m0 = c10;
        }
        int i22 = x3.k.F5;
        ColorStateList b11 = o4.c.b(context2, j10, i22);
        this.f7930q0 = j10.b(i22, 0);
        this.f7926o0 = androidx.core.content.a.b(context2, x3.c.mtrl_textinput_default_box_stroke_color);
        this.f7942w0 = androidx.core.content.a.b(context2, x3.c.mtrl_textinput_disabled_color);
        this.f7928p0 = androidx.core.content.a.b(context2, x3.c.mtrl_textinput_hovered_box_stroke_color);
        if (b11 != null) {
            setBoxStrokeColorStateList(b11);
        }
        int i23 = x3.k.G5;
        if (j10.s(i23)) {
            setBoxStrokeErrorColor(o4.c.b(context2, j10, i23));
        }
        if (j10.n(i16, -1) != -1) {
            r32 = 0;
            setHintTextAppearance(j10.n(i16, 0));
        } else {
            r32 = 0;
        }
        this.E = j10.c(x3.k.P5);
        this.F = j10.c(x3.k.Q5);
        int n10 = j10.n(i14, r32);
        CharSequence p10 = j10.p(x3.k.f16131a6);
        int k10 = j10.k(x3.k.Z5, 1);
        boolean a11 = j10.a(x3.k.f16139b6, r32);
        int n11 = j10.n(i15, r32);
        boolean a12 = j10.a(x3.k.f16203j6, r32);
        CharSequence p11 = j10.p(x3.k.f16195i6);
        int n12 = j10.n(x3.k.f16307w6, r32);
        CharSequence p12 = j10.p(x3.k.f16299v6);
        boolean a13 = j10.a(x3.k.J5, r32);
        setCounterMaxLength(j10.k(x3.k.K5, -1));
        this.f7937u = j10.n(i12, 0);
        this.f7935t = j10.n(i13, 0);
        setBoxBackgroundMode(j10.k(x3.k.f16330z5, 0));
        setErrorContentDescription(p10);
        setErrorAccessibilityLiveRegion(k10);
        setCounterOverflowTextAppearance(this.f7935t);
        setHelperTextTextAppearance(n11);
        setErrorTextAppearance(n10);
        setCounterTextAppearance(this.f7937u);
        setPlaceholderText(p12);
        setPlaceholderTextAppearance(n12);
        int i24 = x3.k.f16179g6;
        if (j10.s(i24)) {
            setErrorTextColor(j10.c(i24));
        }
        int i25 = x3.k.f16219l6;
        if (j10.s(i25)) {
            setHelperTextColor(j10.c(i25));
        }
        int i26 = x3.k.f16251p6;
        if (j10.s(i26)) {
            setHintTextColor(j10.c(i26));
        }
        int i27 = x3.k.O5;
        if (j10.s(i27)) {
            setCounterTextColor(j10.c(i27));
        }
        int i28 = x3.k.M5;
        if (j10.s(i28)) {
            setCounterOverflowTextColor(j10.c(i28));
        }
        int i29 = x3.k.f16315x6;
        if (j10.s(i29)) {
            setPlaceholderTextColor(j10.c(i29));
        }
        s sVar = new s(this, j10);
        this.f7909g = sVar;
        boolean a14 = j10.a(x3.k.f16266r5, true);
        j10.w();
        v0.B0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            v0.D0(this, 1);
        }
        frameLayout.addView(a0Var);
        frameLayout.addView(sVar);
        addView(frameLayout);
        setEnabled(a14);
        setHelperTextEnabled(a12);
        setErrorEnabled(a11);
        setCounterEnabled(a13);
        setHelperText(p11);
    }

    private z1.d A() {
        z1.d dVar = new z1.d();
        dVar.a0(m4.e.f(getContext(), x3.b.motionDurationShort2, 87));
        dVar.c0(m4.e.g(getContext(), x3.b.motionEasingLinearInterpolator, y3.a.f16474a));
        return dVar;
    }

    private boolean B() {
        return this.G && !TextUtils.isEmpty(this.H) && (this.J instanceof com.google.android.material.textfield.h);
    }

    private void C() {
        Iterator<f> it = this.f7914i0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void D(Canvas canvas) {
        r4.g gVar;
        if (this.O == null || (gVar = this.N) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f7911h.isFocused()) {
            Rect bounds = this.O.getBounds();
            Rect bounds2 = this.N.getBounds();
            float x9 = this.f7946y0.x();
            int centerX = bounds2.centerX();
            bounds.left = y3.a.c(centerX, bounds2.left, x9);
            bounds.right = y3.a.c(centerX, bounds2.right, x9);
            this.O.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.G) {
            this.f7946y0.l(canvas);
        }
    }

    private void F(boolean z9) {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.B0.cancel();
        }
        if (z9 && this.A0) {
            l(0.0f);
        } else {
            this.f7946y0.c0(0.0f);
        }
        if (B() && ((com.google.android.material.textfield.h) this.J).m0()) {
            y();
        }
        this.f7944x0 = true;
        L();
        this.f7907f.l(true);
        this.f7909g.H(true);
    }

    private r4.g G(boolean z9) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(x3.d.mtrl_shape_corner_size_small_component);
        float f10 = z9 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f7911h;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(x3.d.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(x3.d.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        r4.k m10 = r4.k.a().A(f10).E(f10).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        EditText editText2 = this.f7911h;
        r4.g m11 = r4.g.m(getContext(), popupElevation, editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null);
        m11.setShapeAppearanceModel(m10);
        m11.a0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return m11;
    }

    private static Drawable H(r4.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{g4.a.k(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int I(int i10, boolean z9) {
        return i10 + ((z9 || getPrefixText() == null) ? (!z9 || getSuffixText() == null) ? this.f7911h.getCompoundPaddingLeft() : this.f7909g.y() : this.f7907f.c());
    }

    private int J(int i10, boolean z9) {
        return i10 - ((z9 || getSuffixText() == null) ? (!z9 || getPrefixText() == null) ? this.f7911h.getCompoundPaddingRight() : this.f7907f.c() : this.f7909g.y());
    }

    private static Drawable K(Context context, r4.g gVar, int i10, int[][] iArr) {
        int c10 = g4.a.c(context, x3.b.colorSurface, "TextInputLayout");
        r4.g gVar2 = new r4.g(gVar.C());
        int k10 = g4.a.k(i10, c10, 0.1f);
        gVar2.Y(new ColorStateList(iArr, new int[]{k10, 0}));
        gVar2.setTint(c10);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{k10, c10});
        r4.g gVar3 = new r4.g(gVar.C());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void L() {
        TextView textView = this.f7943x;
        if (textView == null || !this.f7941w) {
            return;
        }
        textView.setText((CharSequence) null);
        z1.n.a(this.f7905e, this.B);
        this.f7943x.setVisibility(4);
    }

    private boolean Q() {
        return d0() || (this.f7933s != null && this.f7929q);
    }

    private boolean S() {
        return this.S == 1 && this.f7911h.getMinLines() <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int T(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() {
        this.f7911h.requestLayout();
    }

    private void V() {
        p();
        r0();
        A0();
        h0();
        k();
        if (this.S != 0) {
            t0();
        }
        b0();
    }

    private void W() {
        if (B()) {
            RectF rectF = this.f7906e0;
            this.f7946y0.o(rectF, this.f7911h.getWidth(), this.f7911h.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.U);
            ((com.google.android.material.textfield.h) this.J).p0(rectF);
        }
    }

    private void X() {
        if (!B() || this.f7944x0) {
            return;
        }
        y();
        W();
    }

    private static void Y(ViewGroup viewGroup, boolean z9) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z9);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt, z9);
            }
        }
    }

    private void a0() {
        TextView textView = this.f7943x;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void b0() {
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText = this.f7911h;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.S;
                if (i10 == 2) {
                    orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                } else if (i10 != 1) {
                    return;
                } else {
                    orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
            }
        }
    }

    private boolean e0() {
        return (this.f7909g.G() || ((this.f7909g.A() && M()) || this.f7909g.w() != null)) && this.f7909g.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f7907f.getMeasuredWidth() > 0;
    }

    private void g0() {
        if (this.f7943x == null || !this.f7941w || TextUtils.isEmpty(this.f7939v)) {
            return;
        }
        this.f7943x.setText(this.f7939v);
        z1.n.a(this.f7905e, this.A);
        this.f7943x.setVisibility(0);
        this.f7943x.bringToFront();
        announceForAccessibility(this.f7939v);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f7911h;
        if (!(editText instanceof AutoCompleteTextView) || r.a(editText)) {
            return this.J;
        }
        int d10 = g4.a.d(this.f7911h, x3.b.f16117f);
        int i10 = this.S;
        if (i10 == 2) {
            return K(getContext(), this.J, d10, G0);
        }
        if (i10 == 1) {
            return H(this.J, this.f7902b0, d10, G0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.L == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.L = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.L.addState(new int[0], G(false));
        }
        return this.L;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.K == null) {
            this.K = G(true);
        }
        return this.K;
    }

    private void h0() {
        Resources resources;
        int i10;
        if (this.S == 1) {
            if (o4.c.h(getContext())) {
                resources = getResources();
                i10 = x3.d.material_font_2_0_box_collapsed_padding_top;
            } else if (!o4.c.g(getContext())) {
                return;
            } else {
                resources = getResources();
                i10 = x3.d.material_font_1_3_box_collapsed_padding_top;
            }
            this.T = resources.getDimensionPixelSize(i10);
        }
    }

    private void i0(Rect rect) {
        r4.g gVar = this.N;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.V, rect.right, i10);
        }
        r4.g gVar2 = this.O;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.W, rect.right, i11);
        }
    }

    private void j() {
        TextView textView = this.f7943x;
        if (textView != null) {
            this.f7905e.addView(textView);
            this.f7943x.setVisibility(0);
        }
    }

    private void j0() {
        if (this.f7933s != null) {
            EditText editText = this.f7911h;
            k0(editText == null ? null : editText.getText());
        }
    }

    private void k() {
        EditText editText;
        int I;
        int dimensionPixelSize;
        int H;
        Resources resources;
        int i10;
        if (this.f7911h == null || this.S != 1) {
            return;
        }
        if (o4.c.h(getContext())) {
            editText = this.f7911h;
            I = v0.I(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(x3.d.material_filled_edittext_font_2_0_padding_top);
            H = v0.H(this.f7911h);
            resources = getResources();
            i10 = x3.d.material_filled_edittext_font_2_0_padding_bottom;
        } else if (!o4.c.g(getContext())) {
            return;
        } else {
            editText = this.f7911h;
            I = v0.I(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(x3.d.material_filled_edittext_font_1_3_padding_top);
            H = v0.H(this.f7911h);
            resources = getResources();
            i10 = x3.d.material_filled_edittext_font_1_3_padding_bottom;
        }
        v0.G0(editText, I, dimensionPixelSize, H, resources.getDimensionPixelSize(i10));
    }

    private static void l0(Context context, TextView textView, int i10, int i11, boolean z9) {
        textView.setContentDescription(context.getString(z9 ? x3.i.character_counter_overflowed_content_description : x3.i.character_counter_content_description, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void m() {
        r4.g gVar = this.J;
        if (gVar == null) {
            return;
        }
        r4.k C = gVar.C();
        r4.k kVar = this.P;
        if (C != kVar) {
            this.J.setShapeAppearanceModel(kVar);
        }
        if (w()) {
            this.J.c0(this.U, this.f7901a0);
        }
        int q10 = q();
        this.f7902b0 = q10;
        this.J.Y(ColorStateList.valueOf(q10));
        n();
        r0();
    }

    private void m0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f7933s;
        if (textView != null) {
            c0(textView, this.f7929q ? this.f7935t : this.f7937u);
            if (!this.f7929q && (colorStateList2 = this.C) != null) {
                this.f7933s.setTextColor(colorStateList2);
            }
            if (!this.f7929q || (colorStateList = this.D) == null) {
                return;
            }
            this.f7933s.setTextColor(colorStateList);
        }
    }

    private void n() {
        if (this.N == null || this.O == null) {
            return;
        }
        if (x()) {
            this.N.Y(ColorStateList.valueOf(this.f7911h.isFocused() ? this.f7926o0 : this.f7901a0));
            this.O.Y(ColorStateList.valueOf(this.f7901a0));
        }
        invalidate();
    }

    private void n0() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.E;
        if (colorStateList2 == null) {
            colorStateList2 = g4.a.h(getContext(), x3.b.f16116e);
        }
        EditText editText = this.f7911h;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.f7911h.getTextCursorDrawable();
            Drawable mutate = androidx.core.graphics.drawable.a.r(textCursorDrawable2).mutate();
            if (Q() && (colorStateList = this.F) != null) {
                colorStateList2 = colorStateList;
            }
            androidx.core.graphics.drawable.a.o(mutate, colorStateList2);
        }
    }

    private void o(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.R;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private void p() {
        int i10 = this.S;
        if (i10 == 0) {
            this.J = null;
        } else if (i10 == 1) {
            this.J = new r4.g(this.P);
            this.N = new r4.g();
            this.O = new r4.g();
            return;
        } else if (i10 != 2) {
            throw new IllegalArgumentException(this.S + " is illegal; only @BoxBackgroundMode constants are supported.");
        } else {
            this.J = (!this.G || (this.J instanceof com.google.android.material.textfield.h)) ? new r4.g(this.P) : com.google.android.material.textfield.h.l0(this.P);
        }
        this.N = null;
        this.O = null;
    }

    private int q() {
        return this.S == 1 ? g4.a.j(g4.a.e(this, x3.b.colorSurface, 0), this.f7902b0) : this.f7902b0;
    }

    private void q0() {
        v0.v0(this.f7911h, getEditTextBoxBackground());
    }

    private Rect r(Rect rect) {
        int i10;
        int i11;
        if (this.f7911h != null) {
            Rect rect2 = this.f7904d0;
            boolean g10 = com.google.android.material.internal.s.g(this);
            rect2.bottom = rect.bottom;
            int i12 = this.S;
            if (i12 == 1) {
                rect2.left = I(rect.left, g10);
                i10 = rect.top + this.T;
            } else if (i12 == 2) {
                rect2.left = rect.left + this.f7911h.getPaddingLeft();
                rect2.top = rect.top - v();
                i11 = rect.right - this.f7911h.getPaddingRight();
                rect2.right = i11;
                return rect2;
            } else {
                rect2.left = I(rect.left, g10);
                i10 = getPaddingTop();
            }
            rect2.top = i10;
            i11 = J(rect.right, g10);
            rect2.right = i11;
            return rect2;
        }
        throw new IllegalStateException();
    }

    private int s(Rect rect, Rect rect2, float f10) {
        return S() ? (int) (rect2.top + f10) : rect.bottom - this.f7911h.getCompoundPaddingBottom();
    }

    private boolean s0() {
        int max;
        if (this.f7911h != null && this.f7911h.getMeasuredHeight() < (max = Math.max(this.f7909g.getMeasuredHeight(), this.f7907f.getMeasuredHeight()))) {
            this.f7911h.setMinimumHeight(max);
            return true;
        }
        return false;
    }

    private void setEditText(EditText editText) {
        if (this.f7911h != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f7911h = editText;
        int i10 = this.f7915j;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f7919l);
        }
        int i11 = this.f7917k;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f7921m);
        }
        this.M = false;
        V();
        setTextInputAccessibilityDelegate(new d(this));
        this.f7946y0.i0(this.f7911h.getTypeface());
        this.f7946y0.a0(this.f7911h.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.f7946y0.X(this.f7911h.getLetterSpacing());
        int gravity = this.f7911h.getGravity();
        this.f7946y0.S((gravity & (-113)) | 48);
        this.f7946y0.Z(gravity);
        this.f7911h.addTextChangedListener(new a());
        if (this.f7922m0 == null) {
            this.f7922m0 = this.f7911h.getHintTextColors();
        }
        if (this.G) {
            if (TextUtils.isEmpty(this.H)) {
                CharSequence hint = this.f7911h.getHint();
                this.f7913i = hint;
                setHint(hint);
                this.f7911h.setHint((CharSequence) null);
            }
            this.I = true;
        }
        if (i12 >= 29) {
            n0();
        }
        if (this.f7933s != null) {
            k0(this.f7911h.getText());
        }
        p0();
        this.f7923n.f();
        this.f7907f.bringToFront();
        this.f7909g.bringToFront();
        C();
        this.f7909g.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        v0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.H)) {
            return;
        }
        this.H = charSequence;
        this.f7946y0.g0(charSequence);
        if (this.f7944x0) {
            return;
        }
        W();
    }

    private void setPlaceholderTextEnabled(boolean z9) {
        if (this.f7941w == z9) {
            return;
        }
        if (z9) {
            j();
        } else {
            a0();
            this.f7943x = null;
        }
        this.f7941w = z9;
    }

    private int t(Rect rect, float f10) {
        return S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f7911h.getCompoundPaddingTop();
    }

    private void t0() {
        if (this.S != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7905e.getLayoutParams();
            int v9 = v();
            if (v9 != layoutParams.topMargin) {
                layoutParams.topMargin = v9;
                this.f7905e.requestLayout();
            }
        }
    }

    private Rect u(Rect rect) {
        if (this.f7911h != null) {
            Rect rect2 = this.f7904d0;
            float w9 = this.f7946y0.w();
            rect2.left = rect.left + this.f7911h.getCompoundPaddingLeft();
            rect2.top = t(rect, w9);
            rect2.right = rect.right - this.f7911h.getCompoundPaddingRight();
            rect2.bottom = s(rect, rect2, w9);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private int v() {
        float q10;
        if (this.G) {
            int i10 = this.S;
            if (i10 == 0) {
                q10 = this.f7946y0.q();
            } else if (i10 != 2) {
                return 0;
            } else {
                q10 = this.f7946y0.q() / 2.0f;
            }
            return (int) q10;
        }
        return 0;
    }

    private void v0(boolean z9, boolean z10) {
        ColorStateList colorStateList;
        TextView textView;
        com.google.android.material.internal.a aVar;
        ColorStateList textColors;
        boolean isEnabled = isEnabled();
        EditText editText = this.f7911h;
        boolean z11 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f7911h;
        boolean z12 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f7922m0;
        if (colorStateList2 != null) {
            this.f7946y0.M(colorStateList2);
        }
        if (isEnabled) {
            if (d0()) {
                this.f7946y0.M(this.f7923n.r());
            } else if (this.f7929q && (textView = this.f7933s) != null) {
                aVar = this.f7946y0;
                textColors = textView.getTextColors();
            } else if (z12 && (colorStateList = this.f7924n0) != null) {
                this.f7946y0.R(colorStateList);
            }
            if (z11 && this.f7948z0 && (!isEnabled() || !z12)) {
                if (z10 || !this.f7944x0) {
                    F(z9);
                    return;
                }
                return;
            } else if (!z10 || this.f7944x0) {
                z(z9);
            } else {
                return;
            }
        }
        ColorStateList colorStateList3 = this.f7922m0;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f7942w0) : this.f7942w0;
        aVar = this.f7946y0;
        textColors = ColorStateList.valueOf(colorForState);
        aVar.M(textColors);
        if (z11) {
        }
        if (z10) {
        }
        z(z9);
    }

    private boolean w() {
        return this.S == 2 && x();
    }

    private void w0() {
        EditText editText;
        if (this.f7943x == null || (editText = this.f7911h) == null) {
            return;
        }
        this.f7943x.setGravity(editText.getGravity());
        this.f7943x.setPadding(this.f7911h.getCompoundPaddingLeft(), this.f7911h.getCompoundPaddingTop(), this.f7911h.getCompoundPaddingRight(), this.f7911h.getCompoundPaddingBottom());
    }

    private boolean x() {
        return this.U > -1 && this.f7901a0 != 0;
    }

    private void x0() {
        EditText editText = this.f7911h;
        y0(editText == null ? null : editText.getText());
    }

    private void y() {
        if (B()) {
            ((com.google.android.material.textfield.h) this.J).n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(Editable editable) {
        if (this.f7931r.a(editable) != 0 || this.f7944x0) {
            L();
        } else {
            g0();
        }
    }

    private void z(boolean z9) {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.B0.cancel();
        }
        if (z9 && this.A0) {
            l(1.0f);
        } else {
            this.f7946y0.c0(1.0f);
        }
        this.f7944x0 = false;
        if (B()) {
            W();
        }
        x0();
        this.f7907f.l(false);
        this.f7909g.H(false);
    }

    private void z0(boolean z9, boolean z10) {
        int defaultColor = this.f7932r0.getDefaultColor();
        int colorForState = this.f7932r0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f7932r0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z9) {
            this.f7901a0 = colorForState2;
        } else if (z10) {
            this.f7901a0 = colorForState;
        } else {
            this.f7901a0 = defaultColor;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0() {
        int i10;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.J == null || this.S == 0) {
            return;
        }
        boolean z9 = false;
        boolean z10 = isFocused() || ((editText2 = this.f7911h) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f7911h) != null && editText.isHovered())) {
            z9 = true;
        }
        if (isEnabled()) {
            if (d0()) {
                if (this.f7932r0 == null) {
                    i10 = getErrorCurrentTextColors();
                }
                z0(z10, z9);
            } else if (!this.f7929q || (textView = this.f7933s) == null) {
                i10 = z10 ? this.f7930q0 : z9 ? this.f7928p0 : this.f7926o0;
            } else {
                if (this.f7932r0 == null) {
                    i10 = textView.getCurrentTextColor();
                }
                z0(z10, z9);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                n0();
            }
            this.f7909g.I();
            Z();
            if (this.S == 2) {
                int i11 = this.U;
                this.U = (z10 && isEnabled()) ? this.W : this.V;
                if (this.U != i11) {
                    X();
                }
            }
            if (this.S == 1) {
                this.f7902b0 = !isEnabled() ? this.f7936t0 : (!z9 || z10) ? z10 ? this.f7938u0 : this.f7934s0 : this.f7940v0;
            }
            m();
        }
        i10 = this.f7942w0;
        this.f7901a0 = i10;
        if (Build.VERSION.SDK_INT >= 29) {
        }
        this.f7909g.I();
        Z();
        if (this.S == 2) {
        }
        if (this.S == 1) {
        }
        m();
    }

    public boolean M() {
        return this.f7909g.F();
    }

    public boolean N() {
        return this.f7923n.A();
    }

    public boolean O() {
        return this.f7923n.B();
    }

    final boolean P() {
        return this.f7944x0;
    }

    public boolean R() {
        return this.I;
    }

    public void Z() {
        this.f7907f.m();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f7905e.addView(view, layoutParams2);
        this.f7905e.setLayoutParams(layoutParams);
        t0();
        setEditText((EditText) view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c0(TextView textView, int i10) {
        boolean z9 = true;
        try {
            androidx.core.widget.w.n(textView, i10);
            if (Build.VERSION.SDK_INT >= 23) {
            }
            z9 = false;
        } catch (Exception unused) {
        }
        if (z9) {
            androidx.core.widget.w.n(textView, x3.j.f16122a);
            textView.setTextColor(androidx.core.content.a.b(getContext(), x3.c.design_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d0() {
        return this.f7923n.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f7911h;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f7913i != null) {
            boolean z9 = this.I;
            this.I = false;
            CharSequence hint = editText.getHint();
            this.f7911h.setHint(this.f7913i);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f7911h.setHint(hint);
                this.I = z9;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f7905e.getChildCount());
        for (int i11 = 0; i11 < this.f7905e.getChildCount(); i11++) {
            View childAt = this.f7905e.getChildAt(i11);
            ViewStructure newChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(newChild, i10);
            if (childAt == this.f7911h) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.D0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.D0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.C0) {
            return;
        }
        boolean z9 = true;
        this.C0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f7946y0;
        boolean f02 = aVar != null ? aVar.f0(drawableState) | false : false;
        if (this.f7911h != null) {
            u0((v0.V(this) && isEnabled()) ? false : false);
        }
        p0();
        A0();
        if (f02) {
            invalidate();
        }
        this.C0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f7911h;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    r4.g getBoxBackground() {
        int i10 = this.S;
        if (i10 == 1 || i10 == 2) {
            return this.J;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f7902b0;
    }

    public int getBoxBackgroundMode() {
        return this.S;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.T;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return (com.google.android.material.internal.s.g(this) ? this.P.j() : this.P.l()).a(this.f7906e0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return (com.google.android.material.internal.s.g(this) ? this.P.l() : this.P.j()).a(this.f7906e0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return (com.google.android.material.internal.s.g(this) ? this.P.r() : this.P.t()).a(this.f7906e0);
    }

    public float getBoxCornerRadiusTopStart() {
        return (com.google.android.material.internal.s.g(this) ? this.P.t() : this.P.r()).a(this.f7906e0);
    }

    public int getBoxStrokeColor() {
        return this.f7930q0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f7932r0;
    }

    public int getBoxStrokeWidth() {
        return this.V;
    }

    public int getBoxStrokeWidthFocused() {
        return this.W;
    }

    public int getCounterMaxLength() {
        return this.f7927p;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f7925o && this.f7929q && (textView = this.f7933s) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.D;
    }

    public ColorStateList getCounterTextColor() {
        return this.C;
    }

    public ColorStateList getCursorColor() {
        return this.E;
    }

    public ColorStateList getCursorErrorColor() {
        return this.F;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f7922m0;
    }

    public EditText getEditText() {
        return this.f7911h;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f7909g.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f7909g.n();
    }

    public int getEndIconMinSize() {
        return this.f7909g.o();
    }

    public int getEndIconMode() {
        return this.f7909g.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f7909g.q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckableImageButton getEndIconView() {
        return this.f7909g.r();
    }

    public CharSequence getError() {
        if (this.f7923n.A()) {
            return this.f7923n.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f7923n.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f7923n.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f7923n.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f7909g.s();
    }

    public CharSequence getHelperText() {
        if (this.f7923n.B()) {
            return this.f7923n.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f7923n.u();
    }

    public CharSequence getHint() {
        if (this.G) {
            return this.H;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f7946y0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f7946y0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f7924n0;
    }

    public e getLengthCounter() {
        return this.f7931r;
    }

    public int getMaxEms() {
        return this.f7917k;
    }

    public int getMaxWidth() {
        return this.f7921m;
    }

    public int getMinEms() {
        return this.f7915j;
    }

    public int getMinWidth() {
        return this.f7919l;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f7909g.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f7909g.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f7941w) {
            return this.f7939v;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f7947z;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f7945y;
    }

    public CharSequence getPrefixText() {
        return this.f7907f.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f7907f.b();
    }

    public TextView getPrefixTextView() {
        return this.f7907f.d();
    }

    public r4.k getShapeAppearanceModel() {
        return this.P;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f7907f.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f7907f.f();
    }

    public int getStartIconMinSize() {
        return this.f7907f.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f7907f.h();
    }

    public CharSequence getSuffixText() {
        return this.f7909g.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f7909g.x();
    }

    public TextView getSuffixTextView() {
        return this.f7909g.z();
    }

    public Typeface getTypeface() {
        return this.f7908f0;
    }

    public void i(f fVar) {
        this.f7914i0.add(fVar);
        if (this.f7911h != null) {
            fVar.a(this);
        }
    }

    void k0(Editable editable) {
        int a10 = this.f7931r.a(editable);
        boolean z9 = this.f7929q;
        int i10 = this.f7927p;
        if (i10 == -1) {
            this.f7933s.setText(String.valueOf(a10));
            this.f7933s.setContentDescription(null);
            this.f7929q = false;
        } else {
            this.f7929q = a10 > i10;
            l0(getContext(), this.f7933s, a10, this.f7927p, this.f7929q);
            if (z9 != this.f7929q) {
                m0();
            }
            this.f7933s.setText(androidx.core.text.a.c().j(getContext().getString(x3.i.character_counter_pattern, Integer.valueOf(a10), Integer.valueOf(this.f7927p))));
        }
        if (this.f7911h == null || z9 == this.f7929q) {
            return;
        }
        u0(false);
        A0();
        p0();
    }

    void l(float f10) {
        if (this.f7946y0.x() == f10) {
            return;
        }
        if (this.B0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.B0 = valueAnimator;
            valueAnimator.setInterpolator(m4.e.g(getContext(), x3.b.motionEasingEmphasizedInterpolator, y3.a.f16475b));
            this.B0.setDuration(m4.e.f(getContext(), x3.b.motionDurationMedium4, 167));
            this.B0.addUpdateListener(new c());
        }
        this.B0.setFloatValues(this.f7946y0.x(), f10);
        this.B0.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o0() {
        boolean z9;
        Drawable drawable;
        EditText editText;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (this.f7911h == null) {
            return false;
        }
        boolean z10 = true;
        if (f0()) {
            int measuredWidth = this.f7907f.getMeasuredWidth() - this.f7911h.getPaddingLeft();
            if (this.f7910g0 == null || this.f7912h0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f7910g0 = colorDrawable;
                this.f7912h0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a10 = androidx.core.widget.w.a(this.f7911h);
            Drawable drawable5 = a10[0];
            Drawable drawable6 = this.f7910g0;
            if (drawable5 != drawable6) {
                androidx.core.widget.w.i(this.f7911h, drawable6, a10[1], a10[2], a10[3]);
                z9 = true;
            }
            z9 = false;
        } else {
            if (this.f7910g0 != null) {
                Drawable[] a11 = androidx.core.widget.w.a(this.f7911h);
                androidx.core.widget.w.i(this.f7911h, null, a11[1], a11[2], a11[3]);
                this.f7910g0 = null;
                z9 = true;
            }
            z9 = false;
        }
        if (e0()) {
            int measuredWidth2 = this.f7909g.z().getMeasuredWidth() - this.f7911h.getPaddingRight();
            CheckableImageButton k10 = this.f7909g.k();
            if (k10 != null) {
                measuredWidth2 = measuredWidth2 + k10.getMeasuredWidth() + androidx.core.view.l.b((ViewGroup.MarginLayoutParams) k10.getLayoutParams());
            }
            Drawable[] a12 = androidx.core.widget.w.a(this.f7911h);
            Drawable drawable7 = this.f7916j0;
            if (drawable7 == null || this.f7918k0 == measuredWidth2) {
                if (drawable7 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f7916j0 = colorDrawable2;
                    this.f7918k0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable8 = a12[2];
                drawable = this.f7916j0;
                if (drawable8 != drawable) {
                    this.f7920l0 = drawable8;
                    editText = this.f7911h;
                    drawable2 = a12[0];
                    drawable3 = a12[1];
                    drawable4 = a12[3];
                } else {
                    z10 = z9;
                }
            } else {
                this.f7918k0 = measuredWidth2;
                drawable7.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f7911h;
                drawable2 = a12[0];
                drawable3 = a12[1];
                drawable = this.f7916j0;
                drawable4 = a12[3];
            }
            androidx.core.widget.w.i(editText, drawable2, drawable3, drawable, drawable4);
        } else if (this.f7916j0 == null) {
            return z9;
        } else {
            Drawable[] a13 = androidx.core.widget.w.a(this.f7911h);
            if (a13[2] == this.f7916j0) {
                androidx.core.widget.w.i(this.f7911h, a13[0], a13[1], this.f7920l0, a13[3]);
            } else {
                z10 = z9;
            }
            this.f7916j0 = null;
        }
        return z10;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f7946y0.H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f7909g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.E0 = false;
        boolean s02 = s0();
        boolean o02 = o0();
        if (s02 || o02) {
            this.f7911h.post(new Runnable() { // from class: com.google.android.material.textfield.e0
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputLayout.this.U();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        EditText editText = this.f7911h;
        if (editText != null) {
            Rect rect = this.f7903c0;
            com.google.android.material.internal.c.a(this, editText, rect);
            i0(rect);
            if (this.G) {
                this.f7946y0.a0(this.f7911h.getTextSize());
                int gravity = this.f7911h.getGravity();
                this.f7946y0.S((gravity & (-113)) | 48);
                this.f7946y0.Z(gravity);
                this.f7946y0.O(r(rect));
                this.f7946y0.W(u(rect));
                this.f7946y0.J();
                if (!B() || this.f7944x0) {
                    return;
                }
                W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.E0) {
            this.f7909g.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.E0 = true;
        }
        w0();
        this.f7909g.x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.f7953g);
        if (hVar.f7954h) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z9 = i10 == 1;
        if (z9 != this.Q) {
            float a10 = this.P.r().a(this.f7906e0);
            float a11 = this.P.t().a(this.f7906e0);
            r4.k m10 = r4.k.a().z(this.P.s()).D(this.P.q()).r(this.P.k()).v(this.P.i()).A(a11).E(a10).s(this.P.l().a(this.f7906e0)).w(this.P.j().a(this.f7906e0)).m();
            this.Q = z9;
            setShapeAppearanceModel(m10);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (d0()) {
            hVar.f7953g = getError();
        }
        hVar.f7954h = this.f7909g.E();
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f7911h;
        if (editText == null || this.S != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (m1.a(background)) {
            background = background.mutate();
        }
        if (d0()) {
            currentTextColor = getErrorCurrentTextColors();
        } else if (!this.f7929q || (textView = this.f7933s) == null) {
            androidx.core.graphics.drawable.a.c(background);
            this.f7911h.refreshDrawableState();
            return;
        } else {
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(androidx.appcompat.widget.k.e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r0() {
        EditText editText = this.f7911h;
        if (editText == null || this.J == null) {
            return;
        }
        if ((this.M || editText.getBackground() == null) && this.S != 0) {
            q0();
            this.M = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f7902b0 != i10) {
            this.f7902b0 = i10;
            this.f7934s0 = i10;
            this.f7938u0 = i10;
            this.f7940v0 = i10;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.a.b(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f7934s0 = defaultColor;
        this.f7902b0 = defaultColor;
        this.f7936t0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f7938u0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f7940v0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.S) {
            return;
        }
        this.S = i10;
        if (this.f7911h != null) {
            V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.T = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.P = this.P.v().y(i10, this.P.r()).C(i10, this.P.t()).q(i10, this.P.j()).u(i10, this.P.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f7930q0 != i10) {
            this.f7930q0 = i10;
            A0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f7930q0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            A0();
        }
        this.f7926o0 = colorStateList.getDefaultColor();
        this.f7942w0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f7928p0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f7930q0 = defaultColor;
        A0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f7932r0 != colorStateList) {
            this.f7932r0 = colorStateList;
            A0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.V = i10;
        A0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.W = i10;
        A0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z9) {
        if (this.f7925o != z9) {
            if (z9) {
                d1 d1Var = new d1(getContext());
                this.f7933s = d1Var;
                d1Var.setId(x3.f.textinput_counter);
                Typeface typeface = this.f7908f0;
                if (typeface != null) {
                    this.f7933s.setTypeface(typeface);
                }
                this.f7933s.setMaxLines(1);
                this.f7923n.e(this.f7933s, 2);
                androidx.core.view.l.d((ViewGroup.MarginLayoutParams) this.f7933s.getLayoutParams(), getResources().getDimensionPixelOffset(x3.d.mtrl_textinput_counter_margin_start));
                m0();
                j0();
            } else {
                this.f7923n.C(this.f7933s, 2);
                this.f7933s = null;
            }
            this.f7925o = z9;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f7927p != i10) {
            if (i10 <= 0) {
                i10 = -1;
            }
            this.f7927p = i10;
            if (this.f7925o) {
                j0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f7935t != i10) {
            this.f7935t = i10;
            m0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            m0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f7937u != i10) {
            this.f7937u = i10;
            m0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            m0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            n0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            if (Q()) {
                n0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f7922m0 = colorStateList;
        this.f7924n0 = colorStateList;
        if (this.f7911h != null) {
            u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        Y(this, z9);
        super.setEnabled(z9);
    }

    public void setEndIconActivated(boolean z9) {
        this.f7909g.N(z9);
    }

    public void setEndIconCheckable(boolean z9) {
        this.f7909g.O(z9);
    }

    public void setEndIconContentDescription(int i10) {
        this.f7909g.P(i10);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f7909g.Q(charSequence);
    }

    public void setEndIconDrawable(int i10) {
        this.f7909g.R(i10);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f7909g.S(drawable);
    }

    public void setEndIconMinSize(int i10) {
        this.f7909g.T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f7909g.U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f7909g.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f7909g.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f7909g.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f7909g.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f7909g.Z(mode);
    }

    public void setEndIconVisible(boolean z9) {
        this.f7909g.a0(z9);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f7923n.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f7923n.w();
        } else {
            this.f7923n.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f7923n.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f7923n.F(charSequence);
    }

    public void setErrorEnabled(boolean z9) {
        this.f7923n.G(z9);
    }

    public void setErrorIconDrawable(int i10) {
        this.f7909g.b0(i10);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f7909g.c0(drawable);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f7909g.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f7909g.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f7909g.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f7909g.g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f7923n.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f7923n.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z9) {
        if (this.f7948z0 != z9) {
            this.f7948z0 = z9;
            u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!O()) {
            setHelperTextEnabled(true);
        }
        this.f7923n.R(charSequence);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f7923n.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z9) {
        this.f7923n.K(z9);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f7923n.J(i10);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.G) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(RecognitionOptions.PDF417);
        }
    }

    public void setHintAnimationEnabled(boolean z9) {
        this.A0 = z9;
    }

    public void setHintEnabled(boolean z9) {
        if (z9 != this.G) {
            this.G = z9;
            if (z9) {
                CharSequence hint = this.f7911h.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.H)) {
                        setHint(hint);
                    }
                    this.f7911h.setHint((CharSequence) null);
                }
                this.I = true;
            } else {
                this.I = false;
                if (!TextUtils.isEmpty(this.H) && TextUtils.isEmpty(this.f7911h.getHint())) {
                    this.f7911h.setHint(this.H);
                }
                setHintInternal(null);
            }
            if (this.f7911h != null) {
                t0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f7946y0.P(i10);
        this.f7924n0 = this.f7946y0.p();
        if (this.f7911h != null) {
            u0(false);
            t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f7924n0 != colorStateList) {
            if (this.f7922m0 == null) {
                this.f7946y0.R(colorStateList);
            }
            this.f7924n0 = colorStateList;
            if (this.f7911h != null) {
                u0(false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.f7931r = eVar;
    }

    public void setMaxEms(int i10) {
        this.f7917k = i10;
        EditText editText = this.f7911h;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f7921m = i10;
        EditText editText = this.f7911h;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f7915j = i10;
        EditText editText = this.f7911h;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f7919l = i10;
        EditText editText = this.f7911h;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f7909g.i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f7909g.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f7909g.k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f7909g.l0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z9) {
        this.f7909g.m0(z9);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f7909g.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f7909g.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f7943x == null) {
            d1 d1Var = new d1(getContext());
            this.f7943x = d1Var;
            d1Var.setId(x3.f.textinput_placeholder);
            v0.B0(this.f7943x, 2);
            z1.d A = A();
            this.A = A;
            A.f0(67L);
            this.B = A();
            setPlaceholderTextAppearance(this.f7947z);
            setPlaceholderTextColor(this.f7945y);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f7941w) {
                setPlaceholderTextEnabled(true);
            }
            this.f7939v = charSequence;
        }
        x0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f7947z = i10;
        TextView textView = this.f7943x;
        if (textView != null) {
            androidx.core.widget.w.n(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f7945y != colorStateList) {
            this.f7945y = colorStateList;
            TextView textView = this.f7943x;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f7907f.n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f7907f.o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f7907f.p(colorStateList);
    }

    public void setShapeAppearanceModel(r4.k kVar) {
        r4.g gVar = this.J;
        if (gVar == null || gVar.C() == kVar) {
            return;
        }
        this.P = kVar;
        m();
    }

    public void setStartIconCheckable(boolean z9) {
        this.f7907f.q(z9);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f7907f.r(charSequence);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f7907f.s(drawable);
    }

    public void setStartIconMinSize(int i10) {
        this.f7907f.t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f7907f.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f7907f.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f7907f.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f7907f.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f7907f.y(mode);
    }

    public void setStartIconVisible(boolean z9) {
        this.f7907f.z(z9);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f7909g.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f7909g.q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f7909g.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f7911h;
        if (editText != null) {
            v0.r0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f7908f0) {
            this.f7908f0 = typeface;
            this.f7946y0.i0(typeface);
            this.f7923n.N(typeface);
            TextView textView = this.f7933s;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u0(boolean z9) {
        v0(z9, false);
    }
}
