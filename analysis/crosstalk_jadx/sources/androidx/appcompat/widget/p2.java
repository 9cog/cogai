package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.a3;
/* loaded from: classes.dex */
public class p2 implements l1 {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f1269a;

    /* renamed from: b  reason: collision with root package name */
    private int f1270b;

    /* renamed from: c  reason: collision with root package name */
    private View f1271c;

    /* renamed from: d  reason: collision with root package name */
    private View f1272d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1273e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1274f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f1275g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1276h;

    /* renamed from: i  reason: collision with root package name */
    CharSequence f1277i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f1278j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1279k;

    /* renamed from: l  reason: collision with root package name */
    Window.Callback f1280l;

    /* renamed from: m  reason: collision with root package name */
    boolean f1281m;

    /* renamed from: n  reason: collision with root package name */
    private c f1282n;

    /* renamed from: o  reason: collision with root package name */
    private int f1283o;

    /* renamed from: p  reason: collision with root package name */
    private int f1284p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f1285q;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1286e;

        a() {
            this.f1286e = new androidx.appcompat.view.menu.a(p2.this.f1269a.getContext(), 0, 16908332, 0, 0, p2.this.f1277i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p2 p2Var = p2.this;
            Window.Callback callback = p2Var.f1280l;
            if (callback == null || !p2Var.f1281m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1286e);
        }
    }

    /* loaded from: classes.dex */
    class b extends a3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1288a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1289b;

        b(int i10) {
            this.f1289b = i10;
        }

        @Override // androidx.core.view.a3, androidx.core.view.z2
        public void a(View view) {
            this.f1288a = true;
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            if (this.f1288a) {
                return;
            }
            p2.this.f1269a.setVisibility(this.f1289b);
        }

        @Override // androidx.core.view.a3, androidx.core.view.z2
        public void c(View view) {
            p2.this.f1269a.setVisibility(0);
        }
    }

    public p2(Toolbar toolbar, boolean z9) {
        this(toolbar, z9, h.h.f9237a, h.e.f9178n);
    }

    public p2(Toolbar toolbar, boolean z9, int i10, int i11) {
        Drawable drawable;
        this.f1283o = 0;
        this.f1284p = 0;
        this.f1269a = toolbar;
        this.f1277i = toolbar.getTitle();
        this.f1278j = toolbar.getSubtitle();
        this.f1276h = this.f1277i != null;
        this.f1275g = toolbar.getNavigationIcon();
        l2 v9 = l2.v(toolbar.getContext(), null, h.j.f9254a, h.a.f9117c, 0);
        this.f1285q = v9.g(h.j.f9309l);
        if (z9) {
            CharSequence p10 = v9.p(h.j.f9339r);
            if (!TextUtils.isEmpty(p10)) {
                setTitle(p10);
            }
            CharSequence p11 = v9.p(h.j.f9329p);
            if (!TextUtils.isEmpty(p11)) {
                F(p11);
            }
            Drawable g10 = v9.g(h.j.f9319n);
            if (g10 != null) {
                B(g10);
            }
            Drawable g11 = v9.g(h.j.f9314m);
            if (g11 != null) {
                setIcon(g11);
            }
            if (this.f1275g == null && (drawable = this.f1285q) != null) {
                E(drawable);
            }
            l(v9.k(h.j.f9289h, 0));
            int n10 = v9.n(h.j.f9284g, 0);
            if (n10 != 0) {
                z(LayoutInflater.from(this.f1269a.getContext()).inflate(n10, (ViewGroup) this.f1269a, false));
                l(this.f1270b | 16);
            }
            int m10 = v9.m(h.j.f9299j, 0);
            if (m10 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1269a.getLayoutParams();
                layoutParams.height = m10;
                this.f1269a.setLayoutParams(layoutParams);
            }
            int e10 = v9.e(h.j.f9279f, -1);
            int e11 = v9.e(h.j.f9274e, -1);
            if (e10 >= 0 || e11 >= 0) {
                this.f1269a.J(Math.max(e10, 0), Math.max(e11, 0));
            }
            int n11 = v9.n(h.j.f9344s, 0);
            if (n11 != 0) {
                Toolbar toolbar2 = this.f1269a;
                toolbar2.N(toolbar2.getContext(), n11);
            }
            int n12 = v9.n(h.j.f9334q, 0);
            if (n12 != 0) {
                Toolbar toolbar3 = this.f1269a;
                toolbar3.M(toolbar3.getContext(), n12);
            }
            int n13 = v9.n(h.j.f9324o, 0);
            if (n13 != 0) {
                this.f1269a.setPopupTheme(n13);
            }
        } else {
            this.f1270b = y();
        }
        v9.w();
        A(i10);
        this.f1279k = this.f1269a.getNavigationContentDescription();
        this.f1269a.setNavigationOnClickListener(new a());
    }

    private void G(CharSequence charSequence) {
        this.f1277i = charSequence;
        if ((this.f1270b & 8) != 0) {
            this.f1269a.setTitle(charSequence);
            if (this.f1276h) {
                androidx.core.view.v0.u0(this.f1269a.getRootView(), charSequence);
            }
        }
    }

    private void H() {
        if ((this.f1270b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1279k)) {
                this.f1269a.setNavigationContentDescription(this.f1284p);
            } else {
                this.f1269a.setNavigationContentDescription(this.f1279k);
            }
        }
    }

    private void I() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f1270b & 4) != 0) {
            toolbar = this.f1269a;
            drawable = this.f1275g;
            if (drawable == null) {
                drawable = this.f1285q;
            }
        } else {
            toolbar = this.f1269a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void J() {
        Drawable drawable;
        int i10 = this.f1270b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1274f) == null) {
            drawable = this.f1273e;
        }
        this.f1269a.setLogo(drawable);
    }

    private int y() {
        if (this.f1269a.getNavigationIcon() != null) {
            this.f1285q = this.f1269a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    public void A(int i10) {
        if (i10 == this.f1284p) {
            return;
        }
        this.f1284p = i10;
        if (TextUtils.isEmpty(this.f1269a.getNavigationContentDescription())) {
            C(this.f1284p);
        }
    }

    public void B(Drawable drawable) {
        this.f1274f = drawable;
        J();
    }

    public void C(int i10) {
        D(i10 == 0 ? null : getContext().getString(i10));
    }

    public void D(CharSequence charSequence) {
        this.f1279k = charSequence;
        H();
    }

    public void E(Drawable drawable) {
        this.f1275g = drawable;
        I();
    }

    public void F(CharSequence charSequence) {
        this.f1278j = charSequence;
        if ((this.f1270b & 8) != 0) {
            this.f1269a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.l1
    public void a(Menu menu, m.a aVar) {
        if (this.f1282n == null) {
            c cVar = new c(this.f1269a.getContext());
            this.f1282n = cVar;
            cVar.p(h.f.f9197g);
        }
        this.f1282n.h(aVar);
        this.f1269a.K((androidx.appcompat.view.menu.g) menu, this.f1282n);
    }

    @Override // androidx.appcompat.widget.l1
    public void b(Drawable drawable) {
        androidx.core.view.v0.v0(this.f1269a, drawable);
    }

    @Override // androidx.appcompat.widget.l1
    public boolean c() {
        return this.f1269a.B();
    }

    @Override // androidx.appcompat.widget.l1
    public void collapseActionView() {
        this.f1269a.e();
    }

    @Override // androidx.appcompat.widget.l1
    public void d() {
        this.f1281m = true;
    }

    @Override // androidx.appcompat.widget.l1
    public boolean e() {
        return this.f1269a.d();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean f() {
        return this.f1269a.A();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean g() {
        return this.f1269a.w();
    }

    @Override // androidx.appcompat.widget.l1
    public Context getContext() {
        return this.f1269a.getContext();
    }

    @Override // androidx.appcompat.widget.l1
    public CharSequence getTitle() {
        return this.f1269a.getTitle();
    }

    @Override // androidx.appcompat.widget.l1
    public int getVisibility() {
        return this.f1269a.getVisibility();
    }

    @Override // androidx.appcompat.widget.l1
    public boolean h() {
        return this.f1269a.Q();
    }

    @Override // androidx.appcompat.widget.l1
    public void i() {
        this.f1269a.f();
    }

    @Override // androidx.appcompat.widget.l1
    public void j(d2 d2Var) {
        View view = this.f1271c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1269a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1271c);
            }
        }
        this.f1271c = d2Var;
        if (d2Var == null || this.f1283o != 2) {
            return;
        }
        this.f1269a.addView(d2Var, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1271c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f396a = 8388691;
        d2Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.l1
    public boolean k() {
        return this.f1269a.v();
    }

    @Override // androidx.appcompat.widget.l1
    public void l(int i10) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i11 = this.f1270b ^ i10;
        this.f1270b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i11 & 3) != 0) {
                J();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1269a.setTitle(this.f1277i);
                    toolbar = this.f1269a;
                    charSequence = this.f1278j;
                } else {
                    charSequence = null;
                    this.f1269a.setTitle((CharSequence) null);
                    toolbar = this.f1269a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i11 & 16) == 0 || (view = this.f1272d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1269a.addView(view);
            } else {
                this.f1269a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.l1
    public Menu m() {
        return this.f1269a.getMenu();
    }

    @Override // androidx.appcompat.widget.l1
    public void n(int i10) {
        B(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.l1
    public int o() {
        return this.f1283o;
    }

    @Override // androidx.appcompat.widget.l1
    public androidx.core.view.y2 p(int i10, long j10) {
        return androidx.core.view.v0.e(this.f1269a).b(i10 == 0 ? 1.0f : 0.0f).f(j10).h(new b(i10));
    }

    @Override // androidx.appcompat.widget.l1
    public void q(m.a aVar, g.a aVar2) {
        this.f1269a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.l1
    public void r(int i10) {
        this.f1269a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.l1
    public ViewGroup s() {
        return this.f1269a;
    }

    @Override // androidx.appcompat.widget.l1
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.l1
    public void setIcon(Drawable drawable) {
        this.f1273e = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.l1
    public void setTitle(CharSequence charSequence) {
        this.f1276h = true;
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.l1
    public void setWindowCallback(Window.Callback callback) {
        this.f1280l = callback;
    }

    @Override // androidx.appcompat.widget.l1
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1276h) {
            return;
        }
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.l1
    public void t(boolean z9) {
    }

    @Override // androidx.appcompat.widget.l1
    public int u() {
        return this.f1270b;
    }

    @Override // androidx.appcompat.widget.l1
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.l1
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.l1
    public void x(boolean z9) {
        this.f1269a.setCollapsible(z9);
    }

    public void z(View view) {
        View view2 = this.f1272d;
        if (view2 != null && (this.f1270b & 16) != 0) {
            this.f1269a.removeView(view2);
        }
        this.f1272d = view;
        if (view == null || (this.f1270b & 16) == 0) {
            return;
        }
        this.f1269a.addView(view);
    }
}
