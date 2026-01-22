package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.i;
import java.util.Calendar;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class v extends RecyclerView.g<b> {

    /* renamed from: c  reason: collision with root package name */
    private final i<?> f7545c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f7546e;

        a(int i10) {
            this.f7546e = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.this.f7545c.v2(v.this.f7545c.m2().f(n.y(this.f7546e, v.this.f7545c.o2().f7516f)));
            v.this.f7545c.w2(i.l.DAY);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.d0 {

        /* renamed from: t  reason: collision with root package name */
        final TextView f7548t;

        b(TextView textView) {
            super(textView);
            this.f7548t = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(i<?> iVar) {
        this.f7545c = iVar;
    }

    private View.OnClickListener v(int i10) {
        return new a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f7545c.m2().w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int w(int i10) {
        return i10 - this.f7545c.m2().v().f7517g;
    }

    int x(int i10) {
        return this.f7545c.m2().v().f7517g + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: y */
    public void j(b bVar, int i10) {
        int x9 = x(i10);
        bVar.f7548t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(x9)));
        TextView textView = bVar.f7548t;
        textView.setContentDescription(e.e(textView.getContext(), x9));
        c n22 = this.f7545c.n2();
        Calendar i11 = u.i();
        com.google.android.material.datepicker.b bVar2 = i11.get(1) == x9 ? n22.f7454f : n22.f7452d;
        for (Long l10 : this.f7545c.p2().q()) {
            i11.setTimeInMillis(l10.longValue());
            if (i11.get(1) == x9) {
                bVar2 = n22.f7453e;
            }
        }
        bVar2.d(bVar.f7548t);
        bVar.f7548t.setOnClickListener(v(x9));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: z */
    public b l(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(x3.h.mtrl_calendar_year, viewGroup, false));
    }
}
