package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class v1 extends x1 {

    /* renamed from: e  reason: collision with root package name */
    private int f6700e = 0;

    /* renamed from: f  reason: collision with root package name */
    private final int f6701f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ f2 f6702g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v1(f2 f2Var) {
        this.f6702g = f2Var;
        this.f6701f = f2Var.s();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6700e < this.f6701f;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.z1
    public final byte zza() {
        int i10 = this.f6700e;
        if (i10 < this.f6701f) {
            this.f6700e = i10 + 1;
            return this.f6702g.m(i10);
        }
        throw new NoSuchElementException();
    }
}
