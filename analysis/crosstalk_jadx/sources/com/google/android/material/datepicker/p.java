package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.i;
/* loaded from: classes.dex */
class p extends RecyclerView.g<b> {

    /* renamed from: c  reason: collision with root package name */
    private final com.google.android.material.datepicker.a f7530c;

    /* renamed from: d  reason: collision with root package name */
    private final d<?> f7531d;

    /* renamed from: e  reason: collision with root package name */
    private final g f7532e;

    /* renamed from: f  reason: collision with root package name */
    private final i.m f7533f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7534g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f7535e;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f7535e = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f7535e.getAdapter2().r(i10)) {
                p.this.f7533f.a(this.f7535e.getAdapter2().getItem(i10).longValue());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.d0 {

        /* renamed from: t  reason: collision with root package name */
        final TextView f7537t;

        /* renamed from: u  reason: collision with root package name */
        final MaterialCalendarGridView f7538u;

        b(LinearLayout linearLayout, boolean z9) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(x3.f.month_title);
            this.f7537t = textView;
            v0.s0(textView, true);
            this.f7538u = (MaterialCalendarGridView) linearLayout.findViewById(x3.f.month_grid);
            if (z9) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, g gVar, i.m mVar) {
        n v9 = aVar.v();
        n j10 = aVar.j();
        n t9 = aVar.t();
        if (v9.compareTo(t9) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (t9.compareTo(j10) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f7534g = (o.f7522k * i.q2(context)) + (k.G2(context) ? i.q2(context) : 0);
        this.f7530c = aVar;
        this.f7531d = dVar;
        this.f7532e = gVar;
        this.f7533f = mVar;
        s(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f7530c.s();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long d(int i10) {
        return this.f7530c.v().G(i10).F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n v(int i10) {
        return this.f7530c.v().G(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence w(int i10) {
        return v(i10).E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int x(n nVar) {
        return this.f7530c.v().H(nVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: y */
    public void j(b bVar, int i10) {
        n G = this.f7530c.v().G(i10);
        bVar.f7537t.setText(G.E());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f7538u.findViewById(x3.f.month_grid);
        if (materialCalendarGridView.getAdapter2() == null || !G.equals(materialCalendarGridView.getAdapter2().f7524e)) {
            o oVar = new o(G, this.f7531d, this.f7530c, this.f7532e);
            materialCalendarGridView.setNumColumns(G.f7518h);
            materialCalendarGridView.setAdapter((ListAdapter) oVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: z */
    public b l(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(x3.h.mtrl_calendar_month_labeled, viewGroup, false);
        if (k.G2(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f7534g));
            return new b(linearLayout, true);
        }
        return new b(linearLayout, false);
    }
}
