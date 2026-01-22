package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mnb  reason: default package */
/* loaded from: classes.dex */
public final class mnb extends mnc {
    private final InputStream f;
    private final byte[] g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m = Integer.MAX_VALUE;

    public mnb(InputStream inputStream) {
        byte[] bArr = mop.b;
        this.f = inputStream;
        this.g = new byte[4096];
        this.h = 0;
        this.j = 0;
        this.l = 0;
    }

    private static int M(InputStream inputStream, byte[] bArr, int i, int i2) {
        try {
            return inputStream.read(bArr, i, i2);
        } catch (mor e) {
            e.a();
            throw e;
        }
    }

    private final List N(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.f.read(bArr, i2, min - i2);
                if (read != -1) {
                    this.l += read;
                    i2 += read;
                } else {
                    throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void O() {
        int i = this.h + this.i;
        this.h = i;
        int i2 = this.l + i;
        int i3 = this.m;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.i = i4;
            this.h = i - i4;
            return;
        }
        this.i = 0;
    }

    private final void P(int i) {
        if (!Q(i)) {
            if (i > (this.c - this.l) - this.j) {
                throw new mor("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final boolean Q(int i) {
        int i2 = this.j;
        int i3 = i2 + i;
        int i4 = this.h;
        if (i3 > i4) {
            int i5 = this.c;
            int i6 = this.l;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.m) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.g;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i6 = this.l + i2;
                this.l = i6;
                i4 = this.h - i2;
                this.h = i4;
                this.j = 0;
            }
            int M = M(this.f, this.g, i4, Math.min(4096 - i4, (this.c - i6) - i4));
            if (M != 0 && M >= -1 && M <= 4096) {
                if (M <= 0) {
                    return false;
                }
                this.h += M;
                O();
                if (this.h >= i) {
                    return true;
                }
                return Q(i);
            }
            throw new IllegalStateException(String.valueOf(this.f.getClass()) + "#read(byte[]) returned invalid result: " + M + "\nThe InputStream implementation is buggy.");
        }
        throw new IllegalStateException(a.ar(i, "refillBuffer() called when ", " bytes were already available in buffer"));
    }

    private final byte[] R(int i) {
        if (i == 0) {
            return mop.b;
        }
        int i2 = this.l;
        int i3 = this.j;
        int i4 = i2 + i3 + i;
        if (i4 - this.c <= 0) {
            int i5 = this.m;
            if (i4 <= i5) {
                int i6 = this.h - i3;
                int i7 = i - i6;
                if (i7 >= 4096) {
                    try {
                        if (i7 > this.f.available()) {
                            return null;
                        }
                    } catch (mor e) {
                        e.a();
                        throw e;
                    }
                }
                byte[] bArr = new byte[i];
                System.arraycopy(this.g, this.j, bArr, 0, i6);
                this.l += this.h;
                this.j = 0;
                this.h = 0;
                while (i6 < i) {
                    int M = M(this.f, bArr, i6, i - i6);
                    if (M != -1) {
                        this.l += M;
                        i6 += M;
                    } else {
                        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                }
                return bArr;
            }
            B((i5 - i2) - i3);
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new mor("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    private final byte[] S(int i) {
        byte[] R = R(i);
        if (R != null) {
            return R;
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i3 - i2;
        this.l += i3;
        this.j = 0;
        this.h = 0;
        List<byte[]> N = N(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.g, i2, bArr, 0, i4);
        for (byte[] bArr2 : N) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    @Override // defpackage.mnc
    public final void A(int i) {
        this.m = i;
        O();
    }

    public final void B(int i) {
        int i2 = this.h;
        int i3 = this.j;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.j = i3 + i;
        } else if (i >= 0) {
            int i5 = this.l;
            int i6 = i5 + i3;
            int i7 = this.m;
            if (i6 + i <= i7) {
                this.l = i6;
                this.h = 0;
                this.j = 0;
                while (i4 < i) {
                    try {
                        long j = i - i4;
                        try {
                            long skip = this.f.skip(j);
                            int i8 = (skip > 0L ? 1 : (skip == 0L ? 0 : -1));
                            if (i8 >= 0 && skip <= j) {
                                if (i8 == 0) {
                                    break;
                                }
                                i4 += (int) skip;
                            } else {
                                throw new IllegalStateException(String.valueOf(this.f.getClass()) + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (mor e) {
                            e.a();
                            throw e;
                        }
                    } finally {
                        this.l += i4;
                        O();
                    }
                }
                if (i4 < i) {
                    int i9 = this.h;
                    int i10 = i9 - this.j;
                    this.j = i9;
                    P(1);
                    while (true) {
                        int i11 = i - i10;
                        int i12 = this.h;
                        if (i11 > i12) {
                            i10 += i12;
                            this.j = i12;
                            P(1);
                        } else {
                            this.j = i11;
                            return;
                        }
                    }
                }
            } else {
                B((i7 - i5) - i3);
                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        } else {
            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    @Override // defpackage.mnc
    public final boolean C() {
        if (this.j == this.h && !Q(1)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.mnc
    public final boolean D() {
        if (r() != 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.mnc
    public final boolean E(int i) {
        int b = mqt.b(i);
        int i2 = 0;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return false;
                        }
                        if (b == 5) {
                            B(4);
                            return true;
                        }
                        throw new moq();
                    }
                    J();
                    z(mqt.c(mqt.a(i), 4));
                    return true;
                }
                B(j());
                return true;
            }
            B(8);
            return true;
        }
        if (this.h - this.j >= 10) {
            while (i2 < 10) {
                byte[] bArr = this.g;
                int i3 = this.j;
                this.j = i3 + 1;
                if (bArr[i3] < 0) {
                    i2++;
                }
            }
            throw new mor("CodedInputStream encountered a malformed varint.");
        }
        while (i2 < 10) {
            if (a() < 0) {
                i2++;
            }
        }
        throw new mor("CodedInputStream encountered a malformed varint.");
        return true;
    }

    public final byte a() {
        if (this.j == this.h) {
            P(1);
        }
        byte[] bArr = this.g;
        int i = this.j;
        this.j = i + 1;
        return bArr[i];
    }

    @Override // defpackage.mnc
    public final double b() {
        return Double.longBitsToDouble(q());
    }

    @Override // defpackage.mnc
    public final float c() {
        return Float.intBitsToFloat(i());
    }

    @Override // defpackage.mnc
    public final int d() {
        return this.l + this.j;
    }

    @Override // defpackage.mnc
    public final int e(int i) {
        if (i >= 0) {
            int i2 = i + this.l + this.j;
            if (i2 >= 0) {
                int i3 = this.m;
                if (i2 <= i3) {
                    this.m = i2;
                    O();
                    return i3;
                }
                throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new mor("Failed to parse the message.");
        }
        throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // defpackage.mnc
    public final int f() {
        return j();
    }

    @Override // defpackage.mnc
    public final int g() {
        return i();
    }

    @Override // defpackage.mnc
    public final int h() {
        return j();
    }

    public final int i() {
        int i = this.j;
        if (this.h - i < 4) {
            P(4);
            i = this.j;
        }
        byte[] bArr = this.g;
        this.j = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final int j() {
        int i;
        int i2 = this.j;
        int i3 = this.h;
        if (i3 != i2) {
            byte[] bArr = this.g;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.j = i4;
                return b;
            } else if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.j = i5;
                return i;
            }
        }
        return (int) s();
    }

    @Override // defpackage.mnc
    public final int k() {
        return i();
    }

    @Override // defpackage.mnc
    public final int l() {
        return F(j());
    }

    @Override // defpackage.mnc
    public final int m() {
        if (C()) {
            this.k = 0;
            return 0;
        }
        int j = j();
        this.k = j;
        if (mqt.a(j) != 0) {
            return j;
        }
        throw new mor("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.mnc
    public final int n() {
        return j();
    }

    @Override // defpackage.mnc
    public final long o() {
        return q();
    }

    @Override // defpackage.mnc
    public final long p() {
        return r();
    }

    public final long q() {
        int i = this.j;
        if (this.h - i < 8) {
            P(8);
            i = this.j;
        }
        byte[] bArr = this.g;
        this.j = i + 8;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        long j4 = bArr[i + 4];
        long j5 = bArr[i + 5];
        long j6 = (j & 255) | ((bArr[i + 1] & 255) << 8) | ((j2 & 255) << 16) | ((j3 & 255) << 24);
        long j7 = j5 & 255;
        return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 6] & 255) << 48) | j6 | ((j4 & 255) << 32) | (j7 << 40);
    }

    public final long r() {
        long j;
        long j2;
        int i = this.j;
        int i2 = this.h;
        if (i2 != i) {
            byte[] bArr = this.g;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.j = i3;
                return b;
            } else if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            i4 = i8;
                            j = (-2080896) ^ i9;
                        } else {
                            i6 = i + 5;
                            long j3 = (bArr[i8] << 28) ^ i9;
                            if (j3 >= 0) {
                                j = j3 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j4 = (bArr[i6] << 35) ^ j3;
                                if (j4 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j5 = j4 ^ (bArr[i4] << 42);
                                    if (j5 >= 0) {
                                        j = j5 ^ 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j4 = j5 ^ (bArr[i10] << 49);
                                        if (j4 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            long j6 = (j4 ^ (bArr[i4] << 56)) ^ 71499008037633920L;
                                            if (j6 < 0) {
                                                i4 = i + 10;
                                                if (bArr[i10] >= 0) {
                                                    j = j6;
                                                }
                                            } else {
                                                j = j6;
                                            }
                                        }
                                    }
                                    i4 = i10;
                                }
                                j = j4 ^ j2;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.j = i4;
                return j;
            }
        }
        return s();
    }

    final long s() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte a = a();
            j |= (a & Byte.MAX_VALUE) << i;
            if ((a & 128) == 0) {
                return j;
            }
        }
        throw new mor("CodedInputStream encountered a malformed varint.");
    }

    @Override // defpackage.mnc
    public final long t() {
        return q();
    }

    @Override // defpackage.mnc
    public final long u() {
        return G(r());
    }

    @Override // defpackage.mnc
    public final long v() {
        return r();
    }

    @Override // defpackage.mnc
    public final mmy w() {
        int j = j();
        int i = this.h;
        int i2 = this.j;
        if (j <= i - i2 && j > 0) {
            mmy r = mmy.r(this.g, i2, j);
            this.j += j;
            return r;
        } else if (j == 0) {
            return mmy.b;
        } else {
            if (j >= 0) {
                byte[] R = R(j);
                if (R != null) {
                    return mmy.q(R);
                }
                int i3 = this.j;
                int i4 = this.h;
                int i5 = i4 - i3;
                this.l += i4;
                this.j = 0;
                this.h = 0;
                List<byte[]> N = N(j - i5);
                byte[] bArr = new byte[j];
                System.arraycopy(this.g, i3, bArr, 0, i5);
                for (byte[] bArr2 : N) {
                    int length = bArr2.length;
                    System.arraycopy(bArr2, 0, bArr, i5, length);
                    i5 += length;
                }
                mmy mmyVar = mmy.b;
                return new mmx(bArr);
            }
            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    @Override // defpackage.mnc
    public final String x() {
        int j = j();
        if (j > 0) {
            int i = this.h;
            int i2 = this.j;
            if (j <= i - i2) {
                String str = new String(this.g, i2, j, mop.a);
                this.j += j;
                return str;
            }
        }
        if (j == 0) {
            return "";
        }
        if (j >= 0) {
            if (j <= this.h) {
                P(j);
                String str2 = new String(this.g, this.j, j, mop.a);
                this.j += j;
                return str2;
            }
            return new String(S(j), mop.a);
        }
        throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // defpackage.mnc
    public final String y() {
        byte[] S;
        int j = j();
        int i = this.j;
        int i2 = this.h;
        if (j <= i2 - i && j > 0) {
            S = this.g;
            this.j = i + j;
        } else if (j == 0) {
            return "";
        } else {
            if (j >= 0) {
                i = 0;
                if (j <= i2) {
                    P(j);
                    S = this.g;
                    this.j = j;
                } else {
                    S = S(j);
                }
            } else {
                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        }
        int i3 = mqq.a;
        return mic.T(S, i, j);
    }

    @Override // defpackage.mnc
    public final void z(int i) {
        if (this.k == i) {
            return;
        }
        throw new mor("Protocol message end-group tag did not match expected tag.");
    }
}
