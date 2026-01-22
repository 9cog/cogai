package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m5 extends f2 {

    /* renamed from: n  reason: collision with root package name */
    static final int[] f6592n = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: i  reason: collision with root package name */
    private final int f6593i;

    /* renamed from: j  reason: collision with root package name */
    private final f2 f6594j;

    /* renamed from: k  reason: collision with root package name */
    private final f2 f6595k;

    /* renamed from: l  reason: collision with root package name */
    private final int f6596l;

    /* renamed from: m  reason: collision with root package name */
    private final int f6597m;

    private m5(f2 f2Var, f2 f2Var2) {
        this.f6594j = f2Var;
        this.f6595k = f2Var2;
        int s9 = f2Var.s();
        this.f6596l = s9;
        this.f6593i = s9 + f2Var2.s();
        this.f6597m = Math.max(f2Var.v(), f2Var2.v()) + 1;
    }

    private static f2 N(f2 f2Var, f2 f2Var2) {
        int s9 = f2Var.s();
        int s10 = f2Var2.s();
        byte[] bArr = new byte[s9 + s10];
        f2Var.L(bArr, 0, 0, s9);
        f2Var2.L(bArr, 0, s9, s10);
        return new b2(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int O(int i10) {
        int[] iArr = f6592n;
        int length = iArr.length;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f2 R(f2 f2Var, f2 f2Var2) {
        if (f2Var2.s() == 0) {
            return f2Var;
        }
        if (f2Var.s() == 0) {
            return f2Var2;
        }
        int s9 = f2Var.s() + f2Var2.s();
        if (s9 < 128) {
            return N(f2Var, f2Var2);
        }
        if (f2Var instanceof m5) {
            m5 m5Var = (m5) f2Var;
            if (m5Var.f6595k.s() + f2Var2.s() < 128) {
                return new m5(m5Var.f6594j, N(m5Var.f6595k, f2Var2));
            } else if (m5Var.f6594j.v() > m5Var.f6595k.v() && m5Var.f6597m > f2Var2.v()) {
                return new m5(m5Var.f6594j, new m5(m5Var.f6595k, f2Var2));
            }
        }
        return s9 >= O(Math.max(f2Var.v(), f2Var2.v()) + 1) ? new m5(f2Var, f2Var2) : i5.a(new i5(null), f2Var, f2Var2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    protected final String A(Charset charset) {
        return new String(M(), charset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final void B(u1 u1Var) {
        this.f6594j.B(u1Var);
        this.f6595k.B(u1Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final boolean C() {
        int y9 = this.f6594j.y(0, 0, this.f6596l);
        f2 f2Var = this.f6595k;
        return f2Var.y(y9, 0, f2Var.s()) == 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final z1 F() {
        return new g5(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        if (this.f6593i != f2Var.s()) {
            return false;
        }
        if (this.f6593i == 0) {
            return true;
        }
        int E = E();
        int E2 = f2Var.E();
        if (E != 0 && E2 != 0 && E != E2) {
            return false;
        }
        k5 k5Var = new k5(this, null);
        a2 next = k5Var.next();
        k5 k5Var2 = new k5(f2Var, null);
        a2 next2 = k5Var2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int s9 = next.s() - i10;
            int s10 = next2.s() - i11;
            int min = Math.min(s9, s10);
            if (!(i10 == 0 ? next.N(next2, i11, min) : next2.N(next, i10, min))) {
                return false;
            }
            i12 += min;
            int i13 = this.f6593i;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == s9) {
                next = k5Var.next();
                i10 = 0;
            } else {
                i10 += min;
            }
            if (min == s10) {
                next2 = k5Var2.next();
                i11 = 0;
            } else {
                i11 += min;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final byte g(int i10) {
        f2.K(i10, this.f6593i);
        return m(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new g5(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final byte m(int i10) {
        int i11 = this.f6596l;
        return i10 < i11 ? this.f6594j.m(i10) : this.f6595k.m(i10 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int s() {
        return this.f6593i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final void u(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f6596l;
        if (i13 <= i14) {
            this.f6594j.u(bArr, i10, i11, i12);
        } else if (i10 >= i14) {
            this.f6595k.u(bArr, i10 - i14, i11, i12);
        } else {
            int i15 = i14 - i10;
            this.f6594j.u(bArr, i10, i11, i15);
            this.f6595k.u(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int v() {
        return this.f6597m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final boolean w() {
        return this.f6593i >= O(this.f6597m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int x(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f6596l;
        if (i13 <= i14) {
            return this.f6594j.x(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f6595k.x(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f6595k.x(this.f6594j.x(i10, i11, i15), 0, i12 - i15);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final int y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f6596l;
        if (i13 <= i14) {
            return this.f6594j.y(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f6595k.y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f6595k.y(this.f6594j.y(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2
    public final f2 z(int i10, int i11) {
        int D = f2.D(i10, i11, this.f6593i);
        if (D == 0) {
            return f2.f6535f;
        }
        if (D == this.f6593i) {
            return this;
        }
        int i12 = this.f6596l;
        if (i11 <= i12) {
            return this.f6594j.z(i10, i11);
        }
        if (i10 >= i12) {
            return this.f6595k.z(i10 - i12, i11 - i12);
        }
        f2 f2Var = this.f6594j;
        return new m5(f2Var.z(i10, f2Var.s()), this.f6595k.z(0, i11 - this.f6596l));
    }
}
