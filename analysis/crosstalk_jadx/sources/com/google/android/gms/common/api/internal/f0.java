package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;
/* loaded from: classes.dex */
public final class f0 extends b0 {

    /* renamed from: c  reason: collision with root package name */
    public final c.a f6391c;

    public f0(c.a aVar, w3.m mVar) {
        super(4, mVar);
        this.f6391c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final /* bridge */ /* synthetic */ void d(j jVar, boolean z9) {
    }

    @Override // a3.r
    public final boolean f(r rVar) {
        a3.v vVar = (a3.v) rVar.y().get(this.f6391c);
        return vVar != null && vVar.f96a.f();
    }

    @Override // a3.r
    public final y2.c[] g(r rVar) {
        a3.v vVar = (a3.v) rVar.y().get(this.f6391c);
        if (vVar == null) {
            return null;
        }
        return vVar.f96a.c();
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void h(r rVar) {
        a3.v vVar = (a3.v) rVar.y().remove(this.f6391c);
        if (vVar == null) {
            this.f6367b.e(Boolean.FALSE);
            return;
        }
        vVar.f97b.b(rVar.w(), this.f6367b);
        vVar.f96a.a();
    }
}
