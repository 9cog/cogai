package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.v0;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import x0.n;
import x3.h;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
class ClockFaceView extends e implements ClockHandView.c {
    private final ClockHandView E;
    private final Rect F;
    private final RectF G;
    private final Rect H;
    private final SparseArray<TextView> I;
    private final androidx.core.view.a J;
    private final int[] K;
    private final float[] L;
    private final int M;
    private final int N;
    private final int O;
    private final int P;
    private String[] Q;
    private float R;
    private final ColorStateList S;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (ClockFaceView.this.isShown()) {
                ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                ClockFaceView.this.x(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.E.i()) - ClockFaceView.this.M);
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, n nVar) {
            super.g(view, nVar);
            int intValue = ((Integer) view.getTag(x3.f.material_value_index)).intValue();
            if (intValue > 0) {
                nVar.G0((View) ClockFaceView.this.I.get(intValue - 1));
            }
            nVar.m0(n.f.a(0, 1, intValue, 1, false, view.isSelected()));
            nVar.k0(true);
            nVar.b(n.a.f16079i);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 == 16) {
                long uptimeMillis = SystemClock.uptimeMillis();
                view.getHitRect(ClockFaceView.this.F);
                float centerX = ClockFaceView.this.F.centerX();
                float centerY = ClockFaceView.this.F.centerY();
                ClockFaceView.this.E.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
                ClockFaceView.this.E.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
                return true;
            }
            return super.j(view, i10, bundle);
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.F = new Rect();
        this.G = new RectF();
        this.H = new Rect();
        this.I = new SparseArray<>();
        this.L = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.W0, i10, j.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList a10 = o4.c.a(context, obtainStyledAttributes, k.Y0);
        this.S = a10;
        LayoutInflater.from(context).inflate(h.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(x3.f.material_clock_hand);
        this.E = clockHandView;
        this.M = resources.getDimensionPixelSize(x3.d.material_clock_hand_padding);
        int colorForState = a10.getColorForState(new int[]{16842913}, a10.getDefaultColor());
        this.K = new int[]{colorForState, colorForState, a10.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = i.a.a(context, x3.c.material_timepicker_clockface).getDefaultColor();
        ColorStateList a11 = o4.c.a(context, obtainStyledAttributes, k.X0);
        setBackgroundColor(a11 != null ? a11.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.J = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        J(strArr, 0);
        this.N = resources.getDimensionPixelSize(x3.d.material_time_picker_minimum_screen_height);
        this.O = resources.getDimensionPixelSize(x3.d.material_time_picker_minimum_screen_width);
        this.P = resources.getDimensionPixelSize(x3.d.material_clock_size);
    }

    private void F() {
        RectF e10 = this.E.e();
        TextView H = H(e10);
        for (int i10 = 0; i10 < this.I.size(); i10++) {
            TextView textView = this.I.get(i10);
            if (textView != null) {
                textView.setSelected(textView == H);
                textView.getPaint().setShader(G(e10, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient G(RectF rectF, TextView textView) {
        textView.getHitRect(this.F);
        this.G.set(this.F);
        textView.getLineBounds(0, this.H);
        RectF rectF2 = this.G;
        Rect rect = this.H;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.G)) {
            return new RadialGradient(rectF.centerX() - this.G.left, rectF.centerY() - this.G.top, rectF.width() * 0.5f, this.K, this.L, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView H(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.I.size(); i10++) {
            TextView textView2 = this.I.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.F);
                this.G.set(this.F);
                this.G.union(rectF);
                float width = this.G.width() * this.G.height();
                if (width < f10) {
                    textView = textView2;
                    f10 = width;
                }
            }
        }
        return textView;
    }

    private static float I(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void K(int i10) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.I.size();
        boolean z9 = false;
        for (int i11 = 0; i11 < Math.max(this.Q.length, size); i11++) {
            TextView textView = this.I.get(i11);
            if (i11 >= this.Q.length) {
                removeView(textView);
                this.I.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(h.material_clockface_textview, (ViewGroup) this, false);
                    this.I.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.Q[i11]);
                textView.setTag(x3.f.material_value_index, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(x3.f.material_clock_level, Integer.valueOf(i12));
                if (i12 > 1) {
                    z9 = true;
                }
                v0.r0(textView, this.J);
                textView.setTextColor(this.S);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.Q[i11]));
                }
            }
        }
        this.E.q(z9);
    }

    public void J(String[] strArr, int i10) {
        this.Q = strArr;
        K(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void a(float f10, boolean z9) {
        if (Math.abs(this.R - f10) > 0.001f) {
            this.R = f10;
            F();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        n.J0(accessibilityNodeInfo).l0(n.e.a(1, this.Q.length, false, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        F();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int I = (int) (this.P / I(this.N / displayMetrics.heightPixels, this.O / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(I, 1073741824);
        setMeasuredDimension(I, I);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.e
    public void x(int i10) {
        if (i10 != w()) {
            super.x(i10);
            this.E.m(w());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.timepicker.e
    public void z() {
        super.z();
        for (int i10 = 0; i10 < this.I.size(); i10++) {
            this.I.get(i10).setVisibility(0);
        }
    }
}
