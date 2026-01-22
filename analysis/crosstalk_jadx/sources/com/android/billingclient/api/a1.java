package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5960a;

    /* renamed from: b  reason: collision with root package name */
    private final c2.o f5961b;

    /* renamed from: c  reason: collision with root package name */
    private final c2.c f5962c;

    /* renamed from: d  reason: collision with root package name */
    private final c2.r f5963d;

    /* renamed from: e  reason: collision with root package name */
    private final h0 f5964e;

    /* renamed from: f  reason: collision with root package name */
    private final z0 f5965f = new z0(this, true);

    /* renamed from: g  reason: collision with root package name */
    private final z0 f5966g = new z0(this, false);

    /* renamed from: h  reason: collision with root package name */
    private boolean f5967h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(Context context, c2.o oVar, c2.k0 k0Var, c2.c cVar, c2.r rVar, h0 h0Var) {
        this.f5960a = context;
        this.f5961b = oVar;
        this.f5962c = cVar;
        this.f5963d = rVar;
        this.f5964e = h0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final c2.o d() {
        return this.f5961b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        this.f5965f.b(this.f5960a);
        this.f5966g.b(this.f5960a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(boolean z9) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f5967h = z9;
        this.f5966g.a(this.f5960a, intentFilter2);
        if (this.f5967h) {
            y0.a(this.f5960a);
        }
        this.f5965f.a(this.f5960a, intentFilter);
    }
}
