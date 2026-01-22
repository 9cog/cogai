package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: out  reason: default package */
/* loaded from: classes.dex */
public final class out {
    public int a;
    public final Object b;

    public out() {
        this.b = new int[10];
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    public final otv a() {
        if (b()) {
            ?? r0 = this.b;
            int i = this.a;
            this.a = i + 1;
            return (otv) r0.get(i);
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.lang.Object] */
    public final boolean b() {
        if (this.a < this.b.size()) {
            return true;
        }
        return false;
    }

    public final int c(int i) {
        return ((int[]) this.b)[i];
    }

    public final int d() {
        if ((this.a & 2) != 0) {
            return ((int[]) this.b)[1];
        }
        return -1;
    }

    public final boolean e(int i) {
        if ((this.a & (1 << i)) != 0) {
            return true;
        }
        return false;
    }

    public final void f(int i, int i2) {
        if (i >= 10) {
            return;
        }
        this.a = (1 << i) | this.a;
        ((int[]) this.b)[i] = i2;
    }

    public final Object g() {
        int i = this.a;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = (Object[]) this.b;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.a = i2;
        return obj;
    }

    public final void h(Object obj) {
        int i = this.a;
        if (i < 256) {
            ((Object[]) this.b)[i] = obj;
            this.a = i + 1;
        }
    }

    public final void i() {
        if (((ImageView) this.b).getDrawable() != null) {
            ((ImageView) this.b).getDrawable().setLevel(this.a);
        }
    }

    public final void j() {
        Drawable drawable = ((ImageView) this.b).getDrawable();
        if (drawable != null) {
            ja.b(drawable);
        }
    }

    public final void k(AttributeSet attributeSet, int i) {
        int i2;
        iru t = iru.t(((ImageView) this.b).getContext(), attributeSet, ed.f, i, 0);
        Object obj = t.a;
        Object obj2 = this.b;
        Context context = ((ImageView) obj2).getContext();
        int[] iArr = ed.f;
        int i3 = wt.a;
        wr.b((View) obj2, context, iArr, attributeSet, (TypedArray) obj, i, 0);
        try {
            Drawable drawable = ((ImageView) this.b).getDrawable();
            if (drawable == null && (i2 = t.i(1, -1)) != -1 && (drawable = a.T(((ImageView) this.b).getContext(), i2)) != null) {
                ((ImageView) this.b).setImageDrawable(drawable);
            }
            if (drawable != null) {
                ja.b(drawable);
            }
            if (t.q(2)) {
                ((ImageView) this.b).setImageTintList(t.j(2));
            }
            if (t.q(3)) {
                Object obj3 = this.b;
                int f = t.f(3, -1);
                Rect rect = ja.a;
                ((ImageView) obj3).setImageTintMode(a.f(f, null));
            }
        } finally {
            t.o();
        }
    }

    public final void l(Drawable drawable) {
        this.a = drawable.getLevel();
    }

    public final void m(int i) {
        if (i != 0) {
            Drawable T = a.T(((ImageView) this.b).getContext(), i);
            if (T != null) {
                ja.b(T);
            }
            ((ImageView) this.b).setImageDrawable(T);
        } else {
            ((ImageView) this.b).setImageDrawable(null);
        }
        j();
    }

    public final boolean n() {
        if (((ImageView) this.b).getBackground() instanceof RippleDrawable) {
            return false;
        }
        return true;
    }

    public out(ImageView imageView) {
        this.a = 0;
        this.b = imageView;
    }

    public out(List list) {
        this.b = list;
    }

    public out(byte[] bArr, byte[] bArr2) {
        this.b = new Object[256];
    }

    public out(byte[] bArr) {
        this.b = new ArrayList(200);
    }

    public out(mns mnsVar) {
        new dyy();
        this.b = mnsVar;
        this.a = -1;
    }
}
