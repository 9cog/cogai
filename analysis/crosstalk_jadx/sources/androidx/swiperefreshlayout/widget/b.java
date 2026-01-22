package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import w0.h;
/* loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* renamed from: k  reason: collision with root package name */
    private static final Interpolator f5181k = new LinearInterpolator();

    /* renamed from: l  reason: collision with root package name */
    private static final Interpolator f5182l = new n1.b();

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f5183m = {-16777216};

    /* renamed from: e  reason: collision with root package name */
    private final c f5184e;

    /* renamed from: f  reason: collision with root package name */
    private float f5185f;

    /* renamed from: g  reason: collision with root package name */
    private Resources f5186g;

    /* renamed from: h  reason: collision with root package name */
    private Animator f5187h;

    /* renamed from: i  reason: collision with root package name */
    float f5188i;

    /* renamed from: j  reason: collision with root package name */
    boolean f5189j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f5190a;

        a(c cVar) {
            this.f5190a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(floatValue, this.f5190a);
            b.this.b(floatValue, this.f5190a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0069b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f5192a;

        C0069b(c cVar) {
            this.f5192a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f5192a, true);
            this.f5192a.A();
            this.f5192a.l();
            b bVar = b.this;
            if (!bVar.f5189j) {
                bVar.f5188i += 1.0f;
                return;
            }
            bVar.f5189j = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f5192a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f5188i = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final RectF f5194a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f5195b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f5196c;

        /* renamed from: d  reason: collision with root package name */
        final Paint f5197d;

        /* renamed from: e  reason: collision with root package name */
        float f5198e;

        /* renamed from: f  reason: collision with root package name */
        float f5199f;

        /* renamed from: g  reason: collision with root package name */
        float f5200g;

        /* renamed from: h  reason: collision with root package name */
        float f5201h;

        /* renamed from: i  reason: collision with root package name */
        int[] f5202i;

        /* renamed from: j  reason: collision with root package name */
        int f5203j;

        /* renamed from: k  reason: collision with root package name */
        float f5204k;

        /* renamed from: l  reason: collision with root package name */
        float f5205l;

        /* renamed from: m  reason: collision with root package name */
        float f5206m;

        /* renamed from: n  reason: collision with root package name */
        boolean f5207n;

        /* renamed from: o  reason: collision with root package name */
        Path f5208o;

        /* renamed from: p  reason: collision with root package name */
        float f5209p;

        /* renamed from: q  reason: collision with root package name */
        float f5210q;

        /* renamed from: r  reason: collision with root package name */
        int f5211r;

        /* renamed from: s  reason: collision with root package name */
        int f5212s;

        /* renamed from: t  reason: collision with root package name */
        int f5213t;

        /* renamed from: u  reason: collision with root package name */
        int f5214u;

        c() {
            Paint paint = new Paint();
            this.f5195b = paint;
            Paint paint2 = new Paint();
            this.f5196c = paint2;
            Paint paint3 = new Paint();
            this.f5197d = paint3;
            this.f5198e = 0.0f;
            this.f5199f = 0.0f;
            this.f5200g = 0.0f;
            this.f5201h = 5.0f;
            this.f5209p = 1.0f;
            this.f5213t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f5204k = this.f5198e;
            this.f5205l = this.f5199f;
            this.f5206m = this.f5200g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f5194a;
            float f10 = this.f5210q;
            float f11 = (this.f5201h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                f11 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f5211r * this.f5209p) / 2.0f, this.f5201h / 2.0f);
            }
            rectF.set(rect.centerX() - f11, rect.centerY() - f11, rect.centerX() + f11, rect.centerY() + f11);
            float f12 = this.f5198e;
            float f13 = this.f5200g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f5199f + f13) * 360.0f) - f14;
            this.f5195b.setColor(this.f5214u);
            this.f5195b.setAlpha(this.f5213t);
            float f16 = this.f5201h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f5197d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f5195b);
            b(canvas, f14, f15, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f5207n) {
                Path path = this.f5208o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f5208o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f5208o.moveTo(0.0f, 0.0f);
                this.f5208o.lineTo(this.f5211r * this.f5209p, 0.0f);
                Path path3 = this.f5208o;
                float f12 = this.f5209p;
                path3.lineTo((this.f5211r * f12) / 2.0f, this.f5212s * f12);
                this.f5208o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f5211r * this.f5209p) / 2.0f), rectF.centerY() + (this.f5201h / 2.0f));
                this.f5208o.close();
                this.f5196c.setColor(this.f5214u);
                this.f5196c.setAlpha(this.f5213t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f5208o, this.f5196c);
                canvas.restore();
            }
        }

        int c() {
            return this.f5213t;
        }

        float d() {
            return this.f5199f;
        }

        int e() {
            return this.f5202i[f()];
        }

        int f() {
            return (this.f5203j + 1) % this.f5202i.length;
        }

        float g() {
            return this.f5198e;
        }

        int h() {
            return this.f5202i[this.f5203j];
        }

        float i() {
            return this.f5205l;
        }

        float j() {
            return this.f5206m;
        }

        float k() {
            return this.f5204k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f5204k = 0.0f;
            this.f5205l = 0.0f;
            this.f5206m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f5213t = i10;
        }

        void o(float f10, float f11) {
            this.f5211r = (int) f10;
            this.f5212s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f5209p) {
                this.f5209p = f10;
            }
        }

        void q(float f10) {
            this.f5210q = f10;
        }

        void r(int i10) {
            this.f5214u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f5195b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f5203j = i10;
            this.f5214u = this.f5202i[i10];
        }

        void u(int[] iArr) {
            this.f5202i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f5199f = f10;
        }

        void w(float f10) {
            this.f5200g = f10;
        }

        void x(boolean z9) {
            if (this.f5207n != z9) {
                this.f5207n = z9;
            }
        }

        void y(float f10) {
            this.f5198e = f10;
        }

        void z(float f10) {
            this.f5201h = f10;
            this.f5195b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f5186g = ((Context) h.k(context)).getResources();
        c cVar = new c();
        this.f5184e = cVar;
        cVar.u(f5183m);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((((float) (Math.floor(cVar.j() / 0.8f) + 1.0d)) - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    private void h(float f10) {
        this.f5185f = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f5184e;
        float f14 = this.f5186g.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f5184e;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f5181k);
        ofFloat.addListener(new C0069b(cVar));
        this.f5187h = ofFloat;
    }

    void b(float f10, c cVar, boolean z9) {
        float interpolation;
        float f11;
        if (this.f5189j) {
            a(f10, cVar);
        } else if (f10 != 1.0f || z9) {
            float j10 = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                f11 = (f5182l.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float k10 = cVar.k() + 0.79f;
                interpolation = k10 - (((1.0f - f5182l.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f11 = k10;
            }
            cVar.y(interpolation);
            cVar.v(f11);
            cVar.w(j10 + (0.20999998f * f10));
            h((f10 + this.f5188i) * 216.0f);
        }
    }

    public void d(boolean z9) {
        this.f5184e.x(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f5185f, bounds.exactCenterX(), bounds.exactCenterY());
        this.f5184e.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f5184e.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f5184e.u(iArr);
        this.f5184e.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f5184e.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5184e.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f5187h.isRunning();
    }

    public void j(float f10, float f11) {
        this.f5184e.y(f10);
        this.f5184e.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f5184e.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (i10 == 0) {
            f10 = 11.0f;
            f11 = 3.0f;
            f12 = 12.0f;
            f13 = 6.0f;
        } else {
            f10 = 7.5f;
            f11 = 2.5f;
            f12 = 10.0f;
            f13 = 5.0f;
        }
        i(f10, f11, f12, f13);
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        cVar.r(f10 > 0.75f ? c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()) : cVar.h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f5184e.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5184e.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j10;
        this.f5187h.cancel();
        this.f5184e.A();
        if (this.f5184e.d() != this.f5184e.g()) {
            this.f5189j = true;
            animator = this.f5187h;
            j10 = 666;
        } else {
            this.f5184e.t(0);
            this.f5184e.m();
            animator = this.f5187h;
            j10 = 1332;
        }
        animator.setDuration(j10);
        this.f5187h.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f5187h.cancel();
        h(0.0f);
        this.f5184e.x(false);
        this.f5184e.t(0);
        this.f5184e.m();
        invalidateSelf();
    }
}
