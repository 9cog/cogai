package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f3 implements w2 {

    /* renamed from: e  reason: collision with root package name */
    final int f6539e;

    /* renamed from: f  reason: collision with root package name */
    final v6 f6540f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3(k3 k3Var, int i10, v6 v6Var, boolean z9, boolean z10) {
        this.f6539e = i10;
        this.f6540f = v6Var;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final w6 b() {
        return this.f6540f.g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final v6 c() {
        return this.f6540f;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f6539e - ((f3) obj).f6539e;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final boolean e() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final y4 l(y4 y4Var, y4 y4Var2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final s4 w(s4 s4Var, t4 t4Var) {
        ((b3) s4Var).n((h3) t4Var);
        return s4Var;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2
    public final int zza() {
        return this.f6539e;
    }
}
