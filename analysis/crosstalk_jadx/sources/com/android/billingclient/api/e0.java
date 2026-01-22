package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.z6;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e0 extends z6 {

    /* renamed from: f  reason: collision with root package name */
    final c2.d f6023f;

    /* renamed from: g  reason: collision with root package name */
    final h0 f6024g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ e0(c2.d dVar, h0 h0Var, c2.y yVar) {
        this.f6023f = dVar;
        this.f6024g = h0Var;
    }

    @Override // com.google.android.gms.internal.play_billing.a7
    public final void d(Bundle bundle) {
        if (bundle == null) {
            h0 h0Var = this.f6024g;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(67, 14, hVar));
            this.f6023f.a(hVar);
            return;
        }
        int b10 = com.google.android.gms.internal.play_billing.b0.b(bundle, "BillingClient");
        h a10 = i0.a(b10, com.google.android.gms.internal.play_billing.b0.g(bundle, "BillingClient"));
        if (b10 != 0) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + b10);
            this.f6024g.e(g0.b(23, 14, a10));
        }
        this.f6023f.a(a10);
    }
}
