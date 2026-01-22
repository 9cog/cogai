package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b2 extends a2 {

    /* renamed from: i  reason: collision with root package name */
    protected final byte[] f6499i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b2(byte[] bArr) {
        bArr.getClass();
        this.f6499i = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    protected final String A(Charset charset) {
        return new String(this.f6499i, O(), s(), charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final void B(u1 u1Var) {
        ((k2) u1Var).C(this.f6499i, O(), s());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final boolean C() {
        int O = O();
        return u6.h(this.f6499i, O, s() + O);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    final boolean N(f2 f2Var, int i10, int i11) {
        if (i11 > f2Var.s()) {
            int s9 = s();
            throw new IllegalArgumentException("Length too large: " + i11 + s9);
        }
        int i12 = i10 + i11;
        if (i12 > f2Var.s()) {
            int s10 = f2Var.s();
            throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + s10);
        } else if (f2Var instanceof b2) {
            b2 b2Var = (b2) f2Var;
            byte[] bArr = this.f6499i;
            byte[] bArr2 = b2Var.f6499i;
            int O = O() + i11;
            int O2 = O();
            int O3 = b2Var.O() + i10;
            while (O2 < O) {
                if (bArr[O2] != bArr2[O3]) {
                    return false;
                }
                O2++;
                O3++;
            }
            return true;
        } else {
            return f2Var.z(i10, i12).equals(z(0, i11));
        }
    }

    protected int O() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof f2) && s() == ((f2) obj).s()) {
            if (s() == 0) {
                return true;
            }
            if (obj instanceof b2) {
                b2 b2Var = (b2) obj;
                int E = E();
                int E2 = b2Var.E();
                if (E == 0 || E2 == 0 || E == E2) {
                    return N(b2Var, 0, s());
                }
                return false;
            }
            return obj.equals(this);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public byte g(int i10) {
        return this.f6499i[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public byte m(int i10) {
        return this.f6499i[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public int s() {
        return this.f6499i.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public void u(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f6499i, i10, bArr, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int x(int i10, int i11, int i12) {
        return q3.b(i10, this.f6499i, O() + i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int y(int i10, int i11, int i12) {
        int O = O() + i11;
        return u6.f(i10, this.f6499i, O, i12 + O);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final f2 z(int i10, int i11) {
        int D = f2.D(i10, i11, s());
        return D == 0 ? f2.f6535f : new y1(this.f6499i, O() + i10, D);
    }
}
