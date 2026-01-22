package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j0 implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private final h0 f6409e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ k0 f6410f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(k0 k0Var, h0 h0Var) {
        this.f6410f = k0Var;
        this.f6409e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6410f.f6413f) {
            y2.a b10 = this.f6409e.b();
            if (b10.e()) {
                k0 k0Var = this.f6410f;
                k0Var.f6341e.startActivityForResult(GoogleApiActivity.a(k0Var.b(), (PendingIntent) b3.r.k(b10.d()), this.f6409e.a(), false), 1);
                return;
            }
            k0 k0Var2 = this.f6410f;
            if (k0Var2.f6416i.b(k0Var2.b(), b10.b(), null) != null) {
                k0 k0Var3 = this.f6410f;
                k0Var3.f6416i.v(k0Var3.b(), k0Var3.f6341e, b10.b(), 2, this.f6410f);
            } else if (b10.b() != 18) {
                this.f6410f.l(b10, this.f6409e.a());
            } else {
                k0 k0Var4 = this.f6410f;
                Dialog q10 = k0Var4.f6416i.q(k0Var4.b(), k0Var4);
                k0 k0Var5 = this.f6410f;
                k0Var5.f6416i.r(k0Var5.b().getApplicationContext(), new i0(this, q10));
            }
        }
    }
}
