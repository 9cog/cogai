package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c extends androidx.appcompat.view.menu.b implements b.a {
    private int A;
    private final SparseBooleanArray B;
    e C;
    a D;
    RunnableC0012c E;
    private b F;
    final f G;
    int H;

    /* renamed from: o  reason: collision with root package name */
    d f1055o;

    /* renamed from: p  reason: collision with root package name */
    private Drawable f1056p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1057q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1058r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1059s;

    /* renamed from: t  reason: collision with root package name */
    private int f1060t;

    /* renamed from: u  reason: collision with root package name */
    private int f1061u;

    /* renamed from: v  reason: collision with root package name */
    private int f1062v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f1063w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f1064x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f1065y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f1066z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, h.a.f9126l);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = c.this.f1055o;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) c.this).f704m : view2);
            }
            j(c.this.G);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            c cVar = c.this;
            cVar.D = null;
            cVar.H = 0;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = c.this.D;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0012c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private e f1069e;

        public RunnableC0012c(e eVar) {
            this.f1069e = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) c.this).f698g != null) {
                ((androidx.appcompat.view.menu.b) c.this).f698g.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) c.this).f704m;
            if (view != null && view.getWindowToken() != null && this.f1069e.m()) {
                c.this.C = this.f1069e;
            }
            c.this.E = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends r implements ActionMenuView.a {

        /* loaded from: classes.dex */
        class a extends p1 {

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ c f1072n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1072n = cVar;
            }

            @Override // androidx.appcompat.widget.p1
            public androidx.appcompat.view.menu.p b() {
                e eVar = c.this.C;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.p1
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.p1
            public boolean d() {
                c cVar = c.this;
                if (cVar.E != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, h.a.f9125k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            r2.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z9) {
            super(context, gVar, view, z9, h.a.f9126l);
            h(8388613);
            j(c.this.G);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) c.this).f698g != null) {
                ((androidx.appcompat.view.menu.b) c.this).f698g.close();
            }
            c.this.C = null;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class f implements m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.D().e(false);
            }
            m.a m10 = c.this.m();
            if (m10 != null) {
                m10.b(gVar, z9);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) c.this).f698g) {
                return false;
            }
            c.this.H = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            m.a m10 = c.this.m();
            if (m10 != null) {
                return m10.c(gVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, h.g.f9219c, h.g.f9218b);
        this.B = new SparseBooleanArray();
        this.G = new f();
    }

    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f704m;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f1055o;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1057q) {
            return this.f1056p;
        }
        return null;
    }

    public boolean B() {
        androidx.appcompat.view.menu.n nVar;
        RunnableC0012c runnableC0012c = this.E;
        if (runnableC0012c != null && (nVar = this.f704m) != null) {
            ((View) nVar).removeCallbacks(runnableC0012c);
            this.E = null;
            return true;
        }
        e eVar = this.C;
        if (eVar != null) {
            eVar.b();
            return true;
        }
        return false;
    }

    public boolean C() {
        a aVar = this.D;
        if (aVar != null) {
            aVar.b();
            return true;
        }
        return false;
    }

    public boolean D() {
        return this.E != null || E();
    }

    public boolean E() {
        e eVar = this.C;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f1063w) {
            this.f1062v = androidx.appcompat.view.a.b(this.f697f).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f698g;
        if (gVar != null) {
            gVar.K(true);
        }
    }

    public void G(boolean z9) {
        this.f1066z = z9;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f704m = actionMenuView;
        actionMenuView.b(this.f698g);
    }

    public void I(Drawable drawable) {
        d dVar = this.f1055o;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f1057q = true;
        this.f1056p = drawable;
    }

    public void J(boolean z9) {
        this.f1058r = z9;
        this.f1059s = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f1058r || E() || (gVar = this.f698g) == null || this.f704m == null || this.E != null || gVar.z().isEmpty()) {
            return false;
        }
        RunnableC0012c runnableC0012c = new RunnableC0012c(new e(this.f697f, this.f698g, this.f1055o, true));
        this.E = runnableC0012c;
        ((View) this.f704m).post(runnableC0012c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
        y();
        super.b(gVar, z9);
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.i iVar, n.a aVar) {
        aVar.d(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f704m);
        if (this.F == null) {
            this.F = new b();
        }
        actionMenuItemView.setPopupCallback(this.F);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void d(boolean z9) {
        super.d(z9);
        ((View) this.f704m).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f698g;
        boolean z10 = false;
        if (gVar != null) {
            ArrayList<androidx.appcompat.view.menu.i> s9 = gVar.s();
            int size = s9.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.b b10 = s9.get(i10).b();
                if (b10 != null) {
                    b10.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f698g;
        ArrayList<androidx.appcompat.view.menu.i> z11 = gVar2 != null ? gVar2.z() : null;
        if (this.f1058r && z11 != null) {
            int size2 = z11.size();
            if (size2 == 1) {
                z10 = !z11.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z10 = true;
            }
        }
        d dVar = this.f1055o;
        if (z10) {
            if (dVar == null) {
                this.f1055o = new d(this.f696e);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1055o.getParent();
            if (viewGroup != this.f704m) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1055o);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f704m;
                actionMenuView.addView(this.f1055o, actionMenuView.D());
            }
        } else if (dVar != null) {
            ViewParent parent = dVar.getParent();
            androidx.appcompat.view.menu.n nVar = this.f704m;
            if (parent == nVar) {
                ((ViewGroup) nVar).removeView(this.f1055o);
            }
        }
        ((ActionMenuView) this.f704m).setOverflowReserved(this.f1058r);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        ArrayList<androidx.appcompat.view.menu.i> arrayList;
        int i10;
        int i11;
        int i12;
        int i13;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f698g;
        View view = null;
        int i14 = 0;
        if (gVar != null) {
            arrayList = gVar.E();
            i10 = arrayList.size();
        } else {
            arrayList = null;
            i10 = 0;
        }
        int i15 = cVar.f1062v;
        int i16 = cVar.f1061u;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f704m;
        boolean z9 = false;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < i10; i19++) {
            androidx.appcompat.view.menu.i iVar = arrayList.get(i19);
            if (iVar.o()) {
                i17++;
            } else if (iVar.n()) {
                i18++;
            } else {
                z9 = true;
            }
            if (cVar.f1066z && iVar.isActionViewExpanded()) {
                i15 = 0;
            }
        }
        if (cVar.f1058r && (z9 || i18 + i17 > i15)) {
            i15--;
        }
        int i20 = i15 - i17;
        SparseBooleanArray sparseBooleanArray = cVar.B;
        sparseBooleanArray.clear();
        if (cVar.f1064x) {
            int i21 = cVar.A;
            i12 = i16 / i21;
            i11 = i21 + ((i16 % i21) / i12);
        } else {
            i11 = 0;
            i12 = 0;
        }
        int i22 = 0;
        int i23 = 0;
        while (i22 < i10) {
            androidx.appcompat.view.menu.i iVar2 = arrayList.get(i22);
            if (iVar2.o()) {
                View n10 = cVar.n(iVar2, view, viewGroup);
                if (cVar.f1064x) {
                    i12 -= ActionMenuView.J(n10, i11, i12, makeMeasureSpec, i14);
                } else {
                    n10.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = n10.getMeasuredWidth();
                i16 -= measuredWidth;
                if (i23 == 0) {
                    i23 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                i13 = i10;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z10 = sparseBooleanArray.get(groupId2);
                boolean z11 = (i20 > 0 || z10) && i16 > 0 && (!cVar.f1064x || i12 > 0);
                boolean z12 = z11;
                i13 = i10;
                if (z11) {
                    View n11 = cVar.n(iVar2, null, viewGroup);
                    if (cVar.f1064x) {
                        int J = ActionMenuView.J(n11, i11, i12, makeMeasureSpec, 0);
                        i12 -= J;
                        if (J == 0) {
                            z12 = false;
                        }
                    } else {
                        n11.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z13 = z12;
                    int measuredWidth2 = n11.getMeasuredWidth();
                    i16 -= measuredWidth2;
                    if (i23 == 0) {
                        i23 = measuredWidth2;
                    }
                    z11 = z13 & (!cVar.f1064x ? i16 + i23 <= 0 : i16 < 0);
                }
                if (z11 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z10) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i24 = 0; i24 < i22; i24++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayList.get(i24);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i20++;
                            }
                            iVar3.u(false);
                        }
                    }
                }
                if (z11) {
                    i20--;
                }
                iVar2.u(z11);
            } else {
                i13 = i10;
                iVar2.u(false);
                i22++;
                view = null;
                cVar = this;
                i10 = i13;
                i14 = 0;
            }
            i22++;
            view = null;
            cVar = this;
            i10 = i13;
            i14 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void i(Context context, androidx.appcompat.view.menu.g gVar) {
        super.i(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        if (!this.f1059s) {
            this.f1058r = b10.h();
        }
        if (!this.f1065y) {
            this.f1060t = b10.c();
        }
        if (!this.f1063w) {
            this.f1062v = b10.d();
        }
        int i10 = this.f1060t;
        if (this.f1058r) {
            if (this.f1055o == null) {
                d dVar = new d(this.f696e);
                this.f1055o = dVar;
                if (this.f1057q) {
                    dVar.setImageDrawable(this.f1056p);
                    this.f1056p = null;
                    this.f1057q = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1055o.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i10 -= this.f1055o.getMeasuredWidth();
        } else {
            this.f1055o = null;
        }
        this.f1061u = i10;
        this.A = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean k(androidx.appcompat.view.menu.r rVar) {
        boolean z9 = false;
        if (rVar.hasVisibleItems()) {
            androidx.appcompat.view.menu.r rVar2 = rVar;
            while (rVar2.f0() != this.f698g) {
                rVar2 = (androidx.appcompat.view.menu.r) rVar2.f0();
            }
            View z10 = z(rVar2.getItem());
            if (z10 == null) {
                return false;
            }
            this.H = rVar.getItem().getItemId();
            int size = rVar.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                MenuItem item = rVar.getItem(i10);
                if (item.isVisible() && item.getIcon() != null) {
                    z9 = true;
                    break;
                }
                i10++;
            }
            a aVar = new a(this.f697f, rVar, z10);
            this.D = aVar;
            aVar.g(z9);
            this.D.k();
            super.k(rVar);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean l(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1055o) {
            return false;
        }
        return super.l(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.b
    public View n(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.n(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.m(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f704m;
        androidx.appcompat.view.menu.n o10 = super.o(viewGroup);
        if (nVar != o10) {
            ((ActionMenuView) o10).setPresenter(this);
        }
        return o10;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean q(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
