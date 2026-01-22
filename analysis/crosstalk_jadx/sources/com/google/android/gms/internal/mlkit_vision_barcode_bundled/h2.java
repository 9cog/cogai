package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
final class h2 extends j2 {

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f6556b;

    /* renamed from: c  reason: collision with root package name */
    private int f6557c;

    /* renamed from: d  reason: collision with root package name */
    private int f6558d;

    /* renamed from: e  reason: collision with root package name */
    private int f6559e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h2(byte[] bArr, int i10, int i11, boolean z9, g2 g2Var) {
        super(null);
        this.f6559e = Integer.MAX_VALUE;
        this.f6556b = bArr;
        this.f6557c = 0;
    }

    public final int c(int i10) {
        int i11 = this.f6559e;
        this.f6559e = 0;
        int i12 = this.f6557c + this.f6558d;
        this.f6557c = i12;
        if (i12 > 0) {
            this.f6558d = i12;
            this.f6557c = i12 - i12;
        } else {
            this.f6558d = 0;
        }
        return i11;
    }
}
