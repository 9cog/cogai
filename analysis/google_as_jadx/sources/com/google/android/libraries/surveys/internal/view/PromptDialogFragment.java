package com.google.android.libraries.surveys.internal.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PromptDialogFragment extends w implements keg {
    private final keh ae = new keh(this);

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.ae.l(viewGroup);
    }

    @Override // defpackage.ac
    public final void T() {
        this.ae.d();
        super.T();
    }

    @Override // defpackage.ac
    public final void V() {
        super.V();
        this.ae.e(this.P);
    }

    @Override // defpackage.w, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        this.ae.k();
    }

    @Override // defpackage.keg
    public final /* bridge */ /* synthetic */ Activity getActivity() {
        return super.C();
    }
}
