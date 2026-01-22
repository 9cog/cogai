package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;
/* loaded from: classes.dex */
public final class d0 extends b0 {

    /* renamed from: c  reason: collision with root package name */
    public final a3.v f6373c;

    public d0(a3.v vVar, w3.m mVar) {
        super(3, mVar);
        this.f6373c = vVar;
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final /* bridge */ /* synthetic */ void d(j jVar, boolean z9) {
    }

    @Override // a3.r
    public final boolean f(r rVar) {
        return this.f6373c.f96a.f();
    }

    @Override // a3.r
    public final y2.c[] g(r rVar) {
        return this.f6373c.f96a.c();
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void h(r rVar) {
        this.f6373c.f96a.d(rVar.w(), this.f6367b);
        c.a b10 = this.f6373c.f96a.b();
        if (b10 != null) {
            rVar.y().put(b10, this.f6373c);
        }
    }
}
