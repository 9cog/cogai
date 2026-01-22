package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class p4 {

    /* renamed from: f  reason: collision with root package name */
    private static final p4 f6889f = new p4(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    private int f6890a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f6891b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f6892c;

    /* renamed from: d  reason: collision with root package name */
    private int f6893d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f6894e;

    private p4() {
        this(0, new int[8], new Object[8], true);
    }

    private p4(int i10, int[] iArr, Object[] objArr, boolean z9) {
        this.f6893d = -1;
        this.f6890a = i10;
        this.f6891b = iArr;
        this.f6892c = objArr;
        this.f6894e = z9;
    }

    public static p4 c() {
        return f6889f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p4 e(p4 p4Var, p4 p4Var2) {
        int i10 = p4Var.f6890a + p4Var2.f6890a;
        int[] copyOf = Arrays.copyOf(p4Var.f6891b, i10);
        System.arraycopy(p4Var2.f6891b, 0, copyOf, p4Var.f6890a, p4Var2.f6890a);
        Object[] copyOf2 = Arrays.copyOf(p4Var.f6892c, i10);
        System.arraycopy(p4Var2.f6892c, 0, copyOf2, p4Var.f6890a, p4Var2.f6890a);
        return new p4(i10, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p4 f() {
        return new p4(0, new int[8], new Object[8], true);
    }

    private final void l(int i10) {
        int[] iArr = this.f6891b;
        if (i10 > iArr.length) {
            int i11 = this.f6890a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f6891b = Arrays.copyOf(iArr, i10);
            this.f6892c = Arrays.copyOf(this.f6892c, i10);
        }
    }

    public final int a() {
        int w9;
        int x9;
        int i10;
        int i11 = this.f6893d;
        if (i11 == -1) {
            int i12 = 0;
            for (int i13 = 0; i13 < this.f6890a; i13++) {
                int i14 = this.f6891b[i13];
                int i15 = i14 >>> 3;
                int i16 = i14 & 7;
                if (i16 != 0) {
                    if (i16 == 1) {
                        ((Long) this.f6892c[i13]).longValue();
                        i10 = n1.w(i15 << 3) + 8;
                    } else if (i16 == 2) {
                        int w10 = n1.w(i15 << 3);
                        int o10 = ((f1) this.f6892c[i13]).o();
                        i10 = w10 + n1.w(o10) + o10;
                    } else if (i16 == 3) {
                        int w11 = n1.w(i15 << 3);
                        w9 = w11 + w11;
                        x9 = ((p4) this.f6892c[i13]).a();
                    } else if (i16 != 5) {
                        throw new IllegalStateException(q2.a());
                    } else {
                        ((Integer) this.f6892c[i13]).intValue();
                        i10 = n1.w(i15 << 3) + 4;
                    }
                    i12 += i10;
                } else {
                    int i17 = i15 << 3;
                    long longValue = ((Long) this.f6892c[i13]).longValue();
                    w9 = n1.w(i17);
                    x9 = n1.x(longValue);
                }
                i10 = w9 + x9;
                i12 += i10;
            }
            this.f6893d = i12;
            return i12;
        }
        return i11;
    }

    public final int b() {
        int i10 = this.f6893d;
        if (i10 == -1) {
            int i11 = 0;
            for (int i12 = 0; i12 < this.f6890a; i12++) {
                int w9 = n1.w(8);
                int w10 = n1.w(16) + n1.w(this.f6891b[i12] >>> 3);
                int w11 = n1.w(24);
                int o10 = ((f1) this.f6892c[i12]).o();
                i11 += w9 + w9 + w10 + w11 + n1.w(o10) + o10;
            }
            this.f6893d = i11;
            return i11;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final p4 d(p4 p4Var) {
        if (p4Var.equals(f6889f)) {
            return this;
        }
        g();
        int i10 = this.f6890a + p4Var.f6890a;
        l(i10);
        System.arraycopy(p4Var.f6891b, 0, this.f6891b, this.f6890a, p4Var.f6890a);
        System.arraycopy(p4Var.f6892c, 0, this.f6892c, this.f6890a, p4Var.f6890a);
        this.f6890a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof p4)) {
            p4 p4Var = (p4) obj;
            int i10 = this.f6890a;
            if (i10 == p4Var.f6890a) {
                int[] iArr = this.f6891b;
                int[] iArr2 = p4Var.f6891b;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        Object[] objArr = this.f6892c;
                        Object[] objArr2 = p4Var.f6892c;
                        int i12 = this.f6890a;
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
        if (!this.f6894e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f6894e) {
            this.f6894e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f6890a;
        int i11 = i10 + 527;
        int[] iArr = this.f6891b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i11 * 31) + i13) * 31;
        Object[] objArr = this.f6892c;
        int i16 = this.f6890a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(StringBuilder sb, int i10) {
        for (int i11 = 0; i11 < this.f6890a; i11++) {
            o3.b(sb, i10, String.valueOf(this.f6891b[i11] >>> 3), this.f6892c[i11]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(int i10, Object obj) {
        g();
        l(this.f6890a + 1);
        int[] iArr = this.f6891b;
        int i11 = this.f6890a;
        iArr[i11] = i10;
        this.f6892c[i11] = obj;
        this.f6890a = i11 + 1;
    }

    public final void k(h5 h5Var) {
        if (this.f6890a != 0) {
            for (int i10 = 0; i10 < this.f6890a; i10++) {
                int i11 = this.f6891b[i10];
                Object obj = this.f6892c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    h5Var.h(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    h5Var.u(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    h5Var.c(i13, (f1) obj);
                } else if (i12 == 3) {
                    h5Var.G(i13);
                    ((p4) obj).k(h5Var);
                    h5Var.d(i13);
                } else if (i12 != 5) {
                    throw new RuntimeException(q2.a());
                } else {
                    h5Var.f(i13, ((Integer) obj).intValue());
                }
            }
        }
    }
}
