package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.g3;
import androidx.core.view.l0;
import androidx.core.view.p3;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public class s {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements l0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f7749a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f7750b;

        a(c cVar, d dVar) {
            this.f7749a = cVar;
            this.f7750b = dVar;
        }

        @Override // androidx.core.view.l0
        public g3 a(View view, g3 g3Var) {
            return this.f7749a.a(view, g3Var, new d(this.f7750b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            v0.o0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        g3 a(View view, g3 g3Var, d dVar);
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int f7751a;

        /* renamed from: b  reason: collision with root package name */
        public int f7752b;

        /* renamed from: c  reason: collision with root package name */
        public int f7753c;

        /* renamed from: d  reason: collision with root package name */
        public int f7754d;

        public d(int i10, int i11, int i12, int i13) {
            this.f7751a = i10;
            this.f7752b = i11;
            this.f7753c = i12;
            this.f7754d = i13;
        }

        public d(d dVar) {
            this.f7751a = dVar.f7751a;
            this.f7752b = dVar.f7752b;
            this.f7753c = dVar.f7753c;
            this.f7754d = dVar.f7754d;
        }
    }

    public static void b(View view, c cVar) {
        v0.F0(view, new a(cVar, new d(v0.I(view), view.getPaddingTop(), v0.H(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer d(View view) {
        ColorStateList f10 = i4.c.f(view.getBackground());
        if (f10 != null) {
            return Integer.valueOf(f10.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager e(View view) {
        return (InputMethodManager) androidx.core.content.a.h(view.getContext(), InputMethodManager.class);
    }

    public static float f(View view) {
        float f10 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f10 += v0.x((View) parent);
        }
        return f10;
    }

    public static boolean g(View view) {
        return v0.D(view) == 1;
    }

    public static PorterDuff.Mode i(int i10, PorterDuff.Mode mode) {
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 9) {
                    switch (i10) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    public static void j(View view) {
        if (v0.U(view)) {
            v0.o0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    public static void k(final View view, final boolean z9) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.r
            @Override // java.lang.Runnable
            public final void run() {
                s.l(view, z9);
            }
        });
    }

    public static void l(View view, boolean z9) {
        p3 M;
        if (!z9 || (M = v0.M(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            M.c(g3.m.a());
        }
    }
}
