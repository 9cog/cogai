package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: mm  reason: default package */
/* loaded from: classes.dex */
public final class mm {
    public final Toolbar a;
    public int b;
    CharSequence c;
    public Window.Callback d;
    public boolean e;
    public gq f;
    private View g;
    private Drawable h;
    private Drawable i;
    private Drawable j;
    private boolean k;
    private CharSequence l;
    private CharSequence m;
    private int n;
    private final Drawable o;

    public mm(Toolbar toolbar) {
        boolean z;
        this.n = 0;
        this.a = toolbar;
        this.c = toolbar.t;
        this.l = toolbar.u;
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        this.j = toolbar.e();
        iru t = iru.t(toolbar.getContext(), null, ed.a, R.attr.actionBarStyle, 0);
        Drawable k = t.k(15);
        this.o = k;
        CharSequence m = t.m(27);
        if (!TextUtils.isEmpty(m)) {
            d(m);
        }
        CharSequence m2 = t.m(25);
        if (!TextUtils.isEmpty(m2)) {
            this.l = m2;
            if ((this.b & 8) != 0) {
                toolbar.s(m2);
            }
        }
        Drawable k2 = t.k(20);
        if (k2 != null) {
            c(k2);
        }
        Drawable k3 = t.k(17);
        if (k3 != null) {
            this.h = k3;
            k();
        }
        if (this.j == null && k != null) {
            this.j = k;
            j();
        }
        b(t.f(10, 0));
        int i = t.i(9, 0);
        if (i != 0) {
            View inflate = LayoutInflater.from(toolbar.getContext()).inflate(i, (ViewGroup) toolbar, false);
            View view = this.g;
            if (view != null && (this.b & 16) != 0) {
                toolbar.removeView(view);
            }
            this.g = inflate;
            if (inflate != null && (this.b & 16) != 0) {
                toolbar.addView(inflate);
            }
            b(this.b | 16);
        }
        int h = t.h(13, 0);
        if (h > 0) {
            ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
            layoutParams.height = h;
            toolbar.setLayoutParams(layoutParams);
        }
        int d = t.d(7, -1);
        int d2 = t.d(3, -1);
        if (d >= 0 || d2 >= 0) {
            int max = Math.max(d, 0);
            int max2 = Math.max(d2, 0);
            toolbar.k();
            toolbar.s.a(max, max2);
        }
        int i2 = t.i(28, 0);
        if (i2 != 0) {
            Context context = toolbar.getContext();
            toolbar.l = i2;
            TextView textView = toolbar.b;
            if (textView != null) {
                textView.setTextAppearance(context, i2);
            }
        }
        int i3 = t.i(26, 0);
        if (i3 != 0) {
            Context context2 = toolbar.getContext();
            toolbar.m = i3;
            TextView textView2 = toolbar.c;
            if (textView2 != null) {
                textView2.setTextAppearance(context2, i3);
            }
        }
        int i4 = t.i(22, 0);
        if (i4 != 0) {
            toolbar.r(i4);
        }
        t.o();
        if (this.n != R.string.abc_action_bar_up_description) {
            this.n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.h())) {
                int i5 = this.n;
                this.m = i5 != 0 ? a().getString(i5) : null;
                i();
            }
        }
        this.m = toolbar.h();
        mk mkVar = new mk(this);
        toolbar.m();
        toolbar.d.setOnClickListener(mkVar);
    }

    private final void h(CharSequence charSequence) {
        this.c = charSequence;
        if ((this.b & 8) != 0) {
            this.a.t(charSequence);
            if (this.k) {
                wt.h(this.a.getRootView(), charSequence);
            }
        }
    }

    private final void i() {
        CharSequence charSequence;
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.m)) {
                Toolbar toolbar = this.a;
                int i = this.n;
                if (i != 0) {
                    charSequence = toolbar.getContext().getText(i);
                } else {
                    charSequence = null;
                }
                toolbar.p(charSequence);
                return;
            }
            this.a.p(this.m);
        }
    }

    private final void j() {
        if ((this.b & 4) != 0) {
            Toolbar toolbar = this.a;
            Drawable drawable = this.j;
            if (drawable == null) {
                drawable = this.o;
            }
            toolbar.q(drawable);
            return;
        }
        this.a.q(null);
    }

    private final void k() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) != 0) {
            if ((i & 1) == 0 || (drawable = this.i) == null) {
                drawable = this.h;
            }
        } else {
            drawable = null;
        }
        this.a.o(drawable);
    }

    public final Context a() {
        return this.a.getContext();
    }

    public final void b(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    i();
                }
                j();
            }
            if ((i2 & 3) != 0) {
                k();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.t(this.c);
                    this.a.s(this.l);
                } else {
                    this.a.t(null);
                    this.a.s(null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.g) != null) {
                if ((i & 16) != 0) {
                    this.a.addView(view);
                } else {
                    this.a.removeView(view);
                }
            }
        }
    }

    public final void c(Drawable drawable) {
        this.i = drawable;
        k();
    }

    public final void d(CharSequence charSequence) {
        this.k = true;
        h(charSequence);
    }

    public final void e(int i) {
        this.a.setVisibility(i);
    }

    public final void f(CharSequence charSequence) {
        if (!this.k) {
            h(charSequence);
        }
    }

    public final bdx g(int i, long j) {
        float f;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        bdx j2 = wt.j(this.a);
        j2.w(f);
        j2.x(j);
        j2.y(new ml(this, i));
        return j2;
    }
}
