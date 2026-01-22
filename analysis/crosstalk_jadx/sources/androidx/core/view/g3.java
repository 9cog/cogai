package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsets$Builder;
import android.view.WindowInsets$Type;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
/* loaded from: classes.dex */
public class g3 {

    /* renamed from: b  reason: collision with root package name */
    public static final g3 f3602b;

    /* renamed from: a  reason: collision with root package name */
    private final l f3603a;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"SoonBlockedPrivateApi"})
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f3604a;

        /* renamed from: b  reason: collision with root package name */
        private static Field f3605b;

        /* renamed from: c  reason: collision with root package name */
        private static Field f3606c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f3607d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f3604a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f3605b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f3606c = declaredField3;
                declaredField3.setAccessible(true);
                f3607d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        public static g3 a(View view) {
            if (f3607d && view.isAttachedToWindow()) {
                try {
                    Object obj = f3604a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f3605b.get(obj);
                        Rect rect2 = (Rect) f3606c.get(obj);
                        if (rect != null && rect2 != null) {
                            g3 a10 = new b().c(androidx.core.graphics.b.c(rect)).d(androidx.core.graphics.b.c(rect2)).a();
                            a10.r(a10);
                            a10.d(view.getRootView());
                            return a10;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f3608a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            this.f3608a = i10 >= 30 ? new e() : i10 >= 29 ? new d() : new c();
        }

        public b(g3 g3Var) {
            int i10 = Build.VERSION.SDK_INT;
            this.f3608a = i10 >= 30 ? new e(g3Var) : i10 >= 29 ? new d(g3Var) : new c(g3Var);
        }

        public g3 a() {
            return this.f3608a.b();
        }

        public b b(int i10, androidx.core.graphics.b bVar) {
            this.f3608a.c(i10, bVar);
            return this;
        }

        @Deprecated
        public b c(androidx.core.graphics.b bVar) {
            this.f3608a.e(bVar);
            return this;
        }

        @Deprecated
        public b d(androidx.core.graphics.b bVar) {
            this.f3608a.g(bVar);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private static Field f3609e = null;

        /* renamed from: f  reason: collision with root package name */
        private static boolean f3610f = false;

        /* renamed from: g  reason: collision with root package name */
        private static Constructor<WindowInsets> f3611g = null;

        /* renamed from: h  reason: collision with root package name */
        private static boolean f3612h = false;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsets f3613c;

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.b f3614d;

        c() {
            this.f3613c = i();
        }

        c(g3 g3Var) {
            super(g3Var);
            this.f3613c = g3Var.t();
        }

        private static WindowInsets i() {
            if (!f3610f) {
                try {
                    f3609e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f3610f = true;
            }
            Field field = f3609e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f3612h) {
                try {
                    f3611g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f3612h = true;
            }
            Constructor<WindowInsets> constructor = f3611g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.g3.f
        g3 b() {
            a();
            g3 u9 = g3.u(this.f3613c);
            u9.p(this.f3617b);
            u9.s(this.f3614d);
            return u9;
        }

        @Override // androidx.core.view.g3.f
        void e(androidx.core.graphics.b bVar) {
            this.f3614d = bVar;
        }

        @Override // androidx.core.view.g3.f
        void g(androidx.core.graphics.b bVar) {
            WindowInsets windowInsets = this.f3613c;
            if (windowInsets != null) {
                this.f3613c = windowInsets.replaceSystemWindowInsets(bVar.f3360a, bVar.f3361b, bVar.f3362c, bVar.f3363d);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class d extends f {

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets$Builder f3615c;

        d() {
            this.f3615c = new WindowInsets$Builder();
        }

        d(g3 g3Var) {
            super(g3Var);
            WindowInsets t9 = g3Var.t();
            this.f3615c = t9 != null ? new WindowInsets$Builder(t9) : new WindowInsets$Builder();
        }

        @Override // androidx.core.view.g3.f
        g3 b() {
            a();
            g3 u9 = g3.u(this.f3615c.build());
            u9.p(this.f3617b);
            return u9;
        }

        @Override // androidx.core.view.g3.f
        void d(androidx.core.graphics.b bVar) {
            this.f3615c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.g3.f
        void e(androidx.core.graphics.b bVar) {
            this.f3615c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.g3.f
        void f(androidx.core.graphics.b bVar) {
            this.f3615c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.g3.f
        void g(androidx.core.graphics.b bVar) {
            this.f3615c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.g3.f
        void h(androidx.core.graphics.b bVar) {
            this.f3615c.setTappableElementInsets(bVar.e());
        }
    }

    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        e(g3 g3Var) {
            super(g3Var);
        }

        @Override // androidx.core.view.g3.f
        void c(int i10, androidx.core.graphics.b bVar) {
            this.f3615c.setInsets(n.a(i10), bVar.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private final g3 f3616a;

        /* renamed from: b  reason: collision with root package name */
        androidx.core.graphics.b[] f3617b;

        f() {
            this(new g3((g3) null));
        }

        f(g3 g3Var) {
            this.f3616a = g3Var;
        }

        protected final void a() {
            androidx.core.graphics.b[] bVarArr = this.f3617b;
            if (bVarArr != null) {
                androidx.core.graphics.b bVar = bVarArr[m.b(1)];
                androidx.core.graphics.b bVar2 = this.f3617b[m.b(2)];
                if (bVar2 == null) {
                    bVar2 = this.f3616a.f(2);
                }
                if (bVar == null) {
                    bVar = this.f3616a.f(1);
                }
                g(androidx.core.graphics.b.a(bVar, bVar2));
                androidx.core.graphics.b bVar3 = this.f3617b[m.b(16)];
                if (bVar3 != null) {
                    f(bVar3);
                }
                androidx.core.graphics.b bVar4 = this.f3617b[m.b(32)];
                if (bVar4 != null) {
                    d(bVar4);
                }
                androidx.core.graphics.b bVar5 = this.f3617b[m.b(64)];
                if (bVar5 != null) {
                    h(bVar5);
                }
            }
        }

        g3 b() {
            throw null;
        }

        void c(int i10, androidx.core.graphics.b bVar) {
            if (this.f3617b == null) {
                this.f3617b = new androidx.core.graphics.b[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f3617b[m.b(i11)] = bVar;
                }
            }
        }

        void d(androidx.core.graphics.b bVar) {
        }

        void e(androidx.core.graphics.b bVar) {
            throw null;
        }

        void f(androidx.core.graphics.b bVar) {
        }

        void g(androidx.core.graphics.b bVar) {
            throw null;
        }

        void h(androidx.core.graphics.b bVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g extends l {

        /* renamed from: h  reason: collision with root package name */
        private static boolean f3618h = false;

        /* renamed from: i  reason: collision with root package name */
        private static Method f3619i;

        /* renamed from: j  reason: collision with root package name */
        private static Class<?> f3620j;

        /* renamed from: k  reason: collision with root package name */
        private static Field f3621k;

        /* renamed from: l  reason: collision with root package name */
        private static Field f3622l;

        /* renamed from: c  reason: collision with root package name */
        final WindowInsets f3623c;

        /* renamed from: d  reason: collision with root package name */
        private androidx.core.graphics.b[] f3624d;

        /* renamed from: e  reason: collision with root package name */
        private androidx.core.graphics.b f3625e;

        /* renamed from: f  reason: collision with root package name */
        private g3 f3626f;

        /* renamed from: g  reason: collision with root package name */
        androidx.core.graphics.b f3627g;

        g(g3 g3Var, WindowInsets windowInsets) {
            super(g3Var);
            this.f3625e = null;
            this.f3623c = windowInsets;
        }

        g(g3 g3Var, g gVar) {
            this(g3Var, new WindowInsets(gVar.f3623c));
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.b t(int i10, boolean z9) {
            androidx.core.graphics.b bVar = androidx.core.graphics.b.f3359e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVar = androidx.core.graphics.b.a(bVar, u(i11, z9));
                }
            }
            return bVar;
        }

        private androidx.core.graphics.b v() {
            g3 g3Var = this.f3626f;
            return g3Var != null ? g3Var.g() : androidx.core.graphics.b.f3359e;
        }

        private androidx.core.graphics.b w(View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f3618h) {
                    x();
                }
                Method method = f3619i;
                if (method != null && f3620j != null && f3621k != null) {
                    try {
                        Object invoke = method.invoke(view, new Object[0]);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f3621k.get(f3622l.get(invoke));
                        if (rect != null) {
                            return androidx.core.graphics.b.c(rect);
                        }
                        return null;
                    } catch (ReflectiveOperationException e10) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                f3619i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3620j = cls;
                f3621k = cls.getDeclaredField("mVisibleInsets");
                f3622l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3621k.setAccessible(true);
                f3622l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f3618h = true;
        }

        @Override // androidx.core.view.g3.l
        void d(View view) {
            androidx.core.graphics.b w9 = w(view);
            if (w9 == null) {
                w9 = androidx.core.graphics.b.f3359e;
            }
            q(w9);
        }

        @Override // androidx.core.view.g3.l
        void e(g3 g3Var) {
            g3Var.r(this.f3626f);
            g3Var.q(this.f3627g);
        }

        @Override // androidx.core.view.g3.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f3627g, ((g) obj).f3627g);
            }
            return false;
        }

        @Override // androidx.core.view.g3.l
        public androidx.core.graphics.b g(int i10) {
            return t(i10, false);
        }

        @Override // androidx.core.view.g3.l
        final androidx.core.graphics.b k() {
            if (this.f3625e == null) {
                this.f3625e = androidx.core.graphics.b.b(this.f3623c.getSystemWindowInsetLeft(), this.f3623c.getSystemWindowInsetTop(), this.f3623c.getSystemWindowInsetRight(), this.f3623c.getSystemWindowInsetBottom());
            }
            return this.f3625e;
        }

        @Override // androidx.core.view.g3.l
        g3 m(int i10, int i11, int i12, int i13) {
            b bVar = new b(g3.u(this.f3623c));
            bVar.d(g3.m(k(), i10, i11, i12, i13));
            bVar.c(g3.m(i(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // androidx.core.view.g3.l
        boolean o() {
            return this.f3623c.isRound();
        }

        @Override // androidx.core.view.g3.l
        public void p(androidx.core.graphics.b[] bVarArr) {
            this.f3624d = bVarArr;
        }

        @Override // androidx.core.view.g3.l
        void q(androidx.core.graphics.b bVar) {
            this.f3627g = bVar;
        }

        @Override // androidx.core.view.g3.l
        void r(g3 g3Var) {
            this.f3626f = g3Var;
        }

        protected androidx.core.graphics.b u(int i10, boolean z9) {
            androidx.core.graphics.b g10;
            int i11;
            if (i10 == 1) {
                return z9 ? androidx.core.graphics.b.b(0, Math.max(v().f3361b, k().f3361b), 0, 0) : androidx.core.graphics.b.b(0, k().f3361b, 0, 0);
            }
            if (i10 == 2) {
                if (z9) {
                    androidx.core.graphics.b v9 = v();
                    androidx.core.graphics.b i12 = i();
                    return androidx.core.graphics.b.b(Math.max(v9.f3360a, i12.f3360a), 0, Math.max(v9.f3362c, i12.f3362c), Math.max(v9.f3363d, i12.f3363d));
                }
                androidx.core.graphics.b k10 = k();
                g3 g3Var = this.f3626f;
                g10 = g3Var != null ? g3Var.g() : null;
                int i13 = k10.f3363d;
                if (g10 != null) {
                    i13 = Math.min(i13, g10.f3363d);
                }
                return androidx.core.graphics.b.b(k10.f3360a, 0, k10.f3362c, i13);
            } else if (i10 != 8) {
                if (i10 != 16) {
                    if (i10 != 32) {
                        if (i10 != 64) {
                            if (i10 != 128) {
                                return androidx.core.graphics.b.f3359e;
                            }
                            g3 g3Var2 = this.f3626f;
                            androidx.core.view.h e10 = g3Var2 != null ? g3Var2.e() : f();
                            return e10 != null ? androidx.core.graphics.b.b(e10.b(), e10.d(), e10.c(), e10.a()) : androidx.core.graphics.b.f3359e;
                        }
                        return l();
                    }
                    return h();
                }
                return j();
            } else {
                androidx.core.graphics.b[] bVarArr = this.f3624d;
                g10 = bVarArr != null ? bVarArr[m.b(8)] : null;
                if (g10 != null) {
                    return g10;
                }
                androidx.core.graphics.b k11 = k();
                androidx.core.graphics.b v10 = v();
                int i14 = k11.f3363d;
                if (i14 > v10.f3363d) {
                    return androidx.core.graphics.b.b(0, 0, 0, i14);
                }
                androidx.core.graphics.b bVar = this.f3627g;
                return (bVar == null || bVar.equals(androidx.core.graphics.b.f3359e) || (i11 = this.f3627g.f3363d) <= v10.f3363d) ? androidx.core.graphics.b.f3359e : androidx.core.graphics.b.b(0, 0, 0, i11);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class h extends g {

        /* renamed from: m  reason: collision with root package name */
        private androidx.core.graphics.b f3628m;

        h(g3 g3Var, WindowInsets windowInsets) {
            super(g3Var, windowInsets);
            this.f3628m = null;
        }

        h(g3 g3Var, h hVar) {
            super(g3Var, hVar);
            this.f3628m = null;
            this.f3628m = hVar.f3628m;
        }

        @Override // androidx.core.view.g3.l
        g3 b() {
            return g3.u(this.f3623c.consumeStableInsets());
        }

        @Override // androidx.core.view.g3.l
        g3 c() {
            return g3.u(this.f3623c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.g3.l
        final androidx.core.graphics.b i() {
            if (this.f3628m == null) {
                this.f3628m = androidx.core.graphics.b.b(this.f3623c.getStableInsetLeft(), this.f3623c.getStableInsetTop(), this.f3623c.getStableInsetRight(), this.f3623c.getStableInsetBottom());
            }
            return this.f3628m;
        }

        @Override // androidx.core.view.g3.l
        boolean n() {
            return this.f3623c.isConsumed();
        }

        @Override // androidx.core.view.g3.l
        public void s(androidx.core.graphics.b bVar) {
            this.f3628m = bVar;
        }
    }

    /* loaded from: classes.dex */
    private static class i extends h {
        i(g3 g3Var, WindowInsets windowInsets) {
            super(g3Var, windowInsets);
        }

        i(g3 g3Var, i iVar) {
            super(g3Var, iVar);
        }

        @Override // androidx.core.view.g3.l
        g3 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f3623c.consumeDisplayCutout();
            return g3.u(consumeDisplayCutout);
        }

        @Override // androidx.core.view.g3.g, androidx.core.view.g3.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof i) {
                i iVar = (i) obj;
                return Objects.equals(this.f3623c, iVar.f3623c) && Objects.equals(this.f3627g, iVar.f3627g);
            }
            return false;
        }

        @Override // androidx.core.view.g3.l
        androidx.core.view.h f() {
            DisplayCutout displayCutout;
            displayCutout = this.f3623c.getDisplayCutout();
            return androidx.core.view.h.e(displayCutout);
        }

        @Override // androidx.core.view.g3.l
        public int hashCode() {
            return this.f3623c.hashCode();
        }
    }

    /* loaded from: classes.dex */
    private static class j extends i {

        /* renamed from: n  reason: collision with root package name */
        private androidx.core.graphics.b f3629n;

        /* renamed from: o  reason: collision with root package name */
        private androidx.core.graphics.b f3630o;

        /* renamed from: p  reason: collision with root package name */
        private androidx.core.graphics.b f3631p;

        j(g3 g3Var, WindowInsets windowInsets) {
            super(g3Var, windowInsets);
            this.f3629n = null;
            this.f3630o = null;
            this.f3631p = null;
        }

        j(g3 g3Var, j jVar) {
            super(g3Var, jVar);
            this.f3629n = null;
            this.f3630o = null;
            this.f3631p = null;
        }

        @Override // androidx.core.view.g3.l
        androidx.core.graphics.b h() {
            Insets mandatorySystemGestureInsets;
            if (this.f3630o == null) {
                mandatorySystemGestureInsets = this.f3623c.getMandatorySystemGestureInsets();
                this.f3630o = androidx.core.graphics.b.d(mandatorySystemGestureInsets);
            }
            return this.f3630o;
        }

        @Override // androidx.core.view.g3.l
        androidx.core.graphics.b j() {
            Insets systemGestureInsets;
            if (this.f3629n == null) {
                systemGestureInsets = this.f3623c.getSystemGestureInsets();
                this.f3629n = androidx.core.graphics.b.d(systemGestureInsets);
            }
            return this.f3629n;
        }

        @Override // androidx.core.view.g3.l
        androidx.core.graphics.b l() {
            Insets tappableElementInsets;
            if (this.f3631p == null) {
                tappableElementInsets = this.f3623c.getTappableElementInsets();
                this.f3631p = androidx.core.graphics.b.d(tappableElementInsets);
            }
            return this.f3631p;
        }

        @Override // androidx.core.view.g3.g, androidx.core.view.g3.l
        g3 m(int i10, int i11, int i12, int i13) {
            WindowInsets inset;
            inset = this.f3623c.inset(i10, i11, i12, i13);
            return g3.u(inset);
        }

        @Override // androidx.core.view.g3.h, androidx.core.view.g3.l
        public void s(androidx.core.graphics.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    private static class k extends j {

        /* renamed from: q  reason: collision with root package name */
        static final g3 f3632q = g3.u(WindowInsets.CONSUMED);

        k(g3 g3Var, WindowInsets windowInsets) {
            super(g3Var, windowInsets);
        }

        k(g3 g3Var, k kVar) {
            super(g3Var, kVar);
        }

        @Override // androidx.core.view.g3.g, androidx.core.view.g3.l
        final void d(View view) {
        }

        @Override // androidx.core.view.g3.g, androidx.core.view.g3.l
        public androidx.core.graphics.b g(int i10) {
            Insets insets;
            insets = this.f3623c.getInsets(n.a(i10));
            return androidx.core.graphics.b.d(insets);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: b  reason: collision with root package name */
        static final g3 f3633b = new b().a().a().b().c();

        /* renamed from: a  reason: collision with root package name */
        final g3 f3634a;

        l(g3 g3Var) {
            this.f3634a = g3Var;
        }

        g3 a() {
            return this.f3634a;
        }

        g3 b() {
            return this.f3634a;
        }

        g3 c() {
            return this.f3634a;
        }

        void d(View view) {
        }

        void e(g3 g3Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof l) {
                l lVar = (l) obj;
                return o() == lVar.o() && n() == lVar.n() && w0.c.a(k(), lVar.k()) && w0.c.a(i(), lVar.i()) && w0.c.a(f(), lVar.f());
            }
            return false;
        }

        androidx.core.view.h f() {
            return null;
        }

        androidx.core.graphics.b g(int i10) {
            return androidx.core.graphics.b.f3359e;
        }

        androidx.core.graphics.b h() {
            return k();
        }

        public int hashCode() {
            return w0.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.b i() {
            return androidx.core.graphics.b.f3359e;
        }

        androidx.core.graphics.b j() {
            return k();
        }

        androidx.core.graphics.b k() {
            return androidx.core.graphics.b.f3359e;
        }

        androidx.core.graphics.b l() {
            return k();
        }

        g3 m(int i10, int i11, int i12, int i13) {
            return f3633b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(androidx.core.graphics.b[] bVarArr) {
        }

        void q(androidx.core.graphics.b bVar) {
        }

        void r(g3 g3Var) {
        }

        public void s(androidx.core.graphics.b bVar) {
        }
    }

    /* loaded from: classes.dex */
    public static final class m {
        public static int a() {
            return 8;
        }

        static int b(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        if (i10 != 8) {
                            if (i10 != 16) {
                                if (i10 != 32) {
                                    if (i10 != 64) {
                                        if (i10 != 128) {
                                            if (i10 == 256) {
                                                return 8;
                                            }
                                            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
                                        }
                                        return 7;
                                    }
                                    return 6;
                                }
                                return 5;
                            }
                            return 4;
                        }
                        return 3;
                    }
                    return 2;
                }
                return 1;
            }
            return 0;
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 7;
        }
    }

    /* loaded from: classes.dex */
    private static final class n {
        static int a(int i10) {
            int statusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        statusBars = WindowInsets$Type.statusBars();
                    } else if (i12 == 2) {
                        statusBars = WindowInsets$Type.navigationBars();
                    } else if (i12 == 4) {
                        statusBars = WindowInsets$Type.captionBar();
                    } else if (i12 == 8) {
                        statusBars = WindowInsets$Type.ime();
                    } else if (i12 == 16) {
                        statusBars = WindowInsets$Type.systemGestures();
                    } else if (i12 == 32) {
                        statusBars = WindowInsets$Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        statusBars = WindowInsets$Type.tappableElement();
                    } else if (i12 == 128) {
                        statusBars = WindowInsets$Type.displayCutout();
                    }
                    i11 |= statusBars;
                }
            }
            return i11;
        }
    }

    static {
        f3602b = Build.VERSION.SDK_INT >= 30 ? k.f3632q : l.f3633b;
    }

    private g3(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        this.f3603a = i10 >= 30 ? new k(this, windowInsets) : i10 >= 29 ? new j(this, windowInsets) : i10 >= 28 ? new i(this, windowInsets) : new h(this, windowInsets);
    }

    public g3(g3 g3Var) {
        if (g3Var == null) {
            this.f3603a = new l(this);
            return;
        }
        l lVar = g3Var.f3603a;
        int i10 = Build.VERSION.SDK_INT;
        this.f3603a = (i10 < 30 || !(lVar instanceof k)) ? (i10 < 29 || !(lVar instanceof j)) ? (i10 < 28 || !(lVar instanceof i)) ? lVar instanceof h ? new h(this, (h) lVar) : lVar instanceof g ? new g(this, (g) lVar) : new l(this) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
        lVar.e(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.graphics.b m(androidx.core.graphics.b bVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, bVar.f3360a - i10);
        int max2 = Math.max(0, bVar.f3361b - i11);
        int max3 = Math.max(0, bVar.f3362c - i12);
        int max4 = Math.max(0, bVar.f3363d - i13);
        return (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) ? bVar : androidx.core.graphics.b.b(max, max2, max3, max4);
    }

    public static g3 u(WindowInsets windowInsets) {
        return v(windowInsets, null);
    }

    public static g3 v(WindowInsets windowInsets, View view) {
        g3 g3Var = new g3((WindowInsets) w0.h.k(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            g3Var.r(v0.J(view));
            g3Var.d(view.getRootView());
        }
        return g3Var;
    }

    @Deprecated
    public g3 a() {
        return this.f3603a.a();
    }

    @Deprecated
    public g3 b() {
        return this.f3603a.b();
    }

    @Deprecated
    public g3 c() {
        return this.f3603a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        this.f3603a.d(view);
    }

    public androidx.core.view.h e() {
        return this.f3603a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g3) {
            return w0.c.a(this.f3603a, ((g3) obj).f3603a);
        }
        return false;
    }

    public androidx.core.graphics.b f(int i10) {
        return this.f3603a.g(i10);
    }

    @Deprecated
    public androidx.core.graphics.b g() {
        return this.f3603a.i();
    }

    @Deprecated
    public int h() {
        return this.f3603a.k().f3363d;
    }

    public int hashCode() {
        l lVar = this.f3603a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f3603a.k().f3360a;
    }

    @Deprecated
    public int j() {
        return this.f3603a.k().f3362c;
    }

    @Deprecated
    public int k() {
        return this.f3603a.k().f3361b;
    }

    public g3 l(int i10, int i11, int i12, int i13) {
        return this.f3603a.m(i10, i11, i12, i13);
    }

    public boolean n() {
        return this.f3603a.n();
    }

    @Deprecated
    public g3 o(int i10, int i11, int i12, int i13) {
        return new b(this).d(androidx.core.graphics.b.b(i10, i11, i12, i13)).a();
    }

    void p(androidx.core.graphics.b[] bVarArr) {
        this.f3603a.p(bVarArr);
    }

    void q(androidx.core.graphics.b bVar) {
        this.f3603a.q(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(g3 g3Var) {
        this.f3603a.r(g3Var);
    }

    void s(androidx.core.graphics.b bVar) {
        this.f3603a.s(bVar);
    }

    public WindowInsets t() {
        l lVar = this.f3603a;
        if (lVar instanceof g) {
            return ((g) lVar).f3623c;
        }
        return null;
    }
}
