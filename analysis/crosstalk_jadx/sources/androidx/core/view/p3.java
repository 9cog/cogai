package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: a  reason: collision with root package name */
    private final e f3663a;

    /* loaded from: classes.dex */
    private static class a extends e {

        /* renamed from: a  reason: collision with root package name */
        protected final Window f3664a;

        /* renamed from: b  reason: collision with root package name */
        private final q0 f3665b;

        a(Window window, q0 q0Var) {
            this.f3664a = window;
            this.f3665b = q0Var;
        }

        private void f(int i10) {
            if (i10 == 1) {
                g(4);
                h(RecognitionOptions.UPC_E);
            } else if (i10 == 2) {
                g(2);
            } else if (i10 != 8) {
            } else {
                this.f3665b.a();
            }
        }

        @Override // androidx.core.view.p3.e
        void c(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    f(i11);
                }
            }
        }

        protected void d(int i10) {
            View decorView = this.f3664a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void e(int i10) {
            this.f3664a.addFlags(i10);
        }

        protected void g(int i10) {
            View decorView = this.f3664a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void h(int i10) {
            this.f3664a.clearFlags(i10);
        }
    }

    /* loaded from: classes.dex */
    private static class b extends a {
        b(Window window, q0 q0Var) {
            super(window, q0Var);
        }

        @Override // androidx.core.view.p3.e
        public void b(boolean z9) {
            if (!z9) {
                g(8192);
                return;
            }
            h(67108864);
            e(Integer.MIN_VALUE);
            d(8192);
        }
    }

    /* loaded from: classes.dex */
    private static class c extends b {
        c(Window window, q0 q0Var) {
            super(window, q0Var);
        }

        @Override // androidx.core.view.p3.e
        public void a(boolean z9) {
            if (!z9) {
                g(16);
                return;
            }
            h(134217728);
            e(Integer.MIN_VALUE);
            d(16);
        }
    }

    /* loaded from: classes.dex */
    private static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final p3 f3666a;

        /* renamed from: b  reason: collision with root package name */
        final WindowInsetsController f3667b;

        /* renamed from: c  reason: collision with root package name */
        final q0 f3668c;

        /* renamed from: d  reason: collision with root package name */
        private final l0.g<Object, WindowInsetsController.OnControllableInsetsChangedListener> f3669d;

        /* renamed from: e  reason: collision with root package name */
        protected Window f3670e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        d(Window window, p3 p3Var, q0 q0Var) {
            this(r0, p3Var, q0Var);
            WindowInsetsController insetsController;
            insetsController = window.getInsetsController();
            this.f3670e = window;
        }

        d(WindowInsetsController windowInsetsController, p3 p3Var, q0 q0Var) {
            this.f3669d = new l0.g<>();
            this.f3667b = windowInsetsController;
            this.f3666a = p3Var;
            this.f3668c = q0Var;
        }

        @Override // androidx.core.view.p3.e
        public void a(boolean z9) {
            if (z9) {
                if (this.f3670e != null) {
                    d(16);
                }
                this.f3667b.setSystemBarsAppearance(16, 16);
                return;
            }
            if (this.f3670e != null) {
                e(16);
            }
            this.f3667b.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.p3.e
        public void b(boolean z9) {
            if (z9) {
                if (this.f3670e != null) {
                    d(8192);
                }
                this.f3667b.setSystemBarsAppearance(8, 8);
                return;
            }
            if (this.f3670e != null) {
                e(8192);
            }
            this.f3667b.setSystemBarsAppearance(0, 8);
        }

        @Override // androidx.core.view.p3.e
        void c(int i10) {
            if ((i10 & 8) != 0) {
                this.f3668c.a();
            }
            this.f3667b.show(i10 & (-9));
        }

        protected void d(int i10) {
            View decorView = this.f3670e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void e(int i10) {
            View decorView = this.f3670e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }
    }

    /* loaded from: classes.dex */
    private static class e {
        e() {
        }

        public void a(boolean z9) {
        }

        public void b(boolean z9) {
        }

        void c(int i10) {
            throw null;
        }
    }

    public p3(Window window, View view) {
        q0 q0Var = new q0(view);
        int i10 = Build.VERSION.SDK_INT;
        this.f3663a = i10 >= 30 ? new d(window, this, q0Var) : i10 >= 26 ? new c(window, q0Var) : i10 >= 23 ? new b(window, q0Var) : new a(window, q0Var);
    }

    @Deprecated
    private p3(WindowInsetsController windowInsetsController) {
        this.f3663a = new d(windowInsetsController, this, new q0(windowInsetsController));
    }

    @Deprecated
    public static p3 d(WindowInsetsController windowInsetsController) {
        return new p3(windowInsetsController);
    }

    public void a(boolean z9) {
        this.f3663a.a(z9);
    }

    public void b(boolean z9) {
        this.f3663a.b(z9);
    }

    public void c(int i10) {
        this.f3663a.c(i10);
    }
}
