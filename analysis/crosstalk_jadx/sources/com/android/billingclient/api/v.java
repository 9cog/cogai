package com.android.billingclient.api;

import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class v implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f6198a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ c2.n f6199b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ e f6200c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(e eVar, String str, c2.n nVar) {
        this.f6198a = str;
        this.f6199b = nVar;
        this.f6200c = eVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        c2.p0 T = e.T(this.f6200c, this.f6198a, 9);
        if (T.b() != null) {
            this.f6199b.a(T.a(), T.b());
            return null;
        }
        this.f6199b.a(T.a(), com.google.android.gms.internal.play_billing.j.A());
        return null;
    }
}
