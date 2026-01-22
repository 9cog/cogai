package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
abstract class r<S> extends Fragment {

    /* renamed from: h0  reason: collision with root package name */
    protected final LinkedHashSet<q<S>> f7539h0 = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b2(q<S> qVar) {
        return this.f7539h0.add(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c2() {
        this.f7539h0.clear();
    }
}
