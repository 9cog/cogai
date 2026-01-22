package com.google.android.gms.common.api.internal;

import android.app.Dialog;
/* loaded from: classes.dex */
final class i0 extends a3.p {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Dialog f6405a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j0 f6406b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(j0 j0Var, Dialog dialog) {
        this.f6406b = j0Var;
        this.f6405a = dialog;
    }

    @Override // a3.p
    public final void a() {
        this.f6406b.f6410f.o();
        if (this.f6405a.isShowing()) {
            this.f6405a.dismiss();
        }
    }
}
