package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class y0 extends b1 {

    /* renamed from: j  reason: collision with root package name */
    private final int f6968j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(byte[] bArr, int i10, int i11) {
        super(bArr);
        f1.y(0, i11, bArr.length);
        this.f6968j = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.b1
    protected final int C() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.b1, com.google.android.gms.internal.play_billing.f1
    public final byte g(int i10) {
        int i11 = this.f6968j;
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
        return this.f6774i[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.b1, com.google.android.gms.internal.play_billing.f1
    public final byte m(int i10) {
        return this.f6774i[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.b1, com.google.android.gms.internal.play_billing.f1
    public final int o() {
        return this.f6968j;
    }
}
