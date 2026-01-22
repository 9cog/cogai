package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
final class r2 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6656a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6657b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r2(Object obj, int i10) {
        this.f6656a = obj;
        this.f6657b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r2) {
            r2 r2Var = (r2) obj;
            return this.f6656a == r2Var.f6656a && this.f6657b == r2Var.f6657b;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6656a) * 65535) + this.f6657b;
    }
}
