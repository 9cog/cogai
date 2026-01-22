package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b1 extends a1 {

    /* renamed from: i  reason: collision with root package name */
    protected final byte[] f6774i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(byte[] bArr) {
        bArr.getClass();
        this.f6774i = bArr;
    }

    protected int C() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof f1) && o() == ((f1) obj).o()) {
            if (o() == 0) {
                return true;
            }
            if (obj instanceof b1) {
                b1 b1Var = (b1) obj;
                int z9 = z();
                int z10 = b1Var.z();
                if (z9 == 0 || z10 == 0 || z9 == z10) {
                    int o10 = o();
                    if (o10 > b1Var.o()) {
                        int o11 = o();
                        throw new IllegalArgumentException("Length too large: " + o10 + o11);
                    } else if (o10 > b1Var.o()) {
                        int o12 = b1Var.o();
                        throw new IllegalArgumentException("Ran off end of other: 0, " + o10 + ", " + o12);
                    } else {
                        byte[] bArr = this.f6774i;
                        byte[] bArr2 = b1Var.f6774i;
                        b1Var.C();
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < o10) {
                            if (bArr[i10] != bArr2[i11]) {
                                return false;
                            }
                            i10++;
                            i11++;
                        }
                        return true;
                    }
                }
                return false;
            }
            return obj.equals(this);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    public byte g(int i10) {
        return this.f6774i[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.f1
    public byte m(int i10) {
        return this.f6774i[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    public int o() {
        return this.f6774i.length;
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    protected final int s(int i10, int i11, int i12) {
        return o2.b(i10, this.f6774i, 0, i12);
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    public final f1 u(int i10, int i11) {
        int y9 = f1.y(0, i11, o());
        return y9 == 0 ? f1.f6798f : new y0(this.f6774i, 0, y9);
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    protected final String v(Charset charset) {
        return new String(this.f6774i, 0, o(), charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.f1
    public final void w(u0 u0Var) {
        ((k1) u0Var).A(this.f6774i, 0, o());
    }

    @Override // com.google.android.gms.internal.play_billing.f1
    public final boolean x() {
        return e5.e(this.f6774i, 0, o());
    }
}
