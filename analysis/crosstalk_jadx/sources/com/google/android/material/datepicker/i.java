package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.v0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class i<S> extends r<S> {

    /* renamed from: v0  reason: collision with root package name */
    static final Object f7462v0 = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: w0  reason: collision with root package name */
    static final Object f7463w0 = "NAVIGATION_PREV_TAG";

    /* renamed from: x0  reason: collision with root package name */
    static final Object f7464x0 = "NAVIGATION_NEXT_TAG";

    /* renamed from: y0  reason: collision with root package name */
    static final Object f7465y0 = "SELECTOR_TOGGLE_TAG";

    /* renamed from: i0  reason: collision with root package name */
    private int f7466i0;

    /* renamed from: j0  reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f7467j0;

    /* renamed from: k0  reason: collision with root package name */
    private com.google.android.material.datepicker.a f7468k0;

    /* renamed from: l0  reason: collision with root package name */
    private com.google.android.material.datepicker.g f7469l0;

    /* renamed from: m0  reason: collision with root package name */
    private n f7470m0;

    /* renamed from: n0  reason: collision with root package name */
    private l f7471n0;

    /* renamed from: o0  reason: collision with root package name */
    private com.google.android.material.datepicker.c f7472o0;

    /* renamed from: p0  reason: collision with root package name */
    private RecyclerView f7473p0;

    /* renamed from: q0  reason: collision with root package name */
    private RecyclerView f7474q0;

    /* renamed from: r0  reason: collision with root package name */
    private View f7475r0;

    /* renamed from: s0  reason: collision with root package name */
    private View f7476s0;

    /* renamed from: t0  reason: collision with root package name */
    private View f7477t0;

    /* renamed from: u0  reason: collision with root package name */
    private View f7478u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ p f7479e;

        a(p pVar) {
            this.f7479e = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i22 = i.this.s2().i2() - 1;
            if (i22 >= 0) {
                i.this.v2(this.f7479e.v(i22));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f7481e;

        b(int i10) {
            this.f7481e = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f7474q0.o1(this.f7481e);
        }
    }

    /* loaded from: classes.dex */
    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            super.g(view, nVar);
            nVar.l0(null);
        }
    }

    /* loaded from: classes.dex */
    class d extends s {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z9, int i11) {
            super(context, i10, z9);
            this.I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void S1(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = i.this.f7474q0.getWidth();
                iArr[1] = i.this.f7474q0.getWidth();
                return;
            }
            iArr[0] = i.this.f7474q0.getHeight();
            iArr[1] = i.this.f7474q0.getHeight();
        }
    }

    /* loaded from: classes.dex */
    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.i.m
        public void a(long j10) {
            if (i.this.f7468k0.h().o(j10)) {
                i.this.f7467j0.u(j10);
                Iterator<q<S>> it = i.this.f7539h0.iterator();
                while (it.hasNext()) {
                    it.next().a((S) i.this.f7467j0.r());
                }
                i.this.f7474q0.getAdapter().h();
                if (i.this.f7473p0 != null) {
                    i.this.f7473p0.getAdapter().h();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            super.g(view, nVar);
            nVar.B0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private final Calendar f7486a = u.k();

        /* renamed from: b  reason: collision with root package name */
        private final Calendar f7487b = u.k();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            if ((recyclerView.getAdapter() instanceof v) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                v vVar = (v) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (w0.d<Long, Long> dVar : i.this.f7467j0.i()) {
                    Long l10 = dVar.f15826a;
                    if (l10 != null && dVar.f15827b != null) {
                        this.f7486a.setTimeInMillis(l10.longValue());
                        this.f7487b.setTimeInMillis(dVar.f15827b.longValue());
                        int w9 = vVar.w(this.f7486a.get(1));
                        int w10 = vVar.w(this.f7487b.get(1));
                        View H = gridLayoutManager.H(w9);
                        View H2 = gridLayoutManager.H(w10);
                        int d32 = w9 / gridLayoutManager.d3();
                        int d33 = w10 / gridLayoutManager.d3();
                        int i10 = d32;
                        while (i10 <= d33) {
                            View H3 = gridLayoutManager.H(gridLayoutManager.d3() * i10);
                            if (H3 != null) {
                                canvas.drawRect((i10 != d32 || H == null) ? 0 : H.getLeft() + (H.getWidth() / 2), H3.getTop() + i.this.f7472o0.f7452d.c(), (i10 != d33 || H2 == null) ? recyclerView.getWidth() : H2.getLeft() + (H2.getWidth() / 2), H3.getBottom() - i.this.f7472o0.f7452d.b(), i.this.f7472o0.f7456h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends androidx.core.view.a {
        h() {
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            i iVar;
            int i10;
            super.g(view, nVar);
            if (i.this.f7478u0.getVisibility() == 0) {
                iVar = i.this;
                i10 = x3.i.mtrl_picker_toggle_to_year_selection;
            } else {
                iVar = i.this;
                i10 = x3.i.mtrl_picker_toggle_to_day_selection;
            }
            nVar.t0(iVar.p0(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.i$i  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0092i extends RecyclerView.t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f7490a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MaterialButton f7491b;

        C0092i(p pVar, MaterialButton materialButton) {
            this.f7490a = pVar;
            this.f7491b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f7491b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            LinearLayoutManager s22 = i.this.s2();
            int f22 = i10 < 0 ? s22.f2() : s22.i2();
            i.this.f7470m0 = this.f7490a.v(f22);
            this.f7491b.setText(this.f7490a.w(f22));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.y2();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements View.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ p f7494e;

        k(p pVar) {
            this.f7494e = pVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int f22 = i.this.s2().f2() + 1;
            if (f22 < i.this.f7474q0.getAdapter().c()) {
                i.this.v2(this.f7494e.v(f22));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface m {
        void a(long j10);
    }

    private void k2(View view, p pVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(x3.f.month_navigation_fragment_toggle);
        materialButton.setTag(f7465y0);
        v0.r0(materialButton, new h());
        View findViewById = view.findViewById(x3.f.month_navigation_previous);
        this.f7475r0 = findViewById;
        findViewById.setTag(f7463w0);
        View findViewById2 = view.findViewById(x3.f.month_navigation_next);
        this.f7476s0 = findViewById2;
        findViewById2.setTag(f7464x0);
        this.f7477t0 = view.findViewById(x3.f.mtrl_calendar_year_selector_frame);
        this.f7478u0 = view.findViewById(x3.f.mtrl_calendar_day_selector_frame);
        w2(l.DAY);
        materialButton.setText(this.f7470m0.E());
        this.f7474q0.k(new C0092i(pVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f7476s0.setOnClickListener(new k(pVar));
        this.f7475r0.setOnClickListener(new a(pVar));
    }

    private RecyclerView.n l2() {
        return new g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q2(Context context) {
        return context.getResources().getDimensionPixelSize(x3.d.mtrl_calendar_day_height);
    }

    private static int r2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(x3.d.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(x3.d.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(x3.d.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(x3.d.mtrl_calendar_days_of_week_height);
        int i10 = o.f7522k;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(x3.d.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(x3.d.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(x3.d.mtrl_calendar_bottom_padding);
    }

    public static <T> i<T> t2(com.google.android.material.datepicker.d<T> dVar, int i10, com.google.android.material.datepicker.a aVar, com.google.android.material.datepicker.g gVar) {
        i<T> iVar = new i<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", gVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.t());
        iVar.S1(bundle);
        return iVar;
    }

    private void u2(int i10) {
        this.f7474q0.post(new b(i10));
    }

    private void x2() {
        v0.r0(this.f7474q0, new f());
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = P();
        }
        this.f7466i0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f7467j0 = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f7468k0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f7469l0 = (com.google.android.material.datepicker.g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f7470m0 = (n) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f7466i0);
        this.f7472o0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        n v9 = this.f7468k0.v();
        if (com.google.android.material.datepicker.k.G2(contextThemeWrapper)) {
            i10 = x3.h.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = x3.h.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View inflate = cloneInContext.inflate(i10, viewGroup, false);
        inflate.setMinimumHeight(r2(M1()));
        GridView gridView = (GridView) inflate.findViewById(x3.f.mtrl_calendar_days_of_week);
        v0.r0(gridView, new c());
        int l10 = this.f7468k0.l();
        gridView.setAdapter((ListAdapter) (l10 > 0 ? new com.google.android.material.datepicker.h(l10) : new com.google.android.material.datepicker.h()));
        gridView.setNumColumns(v9.f7518h);
        gridView.setEnabled(false);
        this.f7474q0 = (RecyclerView) inflate.findViewById(x3.f.mtrl_calendar_months);
        this.f7474q0.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f7474q0.setTag(f7462v0);
        p pVar = new p(contextThemeWrapper, this.f7467j0, this.f7468k0, this.f7469l0, new e());
        this.f7474q0.setAdapter(pVar);
        int integer = contextThemeWrapper.getResources().getInteger(x3.g.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(x3.f.mtrl_calendar_year_selector_frame);
        this.f7473p0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f7473p0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f7473p0.setAdapter(new v(this));
            this.f7473p0.h(l2());
        }
        if (inflate.findViewById(x3.f.month_navigation_fragment_toggle) != null) {
            k2(inflate, pVar);
        }
        if (!com.google.android.material.datepicker.k.G2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f7474q0);
        }
        this.f7474q0.g1(pVar.x(this.f7470m0));
        x2();
        return inflate;
    }

    @Override // com.google.android.material.datepicker.r
    public boolean b2(q<S> qVar) {
        return super.b2(qVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f7466i0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f7467j0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f7468k0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f7469l0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f7470m0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.a m2() {
        return this.f7468k0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.c n2() {
        return this.f7472o0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n o2() {
        return this.f7470m0;
    }

    public com.google.android.material.datepicker.d<S> p2() {
        return this.f7467j0;
    }

    LinearLayoutManager s2() {
        return (LinearLayoutManager) this.f7474q0.getLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v2(n nVar) {
        RecyclerView recyclerView;
        int i10;
        p pVar = (p) this.f7474q0.getAdapter();
        int x9 = pVar.x(nVar);
        int x10 = x9 - pVar.x(this.f7470m0);
        boolean z9 = Math.abs(x10) > 3;
        boolean z10 = x10 > 0;
        this.f7470m0 = nVar;
        if (!z9 || !z10) {
            if (z9) {
                recyclerView = this.f7474q0;
                i10 = x9 + 3;
            }
            u2(x9);
        }
        recyclerView = this.f7474q0;
        i10 = x9 - 3;
        recyclerView.g1(i10);
        u2(x9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w2(l lVar) {
        this.f7471n0 = lVar;
        if (lVar == l.YEAR) {
            this.f7473p0.getLayoutManager().D1(((v) this.f7473p0.getAdapter()).w(this.f7470m0.f7517g));
            this.f7477t0.setVisibility(0);
            this.f7478u0.setVisibility(8);
            this.f7475r0.setVisibility(8);
            this.f7476s0.setVisibility(8);
        } else if (lVar == l.DAY) {
            this.f7477t0.setVisibility(8);
            this.f7478u0.setVisibility(0);
            this.f7475r0.setVisibility(0);
            this.f7476s0.setVisibility(0);
            v2(this.f7470m0);
        }
    }

    void y2() {
        l lVar = this.f7471n0;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            w2(l.DAY);
        } else if (lVar == l.DAY) {
            w2(lVar2);
        }
    }
}
