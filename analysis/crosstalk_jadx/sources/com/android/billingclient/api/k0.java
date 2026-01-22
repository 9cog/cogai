package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.p6;
/* loaded from: classes.dex */
final class k0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6157a;

    /* renamed from: b  reason: collision with root package name */
    private i2.f f6158b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(Context context) {
        try {
            k2.t.f(context);
            this.f6158b = k2.t.c().g(com.google.android.datatransport.cct.a.f6278g).a("PLAY_BILLING_LIBRARY", p6.class, i2.b.b("proto"), new i2.e() { // from class: c2.j0
                @Override // i2.e
                public final Object apply(Object obj) {
                    return ((p6) obj).h();
                }
            });
        } catch (Throwable unused) {
            this.f6157a = true;
        }
    }

    public final void a(p6 p6Var) {
        String str;
        if (this.f6157a) {
            str = "Skipping logging since initialization failed.";
        } else {
            try {
                this.f6158b.a(i2.c.d(p6Var));
                return;
            } catch (Throwable unused) {
                str = "logging failed.";
            }
        }
        com.google.android.gms.internal.play_billing.b0.k("BillingLogger", str);
    }
}
