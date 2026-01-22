package com.google.android.gms.common.api.internal;

import android.app.Activity;
/* loaded from: classes.dex */
public final class k extends k0 {

    /* renamed from: j  reason: collision with root package name */
    private final l0.b f6411j;

    /* renamed from: k  reason: collision with root package name */
    private final b f6412k;

    k(a3.f fVar, b bVar, y2.d dVar) {
        super(fVar, dVar);
        this.f6411j = new l0.b();
        this.f6412k = bVar;
        this.f6341e.j("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, b bVar, a3.b bVar2) {
        a3.f d10 = LifecycleCallback.d(activity);
        k kVar = (k) d10.q("ConnectionlessLifecycleHelper", k.class);
        if (kVar == null) {
            kVar = new k(d10, bVar, y2.d.m());
        }
        b3.r.l(bVar2, "ApiKey cannot be null");
        kVar.f6411j.add(bVar2);
        bVar.a(kVar);
    }

    private final void v() {
        if (this.f6411j.isEmpty()) {
            return;
        }
        this.f6412k.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.k0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.k0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f6412k.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.k0
    protected final void m(y2.a aVar, int i10) {
        this.f6412k.D(aVar, i10);
    }

    @Override // com.google.android.gms.common.api.internal.k0
    protected final void n() {
        this.f6412k.E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final l0.b t() {
        return this.f6411j;
    }
}
