package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y1 extends b2 {

    /* renamed from: j  reason: collision with root package name */
    private final int f6755j;

    /* renamed from: k  reason: collision with root package name */
    private final int f6756k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y1(byte[] bArr, int i10, int i11) {
        super(bArr);
        f2.D(i10, i10 + i11, bArr.length);
        this.f6755j = i10;
        this.f6756k = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2
    protected final int O() {
        return this.f6755j;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2, com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final byte g(int i10) {
        f2.K(i10, this.f6756k);
        return this.f6499i[this.f6755j + i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2, com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final byte m(int i10) {
        return this.f6499i[this.f6755j + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2, com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int s() {
        return this.f6756k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2, com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final void u(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f6499i, this.f6755j + i10, bArr, i11, i12);
    }
}
