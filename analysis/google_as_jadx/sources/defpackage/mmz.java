package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mmz  reason: default package */
/* loaded from: classes.dex */
public final class mmz extends mnc {
    private final byte[] f;
    private int g;
    private int h;
    private int i;
    private final int j;
    private int k;
    private int l = Integer.MAX_VALUE;

    public mmz(byte[] bArr, int i, int i2) {
        this.f = bArr;
        this.g = i2 + i;
        this.i = i;
        this.j = i;
    }

    private final void M() {
        int i = this.g + this.h;
        this.g = i;
        int i2 = i - this.j;
        int i3 = this.l;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.h = i4;
            this.g = i - i4;
            return;
        }
        this.h = 0;
    }

    @Override // defpackage.mnc
    public final void A(int i) {
        this.l = i;
        M();
    }

    public final void B(int i) {
        if (i >= 0) {
            int i2 = this.g;
            int i3 = this.i;
            if (i <= i2 - i3) {
                this.i = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // defpackage.mnc
    public final boolean C() {
        if (this.i == this.g) {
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
        if (this.g - this.i >= 10) {
            while (i2 < 10) {
                byte[] bArr = this.f;
                int i3 = this.i;
                this.i = i3 + 1;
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
        int i = this.i;
        if (i != this.g) {
            byte[] bArr = this.f;
            this.i = i + 1;
            return bArr[i];
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
        return this.i - this.j;
    }

    @Override // defpackage.mnc
    public final int e(int i) {
        if (i >= 0) {
            int d = i + d();
            if (d >= 0) {
                int i2 = this.l;
                if (d <= i2) {
                    this.l = d;
                    M();
                    return i2;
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
        int i = this.i;
        if (this.g - i >= 4) {
            byte[] bArr = this.f;
            this.i = i + 4;
            return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final int j() {
        int i;
        int i2 = this.i;
        int i3 = this.g;
        if (i3 != i2) {
            byte[] bArr = this.f;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.i = i4;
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
                this.i = i5;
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
        int i = this.i;
        if (this.g - i >= 8) {
            byte[] bArr = this.f;
            this.i = i + 8;
            long j = bArr[i];
            long j2 = bArr[i + 2];
            long j3 = bArr[i + 3];
            long j4 = bArr[i + 4];
            long j5 = bArr[i + 5];
            long j6 = (j & 255) | ((bArr[i + 1] & 255) << 8) | ((j2 & 255) << 16) | ((j3 & 255) << 24);
            long j7 = j5 & 255;
            return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 6] & 255) << 48) | j6 | ((j4 & 255) << 32) | (j7 << 40);
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final long r() {
        long j;
        long j2;
        int i = this.i;
        int i2 = this.g;
        if (i2 != i) {
            byte[] bArr = this.f;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.i = i3;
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
                this.i = i4;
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
        if (j > 0) {
            int i = this.g;
            int i2 = this.i;
            if (j <= i - i2) {
                mmy r = mmy.r(this.f, i2, j);
                this.i += j;
                return r;
            }
        }
        if (j != 0) {
            if (j > 0) {
                int i3 = this.g;
                int i4 = this.i;
                if (j <= i3 - i4) {
                    int i5 = j + i4;
                    this.i = i5;
                    byte[] copyOfRange = Arrays.copyOfRange(this.f, i4, i5);
                    mmy mmyVar = mmy.b;
                    return new mmx(copyOfRange);
                }
            }
            if (j <= 0) {
                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        return mmy.b;
    }

    @Override // defpackage.mnc
    public final String x() {
        int j = j();
        if (j > 0) {
            int i = this.g;
            int i2 = this.i;
            if (j <= i - i2) {
                String str = new String(this.f, i2, j, mop.a);
                this.i += j;
                return str;
            }
        }
        if (j == 0) {
            return "";
        }
        if (j < 0) {
            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // defpackage.mnc
    public final String y() {
        int j = j();
        if (j > 0) {
            int i = this.g;
            int i2 = this.i;
            if (j <= i - i2) {
                byte[] bArr = this.f;
                int i3 = mqq.a;
                String T = mic.T(bArr, i2, j);
                this.i += j;
                return T;
            }
        }
        if (j == 0) {
            return "";
        }
        if (j <= 0) {
            throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // defpackage.mnc
    public final void z(int i) {
        if (this.k == i) {
            return;
        }
        throw new mor("Protocol message end-group tag did not match expected tag.");
    }
}
