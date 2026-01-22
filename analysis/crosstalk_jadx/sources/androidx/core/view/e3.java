package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.view.g3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class e3 {

    /* renamed from: a  reason: collision with root package name */
    private e f3559a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.core.graphics.b f3560a;

        /* renamed from: b  reason: collision with root package name */
        private final androidx.core.graphics.b f3561b;

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f3560a = d.g(bounds);
            this.f3561b = d.f(bounds);
        }

        public a(androidx.core.graphics.b bVar, androidx.core.graphics.b bVar2) {
            this.f3560a = bVar;
            this.f3561b = bVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public androidx.core.graphics.b a() {
            return this.f3560a;
        }

        public androidx.core.graphics.b b() {
            return this.f3561b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f3560a + " upper=" + this.f3561b + "}";
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        WindowInsets f3562a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3563b;

        public b(int i10) {
            this.f3563b = i10;
        }

        public final int a() {
            return this.f3563b;
        }

        public abstract void b(e3 e3Var);

        public abstract void c(e3 e3Var);

        public abstract g3 d(g3 g3Var, List<e3> list);

        public abstract a e(e3 e3Var, a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends e {

        /* renamed from: e  reason: collision with root package name */
        private static final Interpolator f3564e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* renamed from: f  reason: collision with root package name */
        private static final Interpolator f3565f = new n1.a();

        /* renamed from: g  reason: collision with root package name */
        private static final Interpolator f3566g = new DecelerateInterpolator();

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            final b f3567a;

            /* renamed from: b  reason: collision with root package name */
            private g3 f3568b;

            /* renamed from: androidx.core.view.e3$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0041a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ e3 f3569a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ g3 f3570b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ g3 f3571c;

                /* renamed from: d  reason: collision with root package name */
                final /* synthetic */ int f3572d;

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ View f3573e;

                C0041a(e3 e3Var, g3 g3Var, g3 g3Var2, int i10, View view) {
                    this.f3569a = e3Var;
                    this.f3570b = g3Var;
                    this.f3571c = g3Var2;
                    this.f3572d = i10;
                    this.f3573e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f3569a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f3573e, c.o(this.f3570b, this.f3571c, this.f3569a.b(), this.f3572d), Collections.singletonList(this.f3569a));
                }
            }

            /* loaded from: classes.dex */
            class b extends AnimatorListenerAdapter {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ e3 f3575a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ View f3576b;

                b(e3 e3Var, View view) {
                    this.f3575a = e3Var;
                    this.f3576b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f3575a.e(1.0f);
                    c.i(this.f3576b, this.f3575a);
                }
            }

            /* renamed from: androidx.core.view.e3$c$a$c  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0042c implements Runnable {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ View f3578e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ e3 f3579f;

                /* renamed from: g  reason: collision with root package name */
                final /* synthetic */ a f3580g;

                /* renamed from: h  reason: collision with root package name */
                final /* synthetic */ ValueAnimator f3581h;

                RunnableC0042c(View view, e3 e3Var, a aVar, ValueAnimator valueAnimator) {
                    this.f3578e = view;
                    this.f3579f = e3Var;
                    this.f3580g = aVar;
                    this.f3581h = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f3578e, this.f3579f, this.f3580g);
                    this.f3581h.start();
                }
            }

            a(View view, b bVar) {
                this.f3567a = bVar;
                g3 J = v0.J(view);
                this.f3568b = J != null ? new g3.b(J).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                int e10;
                if (view.isLaidOut()) {
                    g3 v9 = g3.v(windowInsets, view);
                    if (this.f3568b == null) {
                        this.f3568b = v0.J(view);
                    }
                    if (this.f3568b != null) {
                        b n10 = c.n(view);
                        if ((n10 == null || !Objects.equals(n10.f3562a, windowInsets)) && (e10 = c.e(v9, this.f3568b)) != 0) {
                            g3 g3Var = this.f3568b;
                            e3 e3Var = new e3(e10, c.g(e10, v9, g3Var), 160L);
                            e3Var.e(0.0f);
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(e3Var.a());
                            a f10 = c.f(v9, g3Var, e10);
                            c.j(view, e3Var, windowInsets, false);
                            duration.addUpdateListener(new C0041a(e3Var, v9, g3Var, e10, view));
                            duration.addListener(new b(e3Var, view));
                            o0.a(view, new RunnableC0042c(view, e3Var, f10, duration));
                        }
                        return c.m(view, windowInsets);
                    }
                    this.f3568b = v9;
                } else {
                    this.f3568b = g3.v(windowInsets, view);
                }
                return c.m(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        static int e(g3 g3Var, g3 g3Var2) {
            int i10 = 0;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if (!g3Var.f(i11).equals(g3Var2.f(i11))) {
                    i10 |= i11;
                }
            }
            return i10;
        }

        static a f(g3 g3Var, g3 g3Var2, int i10) {
            androidx.core.graphics.b f10 = g3Var.f(i10);
            androidx.core.graphics.b f11 = g3Var2.f(i10);
            return new a(androidx.core.graphics.b.b(Math.min(f10.f3360a, f11.f3360a), Math.min(f10.f3361b, f11.f3361b), Math.min(f10.f3362c, f11.f3362c), Math.min(f10.f3363d, f11.f3363d)), androidx.core.graphics.b.b(Math.max(f10.f3360a, f11.f3360a), Math.max(f10.f3361b, f11.f3361b), Math.max(f10.f3362c, f11.f3362c), Math.max(f10.f3363d, f11.f3363d)));
        }

        static Interpolator g(int i10, g3 g3Var, g3 g3Var2) {
            return (i10 & 8) != 0 ? g3Var.f(g3.m.a()).f3363d > g3Var2.f(g3.m.a()).f3363d ? f3564e : f3565f : f3566g;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, e3 e3Var) {
            b n10 = n(view);
            if (n10 != null) {
                n10.b(e3Var);
                if (n10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), e3Var);
                }
            }
        }

        static void j(View view, e3 e3Var, WindowInsets windowInsets, boolean z9) {
            b n10 = n(view);
            if (n10 != null) {
                n10.f3562a = windowInsets;
                if (!z9) {
                    n10.c(e3Var);
                    z9 = n10.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), e3Var, windowInsets, z9);
                }
            }
        }

        static void k(View view, g3 g3Var, List<e3> list) {
            b n10 = n(view);
            if (n10 != null) {
                g3Var = n10.d(g3Var, list);
                if (n10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), g3Var, list);
                }
            }
        }

        static void l(View view, e3 e3Var, a aVar) {
            b n10 = n(view);
            if (n10 != null) {
                n10.e(e3Var, aVar);
                if (n10.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), e3Var, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(s0.e.L) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(s0.e.S);
            if (tag instanceof a) {
                return ((a) tag).f3567a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static g3 o(g3 g3Var, g3 g3Var2, float f10, int i10) {
            androidx.core.graphics.b m10;
            g3.b bVar = new g3.b(g3Var);
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    m10 = g3Var.f(i11);
                } else {
                    androidx.core.graphics.b f11 = g3Var.f(i11);
                    androidx.core.graphics.b f12 = g3Var2.f(i11);
                    float f13 = 1.0f - f10;
                    m10 = g3.m(f11, (int) (((f11.f3360a - f12.f3360a) * f13) + 0.5d), (int) (((f11.f3361b - f12.f3361b) * f13) + 0.5d), (int) (((f11.f3362c - f12.f3362c) * f13) + 0.5d), (int) (((f11.f3363d - f12.f3363d) * f13) + 0.5d));
                }
                bVar.b(i11, m10);
            }
            return bVar.a();
        }

        static void p(View view, b bVar) {
            Object tag = view.getTag(s0.e.L);
            if (bVar == null) {
                view.setTag(s0.e.S, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener h10 = h(view, bVar);
            view.setTag(s0.e.S, h10);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(h10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: e  reason: collision with root package name */
        private final WindowInsetsAnimation f3583e;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a  reason: collision with root package name */
            private final b f3584a;

            /* renamed from: b  reason: collision with root package name */
            private List<e3> f3585b;

            /* renamed from: c  reason: collision with root package name */
            private ArrayList<e3> f3586c;

            /* renamed from: d  reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, e3> f3587d;

            a(b bVar) {
                super(bVar.a());
                this.f3587d = new HashMap<>();
                this.f3584a = bVar;
            }

            private e3 a(WindowInsetsAnimation windowInsetsAnimation) {
                e3 e3Var = this.f3587d.get(windowInsetsAnimation);
                if (e3Var == null) {
                    e3 f10 = e3.f(windowInsetsAnimation);
                    this.f3587d.put(windowInsetsAnimation, f10);
                    return f10;
                }
                return e3Var;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3584a.b(a(windowInsetsAnimation));
                this.f3587d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3584a.c(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<e3> arrayList = this.f3586c;
                if (arrayList == null) {
                    ArrayList<e3> arrayList2 = new ArrayList<>(list.size());
                    this.f3586c = arrayList2;
                    this.f3585b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                    e3 a10 = a(windowInsetsAnimation);
                    a10.e(windowInsetsAnimation.getFraction());
                    this.f3586c.add(a10);
                }
                return this.f3584a.d(g3.u(windowInsets), this.f3585b).t();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f3584a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(new WindowInsetsAnimation(i10, interpolator, j10));
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f3583e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            return new WindowInsetsAnimation.Bounds(aVar.a().e(), aVar.b().e());
        }

        public static androidx.core.graphics.b f(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.b.d(bounds.getUpperBound());
        }

        public static androidx.core.graphics.b g(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.b.d(bounds.getLowerBound());
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.e3.e
        public long a() {
            return this.f3583e.getDurationMillis();
        }

        @Override // androidx.core.view.e3.e
        public float b() {
            return this.f3583e.getInterpolatedFraction();
        }

        @Override // androidx.core.view.e3.e
        public int c() {
            return this.f3583e.getTypeMask();
        }

        @Override // androidx.core.view.e3.e
        public void d(float f10) {
            this.f3583e.setFraction(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final int f3588a;

        /* renamed from: b  reason: collision with root package name */
        private float f3589b;

        /* renamed from: c  reason: collision with root package name */
        private final Interpolator f3590c;

        /* renamed from: d  reason: collision with root package name */
        private final long f3591d;

        e(int i10, Interpolator interpolator, long j10) {
            this.f3588a = i10;
            this.f3590c = interpolator;
            this.f3591d = j10;
        }

        public long a() {
            return this.f3591d;
        }

        public float b() {
            Interpolator interpolator = this.f3590c;
            return interpolator != null ? interpolator.getInterpolation(this.f3589b) : this.f3589b;
        }

        public int c() {
            return this.f3588a;
        }

        public void d(float f10) {
            this.f3589b = f10;
        }
    }

    public e3(int i10, Interpolator interpolator, long j10) {
        this.f3559a = Build.VERSION.SDK_INT >= 30 ? new d(i10, interpolator, j10) : new c(i10, interpolator, j10);
    }

    private e3(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3559a = new d(windowInsetsAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static e3 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new e3(windowInsetsAnimation);
    }

    public long a() {
        return this.f3559a.a();
    }

    public float b() {
        return this.f3559a.b();
    }

    public int c() {
        return this.f3559a.c();
    }

    public void e(float f10) {
        this.f3559a.d(f10);
    }
}
