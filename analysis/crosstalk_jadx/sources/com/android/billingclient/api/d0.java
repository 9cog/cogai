package com.android.billingclient.api;

import android.os.Bundle;
import com.android.billingclient.api.h;
import com.google.android.gms.internal.play_billing.x6;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d0 extends x6 {

    /* renamed from: f  reason: collision with root package name */
    final c2.h f5991f;

    /* renamed from: g  reason: collision with root package name */
    final h0 f5992g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ d0(c2.h hVar, h0 h0Var, c2.x xVar) {
        this.f5991f = hVar;
        this.f5992g = h0Var;
    }

    @Override // com.google.android.gms.internal.play_billing.y6
    public final void d(Bundle bundle) {
        if (bundle == null) {
            h0 h0Var = this.f5992g;
            h hVar = i0.f6121j;
            h0Var.e(g0.b(63, 13, hVar));
            this.f5991f.a(hVar, null);
            return;
        }
        int b10 = com.google.android.gms.internal.play_billing.b0.b(bundle, "BillingClient");
        String g10 = com.google.android.gms.internal.play_billing.b0.g(bundle, "BillingClient");
        h.a c10 = h.c();
        c10.c(b10);
        c10.b(g10);
        if (b10 != 0) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "getBillingConfig() failed. Response code: " + b10);
            h a10 = c10.a();
            this.f5992g.e(g0.b(23, 13, a10));
            this.f5991f.a(a10, null);
        } else if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.b0.k("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            c10.c(6);
            h a11 = c10.a();
            this.f5992g.e(g0.b(64, 13, a11));
            this.f5991f.a(a11, null);
        } else {
            try {
                this.f5991f.a(c10.a(), new f(bundle.getString("BILLING_CONFIG")));
            } catch (JSONException e10) {
                com.google.android.gms.internal.play_billing.b0.l("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
                h0 h0Var2 = this.f5992g;
                h hVar2 = i0.f6121j;
                h0Var2.e(g0.b(65, 13, hVar2));
                this.f5991f.a(hVar2, null);
            }
        }
    }
}
