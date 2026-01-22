package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class h1 extends j1 {

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f6812b;

    /* renamed from: c  reason: collision with root package name */
    private int f6813c;

    /* renamed from: d  reason: collision with root package name */
    private int f6814d;

    /* renamed from: e  reason: collision with root package name */
    private int f6815e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h1(byte[] bArr, int i10, int i11, boolean z9, g1 g1Var) {
        super(null);
        this.f6815e = Integer.MAX_VALUE;
        this.f6812b = bArr;
        this.f6813c = 0;
    }

    public final int c(int i10) {
        int i11 = this.f6815e;
        this.f6815e = 0;
        int i12 = this.f6813c + this.f6814d;
        this.f6813c = i12;
        if (i12 > 0) {
            this.f6814d = i12;
            this.f6813c = i12 - i12;
        } else {
            this.f6814d = 0;
        }
        return i11;
    }
}
