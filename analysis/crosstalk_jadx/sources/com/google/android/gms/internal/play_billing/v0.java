package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class v0 extends x0 {

    /* renamed from: e  reason: collision with root package name */
    private int f6948e = 0;

    /* renamed from: f  reason: collision with root package name */
    private final int f6949f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ f1 f6950g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v0(f1 f1Var) {
        this.f6950g = f1Var;
        this.f6949f = f1Var.o();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6948e < this.f6949f;
    }

    @Override // com.google.android.gms.internal.play_billing.z0
    public final byte zza() {
        int i10 = this.f6948e;
        if (i10 < this.f6949f) {
            this.f6948e = i10 + 1;
            return this.f6950g.m(i10);
        }
        throw new NoSuchElementException();
    }
}
