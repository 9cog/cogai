package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d2;
import androidx.appcompat.widget.l1;
import androidx.core.view.a3;
import androidx.core.view.b3;
import androidx.core.view.v0;
import androidx.core.view.y2;
import androidx.core.view.z2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class x extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* renamed from: a  reason: collision with root package name */
    Context f543a;

    /* renamed from: b  reason: collision with root package name */
    private Context f544b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f545c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarOverlayLayout f546d;

    /* renamed from: e  reason: collision with root package name */
    ActionBarContainer f547e;

    /* renamed from: f  reason: collision with root package name */
    l1 f548f;

    /* renamed from: g  reason: collision with root package name */
    ActionBarContextView f549g;

    /* renamed from: h  reason: collision with root package name */
    View f550h;

    /* renamed from: i  reason: collision with root package name */
    d2 f551i;

    /* renamed from: l  reason: collision with root package name */
    private boolean f554l;

    /* renamed from: m  reason: collision with root package name */
    d f555m;

    /* renamed from: n  reason: collision with root package name */
    androidx.appcompat.view.b f556n;

    /* renamed from: o  reason: collision with root package name */
    b.a f557o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f558p;

    /* renamed from: r  reason: collision with root package name */
    private boolean f560r;

    /* renamed from: u  reason: collision with root package name */
    boolean f563u;

    /* renamed from: v  reason: collision with root package name */
    boolean f564v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f565w;

    /* renamed from: y  reason: collision with root package name */
    androidx.appcompat.view.h f567y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f568z;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Object> f552j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private int f553k = -1;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<a.b> f559q = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private int f561s = 0;

    /* renamed from: t  reason: collision with root package name */
    boolean f562t = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f566x = true;
    final z2 B = new a();
    final z2 C = new b();
    final b3 D = new c();

    /* loaded from: classes.dex */
    class a extends a3 {
        a() {
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            View view2;
            x xVar = x.this;
            if (xVar.f562t && (view2 = xVar.f550h) != null) {
                view2.setTranslationY(0.0f);
                x.this.f547e.setTranslationY(0.0f);
            }
            x.this.f547e.setVisibility(8);
            x.this.f547e.setTransitioning(false);
            x xVar2 = x.this;
            xVar2.f567y = null;
            xVar2.C();
            ActionBarOverlayLayout actionBarOverlayLayout = x.this.f546d;
            if (actionBarOverlayLayout != null) {
                v0.o0(actionBarOverlayLayout);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends a3 {
        b() {
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            x xVar = x.this;
            xVar.f567y = null;
            xVar.f547e.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    class c implements b3 {
        c() {
        }

        @Override // androidx.core.view.b3
        public void a(View view) {
            ((View) x.this.f547e.getParent()).invalidate();
        }
    }

    /* loaded from: classes.dex */
    public class d extends androidx.appcompat.view.b implements g.a {

        /* renamed from: g  reason: collision with root package name */
        private final Context f572g;

        /* renamed from: h  reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f573h;

        /* renamed from: i  reason: collision with root package name */
        private b.a f574i;

        /* renamed from: j  reason: collision with root package name */
        private WeakReference<View> f575j;

        public d(Context context, b.a aVar) {
            this.f572g = context;
            this.f574i = aVar;
            androidx.appcompat.view.menu.g S = new androidx.appcompat.view.menu.g(context).S(1);
            this.f573h = S;
            S.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            b.a aVar = this.f574i;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f574i == null) {
                return;
            }
            k();
            x.this.f549g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            x xVar = x.this;
            if (xVar.f555m != this) {
                return;
            }
            if (x.B(xVar.f563u, xVar.f564v, false)) {
                this.f574i.a(this);
            } else {
                x xVar2 = x.this;
                xVar2.f556n = this;
                xVar2.f557o = this.f574i;
            }
            this.f574i = null;
            x.this.A(false);
            x.this.f549g.g();
            x xVar3 = x.this;
            xVar3.f546d.setHideOnContentScrollEnabled(xVar3.A);
            x.this.f555m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f575j;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f573h;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f572g);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return x.this.f549g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return x.this.f549g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (x.this.f555m != this) {
                return;
            }
            this.f573h.e0();
            try {
                this.f574i.c(this, this.f573h);
            } finally {
                this.f573h.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return x.this.f549g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            x.this.f549g.setCustomView(view);
            this.f575j = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(x.this.f543a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            x.this.f549g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(x.this.f543a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            x.this.f549g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z9) {
            super.s(z9);
            x.this.f549g.setTitleOptional(z9);
        }

        public boolean t() {
            this.f573h.e0();
            try {
                return this.f574i.b(this, this.f573h);
            } finally {
                this.f573h.d0();
            }
        }
    }

    public x(Activity activity, boolean z9) {
        this.f545c = activity;
        View decorView = activity.getWindow().getDecorView();
        K(decorView);
        if (z9) {
            return;
        }
        this.f550h = decorView.findViewById(16908290);
    }

    public x(Dialog dialog) {
        K(dialog.getWindow().getDecorView());
    }

    static boolean B(boolean z9, boolean z10, boolean z11) {
        if (z11) {
            return true;
        }
        return (z9 || z10) ? false : true;
    }

    private l1 F(View view) {
        if (view instanceof l1) {
            return (l1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void J() {
        if (this.f565w) {
            this.f565w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f546d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            T(false);
        }
    }

    private void K(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(h.f.f9206p);
        this.f546d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f548f = F(view.findViewById(h.f.f9191a));
        this.f549g = (ActionBarContextView) view.findViewById(h.f.f9196f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(h.f.f9193c);
        this.f547e = actionBarContainer;
        l1 l1Var = this.f548f;
        if (l1Var == null || this.f549g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f543a = l1Var.getContext();
        boolean z9 = (this.f548f.u() & 4) != 0;
        if (z9) {
            this.f554l = true;
        }
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(this.f543a);
        Q(b10.a() || z9);
        O(b10.g());
        TypedArray obtainStyledAttributes = this.f543a.obtainStyledAttributes(null, h.j.f9254a, h.a.f9117c, 0);
        if (obtainStyledAttributes.getBoolean(h.j.f9304k, false)) {
            P(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(h.j.f9294i, 0);
        if (dimensionPixelSize != 0) {
            N(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void O(boolean z9) {
        this.f560r = z9;
        if (z9) {
            this.f547e.setTabContainer(null);
            this.f548f.j(this.f551i);
        } else {
            this.f548f.j(null);
            this.f547e.setTabContainer(this.f551i);
        }
        boolean z10 = true;
        boolean z11 = I() == 2;
        d2 d2Var = this.f551i;
        if (d2Var != null) {
            if (z11) {
                d2Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f546d;
                if (actionBarOverlayLayout != null) {
                    v0.o0(actionBarOverlayLayout);
                }
            } else {
                d2Var.setVisibility(8);
            }
        }
        this.f548f.x(!this.f560r && z11);
        this.f546d.setHasNonEmbeddedTabs((this.f560r || !z11) ? false : false);
    }

    private boolean R() {
        return v0.V(this.f547e);
    }

    private void S() {
        if (this.f565w) {
            return;
        }
        this.f565w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f546d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        T(false);
    }

    private void T(boolean z9) {
        if (B(this.f563u, this.f564v, this.f565w)) {
            if (this.f566x) {
                return;
            }
            this.f566x = true;
            E(z9);
        } else if (this.f566x) {
            this.f566x = false;
            D(z9);
        }
    }

    public void A(boolean z9) {
        y2 p10;
        y2 f10;
        if (z9) {
            S();
        } else {
            J();
        }
        if (!R()) {
            if (z9) {
                this.f548f.r(4);
                this.f549g.setVisibility(0);
                return;
            }
            this.f548f.r(0);
            this.f549g.setVisibility(8);
            return;
        }
        if (z9) {
            f10 = this.f548f.p(4, 100L);
            p10 = this.f549g.f(0, 200L);
        } else {
            p10 = this.f548f.p(0, 200L);
            f10 = this.f549g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(f10, p10);
        hVar.h();
    }

    void C() {
        b.a aVar = this.f557o;
        if (aVar != null) {
            aVar.a(this.f556n);
            this.f556n = null;
            this.f557o = null;
        }
    }

    public void D(boolean z9) {
        View view;
        int[] iArr;
        androidx.appcompat.view.h hVar = this.f567y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f561s != 0 || (!this.f568z && !z9)) {
            this.B.b(null);
            return;
        }
        this.f547e.setAlpha(1.0f);
        this.f547e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f547e.getHeight();
        if (z9) {
            this.f547e.getLocationInWindow(new int[]{0, 0});
            f10 -= iArr[1];
        }
        y2 m10 = v0.e(this.f547e).m(f10);
        m10.k(this.D);
        hVar2.c(m10);
        if (this.f562t && (view = this.f550h) != null) {
            hVar2.c(v0.e(view).m(f10));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f567y = hVar2;
        hVar2.h();
    }

    public void E(boolean z9) {
        View view;
        View view2;
        int[] iArr;
        androidx.appcompat.view.h hVar = this.f567y;
        if (hVar != null) {
            hVar.a();
        }
        this.f547e.setVisibility(0);
        if (this.f561s == 0 && (this.f568z || z9)) {
            this.f547e.setTranslationY(0.0f);
            float f10 = -this.f547e.getHeight();
            if (z9) {
                this.f547e.getLocationInWindow(new int[]{0, 0});
                f10 -= iArr[1];
            }
            this.f547e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            y2 m10 = v0.e(this.f547e).m(0.0f);
            m10.k(this.D);
            hVar2.c(m10);
            if (this.f562t && (view2 = this.f550h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(v0.e(this.f550h).m(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f567y = hVar2;
            hVar2.h();
        } else {
            this.f547e.setAlpha(1.0f);
            this.f547e.setTranslationY(0.0f);
            if (this.f562t && (view = this.f550h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f546d;
        if (actionBarOverlayLayout != null) {
            v0.o0(actionBarOverlayLayout);
        }
    }

    public int G() {
        return this.f547e.getHeight();
    }

    public int H() {
        return this.f546d.getActionBarHideOffset();
    }

    public int I() {
        return this.f548f.o();
    }

    public void L(boolean z9) {
        M(z9 ? 4 : 0, 4);
    }

    public void M(int i10, int i11) {
        int u9 = this.f548f.u();
        if ((i11 & 4) != 0) {
            this.f554l = true;
        }
        this.f548f.l((i10 & i11) | ((~i11) & u9));
    }

    public void N(float f10) {
        v0.z0(this.f547e, f10);
    }

    public void P(boolean z9) {
        if (z9 && !this.f546d.q()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z9;
        this.f546d.setHideOnContentScrollEnabled(z9);
    }

    public void Q(boolean z9) {
        this.f548f.t(z9);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f564v) {
            this.f564v = false;
            T(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z9) {
        this.f562t = z9;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f564v) {
            return;
        }
        this.f564v = true;
        T(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f567y;
        if (hVar != null) {
            hVar.a();
            this.f567y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        l1 l1Var = this.f548f;
        if (l1Var == null || !l1Var.k()) {
            return false;
        }
        this.f548f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z9) {
        if (z9 == this.f558p) {
            return;
        }
        this.f558p = z9;
        int size = this.f559q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f559q.get(i10).onMenuVisibilityChanged(z9);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f548f.u();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f544b == null) {
            TypedValue typedValue = new TypedValue();
            this.f543a.getTheme().resolveAttribute(h.a.f9121g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f544b = new ContextThemeWrapper(this.f543a, i10);
            } else {
                this.f544b = this.f543a;
            }
        }
        return this.f544b;
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        if (this.f563u) {
            return;
        }
        this.f563u = true;
        T(false);
    }

    @Override // androidx.appcompat.app.a
    public boolean m() {
        int G = G();
        return this.f566x && (G == 0 || H() < G);
    }

    @Override // androidx.appcompat.app.a
    public void n(Configuration configuration) {
        O(androidx.appcompat.view.a.b(this.f543a).g());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f561s = i10;
    }

    @Override // androidx.appcompat.app.a
    public boolean p(int i10, KeyEvent keyEvent) {
        Menu e10;
        d dVar = this.f555m;
        if (dVar == null || (e10 = dVar.e()) == null) {
            return false;
        }
        e10.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return e10.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void s(Drawable drawable) {
        this.f547e.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z9) {
        if (this.f554l) {
            return;
        }
        L(z9);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z9) {
        M(z9 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z9) {
        androidx.appcompat.view.h hVar;
        this.f568z = z9;
        if (z9 || (hVar = this.f567y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f548f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f548f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void y() {
        if (this.f563u) {
            this.f563u = false;
            T(false);
        }
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b z(b.a aVar) {
        d dVar = this.f555m;
        if (dVar != null) {
            dVar.c();
        }
        this.f546d.setHideOnContentScrollEnabled(false);
        this.f549g.k();
        d dVar2 = new d(this.f549g.getContext(), aVar);
        if (dVar2.t()) {
            this.f555m = dVar2;
            dVar2.k();
            this.f549g.h(dVar2);
            A(true);
            return dVar2;
        }
        return null;
    }
}
