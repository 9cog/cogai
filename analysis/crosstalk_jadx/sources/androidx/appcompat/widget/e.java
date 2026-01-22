package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final View f1117a;

    /* renamed from: d  reason: collision with root package name */
    private j2 f1120d;

    /* renamed from: e  reason: collision with root package name */
    private j2 f1121e;

    /* renamed from: f  reason: collision with root package name */
    private j2 f1122f;

    /* renamed from: c  reason: collision with root package name */
    private int f1119c = -1;

    /* renamed from: b  reason: collision with root package name */
    private final k f1118b = k.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(View view) {
        this.f1117a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1122f == null) {
            this.f1122f = new j2();
        }
        j2 j2Var = this.f1122f;
        j2Var.a();
        ColorStateList t9 = androidx.core.view.v0.t(this.f1117a);
        if (t9 != null) {
            j2Var.f1196d = true;
            j2Var.f1193a = t9;
        }
        PorterDuff.Mode u9 = androidx.core.view.v0.u(this.f1117a);
        if (u9 != null) {
            j2Var.f1195c = true;
            j2Var.f1194b = u9;
        }
        if (j2Var.f1196d || j2Var.f1195c) {
            k.i(drawable, j2Var, this.f1117a.getDrawableState());
            return true;
        }
        return false;
    }

    private boolean k() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 > 21 ? this.f1120d != null : i10 == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable background = this.f1117a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            j2 j2Var = this.f1121e;
            if (j2Var != null) {
                k.i(background, j2Var, this.f1117a.getDrawableState());
                return;
            }
            j2 j2Var2 = this.f1120d;
            if (j2Var2 != null) {
                k.i(background, j2Var2, this.f1117a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        j2 j2Var = this.f1121e;
        if (j2Var != null) {
            return j2Var.f1193a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        j2 j2Var = this.f1121e;
        if (j2Var != null) {
            return j2Var.f1194b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(AttributeSet attributeSet, int i10) {
        Context context = this.f1117a.getContext();
        int[] iArr = h.j.f9378y3;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        View view = this.f1117a;
        androidx.core.view.v0.p0(view, view.getContext(), iArr, attributeSet, v9.r(), i10, 0);
        try {
            int i11 = h.j.f9383z3;
            if (v9.s(i11)) {
                this.f1119c = v9.n(i11, -1);
                ColorStateList f10 = this.f1118b.f(this.f1117a.getContext(), this.f1119c);
                if (f10 != null) {
                    h(f10);
                }
            }
            int i12 = h.j.A3;
            if (v9.s(i12)) {
                androidx.core.view.v0.w0(this.f1117a, v9.c(i12));
            }
            int i13 = h.j.B3;
            if (v9.s(i13)) {
                androidx.core.view.v0.x0(this.f1117a, m1.d(v9.k(i13, -1), null));
            }
        } finally {
            v9.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Drawable drawable) {
        this.f1119c = -1;
        h(null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(int i10) {
        this.f1119c = i10;
        k kVar = this.f1118b;
        h(kVar != null ? kVar.f(this.f1117a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1120d == null) {
                this.f1120d = new j2();
            }
            j2 j2Var = this.f1120d;
            j2Var.f1193a = colorStateList;
            j2Var.f1196d = true;
        } else {
            this.f1120d = null;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(ColorStateList colorStateList) {
        if (this.f1121e == null) {
            this.f1121e = new j2();
        }
        j2 j2Var = this.f1121e;
        j2Var.f1193a = colorStateList;
        j2Var.f1196d = true;
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(PorterDuff.Mode mode) {
        if (this.f1121e == null) {
            this.f1121e = new j2();
        }
        j2 j2Var = this.f1121e;
        j2Var.f1194b = mode;
        j2Var.f1195c = true;
        b();
    }
}
