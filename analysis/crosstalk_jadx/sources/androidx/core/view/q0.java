package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets$Type;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.q0;
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    private final c f3671a;

    /* loaded from: classes.dex */
    private static class a extends c {

        /* renamed from: a  reason: collision with root package name */
        private final View f3672a;

        a(View view) {
            this.f3672a = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        @Override // androidx.core.view.q0.c
        void a() {
            final View view = this.f3672a;
            if (view == null) {
                return;
            }
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
            } else {
                view = view.getRootView().findFocus();
            }
            if (view == null) {
                view = this.f3672a.getRootView().findViewById(16908290);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new Runnable() { // from class: androidx.core.view.p0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.a.c(view);
                }
            });
        }
    }

    /* loaded from: classes.dex */
    private static class b extends a {

        /* renamed from: b  reason: collision with root package name */
        private View f3673b;

        /* renamed from: c  reason: collision with root package name */
        private WindowInsetsController f3674c;

        b(View view) {
            super(view);
            this.f3673b = view;
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f3674c = windowInsetsController;
        }

        @Override // androidx.core.view.q0.a, androidx.core.view.q0.c
        void a() {
            View view = this.f3673b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = null;
            WindowInsetsController windowInsetsController2 = this.f3674c;
            if (windowInsetsController2 != null) {
                windowInsetsController = windowInsetsController2;
            } else {
                View view2 = this.f3673b;
                if (view2 != null) {
                    windowInsetsController = view2.getWindowInsetsController();
                }
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets$Type.ime());
            }
            super.a();
        }
    }

    /* loaded from: classes.dex */
    private static class c {
        c() {
        }

        void a() {
            throw null;
        }
    }

    public q0(View view) {
        this.f3671a = Build.VERSION.SDK_INT >= 30 ? new b(view) : new a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public q0(WindowInsetsController windowInsetsController) {
        this.f3671a = new b(windowInsetsController);
    }

    public void a() {
        this.f3671a.a();
    }
}
