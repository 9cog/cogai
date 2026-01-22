package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: v  reason: collision with root package name */
    private static final int f3733v = ViewConfiguration.getTapTimeout();

    /* renamed from: g  reason: collision with root package name */
    final View f3736g;

    /* renamed from: h  reason: collision with root package name */
    private Runnable f3737h;

    /* renamed from: k  reason: collision with root package name */
    private int f3740k;

    /* renamed from: l  reason: collision with root package name */
    private int f3741l;

    /* renamed from: p  reason: collision with root package name */
    private boolean f3745p;

    /* renamed from: q  reason: collision with root package name */
    boolean f3746q;

    /* renamed from: r  reason: collision with root package name */
    boolean f3747r;

    /* renamed from: s  reason: collision with root package name */
    boolean f3748s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f3749t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f3750u;

    /* renamed from: e  reason: collision with root package name */
    final C0043a f3734e = new C0043a();

    /* renamed from: f  reason: collision with root package name */
    private final Interpolator f3735f = new AccelerateInterpolator();

    /* renamed from: i  reason: collision with root package name */
    private float[] f3738i = {0.0f, 0.0f};

    /* renamed from: j  reason: collision with root package name */
    private float[] f3739j = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: m  reason: collision with root package name */
    private float[] f3742m = {0.0f, 0.0f};

    /* renamed from: n  reason: collision with root package name */
    private float[] f3743n = {0.0f, 0.0f};

    /* renamed from: o  reason: collision with root package name */
    private float[] f3744o = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0043a {

        /* renamed from: a  reason: collision with root package name */
        private int f3751a;

        /* renamed from: b  reason: collision with root package name */
        private int f3752b;

        /* renamed from: c  reason: collision with root package name */
        private float f3753c;

        /* renamed from: d  reason: collision with root package name */
        private float f3754d;

        /* renamed from: j  reason: collision with root package name */
        private float f3760j;

        /* renamed from: k  reason: collision with root package name */
        private int f3761k;

        /* renamed from: e  reason: collision with root package name */
        private long f3755e = Long.MIN_VALUE;

        /* renamed from: i  reason: collision with root package name */
        private long f3759i = -1;

        /* renamed from: f  reason: collision with root package name */
        private long f3756f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f3757g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f3758h = 0;

        C0043a() {
        }

        private float e(long j10) {
            long j11 = this.f3755e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f3759i;
            if (j12 < 0 || j10 < j12) {
                return a.e(((float) (j10 - j11)) / this.f3751a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f3760j;
            return (1.0f - f10) + (f10 * a.e(((float) (j10 - j12)) / this.f3761k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f3756f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float g10 = g(e(currentAnimationTimeMillis));
            this.f3756f = currentAnimationTimeMillis;
            float f10 = ((float) (currentAnimationTimeMillis - this.f3756f)) * g10;
            this.f3757g = (int) (this.f3753c * f10);
            this.f3758h = (int) (f10 * this.f3754d);
        }

        public int b() {
            return this.f3757g;
        }

        public int c() {
            return this.f3758h;
        }

        public int d() {
            float f10 = this.f3753c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f3754d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f3759i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3759i + ((long) this.f3761k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3761k = a.f((int) (currentAnimationTimeMillis - this.f3755e), 0, this.f3752b);
            this.f3760j = e(currentAnimationTimeMillis);
            this.f3759i = currentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f3752b = i10;
        }

        public void k(int i10) {
            this.f3751a = i10;
        }

        public void l(float f10, float f11) {
            this.f3753c = f10;
            this.f3754d = f11;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3755e = currentAnimationTimeMillis;
            this.f3759i = -1L;
            this.f3756f = currentAnimationTimeMillis;
            this.f3760j = 0.5f;
            this.f3757g = 0;
            this.f3758h = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f3748s) {
                if (aVar.f3746q) {
                    aVar.f3746q = false;
                    aVar.f3734e.m();
                }
                C0043a c0043a = a.this.f3734e;
                if (c0043a.h() || !a.this.u()) {
                    a.this.f3748s = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f3747r) {
                    aVar2.f3747r = false;
                    aVar2.c();
                }
                c0043a.a();
                a.this.j(c0043a.b(), c0043a.c());
                v0.j0(a.this.f3736g, this);
            }
        }
    }

    public a(View view) {
        this.f3736g = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f3733v);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float h10 = h(this.f3738i[i10], f11, this.f3739j[i10], f10);
        int i11 = (h10 > 0.0f ? 1 : (h10 == 0.0f ? 0 : -1));
        if (i11 == 0) {
            return 0.0f;
        }
        float f13 = this.f3742m[i10];
        float f14 = this.f3743n[i10];
        float f15 = this.f3744o[i10];
        float f16 = f13 * f12;
        return i11 > 0 ? e(h10 * f16, f14, f15) : -e((-h10) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f3740k;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f3748s && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float e10 = e(f10 * f11, 0.0f, f12);
        float g10 = g(f11 - f13, e10) - g(f13, e10);
        if (g10 < 0.0f) {
            interpolation = -this.f3735f.getInterpolation(-g10);
        } else if (g10 <= 0.0f) {
            return 0.0f;
        } else {
            interpolation = this.f3735f.getInterpolation(g10);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f3746q) {
            this.f3748s = false;
        } else {
            this.f3734e.i();
        }
    }

    private void v() {
        int i10;
        if (this.f3737h == null) {
            this.f3737h = new b();
        }
        this.f3748s = true;
        this.f3746q = true;
        if (this.f3745p || (i10 = this.f3741l) <= 0) {
            this.f3737h.run();
        } else {
            v0.k0(this.f3736g, this.f3737h, i10);
        }
        this.f3745p = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3736g.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f3741l = i10;
        return this;
    }

    public a l(int i10) {
        this.f3740k = i10;
        return this;
    }

    public a m(boolean z9) {
        if (this.f3749t && !z9) {
            i();
        }
        this.f3749t = z9;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f3739j;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f3744o;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f3749t) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            i();
            return this.f3750u && this.f3748s;
        }
        this.f3747r = true;
        this.f3745p = false;
        this.f3734e.l(d(0, motionEvent.getX(), view.getWidth(), this.f3736g.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f3736g.getHeight()));
        if (!this.f3748s && u()) {
            v();
        }
        if (this.f3750u) {
            return false;
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f3743n;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f3734e.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f3734e.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f3738i;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f3742m;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0043a c0043a = this.f3734e;
        int f10 = c0043a.f();
        int d10 = c0043a.d();
        return (f10 != 0 && b(f10)) || (d10 != 0 && a(d10));
    }
}
