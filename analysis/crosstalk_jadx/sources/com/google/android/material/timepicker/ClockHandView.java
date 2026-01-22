package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.v0;
import com.google.android.material.internal.s;
import java.util.ArrayList;
import java.util.List;
import x3.j;
import x3.k;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: e  reason: collision with root package name */
    private final int f8095e;

    /* renamed from: f  reason: collision with root package name */
    private final TimeInterpolator f8096f;

    /* renamed from: g  reason: collision with root package name */
    private final ValueAnimator f8097g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8098h;

    /* renamed from: i  reason: collision with root package name */
    private float f8099i;

    /* renamed from: j  reason: collision with root package name */
    private float f8100j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8101k;

    /* renamed from: l  reason: collision with root package name */
    private final int f8102l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f8103m;

    /* renamed from: n  reason: collision with root package name */
    private final List<c> f8104n;

    /* renamed from: o  reason: collision with root package name */
    private final int f8105o;

    /* renamed from: p  reason: collision with root package name */
    private final float f8106p;

    /* renamed from: q  reason: collision with root package name */
    private final Paint f8107q;

    /* renamed from: r  reason: collision with root package name */
    private final RectF f8108r;

    /* renamed from: s  reason: collision with root package name */
    private final int f8109s;

    /* renamed from: t  reason: collision with root package name */
    private float f8110t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f8111u;

    /* renamed from: v  reason: collision with root package name */
    private b f8112v;

    /* renamed from: w  reason: collision with root package name */
    private double f8113w;

    /* renamed from: x  reason: collision with root package name */
    private int f8114x;

    /* renamed from: y  reason: collision with root package name */
    private int f8115y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(float f10, boolean z9);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(float f10, boolean z9);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.materialClockStyle);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8097g = new ValueAnimator();
        this.f8104n = new ArrayList();
        Paint paint = new Paint();
        this.f8107q = paint;
        this.f8108r = new RectF();
        this.f8115y = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.Z0, i10, j.Widget_MaterialComponents_TimePicker_Clock);
        this.f8095e = m4.e.f(context, x3.b.motionDurationLong2, 200);
        this.f8096f = m4.e.g(context, x3.b.motionEasingEmphasizedInterpolator, y3.a.f16475b);
        this.f8114x = obtainStyledAttributes.getDimensionPixelSize(k.f16134b1, 0);
        this.f8105o = obtainStyledAttributes.getDimensionPixelSize(k.f16142c1, 0);
        Resources resources = getResources();
        this.f8109s = resources.getDimensionPixelSize(x3.d.material_clock_hand_stroke_width);
        this.f8106p = resources.getDimensionPixelSize(x3.d.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(k.f16126a1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        n(0.0f);
        this.f8102l = ViewConfiguration.get(context).getScaledTouchSlop();
        v0.B0(this, 2);
        obtainStyledAttributes.recycle();
    }

    private void c(float f10, float f11) {
        this.f8115y = l4.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) h(2)) + s.c(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int h10;
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f10 = width;
        float h11 = h(this.f8115y);
        float f11 = height;
        this.f8107q.setStrokeWidth(0.0f);
        canvas.drawCircle((((float) Math.cos(this.f8113w)) * h11) + f10, (h11 * ((float) Math.sin(this.f8113w))) + f11, this.f8105o, this.f8107q);
        double sin = Math.sin(this.f8113w);
        double cos = Math.cos(this.f8113w);
        this.f8107q.setStrokeWidth(this.f8109s);
        canvas.drawLine(f10, f11, width + ((int) (cos * r7)), height + ((int) (r7 * sin)), this.f8107q);
        canvas.drawCircle(f10, f11, this.f8106p, this.f8107q);
    }

    private int f(float f10, float f11) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    private int h(int i10) {
        return i10 == 2 ? Math.round(this.f8114x * 0.66f) : this.f8114x;
    }

    private Pair<Float, Float> j(float f10) {
        float g10 = g();
        if (Math.abs(g10 - f10) > 180.0f) {
            if (g10 > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (g10 < 180.0f && f10 > 180.0f) {
                g10 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(g10), Float.valueOf(f10));
    }

    private boolean k(float f10, float f11, boolean z9, boolean z10, boolean z11) {
        float f12 = f(f10, f11);
        boolean z12 = false;
        boolean z13 = g() != f12;
        if (z10 && z13) {
            return true;
        }
        if (z13 || z9) {
            if (z11 && this.f8098h) {
                z12 = true;
            }
            o(f12, z12);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(ValueAnimator valueAnimator) {
        p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void p(float f10, boolean z9) {
        float f11 = f10 % 360.0f;
        this.f8110t = f11;
        this.f8113w = Math.toRadians(f11 - 90.0f);
        float h10 = h(this.f8115y);
        float width = (getWidth() / 2) + (((float) Math.cos(this.f8113w)) * h10);
        float height = (getHeight() / 2) + (h10 * ((float) Math.sin(this.f8113w)));
        RectF rectF = this.f8108r;
        int i10 = this.f8105o;
        rectF.set(width - i10, height - i10, width + i10, height + i10);
        for (c cVar : this.f8104n) {
            cVar.a(f11, z9);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f8104n.add(cVar);
    }

    public RectF e() {
        return this.f8108r;
    }

    public float g() {
        return this.f8110t;
    }

    public int i() {
        return this.f8105o;
    }

    public void m(int i10) {
        this.f8114x = i10;
        invalidate();
    }

    public void n(float f10) {
        o(f10, false);
    }

    public void o(float f10, boolean z9) {
        ValueAnimator valueAnimator = this.f8097g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z9) {
            p(f10, false);
            return;
        }
        Pair<Float, Float> j10 = j(f10);
        this.f8097g.setFloatValues(((Float) j10.first).floatValue(), ((Float) j10.second).floatValue());
        this.f8097g.setDuration(this.f8095e);
        this.f8097g.setInterpolator(this.f8096f);
        this.f8097g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.this.l(valueAnimator2);
            }
        });
        this.f8097g.addListener(new a());
        this.f8097g.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        if (this.f8097g.isRunning()) {
            return;
        }
        n(g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean z10;
        boolean z11;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x9 = motionEvent.getX();
        float y9 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i10 = (int) (x9 - this.f8099i);
                int i11 = (int) (y9 - this.f8100j);
                this.f8101k = (i10 * i10) + (i11 * i11) > this.f8102l;
                boolean z12 = this.f8111u;
                z9 = actionMasked == 1;
                if (this.f8103m) {
                    c(x9, y9);
                }
                z10 = z12;
            } else {
                z9 = false;
                z10 = false;
            }
            z11 = false;
        } else {
            this.f8099i = x9;
            this.f8100j = y9;
            this.f8101k = true;
            this.f8111u = false;
            z9 = false;
            z10 = false;
            z11 = true;
        }
        boolean k10 = k(x9, y9, z10, z11, z9) | this.f8111u;
        this.f8111u = k10;
        if (k10 && z9 && (bVar = this.f8112v) != null) {
            bVar.a(f(x9, y9), this.f8101k);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(boolean z9) {
        if (this.f8103m && !z9) {
            this.f8115y = 1;
        }
        this.f8103m = z9;
        invalidate();
    }
}
