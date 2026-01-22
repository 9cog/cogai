package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mmo  reason: default package */
/* loaded from: classes.dex */
public final class mmo {
    public static final /* synthetic */ int a = 0;
    private static volatile int b = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double a(byte[] bArr, int i) {
        return Double.longBitsToDouble(t(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float b(byte[] bArr, int i) {
        return Float.intBitsToFloat(d(bArr, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(byte[] bArr, int i, mmn mmnVar) {
        int m = m(bArr, i, mmnVar);
        int i2 = mmnVar.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - m) {
                if (i2 == 0) {
                    mmnVar.c = mmy.b;
                    return m;
                }
                mmnVar.c = mmy.r(bArr, m, i2);
                return m + i2;
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(byte[] bArr, int i) {
        int i2 = (bArr[i + 1] & 255) << 8;
        return ((bArr[i + 3] & 255) << 24) | i2 | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(mpz mpzVar, byte[] bArr, int i, int i2, int i3, mmn mmnVar) {
        Object e = mpzVar.e();
        int q = q(e, mpzVar, bArr, i, i2, i3, mmnVar);
        mpzVar.g(e);
        mmnVar.c = e;
        return q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(mpz mpzVar, byte[] bArr, int i, int i2, mmn mmnVar) {
        Object e = mpzVar.e();
        int r = r(e, mpzVar, bArr, i, i2, mmnVar);
        mpzVar.g(e);
        mmnVar.c = e;
        return r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(mpz mpzVar, int i, byte[] bArr, int i2, int i3, moo mooVar, mmn mmnVar) {
        int f = f(mpzVar, bArr, i2, i3, mmnVar);
        mooVar.add(mmnVar.c);
        while (f < i3) {
            int m = m(bArr, f, mmnVar);
            if (i != mmnVar.a) {
                break;
            }
            f = f(mpzVar, bArr, m, i3, mmnVar);
            mooVar.add(mmnVar.c);
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(byte[] bArr, int i, moo mooVar, mmn mmnVar) {
        mni mniVar = (mni) mooVar;
        int m = m(bArr, i, mmnVar);
        int i2 = mmnVar.a;
        int i3 = m + i2;
        if (i3 <= bArr.length) {
            int i4 = mniVar.c + (i2 / 8);
            int length = mniVar.b.length;
            if (i4 > length) {
                if (length == 0) {
                    mniVar.b = new double[Math.max(i4, 10)];
                } else {
                    while (length < i4) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    mniVar.b = Arrays.copyOf(mniVar.b, length);
                }
            }
            while (m < i3) {
                mniVar.f(a(bArr, m));
                m += 8;
            }
            if (m == i3) {
                return m;
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(byte[] bArr, int i, moo mooVar, mmn mmnVar) {
        moa moaVar = (moa) mooVar;
        int m = m(bArr, i, mmnVar);
        int i2 = mmnVar.a + m;
        while (m < i2) {
            m = m(bArr, m, mmnVar);
            moaVar.g(mmnVar.a);
        }
        if (m == i2) {
            return m;
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(byte[] bArr, int i, mmn mmnVar) {
        int m = m(bArr, i, mmnVar);
        int i2 = mmnVar.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                mmnVar.c = "";
                return m;
            }
            mmnVar.c = new String(bArr, m, i2, mop.a);
            return m + i2;
        }
        throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(byte[] bArr, int i, mmn mmnVar) {
        int m = m(bArr, i, mmnVar);
        int i2 = mmnVar.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                mmnVar.c = "";
                return m;
            }
            int i3 = mqq.a;
            mmnVar.c = mic.T(bArr, m, i2);
            return m + i2;
        }
        throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l(int i, byte[] bArr, int i2, int i3, mqj mqjVar, mmn mmnVar) {
        if (mqt.a(i) != 0) {
            int b2 = mqt.b(i);
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            if (b2 == 5) {
                                mqjVar.e(i, Integer.valueOf(d(bArr, i2)));
                                return i2 + 4;
                            }
                            throw new mor("Protocol message contained an invalid tag (zero).");
                        }
                        mqj mqjVar2 = new mqj();
                        int i4 = (i & (-8)) | 4;
                        int i5 = mmnVar.e + 1;
                        mmnVar.e = i5;
                        u(i5);
                        int i6 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int m = m(bArr, i2, mmnVar);
                            int i7 = mmnVar.a;
                            if (i7 == i4) {
                                i6 = i7;
                                i2 = m;
                                break;
                            }
                            i6 = i7;
                            i2 = l(i7, bArr, m, i3, mqjVar2, mmnVar);
                        }
                        mmnVar.e--;
                        if (i2 <= i3 && i6 == i4) {
                            mqjVar.e(i, mqjVar2);
                            return i2;
                        }
                        throw new mor("Failed to parse the message.");
                    }
                    int m2 = m(bArr, i2, mmnVar);
                    int i8 = mmnVar.a;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - m2) {
                            if (i8 == 0) {
                                mqjVar.e(i, mmy.b);
                            } else {
                                mqjVar.e(i, mmy.r(bArr, m2, i8));
                            }
                            return m2 + i8;
                        }
                        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                mqjVar.e(i, Long.valueOf(t(bArr, i2)));
                return i2 + 8;
            }
            int p = p(bArr, i2, mmnVar);
            mqjVar.e(i, Long.valueOf(mmnVar.b));
            return p;
        }
        throw new mor("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int m(byte[] bArr, int i, mmn mmnVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 >= 0) {
            mmnVar.a = b2;
            return i2;
        }
        return n(b2, bArr, i2, mmnVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int n(int i, byte[] bArr, int i2, mmn mmnVar) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            mmnVar.a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            mmnVar.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            mmnVar.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            mmnVar.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                mmnVar.a = i11;
                return i12;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int o(int i, byte[] bArr, int i2, int i3, moo mooVar, mmn mmnVar) {
        moa moaVar = (moa) mooVar;
        int m = m(bArr, i2, mmnVar);
        moaVar.g(mmnVar.a);
        while (m < i3) {
            int m2 = m(bArr, m, mmnVar);
            if (i != mmnVar.a) {
                break;
            }
            m = m(bArr, m2, mmnVar);
            moaVar.g(mmnVar.a);
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int p(byte[] bArr, int i, mmn mmnVar) {
        byte b2;
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            mmnVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b3 = bArr[i2];
        long j2 = (j & 127) | ((b3 & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b3 < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (b2 & Byte.MAX_VALUE) << i4;
            b3 = bArr[i3];
            i3 = i5;
        }
        mmnVar.b = j2;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q(Object obj, mpz mpzVar, byte[] bArr, int i, int i2, int i3, mmn mmnVar) {
        mpn mpnVar = (mpn) mpzVar;
        int i4 = mmnVar.e + 1;
        mmnVar.e = i4;
        u(i4);
        int c = mpnVar.c(obj, bArr, i, i2, i3, mmnVar);
        mmnVar.e--;
        mmnVar.c = obj;
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int r(Object obj, mpz mpzVar, byte[] bArr, int i, int i2, mmn mmnVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = n(i4, bArr, i3, mmnVar);
            i4 = mmnVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            int i6 = mmnVar.e + 1;
            mmnVar.e = i6;
            u(i6);
            int i7 = i4 + i5;
            mpzVar.i(obj, bArr, i5, i7, mmnVar);
            mmnVar.e--;
            mmnVar.c = obj;
            return i7;
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int s(int i, byte[] bArr, int i2, int i3, mmn mmnVar) {
        if (mqt.a(i) != 0) {
            int b2 = mqt.b(i);
            if (b2 != 0) {
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            if (b2 == 5) {
                                return i2 + 4;
                            }
                            throw new mor("Protocol message contained an invalid tag (zero).");
                        }
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        while (i2 < i3) {
                            i2 = m(bArr, i2, mmnVar);
                            i5 = mmnVar.a;
                            if (i5 == i4) {
                                break;
                            }
                            i2 = s(i5, bArr, i2, i3, mmnVar);
                        }
                        if (i2 <= i3 && i5 == i4) {
                            return i2;
                        }
                        throw new mor("Failed to parse the message.");
                    }
                    return m(bArr, i2, mmnVar) + mmnVar.a;
                }
                return i2 + 8;
            }
            return p(bArr, i2, mmnVar);
        }
        throw new mor("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long t(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void u(int i) {
        if (i < b) {
            return;
        }
        throw new mor("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
