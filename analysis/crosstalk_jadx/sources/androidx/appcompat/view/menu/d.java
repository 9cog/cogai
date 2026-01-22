package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.v1;
import androidx.appcompat.widget.y1;
import androidx.core.view.v0;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int F = h.g.f9221e;
    private boolean A;
    private m.a B;
    ViewTreeObserver C;
    private PopupWindow.OnDismissListener D;
    boolean E;

    /* renamed from: f  reason: collision with root package name */
    private final Context f709f;

    /* renamed from: g  reason: collision with root package name */
    private final int f710g;

    /* renamed from: h  reason: collision with root package name */
    private final int f711h;

    /* renamed from: i  reason: collision with root package name */
    private final int f712i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f713j;

    /* renamed from: k  reason: collision with root package name */
    final Handler f714k;

    /* renamed from: s  reason: collision with root package name */
    private View f722s;

    /* renamed from: t  reason: collision with root package name */
    View f723t;

    /* renamed from: v  reason: collision with root package name */
    private boolean f725v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f726w;

    /* renamed from: x  reason: collision with root package name */
    private int f727x;

    /* renamed from: y  reason: collision with root package name */
    private int f728y;

    /* renamed from: l  reason: collision with root package name */
    private final List<g> f715l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    final List<C0010d> f716m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f717n = new a();

    /* renamed from: o  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f718o = new b();

    /* renamed from: p  reason: collision with root package name */
    private final v1 f719p = new c();

    /* renamed from: q  reason: collision with root package name */
    private int f720q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f721r = 0;

    /* renamed from: z  reason: collision with root package name */
    private boolean f729z = false;

    /* renamed from: u  reason: collision with root package name */
    private int f724u = D();

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.c() || d.this.f716m.size() <= 0 || d.this.f716m.get(0).f737a.B()) {
                return;
            }
            View view = d.this.f723t;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            for (C0010d c0010d : d.this.f716m) {
                c0010d.f737a.a();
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
            ViewTreeObserver viewTreeObserver = d.this.C;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.C = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.C.removeGlobalOnLayoutListener(dVar.f717n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    class c implements v1 {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ C0010d f733e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ MenuItem f734f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ g f735g;

            a(C0010d c0010d, MenuItem menuItem, g gVar) {
                this.f733e = c0010d;
                this.f734f = menuItem;
                this.f735g = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0010d c0010d = this.f733e;
                if (c0010d != null) {
                    d.this.E = true;
                    c0010d.f738b.e(false);
                    d.this.E = false;
                }
                if (this.f734f.isEnabled() && this.f734f.hasSubMenu()) {
                    this.f735g.L(this.f734f, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.v1
        public void e(g gVar, MenuItem menuItem) {
            d.this.f714k.removeCallbacksAndMessages(null);
            int size = d.this.f716m.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == d.this.f716m.get(i10).f738b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f714k.postAtTime(new a(i11 < d.this.f716m.size() ? d.this.f716m.get(i11) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.v1
        public void h(g gVar, MenuItem menuItem) {
            d.this.f714k.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.view.menu.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0010d {

        /* renamed from: a  reason: collision with root package name */
        public final y1 f737a;

        /* renamed from: b  reason: collision with root package name */
        public final g f738b;

        /* renamed from: c  reason: collision with root package name */
        public final int f739c;

        public C0010d(y1 y1Var, g gVar, int i10) {
            this.f737a = y1Var;
            this.f738b = gVar;
            this.f739c = i10;
        }

        public ListView a() {
            return this.f737a.j();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z9) {
        this.f709f = context;
        this.f722s = view;
        this.f711h = i10;
        this.f712i = i11;
        this.f713j = z9;
        Resources resources = context.getResources();
        this.f710g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h.d.f9153d));
        this.f714k = new Handler();
    }

    private int A(g gVar) {
        int size = this.f716m.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == this.f716m.get(i10).f738b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem B(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(C0010d c0010d, g gVar) {
        f fVar;
        int i10;
        int firstVisiblePosition;
        MenuItem B = B(c0010d.f738b, gVar);
        if (B == null) {
            return null;
        }
        ListView a10 = c0010d.a();
        ListAdapter adapter = a10.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i10 = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            i10 = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            } else if (B == fVar.getItem(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + i10) - a10.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a10.getChildCount()) {
            return a10.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return v0.D(this.f722s) == 1 ? 0 : 1;
    }

    private int E(int i10) {
        List<C0010d> list = this.f716m;
        ListView a10 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a10.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f723t.getWindowVisibleDisplayFrame(rect);
        return this.f724u == 1 ? (iArr[0] + a10.getWidth()) + i10 > rect.right ? 0 : 1 : iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void F(g gVar) {
        C0010d c0010d;
        View view;
        int i10;
        int i11;
        int i12;
        LayoutInflater from = LayoutInflater.from(this.f709f);
        f fVar = new f(gVar, from, this.f713j, F);
        if (!c() && this.f729z) {
            fVar.d(true);
        } else if (c()) {
            fVar.d(k.x(gVar));
        }
        int o10 = k.o(fVar, null, this.f709f, this.f710g);
        y1 z9 = z();
        z9.p(fVar);
        z9.F(o10);
        z9.G(this.f721r);
        if (this.f716m.size() > 0) {
            List<C0010d> list = this.f716m;
            c0010d = list.get(list.size() - 1);
            view = C(c0010d, gVar);
        } else {
            c0010d = null;
            view = null;
        }
        if (view != null) {
            z9.V(false);
            z9.S(null);
            int E = E(o10);
            boolean z10 = E == 1;
            this.f724u = E;
            if (Build.VERSION.SDK_INT >= 26) {
                z9.D(view);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f722s.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f721r & 7) == 5) {
                    iArr[0] = iArr[0] + this.f722s.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f721r & 5) == 5) {
                if (!z10) {
                    o10 = view.getWidth();
                    i12 = i10 - o10;
                }
                i12 = i10 + o10;
            } else {
                if (z10) {
                    o10 = view.getWidth();
                    i12 = i10 + o10;
                }
                i12 = i10 - o10;
            }
            z9.f(i12);
            z9.N(true);
            z9.l(i11);
        } else {
            if (this.f725v) {
                z9.f(this.f727x);
            }
            if (this.f726w) {
                z9.l(this.f728y);
            }
            z9.H(n());
        }
        this.f716m.add(new C0010d(z9, gVar, this.f724u));
        z9.a();
        ListView j10 = z9.j();
        j10.setOnKeyListener(this);
        if (c0010d == null && this.A && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(h.g.f9228l, (ViewGroup) j10, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(gVar.x());
            j10.addHeaderView(frameLayout, null, false);
            z9.a();
        }
    }

    private y1 z() {
        y1 y1Var = new y1(this.f709f, null, this.f711h, this.f712i);
        y1Var.U(this.f719p);
        y1Var.L(this);
        y1Var.K(this);
        y1Var.D(this.f722s);
        y1Var.G(this.f721r);
        y1Var.J(true);
        y1Var.I(2);
        return y1Var;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        if (c()) {
            return;
        }
        for (g gVar : this.f715l) {
            F(gVar);
        }
        this.f715l.clear();
        View view = this.f722s;
        this.f723t = view;
        if (view != null) {
            boolean z9 = this.C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.C = viewTreeObserver;
            if (z9) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f717n);
            }
            this.f723t.addOnAttachStateChangeListener(this.f718o);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z9) {
        int A = A(gVar);
        if (A < 0) {
            return;
        }
        int i10 = A + 1;
        if (i10 < this.f716m.size()) {
            this.f716m.get(i10).f738b.e(false);
        }
        C0010d remove = this.f716m.remove(A);
        remove.f738b.O(this);
        if (this.E) {
            remove.f737a.T(null);
            remove.f737a.E(0);
        }
        remove.f737a.dismiss();
        int size = this.f716m.size();
        this.f724u = size > 0 ? this.f716m.get(size - 1).f739c : D();
        if (size != 0) {
            if (z9) {
                this.f716m.get(0).f738b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.B;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.C.removeGlobalOnLayoutListener(this.f717n);
            }
            this.C = null;
        }
        this.f723t.removeOnAttachStateChangeListener(this.f718o);
        this.D.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean c() {
        return this.f716m.size() > 0 && this.f716m.get(0).f737a.c();
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z9) {
        for (C0010d c0010d : this.f716m) {
            k.y(c0010d.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f716m.size();
        if (size > 0) {
            C0010d[] c0010dArr = (C0010d[]) this.f716m.toArray(new C0010d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0010d c0010d = c0010dArr[i10];
                if (c0010d.f737a.c()) {
                    c0010d.f737a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.B = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        if (this.f716m.isEmpty()) {
            return null;
        }
        List<C0010d> list = this.f716m;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        for (C0010d c0010d : this.f716m) {
            if (rVar == c0010d.f738b) {
                c0010d.a().requestFocus();
                return true;
            }
        }
        if (rVar.hasVisibleItems()) {
            l(rVar);
            m.a aVar = this.B;
            if (aVar != null) {
                aVar.c(rVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(g gVar) {
        gVar.c(this, this.f709f);
        if (c()) {
            F(gVar);
        } else {
            this.f715l.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0010d c0010d;
        int size = this.f716m.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0010d = null;
                break;
            }
            c0010d = this.f716m.get(i10);
            if (!c0010d.f737a.c()) {
                break;
            }
            i10++;
        }
        if (c0010d != null) {
            c0010d.f738b.e(false);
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
        if (this.f722s != view) {
            this.f722s = view;
            this.f721r = androidx.core.view.i.b(this.f720q, v0.D(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z9) {
        this.f729z = z9;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        if (this.f720q != i10) {
            this.f720q = i10;
            this.f721r = androidx.core.view.i.b(i10, v0.D(this.f722s));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.f725v = true;
        this.f727x = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.D = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z9) {
        this.A = z9;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.f726w = true;
        this.f728y = i10;
    }
}
