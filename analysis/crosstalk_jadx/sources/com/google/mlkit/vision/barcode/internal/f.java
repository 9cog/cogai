package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import q3.di;
import q3.rh;
/* loaded from: classes.dex */
public final class f extends x5.e {

    /* renamed from: b  reason: collision with root package name */
    private final x5.i f8187b;

    public f(x5.i iVar) {
        this.f8187b = iVar;
    }

    @Override // x5.e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        z5.b bVar = (z5.b) obj;
        Context b10 = this.f8187b.b();
        rh b11 = di.b(b.d());
        return new i(this.f8187b, bVar, (k.c(b10) || y2.e.f().a(b10) >= 204500000) ? new k(b10, bVar, b11) : new l(b10, bVar, b11), b11);
    }
}
