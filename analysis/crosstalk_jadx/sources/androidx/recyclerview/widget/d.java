package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.v0;
import androidx.recyclerview.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d extends RecyclerView.n implements RecyclerView.s {
    private static final int[] D = {16842919};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.t C;

    /* renamed from: a  reason: collision with root package name */
    private final int f5061a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5062b;

    /* renamed from: c  reason: collision with root package name */
    final StateListDrawable f5063c;

    /* renamed from: d  reason: collision with root package name */
    final Drawable f5064d;

    /* renamed from: e  reason: collision with root package name */
    private final int f5065e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5066f;

    /* renamed from: g  reason: collision with root package name */
    private final StateListDrawable f5067g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f5068h;

    /* renamed from: i  reason: collision with root package name */
    private final int f5069i;

    /* renamed from: j  reason: collision with root package name */
    private final int f5070j;

    /* renamed from: k  reason: collision with root package name */
    int f5071k;

    /* renamed from: l  reason: collision with root package name */
    int f5072l;

    /* renamed from: m  reason: collision with root package name */
    float f5073m;

    /* renamed from: n  reason: collision with root package name */
    int f5074n;

    /* renamed from: o  reason: collision with root package name */
    int f5075o;

    /* renamed from: p  reason: collision with root package name */
    float f5076p;

    /* renamed from: s  reason: collision with root package name */
    private RecyclerView f5079s;

    /* renamed from: z  reason: collision with root package name */
    final ValueAnimator f5086z;

    /* renamed from: q  reason: collision with root package name */
    private int f5077q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f5078r = 0;

    /* renamed from: t  reason: collision with root package name */
    private boolean f5080t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f5081u = false;

    /* renamed from: v  reason: collision with root package name */
    private int f5082v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f5083w = 0;

    /* renamed from: x  reason: collision with root package name */
    private final int[] f5084x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    private final int[] f5085y = new int[2];

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    /* loaded from: classes.dex */
    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* loaded from: classes.dex */
    private class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f5089a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5089a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5089a) {
                this.f5089a = false;
            } else if (((Float) d.this.f5086z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.A = 2;
                dVar2.v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class C0066d implements ValueAnimator.AnimatorUpdateListener {
        C0066d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f5063c.setAlpha(floatValue);
            d.this.f5064d.setAlpha(floatValue);
            d.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5086z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f5063c = stateListDrawable;
        this.f5064d = drawable;
        this.f5067g = stateListDrawable2;
        this.f5068h = drawable2;
        this.f5065e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f5066f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f5069i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f5070j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f5061a = i11;
        this.f5062b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new C0066d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] p10 = p();
        float max = Math.max(p10[0], Math.min(p10[1], f10));
        if (Math.abs(this.f5072l - max) < 2.0f) {
            return;
        }
        int x9 = x(this.f5073m, max, p10, this.f5079s.computeVerticalScrollRange(), this.f5079s.computeVerticalScrollOffset(), this.f5078r);
        if (x9 != 0) {
            this.f5079s.scrollBy(0, x9);
        }
        this.f5073m = max;
    }

    private void k() {
        this.f5079s.removeCallbacks(this.B);
    }

    private void l() {
        this.f5079s.V0(this);
        this.f5079s.W0(this);
        this.f5079s.X0(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f5078r;
        int i11 = this.f5069i;
        int i12 = i10 - i11;
        int i13 = this.f5075o;
        int i14 = this.f5074n;
        int i15 = i13 - (i14 / 2);
        this.f5067g.setBounds(0, 0, i14, i11);
        this.f5068h.setBounds(0, 0, this.f5077q, this.f5070j);
        canvas.translate(0.0f, i12);
        this.f5068h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f5067g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f5077q;
        int i11 = this.f5065e;
        int i12 = i10 - i11;
        int i13 = this.f5072l;
        int i14 = this.f5071k;
        int i15 = i13 - (i14 / 2);
        this.f5063c.setBounds(0, 0, i11, i14);
        this.f5064d.setBounds(0, 0, this.f5066f, this.f5078r);
        if (s()) {
            this.f5064d.draw(canvas);
            canvas.translate(this.f5065e, i15);
            canvas.scale(-1.0f, 1.0f);
            this.f5063c.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            i12 = this.f5065e;
        } else {
            canvas.translate(i12, 0.0f);
            this.f5064d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f5063c.draw(canvas);
        }
        canvas.translate(-i12, -i15);
    }

    private int[] o() {
        int[] iArr = this.f5085y;
        int i10 = this.f5062b;
        iArr[0] = i10;
        iArr[1] = this.f5077q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f5084x;
        int i10 = this.f5062b;
        iArr[0] = i10;
        iArr[1] = this.f5078r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] o10 = o();
        float max = Math.max(o10[0], Math.min(o10[1], f10));
        if (Math.abs(this.f5075o - max) < 2.0f) {
            return;
        }
        int x9 = x(this.f5076p, max, o10, this.f5079s.computeHorizontalScrollRange(), this.f5079s.computeHorizontalScrollOffset(), this.f5077q);
        if (x9 != 0) {
            this.f5079s.scrollBy(x9, 0);
        }
        this.f5076p = max;
    }

    private boolean s() {
        return v0.D(this.f5079s) == 1;
    }

    private void w(int i10) {
        k();
        this.f5079s.postDelayed(this.B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f5079s.h(this);
        this.f5079s.j(this);
        this.f5079s.k(this.C);
    }

    public void A() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            }
            this.f5086z.cancel();
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f5086z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f5086z.setDuration(500L);
        this.f5086z.setStartDelay(0L);
        this.f5086z.start();
    }

    void B(int i10, int i11) {
        int computeVerticalScrollRange = this.f5079s.computeVerticalScrollRange();
        int i12 = this.f5078r;
        this.f5080t = computeVerticalScrollRange - i12 > 0 && i12 >= this.f5061a;
        int computeHorizontalScrollRange = this.f5079s.computeHorizontalScrollRange();
        int i13 = this.f5077q;
        boolean z9 = computeHorizontalScrollRange - i13 > 0 && i13 >= this.f5061a;
        this.f5081u = z9;
        boolean z10 = this.f5080t;
        if (!z10 && !z9) {
            if (this.f5082v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z10) {
            float f10 = i12;
            this.f5072l = (int) ((f10 * (i11 + (f10 / 2.0f))) / computeVerticalScrollRange);
            this.f5071k = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
        }
        if (this.f5081u) {
            float f11 = i13;
            this.f5075o = (int) ((f11 * (i10 + (f11 / 2.0f))) / computeHorizontalScrollRange);
            this.f5074n = Math.min(i13, (i13 * i13) / computeHorizontalScrollRange);
        }
        int i14 = this.f5082v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f5082v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean u9 = u(motionEvent.getX(), motionEvent.getY());
            boolean t9 = t(motionEvent.getX(), motionEvent.getY());
            if (u9 || t9) {
                if (t9) {
                    this.f5083w = 1;
                    this.f5076p = (int) motionEvent.getX();
                } else if (u9) {
                    this.f5083w = 2;
                    this.f5073m = (int) motionEvent.getY();
                }
                y(2);
            }
        } else if (motionEvent.getAction() == 1 && this.f5082v == 2) {
            this.f5073m = 0.0f;
            this.f5076p = 0.0f;
            y(1);
            this.f5083w = 0;
        } else if (motionEvent.getAction() == 2 && this.f5082v == 2) {
            A();
            if (this.f5083w == 1) {
                r(motionEvent.getX());
            }
            if (this.f5083w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f5082v;
        if (i10 == 1) {
            boolean u9 = u(motionEvent.getX(), motionEvent.getY());
            boolean t9 = t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!u9 && !t9) {
                return false;
            }
            if (t9) {
                this.f5083w = 1;
                this.f5076p = (int) motionEvent.getX();
            } else if (u9) {
                this.f5083w = 2;
                this.f5073m = (int) motionEvent.getY();
            }
            y(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void c(boolean z9) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f5077q != this.f5079s.getWidth() || this.f5078r != this.f5079s.getHeight()) {
            this.f5077q = this.f5079s.getWidth();
            this.f5078r = this.f5079s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f5080t) {
                n(canvas);
            }
            if (this.f5081u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5079s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f5079s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f5086z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f5086z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f5086z.setDuration(i10);
        this.f5086z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 >= this.f5078r - this.f5069i) {
            int i10 = this.f5075o;
            int i11 = this.f5074n;
            if (f10 >= i10 - (i11 / 2) && f10 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean u(float f10, float f11) {
        if (!s() ? f10 >= this.f5077q - this.f5065e : f10 <= this.f5065e / 2) {
            int i10 = this.f5072l;
            int i11 = this.f5071k;
            if (f11 >= i10 - (i11 / 2) && f11 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    void v() {
        this.f5079s.invalidate();
    }

    void y(int i10) {
        int i11;
        if (i10 == 2 && this.f5082v != 2) {
            this.f5063c.setState(D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f5082v != 2 || i10 == 2) {
            i11 = i10 == 1 ? 1500 : 1500;
            this.f5082v = i10;
        }
        this.f5063c.setState(E);
        i11 = 1200;
        w(i11);
        this.f5082v = i10;
    }
}
