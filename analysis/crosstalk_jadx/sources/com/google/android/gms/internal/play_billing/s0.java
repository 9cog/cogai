package com.google.android.gms.internal.play_billing;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(byte[] bArr, int i10, r0 r0Var) {
        int h10 = h(bArr, i10, r0Var);
        int i11 = r0Var.f6905a;
        if (i11 >= 0) {
            if (i11 <= bArr.length - h10) {
                if (i11 == 0) {
                    r0Var.f6907c = f1.f6798f;
                    return h10;
                }
                r0Var.f6907c = f1.A(bArr, h10, i11);
                return h10 + i11;
            }
            throw q2.g();
        }
        throw q2.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 1] & 255) << 8;
        return ((bArr[i10 + 3] & 255) << 24) | i11 | (bArr[i10] & 255) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(x3 x3Var, byte[] bArr, int i10, int i11, int i12, r0 r0Var) {
        Object b10 = x3Var.b();
        int l10 = l(b10, x3Var, bArr, i10, i11, i12, r0Var);
        x3Var.a(b10);
        r0Var.f6907c = b10;
        return l10;
    }

    static int d(x3 x3Var, byte[] bArr, int i10, int i11, r0 r0Var) {
        Object b10 = x3Var.b();
        int m10 = m(b10, x3Var, bArr, i10, i11, r0Var);
        x3Var.a(b10);
        r0Var.f6907c = b10;
        return m10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(x3 x3Var, int i10, byte[] bArr, int i11, int i12, n2 n2Var, r0 r0Var) {
        int d10 = d(x3Var, bArr, i11, i12, r0Var);
        while (true) {
            n2Var.add(r0Var.f6907c);
            if (d10 >= i12) {
                break;
            }
            int h10 = h(bArr, d10, r0Var);
            if (i10 != r0Var.f6905a) {
                break;
            }
            d10 = d(x3Var, bArr, h10, i12, r0Var);
        }
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(byte[] bArr, int i10, n2 n2Var, r0 r0Var) {
        h2 h2Var = (h2) n2Var;
        int h10 = h(bArr, i10, r0Var);
        int i11 = r0Var.f6905a + h10;
        while (h10 < i11) {
            h10 = h(bArr, h10, r0Var);
            h2Var.d(r0Var.f6905a);
        }
        if (h10 == i11) {
            return h10;
        }
        throw q2.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(int i10, byte[] bArr, int i11, int i12, p4 p4Var, r0 r0Var) {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                int k10 = k(bArr, i11, r0Var);
                p4Var.j(i10, Long.valueOf(r0Var.f6906b));
                return k10;
            } else if (i13 == 1) {
                p4Var.j(i10, Long.valueOf(n(bArr, i11)));
                return i11 + 8;
            } else if (i13 == 2) {
                int h10 = h(bArr, i11, r0Var);
                int i14 = r0Var.f6905a;
                if (i14 >= 0) {
                    if (i14 <= bArr.length - h10) {
                        p4Var.j(i10, i14 == 0 ? f1.f6798f : f1.A(bArr, h10, i14));
                        return h10 + i14;
                    }
                    throw q2.g();
                }
                throw q2.d();
            } else if (i13 != 3) {
                if (i13 == 5) {
                    p4Var.j(i10, Integer.valueOf(b(bArr, i11)));
                    return i11 + 4;
                }
                throw q2.b();
            } else {
                int i15 = (i10 & (-8)) | 4;
                p4 f10 = p4.f();
                int i16 = 0;
                while (true) {
                    if (i11 >= i12) {
                        break;
                    }
                    int h11 = h(bArr, i11, r0Var);
                    int i17 = r0Var.f6905a;
                    i16 = i17;
                    if (i17 == i15) {
                        i11 = h11;
                        break;
                    }
                    int g10 = g(i16, bArr, h11, i12, f10, r0Var);
                    i16 = i17;
                    i11 = g10;
                }
                if (i11 > i12 || i16 != i15) {
                    throw q2.e();
                }
                p4Var.j(i10, f10);
                return i11;
            }
        }
        throw q2.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(byte[] bArr, int i10, r0 r0Var) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            r0Var.f6905a = b10;
            return i11;
        }
        return i(b10, bArr, i11, r0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(int i10, byte[] bArr, int i11, r0 r0Var) {
        int i12;
        int i13;
        byte b10 = bArr[i11];
        int i14 = i11 + 1;
        int i15 = i10 & 127;
        if (b10 < 0) {
            int i16 = i15 | ((b10 & Byte.MAX_VALUE) << 7);
            int i17 = i14 + 1;
            byte b11 = bArr[i14];
            if (b11 >= 0) {
                i12 = b11 << 14;
            } else {
                i15 = i16 | ((b11 & Byte.MAX_VALUE) << 14);
                i14 = i17 + 1;
                byte b12 = bArr[i17];
                if (b12 >= 0) {
                    i13 = b12 << 21;
                } else {
                    i16 = i15 | ((b12 & Byte.MAX_VALUE) << 21);
                    i17 = i14 + 1;
                    byte b13 = bArr[i14];
                    if (b13 >= 0) {
                        i12 = b13 << 28;
                    } else {
                        int i18 = i16 | ((b13 & Byte.MAX_VALUE) << 28);
                        while (true) {
                            int i19 = i17 + 1;
                            if (bArr[i17] >= 0) {
                                r0Var.f6905a = i18;
                                return i19;
                            }
                            i17 = i19;
                        }
                    }
                }
            }
            r0Var.f6905a = i16 | i12;
            return i17;
        }
        i13 = b10 << 7;
        r0Var.f6905a = i15 | i13;
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(int i10, byte[] bArr, int i11, int i12, n2 n2Var, r0 r0Var) {
        h2 h2Var = (h2) n2Var;
        int h10 = h(bArr, i11, r0Var);
        while (true) {
            h2Var.d(r0Var.f6905a);
            if (h10 >= i12) {
                break;
            }
            int h11 = h(bArr, h10, r0Var);
            if (i10 != r0Var.f6905a) {
                break;
            }
            h10 = h(bArr, h11, r0Var);
        }
        return h10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(byte[] bArr, int i10, r0 r0Var) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            r0Var.f6906b = j10;
            return i11;
        }
        int i12 = i11 + 1;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | ((b10 & Byte.MAX_VALUE) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= (b11 & Byte.MAX_VALUE) << i13;
            i12 = i14;
            b10 = b11;
        }
        r0Var.f6906b = j11;
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l(Object obj, x3 x3Var, byte[] bArr, int i10, int i11, int i12, r0 r0Var) {
        int y9 = ((p3) x3Var).y(obj, bArr, i10, i11, i12, r0Var);
        r0Var.f6907c = obj;
        return y9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int m(Object obj, x3 x3Var, byte[] bArr, int i10, int i11, r0 r0Var) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = i(i13, bArr, i12, r0Var);
            i13 = r0Var.f6905a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw q2.g();
        }
        int i15 = i13 + i14;
        x3Var.i(obj, bArr, i14, i15, r0Var);
        r0Var.f6907c = obj;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long n(byte[] bArr, int i10) {
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48) | ((bArr[i10 + 7] & 255) << 56);
    }
}
