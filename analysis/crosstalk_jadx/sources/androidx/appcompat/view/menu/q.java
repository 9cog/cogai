package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.y1;
import androidx.core.view.v0;
/* loaded from: classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: z  reason: collision with root package name */
    private static final int f840z = h.g.f9229m;

    /* renamed from: f  reason: collision with root package name */
    private final Context f841f;

    /* renamed from: g  reason: collision with root package name */
    private final g f842g;

    /* renamed from: h  reason: collision with root package name */
    private final f f843h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f844i;

    /* renamed from: j  reason: collision with root package name */
    private final int f845j;

    /* renamed from: k  reason: collision with root package name */
    private final int f846k;

    /* renamed from: l  reason: collision with root package name */
    private final int f847l;

    /* renamed from: m  reason: collision with root package name */
    final y1 f848m;

    /* renamed from: p  reason: collision with root package name */
    private PopupWindow.OnDismissListener f851p;

    /* renamed from: q  reason: collision with root package name */
    private View f852q;

    /* renamed from: r  reason: collision with root package name */
    View f853r;

    /* renamed from: s  reason: collision with root package name */
    private m.a f854s;

    /* renamed from: t  reason: collision with root package name */
    ViewTreeObserver f855t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f856u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f857v;

    /* renamed from: w  reason: collision with root package name */
    private int f858w;

    /* renamed from: y  reason: collision with root package name */
    private boolean f860y;

    /* renamed from: n  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f849n = new a();

    /* renamed from: o  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f850o = new b();

    /* renamed from: x  reason: collision with root package name */
    private int f859x = 0;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.c() || q.this.f848m.B()) {
                return;
            }
            View view = q.this.f853r;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f848m.a();
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f855t;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f855t = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f855t.removeGlobalOnLayoutListener(qVar.f849n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z9) {
        this.f841f = context;
        this.f842g = gVar;
        this.f844i = z9;
        this.f843h = new f(gVar, LayoutInflater.from(context), z9, f840z);
        this.f846k = i10;
        this.f847l = i11;
        Resources resources = context.getResources();
        this.f845j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h.d.f9153d));
        this.f852q = view;
        this.f848m = new y1(context, null, i10, i11);
        gVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (c()) {
            return true;
        }
        if (this.f856u || (view = this.f852q) == null) {
            return false;
        }
        this.f853r = view;
        this.f848m.K(this);
        this.f848m.L(this);
        this.f848m.J(true);
        View view2 = this.f853r;
        boolean z9 = this.f855t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f855t = viewTreeObserver;
        if (z9) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f849n);
        }
        view2.addOnAttachStateChangeListener(this.f850o);
        this.f848m.D(view2);
        this.f848m.G(this.f859x);
        if (!this.f857v) {
            this.f858w = k.o(this.f843h, null, this.f841f, this.f845j);
            this.f857v = true;
        }
        this.f848m.F(this.f858w);
        this.f848m.I(2);
        this.f848m.H(n());
        this.f848m.a();
        ListView j10 = this.f848m.j();
        j10.setOnKeyListener(this);
        if (this.f860y && this.f842g.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f841f).inflate(h.g.f9228l, (ViewGroup) j10, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f842g.x());
            }
            frameLayout.setEnabled(false);
            j10.addHeaderView(frameLayout, null, false);
        }
        this.f848m.p(this.f843h);
        this.f848m.a();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z9) {
        if (gVar != this.f842g) {
            return;
        }
        dismiss();
        m.a aVar = this.f854s;
        if (aVar != null) {
            aVar.b(gVar, z9);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean c() {
        return !this.f856u && this.f848m.c();
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z9) {
        this.f857v = false;
        f fVar = this.f843h;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (c()) {
            this.f848m.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.f854s = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        return this.f848m.j();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f841f, rVar, this.f853r, this.f844i, this.f846k, this.f847l);
            lVar.j(this.f854s);
            lVar.g(k.x(rVar));
            lVar.i(this.f851p);
            this.f851p = null;
            this.f842g.e(false);
            int d10 = this.f848m.d();
            int o10 = this.f848m.o();
            if ((Gravity.getAbsoluteGravity(this.f859x, v0.D(this.f852q)) & 7) == 5) {
                d10 += this.f852q.getWidth();
            }
            if (lVar.n(d10, o10)) {
                m.a aVar = this.f854s;
                if (aVar != null) {
                    aVar.c(rVar);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(g gVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f856u = true;
        this.f842g.close();
        ViewTreeObserver viewTreeObserver = this.f855t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f855t = this.f853r.getViewTreeObserver();
            }
            this.f855t.removeGlobalOnLayoutListener(this.f849n);
            this.f855t = null;
        }
        this.f853r.removeOnAttachStateChangeListener(this.f850o);
        PopupWindow.OnDismissListener onDismissListener = this.f851p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void p(View view) {
        this.f852q = view;
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z9) {
        this.f843h.d(z9);
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        this.f859x = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.f848m.f(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f851p = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z9) {
        this.f860y = z9;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.f848m.l(i10);
    }
}
