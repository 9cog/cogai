package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class m<S> extends r<S> {

    /* renamed from: i0  reason: collision with root package name */
    private int f7511i0;

    /* renamed from: j0  reason: collision with root package name */
    private d<S> f7512j0;

    /* renamed from: k0  reason: collision with root package name */
    private com.google.android.material.datepicker.a f7513k0;

    /* loaded from: classes.dex */
    class a extends q<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.q
        public void a(S s9) {
            Iterator<q<S>> it = m.this.f7539h0.iterator();
            while (it.hasNext()) {
                it.next().a(s9);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> m<T> d2(d<T> dVar, int i10, com.google.android.material.datepicker.a aVar) {
        m<T> mVar = new m<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        mVar.S1(bundle);
        return mVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        super.L0(bundle);
        if (bundle == null) {
            bundle = P();
        }
        this.f7511i0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f7512j0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f7513k0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f7512j0.k(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f7511i0)), viewGroup, bundle, this.f7513k0, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void h1(Bundle bundle) {
        super.h1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f7511i0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f7512j0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f7513k0);
    }
}
