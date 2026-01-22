package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mna  reason: default package */
/* loaded from: classes.dex */
final class mna extends mnc {
    private final Iterable f;
    private final Iterator g;
    private ByteBuffer h;
    private int i;
    private int j;
    private int l;
    private long n;
    private long o;
    private long p;
    private int k = Integer.MAX_VALUE;
    private int m = 0;

    public mna(Iterable iterable, int i) {
        this.i = i;
        this.f = iterable;
        this.g = iterable.iterator();
        if (i == 0) {
            this.h = mop.c;
            this.n = 0L;
            this.o = 0L;
            this.p = 0L;
            return;
        }
        Q();
    }

    private final int M() {
        return (int) (((this.i - this.m) - this.n) + this.o);
    }

    private final long N() {
        return this.p - this.n;
    }

    private final void O() {
        if (this.g.hasNext()) {
            Q();
            return;
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final void P() {
        int i = this.i + this.j;
        this.i = i;
        int i2 = this.k;
        if (i > i2) {
            int i3 = i - i2;
            this.j = i3;
            this.i = i - i3;
            return;
        }
        this.j = 0;
    }

    private final void Q() {
        ByteBuffer byteBuffer = (ByteBuffer) this.g.next();
        this.h = byteBuffer;
        this.m += (int) (this.n - this.o);
        long position = byteBuffer.position();
        this.n = position;
        this.o = position;
        this.p = this.h.limit();
        long e = mqo.e(this.h);
        this.n += e;
        this.o += e;
        this.p += e;
    }

    private final void R(byte[] bArr, int i) {
        if (i <= M()) {
            int i2 = i;
            while (i2 > 0) {
                if (N() == 0) {
                    O();
                }
                int min = Math.min(i2, (int) N());
                long j = min;
                mqo.k(this.n, bArr, i - i2, j);
                i2 -= min;
                this.n += j;
            }
        } else if (i <= 0) {
        } else {
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.mnc
    public final void A(int i) {
        this.k = i;
        P();
    }

    public final void B(int i) {
        if (i >= 0) {
            if (i <= ((this.i - this.m) - this.n) + this.o) {
                while (i > 0) {
                    if (N() == 0) {
                        O();
                    }
                    int min = Math.min(i, (int) N());
                    i -= min;
                    this.n += min;
                }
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
        if ((this.m + this.n) - this.o == this.i) {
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
        for (int i2 = 0; i2 < 10; i2++) {
            if (a() >= 0) {
                return true;
            }
        }
        throw new mor("CodedInputStream encountered a malformed varint.");
    }

    public final byte a() {
        if (N() == 0) {
            O();
        }
        long j = this.n;
        this.n = 1 + j;
        return mqo.a(j);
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
        return (int) ((this.m + this.n) - this.o);
    }

    @Override // defpackage.mnc
    public final int e(int i) {
        if (i >= 0) {
            int d = i + d();
            int i2 = this.k;
            if (d <= i2) {
                this.k = d;
                P();
                return i2;
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
        if (N() >= 4) {
            long j = this.n;
            this.n = 4 + j;
            return (mqo.a(j) & 255) | ((mqo.a(1 + j) & 255) << 8) | ((mqo.a(2 + j) & 255) << 16) | ((mqo.a(j + 3) & 255) << 24);
        }
        return ((a() & 255) << 24) | (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16);
    }

    public final int j() {
        int i;
        long j = this.n;
        if (this.p != j) {
            long j2 = j + 1;
            byte a = mqo.a(j);
            if (a >= 0) {
                this.n++;
                return a;
            } else if (this.p - this.n >= 10) {
                long j3 = 2 + j;
                int a2 = (mqo.a(j2) << 7) ^ a;
                if (a2 < 0) {
                    i = a2 ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int a3 = (mqo.a(j3) << 14) ^ a2;
                    if (a3 >= 0) {
                        i = a3 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        int a4 = a3 ^ (mqo.a(j4) << 21);
                        if (a4 < 0) {
                            i = (-2080896) ^ a4;
                        } else {
                            j4 = 5 + j;
                            byte a5 = mqo.a(j5);
                            int i2 = (a4 ^ (a5 << 28)) ^ 266354560;
                            if (a5 < 0) {
                                j5 = 6 + j;
                                if (mqo.a(j4) < 0) {
                                    j4 = 7 + j;
                                    if (mqo.a(j5) < 0) {
                                        j5 = 8 + j;
                                        if (mqo.a(j4) < 0) {
                                            j4 = 9 + j;
                                            if (mqo.a(j5) < 0) {
                                                long j6 = j + 10;
                                                if (mqo.a(j4) >= 0) {
                                                    i = i2;
                                                    j3 = j6;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.n = j3;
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
            this.l = 0;
            return 0;
        }
        int j = j();
        this.l = j;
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
        long a;
        long a2;
        if (N() >= 8) {
            long j = this.n;
            this.n = 8 + j;
            long a3 = (mqo.a(5 + j) & 255) << 40;
            a = (mqo.a(j + 7) & 255) << 56;
            a2 = (mqo.a(j) & 255) | ((mqo.a(1 + j) & 255) << 8) | ((mqo.a(2 + j) & 255) << 16) | ((mqo.a(3 + j) & 255) << 24) | ((mqo.a(j + 4) & 255) << 32) | a3 | ((mqo.a(j + 6) & 255) << 48);
        } else {
            long a4 = (a() & 255) << 32;
            long a5 = (a() & 255) << 40;
            long a6 = (a() & 255) << 48;
            a = (a() & 255) << 56;
            a2 = (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16) | ((a() & 255) << 24) | a4 | a5 | a6;
        }
        return a2 | a;
    }

    public final long r() {
        long j;
        long j2;
        long j3 = this.n;
        if (this.p != j3) {
            long j4 = j3 + 1;
            byte a = mqo.a(j3);
            if (a >= 0) {
                this.n++;
                return a;
            } else if (this.p - this.n >= 10) {
                long j5 = 2 + j3;
                int a2 = (mqo.a(j4) << 7) ^ a;
                if (a2 < 0) {
                    j = a2 ^ (-128);
                } else {
                    long j6 = 3 + j3;
                    int a3 = (mqo.a(j5) << 14) ^ a2;
                    if (a3 >= 0) {
                        j = a3 ^ 16256;
                    } else {
                        long j7 = 4 + j3;
                        int a4 = a3 ^ (mqo.a(j6) << 21);
                        if (a4 < 0) {
                            j = (-2080896) ^ a4;
                            j5 = j7;
                        } else {
                            j6 = 5 + j3;
                            long a5 = (mqo.a(j7) << 28) ^ a4;
                            if (a5 >= 0) {
                                j = 266354560 ^ a5;
                            } else {
                                long j8 = 6 + j3;
                                long a6 = a5 ^ (mqo.a(j6) << 35);
                                if (a6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    long j9 = 7 + j3;
                                    long a7 = a6 ^ (mqo.a(j8) << 42);
                                    if (a7 >= 0) {
                                        j = 4363953127296L ^ a7;
                                    } else {
                                        j8 = 8 + j3;
                                        a6 = a7 ^ (mqo.a(j9) << 49);
                                        if (a6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j3;
                                            long a8 = (a6 ^ (mqo.a(j8) << 56)) ^ 71499008037633920L;
                                            if (a8 < 0) {
                                                long j10 = j3 + 10;
                                                if (mqo.a(j9) >= 0) {
                                                    j = a8;
                                                    j5 = j10;
                                                }
                                            } else {
                                                j = a8;
                                            }
                                        }
                                    }
                                    j5 = j9;
                                }
                                j = j2 ^ a6;
                                j5 = j8;
                            }
                        }
                    }
                    j5 = j6;
                }
                this.n = j5;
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
            long j2 = this.p;
            long j3 = this.n;
            long j4 = j;
            if (j4 <= j2 - j3) {
                byte[] bArr = new byte[j];
                mqo.k(j3, bArr, 0L, j4);
                this.n += j4;
                mmy mmyVar = mmy.b;
                return new mmx(bArr);
            }
        }
        if (j > 0 && j <= M()) {
            byte[] bArr2 = new byte[j];
            R(bArr2, j);
            mmy mmyVar2 = mmy.b;
            return new mmx(bArr2);
        } else if (j == 0) {
            return mmy.b;
        } else {
            if (j < 0) {
                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.mnc
    public final String x() {
        int j = j();
        if (j > 0) {
            long j2 = this.p;
            long j3 = this.n;
            long j4 = j;
            if (j4 <= j2 - j3) {
                byte[] bArr = new byte[j];
                mqo.k(j3, bArr, 0L, j4);
                String str = new String(bArr, mop.a);
                this.n += j4;
                return str;
            }
        }
        if (j > 0 && j <= M()) {
            byte[] bArr2 = new byte[j];
            R(bArr2, j);
            return new String(bArr2, mop.a);
        } else if (j == 0) {
            return "";
        } else {
            if (j < 0) {
                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.mnc
    public final String y() {
        String S;
        int j = j();
        if (j > 0) {
            long j2 = this.p;
            long j3 = this.n;
            long j4 = j;
            if (j4 <= j2 - j3) {
                long j5 = j3 - this.o;
                ByteBuffer byteBuffer = this.h;
                int i = mqq.a;
                int i2 = (int) j5;
                if (byteBuffer.hasArray()) {
                    S = mic.T(byteBuffer.array(), byteBuffer.arrayOffset() + i2, j);
                } else if (byteBuffer.isDirect()) {
                    S = mic.S(byteBuffer, i2, j);
                } else {
                    S = mic.S(byteBuffer, i2, j);
                }
                this.n += j4;
                return S;
            }
        }
        if (j >= 0 && j <= M()) {
            byte[] bArr = new byte[j];
            R(bArr, j);
            int i3 = mqq.a;
            return mic.T(bArr, 0, j);
        } else if (j == 0) {
            return "";
        } else {
            if (j <= 0) {
                throw new mor("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.mnc
    public final void z(int i) {
        if (this.l == i) {
            return;
        }
        throw new mor("Protocol message end-group tag did not match expected tag.");
    }
}
