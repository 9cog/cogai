package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class g5 extends x1 {

    /* renamed from: e  reason: collision with root package name */
    final k5 f6552e;

    /* renamed from: f  reason: collision with root package name */
    z1 f6553f = b();

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ m5 f6554g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g5(m5 m5Var) {
        this.f6554g = m5Var;
        this.f6552e = new k5(m5Var, null);
    }

    private final z1 b() {
        k5 k5Var = this.f6552e;
        if (k5Var.hasNext()) {
            return k5Var.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6553f != null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.z1
    public final byte zza() {
        z1 z1Var = this.f6553f;
        if (z1Var != null) {
            byte zza = z1Var.zza();
            if (!this.f6553f.hasNext()) {
                this.f6553f = b();
            }
            return zza;
        }
        throw new NoSuchElementException();
    }
}
