package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.android.billingclient.api.h;
import com.google.android.gms.internal.play_billing.t5;
/* loaded from: classes.dex */
final class x extends ResultReceiver {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ c2.e f6207e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ e f6208f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(e eVar, Handler handler, c2.e eVar2) {
        super(handler);
        this.f6207e = eVar2;
        this.f6208f = eVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        h0 h0Var;
        h0 h0Var2;
        h.a c10 = h.c();
        c10.c(i10);
        if (i10 != 0) {
            if (bundle == null) {
                h0Var2 = this.f6208f.f6002f;
                h hVar = i0.f6121j;
                h0Var2.e(g0.b(73, 16, hVar));
                this.f6207e.a(hVar);
                return;
            }
            c10.b(com.google.android.gms.internal.play_billing.b0.g(bundle, "BillingClient"));
            int i11 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            h0Var = this.f6208f.f6002f;
            h0Var.e(g0.c(i11 != 0 ? t5.a(i11) : 23, 16, c10.a(), bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS")));
        }
        this.f6207e.a(c10.a());
    }
}
