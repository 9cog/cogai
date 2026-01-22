package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o extends BaseAdapter {

    /* renamed from: k  reason: collision with root package name */
    static final int f7522k = u.k().getMaximum(4);

    /* renamed from: l  reason: collision with root package name */
    private static final int f7523l = (u.k().getMaximum(5) + u.k().getMaximum(7)) - 1;

    /* renamed from: e  reason: collision with root package name */
    final n f7524e;

    /* renamed from: f  reason: collision with root package name */
    final d<?> f7525f;

    /* renamed from: g  reason: collision with root package name */
    private Collection<Long> f7526g;

    /* renamed from: h  reason: collision with root package name */
    c f7527h;

    /* renamed from: i  reason: collision with root package name */
    final a f7528i;

    /* renamed from: j  reason: collision with root package name */
    final g f7529j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(n nVar, d<?> dVar, a aVar, g gVar) {
        this.f7524e = nVar;
        this.f7525f = dVar;
        this.f7528i = aVar;
        this.f7529j = gVar;
        this.f7526g = dVar.q();
    }

    private String c(Context context, long j10) {
        return e.a(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f7527h == null) {
            this.f7527h = new c(context);
        }
    }

    private boolean j(long j10) {
        Iterator<Long> it = this.f7525f.q().iterator();
        while (it.hasNext()) {
            if (u.a(j10) == u.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        return u.i().getTimeInMillis() == j10;
    }

    private void o(TextView textView, long j10, int i10) {
        b bVar;
        boolean z9;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String c10 = c(context, j10);
        textView.setContentDescription(c10);
        boolean o10 = this.f7528i.h().o(j10);
        if (o10) {
            textView.setEnabled(true);
            boolean j11 = j(j10);
            textView.setSelected(j11);
            bVar = j11 ? this.f7527h.f7450b : l(j10) ? this.f7527h.f7451c : this.f7527h.f7449a;
            z9 = j11;
        } else {
            textView.setEnabled(false);
            bVar = this.f7527h.f7455g;
            z9 = false;
        }
        g gVar = this.f7529j;
        if (gVar == null || i10 == -1) {
            bVar.d(textView);
            return;
        }
        n nVar = this.f7524e;
        int i11 = nVar.f7517g;
        int i12 = nVar.f7516f;
        ColorStateList a10 = gVar.a(context, i11, i12, i10, o10, z9);
        boolean z10 = z9;
        bVar.e(textView, a10, this.f7529j.h(context, i11, i12, i10, o10, z10));
        Drawable c11 = this.f7529j.c(context, i11, i12, i10, o10, z10);
        Drawable e10 = this.f7529j.e(context, i11, i12, i10, o10, z10);
        Drawable d10 = this.f7529j.d(context, i11, i12, i10, o10, z10);
        boolean z11 = z9;
        textView.setCompoundDrawables(c11, e10, d10, this.f7529j.b(context, i11, i12, i10, o10, z11));
        textView.setContentDescription(this.f7529j.f(context, i11, i12, i10, o10, z11, c10));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (n.z(j10).equals(this.f7524e)) {
            int D = this.f7524e.D(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().a(D) - materialCalendarGridView.getFirstVisiblePosition()), j10, D);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i10) {
        return b() + (i10 - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7524e.B(this.f7528i.l());
    }

    @Override // android.widget.Adapter
    /* renamed from: d */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f7524e.C(n(i10)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    @Override // android.widget.Adapter
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        Long item;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(x3.h.mtrl_calendar_day, viewGroup, false);
        }
        int b10 = i10 - b();
        int i11 = -1;
        if (b10 >= 0) {
            n nVar = this.f7524e;
            if (b10 < nVar.f7519i) {
                int i12 = b10 + 1;
                textView.setTag(nVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i12)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                i11 = i12;
                item = getItem(i10);
                if (item != null) {
                    return textView;
                }
                o(textView, item.longValue(), i11);
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        item = getItem(i10);
        if (item != null) {
        }
    }

    boolean g(long j10) {
        for (w0.d<Long, Long> dVar : this.f7525f.i()) {
            Long l10 = dVar.f15827b;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f7523l;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f7524e.f7518h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(int i10) {
        return i10 % this.f7524e.f7518h == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(int i10) {
        return (i10 + 1) % this.f7524e.f7518h == 0;
    }

    boolean k(long j10) {
        for (w0.d<Long, Long> dVar : this.f7525f.i()) {
            Long l10 = dVar.f15826a;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m() {
        return (b() + this.f7524e.f7519i) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l10 : this.f7526g) {
            p(materialCalendarGridView, l10.longValue());
        }
        d<?> dVar = this.f7525f;
        if (dVar != null) {
            for (Long l11 : dVar.q()) {
                p(materialCalendarGridView, l11.longValue());
            }
            this.f7526g = this.f7525f.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
