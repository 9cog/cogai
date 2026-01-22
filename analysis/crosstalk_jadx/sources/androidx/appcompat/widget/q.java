package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f1291a;

    /* renamed from: b  reason: collision with root package name */
    private j2 f1292b;

    /* renamed from: c  reason: collision with root package name */
    private j2 f1293c;

    /* renamed from: d  reason: collision with root package name */
    private j2 f1294d;

    /* renamed from: e  reason: collision with root package name */
    private int f1295e = 0;

    public q(ImageView imageView) {
        this.f1291a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1294d == null) {
            this.f1294d = new j2();
        }
        j2 j2Var = this.f1294d;
        j2Var.a();
        ColorStateList a10 = androidx.core.widget.h.a(this.f1291a);
        if (a10 != null) {
            j2Var.f1196d = true;
            j2Var.f1193a = a10;
        }
        PorterDuff.Mode b10 = androidx.core.widget.h.b(this.f1291a);
        if (b10 != null) {
            j2Var.f1195c = true;
            j2Var.f1194b = b10;
        }
        if (j2Var.f1196d || j2Var.f1195c) {
            k.i(drawable, j2Var, this.f1291a.getDrawableState());
            return true;
        }
        return false;
    }

    private boolean l() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 > 21 ? this.f1292b != null : i10 == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1291a.getDrawable() != null) {
            this.f1291a.getDrawable().setLevel(this.f1295e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        Drawable drawable = this.f1291a.getDrawable();
        if (drawable != null) {
            m1.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            j2 j2Var = this.f1293c;
            if (j2Var != null) {
                k.i(drawable, j2Var, this.f1291a.getDrawableState());
                return;
            }
            j2 j2Var2 = this.f1292b;
            if (j2Var2 != null) {
                k.i(drawable, j2Var2, this.f1291a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList d() {
        j2 j2Var = this.f1293c;
        if (j2Var != null) {
            return j2Var.f1193a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode e() {
        j2 j2Var = this.f1293c;
        if (j2Var != null) {
            return j2Var.f1194b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return !(this.f1291a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int n10;
        Context context = this.f1291a.getContext();
        int[] iArr = h.j.P;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.f1291a;
        androidx.core.view.v0.p0(imageView, imageView.getContext(), iArr, attributeSet, v9.r(), i10, 0);
        try {
            Drawable drawable = this.f1291a.getDrawable();
            if (drawable == null && (n10 = v9.n(h.j.Q, -1)) != -1 && (drawable = i.a.b(this.f1291a.getContext(), n10)) != null) {
                this.f1291a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                m1.b(drawable);
            }
            int i11 = h.j.R;
            if (v9.s(i11)) {
                androidx.core.widget.h.c(this.f1291a, v9.c(i11));
            }
            int i12 = h.j.S;
            if (v9.s(i12)) {
                androidx.core.widget.h.d(this.f1291a, m1.d(v9.k(i12, -1), null));
            }
        } finally {
            v9.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Drawable drawable) {
        this.f1295e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable b10 = i.a.b(this.f1291a.getContext(), i10);
            if (b10 != null) {
                m1.b(b10);
            }
            this.f1291a.setImageDrawable(b10);
        } else {
            this.f1291a.setImageDrawable(null);
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(ColorStateList colorStateList) {
        if (this.f1293c == null) {
            this.f1293c = new j2();
        }
        j2 j2Var = this.f1293c;
        j2Var.f1193a = colorStateList;
        j2Var.f1196d = true;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(PorterDuff.Mode mode) {
        if (this.f1293c == null) {
            this.f1293c = new j2();
        }
        j2 j2Var = this.f1293c;
        j2Var.f1194b = mode;
        j2Var.f1195c = true;
        c();
    }
}
