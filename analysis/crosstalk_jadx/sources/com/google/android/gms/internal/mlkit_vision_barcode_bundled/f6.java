package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class f6 {

    /* renamed from: f  reason: collision with root package name */
    private static final f6 f6541f = new f6(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    private int f6542a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f6543b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f6544c;

    /* renamed from: d  reason: collision with root package name */
    private int f6545d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6546e;

    private f6() {
        this(0, new int[8], new Object[8], true);
    }

    private f6(int i10, int[] iArr, Object[] objArr, boolean z9) {
        this.f6545d = -1;
        this.f6542a = i10;
        this.f6543b = iArr;
        this.f6544c = objArr;
        this.f6546e = z9;
    }

    public static f6 c() {
        return f6541f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f6 e(f6 f6Var, f6 f6Var2) {
        int i10 = f6Var.f6542a + f6Var2.f6542a;
        int[] copyOf = Arrays.copyOf(f6Var.f6543b, i10);
        System.arraycopy(f6Var2.f6543b, 0, copyOf, f6Var.f6542a, f6Var2.f6542a);
        Object[] copyOf2 = Arrays.copyOf(f6Var.f6544c, i10);
        System.arraycopy(f6Var2.f6544c, 0, copyOf2, f6Var.f6542a, f6Var2.f6542a);
        return new f6(i10, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f6 f() {
        return new f6(0, new int[8], new Object[8], true);
    }

    private final void m(int i10) {
        int[] iArr = this.f6543b;
        if (i10 > iArr.length) {
            int i11 = this.f6542a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f6543b = Arrays.copyOf(iArr, i10);
            this.f6544c = Arrays.copyOf(this.f6544c, i10);
        }
    }

    public final int a() {
        int B;
        int A;
        int i10;
        int i11 = this.f6545d;
        if (i11 == -1) {
            int i12 = 0;
            for (int i13 = 0; i13 < this.f6542a; i13++) {
                int i14 = this.f6543b[i13];
                int i15 = i14 >>> 3;
                int i16 = i14 & 7;
                if (i16 != 0) {
                    if (i16 == 1) {
                        ((Long) this.f6544c[i13]).longValue();
                        i10 = n2.A(i15 << 3) + 8;
                    } else if (i16 == 2) {
                        int i17 = n2.f6602d;
                        int s9 = ((f2) this.f6544c[i13]).s();
                        i10 = n2.A(i15 << 3) + n2.A(s9) + s9;
                    } else if (i16 == 3) {
                        int i18 = i15 << 3;
                        int i19 = n2.f6602d;
                        B = ((f6) this.f6544c[i13]).a();
                        int A2 = n2.A(i18);
                        A = A2 + A2;
                    } else if (i16 != 5) {
                        throw new IllegalStateException(s3.a());
                    } else {
                        ((Integer) this.f6544c[i13]).intValue();
                        i10 = n2.A(i15 << 3) + 4;
                    }
                    i12 += i10;
                } else {
                    int i20 = i15 << 3;
                    B = n2.B(((Long) this.f6544c[i13]).longValue());
                    A = n2.A(i20);
                }
                i10 = A + B;
                i12 += i10;
            }
            this.f6545d = i12;
            return i12;
        }
        return i11;
    }

    public final int b() {
        int i10 = this.f6545d;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.f6542a; i12++) {
                int i13 = n2.f6602d;
                int s9 = ((f2) this.f6544c[i12]).s();
                int A = n2.A(s9) + s9;
                int A2 = n2.A(16);
                int A3 = n2.A(this.f6543b[i12] >>> 3);
                int A4 = n2.A(8);
                i11 += A4 + A4 + A2 + A3 + n2.A(24) + A;
            }
            this.f6545d = i11;
            return i11;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final f6 d(f6 f6Var) {
        if (f6Var.equals(f6541f)) {
            return this;
        }
        g();
        int i10 = this.f6542a + f6Var.f6542a;
        m(i10);
        System.arraycopy(f6Var.f6543b, 0, this.f6543b, this.f6542a, f6Var.f6542a);
        System.arraycopy(f6Var.f6544c, 0, this.f6544c, this.f6542a, f6Var.f6542a);
        this.f6542a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof f6)) {
            f6 f6Var = (f6) obj;
            int i10 = this.f6542a;
            if (i10 == f6Var.f6542a) {
                int[] iArr = this.f6543b;
                int[] iArr2 = f6Var.f6543b;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        Object[] objArr = this.f6544c;
                        Object[] objArr2 = f6Var.f6544c;
                        int i12 = this.f6542a;
                        for (int i13 = 0; i13 < i12; i13++) {
                            if (objArr[i13].equals(objArr2[i13])) {
                            }
                        }
                        return true;
                    } else if (iArr[i11] != iArr2[i11]) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            return false;
        }
        return false;
    }

    final void g() {
        if (!this.f6546e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f6546e) {
            this.f6546e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f6542a;
        int i11 = i10 + 527;
        int[] iArr = this.f6543b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 * 31) + i13;
        Object[] objArr = this.f6544c;
        int i16 = this.f6542a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return (i15 * 31) + i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f6542a; i11++) {
            v4.b(sb, i10, String.valueOf(this.f6543b[i11] >>> 3), this.f6544c[i11]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(int i10, Object obj) {
        g();
        m(this.f6542a + 1);
        int[] iArr = this.f6543b;
        int i11 = this.f6542a;
        iArr[i11] = i10;
        this.f6544c[i11] = obj;
        this.f6542a = i11 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(x6 x6Var) {
        for (int i10 = 0; i10 < this.f6542a; i10++) {
            x6Var.G(this.f6543b[i10] >>> 3, this.f6544c[i10]);
        }
    }

    public final void l(x6 x6Var) {
        if (this.f6542a != 0) {
            for (int i10 = 0; i10 < this.f6542a; i10++) {
                int i11 = this.f6543b[i10];
                Object obj = this.f6544c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    x6Var.h(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    x6Var.u(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    x6Var.w(i13, (f2) obj);
                } else if (i12 == 3) {
                    x6Var.N(i13);
                    ((f6) obj).l(x6Var);
                    x6Var.d(i13);
                } else if (i12 != 5) {
                    throw new RuntimeException(s3.a());
                } else {
                    x6Var.f(i13, ((Integer) obj).intValue());
                }
            }
        }
    }
}
