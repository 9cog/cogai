package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
/* compiled from: PG */
/* renamed from: gy  reason: default package */
/* loaded from: classes.dex */
public final class gy {
    public mb a;
    private final View b;
    private mb e;
    private mb f;
    private int d = -1;
    private final hd c = hd.d();

    public gy(View view) {
        this.b = view;
    }

    public final void a() {
        Drawable background = this.b.getBackground();
        if (background != null) {
            if (this.e != null) {
                if (this.f == null) {
                    this.f = new mb();
                }
                mb mbVar = this.f;
                mbVar.a = null;
                mbVar.d = false;
                mbVar.b = null;
                mbVar.c = false;
                View view = this.b;
                int i = wt.a;
                ColorStateList c = wn.c(view);
                if (c != null) {
                    mbVar.d = true;
                    mbVar.a = c;
                }
                PorterDuff.Mode d = wn.d(this.b);
                if (d != null) {
                    mbVar.c = true;
                    mbVar.b = d;
                }
                if (mbVar.d || mbVar.c) {
                    ln.g(background, mbVar, this.b.getDrawableState());
                    return;
                }
            }
            mb mbVar2 = this.a;
            if (mbVar2 != null) {
                ln.g(background, mbVar2, this.b.getDrawableState());
                return;
            }
            mb mbVar3 = this.e;
            if (mbVar3 != null) {
                ln.g(background, mbVar3, this.b.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i) {
        iru t = iru.t(this.b.getContext(), attributeSet, ed.z, i, 0);
        Object obj = t.a;
        View view = this.b;
        Context context = view.getContext();
        int[] iArr = ed.z;
        int i2 = wt.a;
        wr.b(view, context, iArr, attributeSet, (TypedArray) obj, i, 0);
        try {
            if (t.q(0)) {
                this.d = t.i(0, -1);
                ColorStateList a = this.c.a(this.b.getContext(), this.d);
                if (a != null) {
                    d(a);
                }
            }
            if (t.q(1)) {
                wn.f(this.b, t.j(1));
            }
            if (t.q(2)) {
                View view2 = this.b;
                int f = t.f(2, -1);
                Rect rect = ja.a;
                wn.g(view2, a.f(f, null));
            }
        } finally {
            t.o();
        }
    }

    public final void c(int i) {
        ColorStateList colorStateList;
        this.d = i;
        hd hdVar = this.c;
        if (hdVar != null) {
            colorStateList = hdVar.a(this.b.getContext(), i);
        } else {
            colorStateList = null;
        }
        d(colorStateList);
        a();
    }

    final void d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.e == null) {
                this.e = new mb();
            }
            mb mbVar = this.e;
            mbVar.a = colorStateList;
            mbVar.d = true;
        } else {
            this.e = null;
        }
        a();
    }

    public final void e() {
        this.d = -1;
        d(null);
        a();
    }
}
