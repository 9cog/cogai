package com.android.billingclient.api;

import android.os.Bundle;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b0 extends com.google.android.gms.internal.play_billing.c1 {

    /* renamed from: f  reason: collision with root package name */
    final c2.f f5969f;

    /* renamed from: g  reason: collision with root package name */
    final h0 f5970g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ b0(c2.f fVar, h0 h0Var, c2.u uVar) {
        this.f5969f = fVar;
        this.f5970g = h0Var;
    }

    @Override // com.google.android.gms.internal.play_billing.d2
    public final void d(Bundle bundle) {
        if (bundle == null) {
            h0 h0Var = this.f5970g;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(71, 15, hVar));
            this.f5969f.a(hVar, null);
            return;
        }
        int b10 = com.google.android.gms.internal.play_billing.b0.b(bundle, "BillingClient");
        h a10 = i0.a(b10, com.google.android.gms.internal.play_billing.b0.g(bundle, "BillingClient"));
        if (b10 != 0) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + b10);
            this.f5970g.e(g0.b(23, 15, a10));
            this.f5969f.a(a10, null);
            return;
        }
        try {
            this.f5969f.a(a10, new b(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e10);
            h0 h0Var2 = this.f5970g;
            h hVar2 = i0.f6121j;
            h0Var2.e(g0.b(72, 15, hVar2));
            this.f5969f.a(hVar2, null);
        }
    }
}
