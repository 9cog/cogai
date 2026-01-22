package com.google.mlkit.vision.barcode.internal;

import q3.di;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final f f8184a;

    /* renamed from: b  reason: collision with root package name */
    private final x5.d f8185b;

    /* renamed from: c  reason: collision with root package name */
    private final x5.i f8186c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f fVar, x5.d dVar, x5.i iVar) {
        this.f8184a = fVar;
        this.f8185b = dVar;
        this.f8186c = iVar;
    }

    public final BarcodeScannerImpl a() {
        z5.b bVar;
        bVar = BarcodeScannerImpl.f8169q;
        return b(bVar);
    }

    public final BarcodeScannerImpl b(z5.b bVar) {
        return new BarcodeScannerImpl(bVar, (i) this.f8184a.b(bVar), this.f8185b.a(bVar.c()), di.b(b.d()), this.f8186c);
    }
}
