package com.google.android.gms.internal.play_billing;

import com.google.android.libraries.barhopper.RecognitionOptions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class k1 extends n1 {

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f6834d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6835e;

    /* renamed from: f  reason: collision with root package name */
    private int f6836f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k1(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f6834d = bArr;
        this.f6836f = 0;
        this.f6835e = i11;
    }

    public final void A(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, 0, this.f6834d, this.f6836f, i11);
            this.f6836f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), Integer.valueOf(i11)), e10);
        }
    }

    public final void B(String str) {
        int i10 = this.f6836f;
        try {
            int w9 = n1.w(str.length() * 3);
            int w10 = n1.w(str.length());
            if (w10 != w9) {
                q(e5.c(str));
                byte[] bArr = this.f6834d;
                int i11 = this.f6836f;
                this.f6836f = e5.b(str, bArr, i11, this.f6835e - i11);
                return;
            }
            int i12 = i10 + w10;
            this.f6836f = i12;
            int b10 = e5.b(str, this.f6834d, i12, this.f6835e - i12);
            this.f6836f = i10;
            q((b10 - i10) - w10);
            this.f6836f = b10;
        } catch (d5 e10) {
            this.f6836f = i10;
            a(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new l1(e11);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final int c() {
        return this.f6835e - this.f6836f;
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void d(byte b10) {
        try {
            byte[] bArr = this.f6834d;
            int i10 = this.f6836f;
            this.f6836f = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void e(int i10, boolean z9) {
        q(i10 << 3);
        d(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void f(int i10, f1 f1Var) {
        q((i10 << 3) | 2);
        q(f1Var.o());
        f1Var.w(this);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void g(int i10, int i11) {
        q((i10 << 3) | 5);
        h(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void h(int i10) {
        try {
            byte[] bArr = this.f6834d;
            int i11 = this.f6836f;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f6836f = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void i(int i10, long j10) {
        q((i10 << 3) | 1);
        j(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void j(long j10) {
        try {
            byte[] bArr = this.f6834d;
            int i10 = this.f6836f;
            int i11 = i10 + 1;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f6836f = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void k(int i10, int i11) {
        q(i10 << 3);
        l(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void l(int i10) {
        if (i10 >= 0) {
            q(i10);
        } else {
            s(i10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void m(byte[] bArr, int i10, int i11) {
        A(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void n(int i10, String str) {
        q((i10 << 3) | 2);
        B(str);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void o(int i10, int i11) {
        q((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void p(int i10, int i11) {
        q(i10 << 3);
        q(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void q(int i10) {
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.f6834d;
                int i11 = this.f6836f;
                this.f6836f = i11 + 1;
                bArr[i11] = (byte) ((i10 | RecognitionOptions.ITF) & 255);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), 1), e10);
            }
        }
        byte[] bArr2 = this.f6834d;
        int i12 = this.f6836f;
        this.f6836f = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void r(int i10, long j10) {
        q(i10 << 3);
        s(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void s(long j10) {
        boolean z9;
        z9 = n1.f6859c;
        if (!z9 || this.f6835e - this.f6836f < 10) {
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f6834d;
                    int i10 = this.f6836f;
                    this.f6836f = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | RecognitionOptions.ITF) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new l1(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f6836f), Integer.valueOf(this.f6835e), 1), e10);
                }
            }
            byte[] bArr2 = this.f6834d;
            int i11 = this.f6836f;
            this.f6836f = i11 + 1;
            bArr2[i11] = (byte) j10;
            return;
        }
        while (true) {
            int i12 = (int) j10;
            if ((j10 & (-128)) == 0) {
                byte[] bArr3 = this.f6834d;
                int i13 = this.f6836f;
                this.f6836f = i13 + 1;
                y4.s(bArr3, i13, (byte) i12);
                return;
            }
            byte[] bArr4 = this.f6834d;
            int i14 = this.f6836f;
            this.f6836f = i14 + 1;
            y4.s(bArr4, i14, (byte) ((i12 | RecognitionOptions.ITF) & 255));
            j10 >>>= 7;
        }
    }
}
