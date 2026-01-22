package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
/* compiled from: PG */
/* renamed from: oyj  reason: default package */
/* loaded from: classes.dex */
public final class oyj implements Cloneable, ByteChannel, oyl, oyk {
    public ozd a;
    public long b;

    @Override // defpackage.oyl
    public final boolean A(long j) {
        throw null;
    }

    public final byte[] B() {
        return C(this.b);
    }

    @Override // defpackage.oyl
    public final byte[] C(long j) {
        if (j >= 0 && j <= 2147483647L) {
            if (this.b >= j) {
                int i = (int) j;
                byte[] bArr = new byte[i];
                int i2 = 0;
                while (i2 < i) {
                    int e = e(bArr, i2, i - i2);
                    if (e != -1) {
                        i2 += e;
                    } else {
                        throw new EOFException();
                    }
                }
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a.as(j, "byteCount: "));
    }

    public final void D(oyj oyjVar, long j, long j2) {
        nxl.v(this.b, j, j2);
        if (j2 != 0) {
            oyjVar.b += j2;
            ozd ozdVar = this.a;
            while (true) {
                ogo.b(ozdVar);
                long j3 = ozdVar.c - ozdVar.b;
                if (j < j3) {
                    break;
                }
                ozdVar = ozdVar.f;
                j -= j3;
            }
            while (j2 > 0) {
                ogo.b(ozdVar);
                ozd b = ozdVar.b();
                int i = b.b + ((int) j);
                b.b = i;
                b.c = Math.min(i + ((int) j2), b.c);
                ozd ozdVar2 = oyjVar.a;
                if (ozdVar2 == null) {
                    b.g = b;
                    b.f = b.g;
                    oyjVar.a = b.f;
                } else {
                    ozd ozdVar3 = ozdVar2.g;
                    ogo.b(ozdVar3);
                    ozdVar3.d(b);
                }
                j2 -= b.c - b.b;
                ozdVar = ozdVar.f;
                j = 0;
            }
        }
    }

    public final void E(oym oymVar) {
        ogo.e(oymVar, "byteString");
        oymVar.m(this, oymVar.b());
    }

    @Override // defpackage.oyk
    /* renamed from: F */
    public final void G(byte[] bArr, int i, int i2) {
        ogo.e(bArr, "source");
        long j = i2;
        nxl.v(bArr.length, i, j);
        int i3 = i;
        while (true) {
            int i4 = i + i2;
            if (i3 < i4) {
                ozd t = t(1);
                int min = Math.min(i4 - i3, 8192 - t.c);
                int i5 = i3 + min;
                obr.aY(bArr, t.a, t.c, i3, i5);
                t.c += min;
                i3 = i5;
            } else {
                this.b += j;
                return;
            }
        }
    }

    public final void H(ozi oziVar) {
        do {
        } while (oziVar.b(this, 8192L) != -1);
    }

    public final void I(int i) {
        ozd t = t(1);
        byte[] bArr = t.a;
        int i2 = t.c;
        t.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
    }

    @Override // defpackage.oyk
    public final /* bridge */ /* synthetic */ void J(int i) {
        throw null;
    }

    public final void K(int i) {
        ozd t = t(4);
        byte[] bArr = t.a;
        int i2 = t.c;
        bArr[i2] = (byte) (i >> 24);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        t.c = i2 + 4;
        this.b += 4;
    }

    @Override // defpackage.oyk
    public final /* bridge */ /* synthetic */ void L(int i) {
        throw null;
    }

    @Override // defpackage.oyk
    public final /* bridge */ /* synthetic */ void M(int i) {
        throw null;
    }

    public final void N(String str, int i, int i2) {
        char c;
        ogo.e(str, "string");
        if (i >= 0) {
            if (i2 >= i) {
                if (i2 <= str.length()) {
                    while (i < i2) {
                        int i3 = i + 1;
                        char charAt = str.charAt(i);
                        if (charAt < 128) {
                            ozd t = t(1);
                            byte[] bArr = t.a;
                            int i4 = t.c - i;
                            int min = Math.min(i2, 8192 - i4);
                            bArr[i + i4] = (byte) charAt;
                            i = i3;
                            while (i < min) {
                                char charAt2 = str.charAt(i);
                                if (charAt2 >= 128) {
                                    break;
                                }
                                bArr[i + i4] = (byte) charAt2;
                                i++;
                            }
                            int i5 = t.c;
                            int i6 = (i4 + i) - i5;
                            t.c = i5 + i6;
                            this.b += i6;
                        } else {
                            if (charAt < 2048) {
                                ozd t2 = t(2);
                                byte[] bArr2 = t2.a;
                                int i7 = t2.c;
                                bArr2[i7] = (byte) ((charAt >> 6) | 192);
                                bArr2[i7 + 1] = (byte) ((charAt & '?') | 128);
                                t2.c = i7 + 2;
                                this.b += 2;
                            } else if (charAt >= 55296 && charAt <= 57343) {
                                if (i3 < i2) {
                                    c = str.charAt(i3);
                                } else {
                                    c = 0;
                                }
                                if (charAt <= 56319 && c >= 56320 && c < 57344) {
                                    ozd t3 = t(4);
                                    byte[] bArr3 = t3.a;
                                    int i8 = t3.c;
                                    int i9 = (((charAt & 1023) << 10) | (c & 1023)) + 65536;
                                    bArr3[i8] = (byte) ((i9 >> 18) | 240);
                                    bArr3[i8 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                                    bArr3[i8 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                                    bArr3[i8 + 3] = (byte) ((i9 & 63) | 128);
                                    t3.c = i8 + 4;
                                    this.b += 4;
                                    i += 2;
                                } else {
                                    I(63);
                                }
                            } else {
                                ozd t4 = t(3);
                                byte[] bArr4 = t4.a;
                                int i10 = t4.c;
                                bArr4[i10] = (byte) ((charAt >> '\f') | 224);
                                bArr4[i10 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                                bArr4[i10 + 2] = (byte) ((charAt & '?') | 128);
                                t4.c = i10 + 3;
                                this.b += 3;
                            }
                            i = i3;
                        }
                    }
                    return;
                }
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            throw new IllegalArgumentException(bfn.d(i, i2, "endIndex < beginIndex: ", " < "));
        }
        throw new IllegalArgumentException(a.ak(i, "beginIndex < 0: "));
    }

    public final void O(int i) {
        if (i < 128) {
            I(i);
        } else if (i < 2048) {
            ozd t = t(2);
            byte[] bArr = t.a;
            int i2 = t.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            t.c = i2 + 2;
            this.b += 2;
        } else if (i >= 55296 && i < 57344) {
            I(63);
        } else if (i < 65536) {
            ozd t2 = t(3);
            byte[] bArr2 = t2.a;
            int i3 = t2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            t2.c = i3 + 3;
            this.b += 3;
        } else if (i <= 1114111) {
            ozd t3 = t(4);
            byte[] bArr3 = t3.a;
            int i4 = t3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            t3.c = i4 + 4;
            this.b += 4;
        } else {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(nxl.u(i)));
        }
    }

    public final void P(byte[] bArr) {
        ogo.e(bArr, "source");
        G(bArr, 0, bArr.length);
    }

    public final void Q(long j) {
        if (j == 0) {
            I(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) >> 2);
        ozd t = t(i);
        byte[] bArr = t.a;
        int i2 = t.c;
        int i3 = i2 + i;
        while (true) {
            i3--;
            if (i3 >= i2) {
                bArr[i3] = ozl.a[(int) (15 & j)];
                j >>>= 4;
            } else {
                t.c += i;
                this.b += i;
                return;
            }
        }
    }

    public final void R(String str) {
        ogo.e(str, "string");
        N(str, 0, str.length());
    }

    @Override // defpackage.oyk
    public final /* bridge */ /* synthetic */ void S(String str) {
        throw null;
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return ozk.j;
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        if (j >= 0) {
            long j2 = this.b;
            if (j2 != 0) {
                if (j > j2) {
                    j = j2;
                }
                oyjVar.bV(this, j);
                return j;
            }
            return -1L;
        }
        throw new IllegalArgumentException(a.as(j, "byteCount < 0: "));
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        ozd ozdVar;
        ozd ozdVar2;
        ozd ozdVar3;
        int i;
        ogo.e(oyjVar, "source");
        if (oyjVar != this) {
            nxl.v(oyjVar.b, 0L, j);
            while (j > 0) {
                ozd ozdVar4 = oyjVar.a;
                ogo.b(ozdVar4);
                int i2 = ozdVar4.c;
                ogo.b(oyjVar.a);
                int i3 = (j > (i2 - ozdVar.b) ? 1 : (j == (i2 - ozdVar.b) ? 0 : -1));
                int i4 = 0;
                if (i3 < 0) {
                    ozd ozdVar5 = this.a;
                    if (ozdVar5 != null) {
                        ozdVar2 = ozdVar5.g;
                    } else {
                        ozdVar2 = null;
                    }
                    int i5 = (int) j;
                    if (ozdVar2 != null && ozdVar2.e) {
                        long j2 = ozdVar2.c + j;
                        if (ozdVar2.d) {
                            i = 0;
                        } else {
                            i = ozdVar2.b;
                        }
                        if (j2 - i <= 8192) {
                            ozd ozdVar6 = oyjVar.a;
                            ogo.b(ozdVar6);
                            ozdVar6.c(ozdVar2, i5);
                            oyjVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    ozd ozdVar7 = oyjVar.a;
                    ogo.b(ozdVar7);
                    if (i5 <= ozdVar7.c - ozdVar7.b) {
                        if (i5 >= 1024) {
                            ozdVar3 = ozdVar7.b();
                        } else {
                            byte[] bArr = ozdVar7.a;
                            ozd a = oze.a();
                            byte[] bArr2 = a.a;
                            int i6 = ozdVar7.b;
                            obr.bb(bArr, bArr2, i6, i6 + i5);
                            ozdVar3 = a;
                        }
                        ozdVar3.c = ozdVar3.b + i5;
                        ozdVar7.b += i5;
                        ozd ozdVar8 = ozdVar7.g;
                        ogo.b(ozdVar8);
                        ozdVar8.d(ozdVar3);
                        oyjVar.a = ozdVar3;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range");
                    }
                }
                ozd ozdVar9 = oyjVar.a;
                ogo.b(ozdVar9);
                int i7 = ozdVar9.c - ozdVar9.b;
                oyjVar.a = ozdVar9.a();
                ozd ozdVar10 = this.a;
                if (ozdVar10 == null) {
                    this.a = ozdVar9;
                    ozdVar9.g = ozdVar9;
                    ozdVar9.f = ozdVar9.g;
                } else {
                    ozd ozdVar11 = ozdVar10.g;
                    ogo.b(ozdVar11);
                    ozdVar11.d(ozdVar9);
                    ozd ozdVar12 = ozdVar9.g;
                    if (ozdVar12 != ozdVar9) {
                        ogo.b(ozdVar12);
                        if (ozdVar12.e) {
                            int i8 = ozdVar9.c - ozdVar9.b;
                            ozd ozdVar13 = ozdVar9.g;
                            ogo.b(ozdVar13);
                            int i9 = 8192 - ozdVar13.c;
                            ozd ozdVar14 = ozdVar9.g;
                            ogo.b(ozdVar14);
                            if (!ozdVar14.d) {
                                ozd ozdVar15 = ozdVar9.g;
                                ogo.b(ozdVar15);
                                i4 = ozdVar15.b;
                            }
                            if (i8 <= i9 + i4) {
                                ozd ozdVar16 = ozdVar9.g;
                                ogo.b(ozdVar16);
                                ozdVar9.c(ozdVar16, i8);
                                ozdVar9.a();
                                oze.b(ozdVar9);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact");
                    }
                }
                long j3 = i7;
                oyjVar.b -= j3;
                this.b += j3;
                j -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public final byte c(long j) {
        nxl.v(this.b, j, 1L);
        ozd ozdVar = this.a;
        if (ozdVar != null) {
            long j2 = this.b;
            if (j2 - j < j) {
                while (j2 > j) {
                    ozdVar = ozdVar.g;
                    ogo.b(ozdVar);
                    j2 -= ozdVar.c - ozdVar.b;
                }
                ogo.b(ozdVar);
                return ozdVar.a[(int) ((ozdVar.b + j) - j2)];
            }
            long j3 = 0;
            while (true) {
                long j4 = (ozdVar.c - ozdVar.b) + j3;
                if (j4 <= j) {
                    ozdVar = ozdVar.f;
                    ogo.b(ozdVar);
                    j3 = j4;
                } else {
                    ogo.b(ozdVar);
                    return ozdVar.a[(int) ((ozdVar.b + j) - j3)];
                }
            }
        } else {
            ogo.b(null);
            throw null;
        }
    }

    public final /* synthetic */ Object clone() {
        oyj oyjVar = new oyj();
        if (this.b != 0) {
            ozd ozdVar = this.a;
            ogo.b(ozdVar);
            ozd b = ozdVar.b();
            oyjVar.a = b;
            b.g = b;
            b.f = b.g;
            for (ozd ozdVar2 = ozdVar.f; ozdVar2 != ozdVar; ozdVar2 = ozdVar2.f) {
                ozd ozdVar3 = b.g;
                ogo.b(ozdVar3);
                ogo.b(ozdVar2);
                ozdVar3.d(ozdVar2.b());
            }
            oyjVar.b = this.b;
        }
        return oyjVar;
    }

    @Override // defpackage.oyl
    public final byte d() {
        if (this.b != 0) {
            ozd ozdVar = this.a;
            ogo.b(ozdVar);
            int i = ozdVar.b;
            int i2 = ozdVar.c;
            int i3 = i + 1;
            byte b = ozdVar.a[i];
            this.b--;
            if (i3 == i2) {
                this.a = ozdVar.a();
                oze.b(ozdVar);
            } else {
                ozdVar.b = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    public final int e(byte[] bArr, int i, int i2) {
        ogo.e(bArr, "sink");
        nxl.v(bArr.length, i, i2);
        ozd ozdVar = this.a;
        if (ozdVar == null) {
            return -1;
        }
        int min = Math.min(i2, ozdVar.c - ozdVar.b);
        int i3 = ozdVar.b;
        obr.aY(ozdVar.a, bArr, i, i3, i3 + min);
        int i4 = ozdVar.b + min;
        ozdVar.b = i4;
        this.b -= min;
        if (i4 != ozdVar.c) {
            return min;
        }
        this.a = ozdVar.a();
        oze.b(ozdVar);
        return min;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oyj) {
            long j = this.b;
            oyj oyjVar = (oyj) obj;
            if (j == oyjVar.b) {
                if (j == 0) {
                    return true;
                }
                ozd ozdVar = this.a;
                ogo.b(ozdVar);
                ozd ozdVar2 = oyjVar.a;
                ogo.b(ozdVar2);
                int i = ozdVar.b;
                int i2 = ozdVar2.b;
                long j2 = 0;
                while (j2 < this.b) {
                    long min = Math.min(ozdVar.c - i, ozdVar2.c - i2);
                    long j3 = 0;
                    while (j3 < min) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (ozdVar.a[i] == ozdVar2.a[i2]) {
                            j3++;
                            i = i3;
                            i2 = i4;
                        }
                    }
                    if (i == ozdVar.c) {
                        ozdVar = ozdVar.f;
                        ogo.b(ozdVar);
                        i = ozdVar.b;
                    }
                    if (i2 == ozdVar2.c) {
                        ozdVar2 = ozdVar2.f;
                        ogo.b(ozdVar2);
                        i2 = ozdVar2.b;
                    }
                    j2 += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oyl
    public final int f() {
        if (this.b >= 4) {
            ozd ozdVar = this.a;
            ogo.b(ozdVar);
            int i = ozdVar.b;
            int i2 = ozdVar.c;
            if (i2 - i < 4) {
                return (d() & 255) | ((d() & 255) << 24) | ((d() & 255) << 16) | ((d() & 255) << 8);
            }
            byte[] bArr = ozdVar.a;
            this.b -= 4;
            int i3 = (bArr[i + 3] & 255) | ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
            int i4 = i + 4;
            if (i4 == i2) {
                this.a = ozdVar.a();
                oze.b(ozdVar);
            } else {
                ozdVar.b = i4;
            }
            return i3;
        }
        throw new EOFException();
    }

    public final long g() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        ozd ozdVar = this.a;
        ogo.b(ozdVar);
        ozd ozdVar2 = ozdVar.g;
        ogo.b(ozdVar2);
        int i = ozdVar2.c;
        if (i < 8192 && ozdVar2.e) {
            j -= i - ozdVar2.b;
        }
        return j;
    }

    public final long h(byte b, long j, long j2) {
        ozd ozdVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (j3 >= 0 && j3 <= j4) {
            long j6 = this.b;
            if (j4 > j6) {
                j4 = j6;
            }
            if (j3 != j4 && (ozdVar = this.a) != null) {
                if (j6 - j3 < j3) {
                    while (j6 > j3) {
                        ozdVar = ozdVar.g;
                        ogo.b(ozdVar);
                        j6 -= ozdVar.c - ozdVar.b;
                    }
                    if (ozdVar != null) {
                        while (j6 < j4) {
                            byte[] bArr = ozdVar.a;
                            int min = (int) Math.min(ozdVar.c, (ozdVar.b + j4) - j6);
                            for (int i = (int) ((ozdVar.b + j3) - j6); i < min; i++) {
                                if (bArr[i] == b) {
                                    return (i - ozdVar.b) + j6;
                                }
                            }
                            j6 += ozdVar.c - ozdVar.b;
                            ozdVar = ozdVar.f;
                            ogo.b(ozdVar);
                            j3 = j6;
                        }
                    }
                } else {
                    while (true) {
                        long j7 = (ozdVar.c - ozdVar.b) + j5;
                        if (j7 > j3) {
                            break;
                        }
                        ozdVar = ozdVar.f;
                        ogo.b(ozdVar);
                        j5 = j7;
                    }
                    if (ozdVar != null) {
                        while (j5 < j4) {
                            byte[] bArr2 = ozdVar.a;
                            int min2 = (int) Math.min(ozdVar.c, (ozdVar.b + j4) - j5);
                            for (int i2 = (int) ((ozdVar.b + j3) - j5); i2 < min2; i2++) {
                                if (bArr2[i2] == b) {
                                    return (i2 - ozdVar.b) + j5;
                                }
                            }
                            j5 += ozdVar.c - ozdVar.b;
                            ozdVar = ozdVar.f;
                            ogo.b(ozdVar);
                            j3 = j5;
                        }
                    }
                }
            }
            return -1L;
        }
        long j8 = this.b;
        throw new IllegalArgumentException("size=" + j8 + " fromIndex=" + j3 + " toIndex=" + j4);
    }

    public final int hashCode() {
        ozd ozdVar = this.a;
        if (ozdVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = ozdVar.c;
            for (int i3 = ozdVar.b; i3 < i2; i3++) {
                i = (i * 31) + ozdVar.a[i3];
            }
            ozdVar = ozdVar.f;
            ogo.b(ozdVar);
        } while (ozdVar != this.a);
        return i;
    }

    @Override // defpackage.oyl
    public final long i(oym oymVar) {
        throw null;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.oyl
    public final InputStream j() {
        return new oyi(this);
    }

    public final String k(long j, Charset charset) {
        ogo.e(charset, "charset");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0 && j <= 2147483647L) {
            if (this.b >= j) {
                if (i == 0) {
                    return "";
                }
                ozd ozdVar = this.a;
                ogo.b(ozdVar);
                int i2 = ozdVar.b;
                int i3 = ozdVar.c;
                if (i2 + j > i3) {
                    return new String(C(j), charset);
                }
                int i4 = (int) j;
                String str = new String(ozdVar.a, i2, i4, charset);
                int i5 = i2 + i4;
                ozdVar.b = i5;
                this.b -= j;
                if (i5 == i3) {
                    this.a = ozdVar.a();
                    oze.b(ozdVar);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a.as(j, "byteCount: "));
    }

    public final String l() {
        return k(this.b, oin.a);
    }

    public final String m(long j) {
        return k(j, oin.a);
    }

    @Override // defpackage.oyl
    public final String n() {
        throw null;
    }

    @Override // defpackage.oyl
    public final String o(long j) {
        throw null;
    }

    public final oym p() {
        return q(this.b);
    }

    @Override // defpackage.oyl
    public final oym q(long j) {
        if (j >= 0 && j <= 2147483647L) {
            if (this.b >= j) {
                if (j >= 4096) {
                    oym s = s((int) j);
                    y(j);
                    return s;
                }
                return new oym(C(j));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a.as(j, "byteCount: "));
    }

    public final oym r() {
        long j = this.b;
        if (j <= 2147483647L) {
            return s((int) j);
        }
        throw new IllegalStateException(a.as(j, "size > Int.MAX_VALUE: "));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        ogo.e(byteBuffer, "sink");
        ozd ozdVar = this.a;
        if (ozdVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), ozdVar.c - ozdVar.b);
        byteBuffer.put(ozdVar.a, ozdVar.b, min);
        int i = ozdVar.b + min;
        ozdVar.b = i;
        this.b -= min;
        if (i == ozdVar.c) {
            this.a = ozdVar.a();
            oze.b(ozdVar);
        }
        return min;
    }

    public final oym s(int i) {
        if (i == 0) {
            return oym.a;
        }
        nxl.v(this.b, 0L, i);
        ozd ozdVar = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            ogo.b(ozdVar);
            int i5 = ozdVar.c;
            int i6 = ozdVar.b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                ozdVar = ozdVar.f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 + i4];
        ozd ozdVar2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            ogo.b(ozdVar2);
            bArr[i7] = ozdVar2.a;
            i2 += ozdVar2.c - ozdVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = ozdVar2.b;
            ozdVar2.d = true;
            i7++;
            ozdVar2 = ozdVar2.f;
        }
        return new ozf(bArr, iArr);
    }

    public final ozd t(int i) {
        if (i > 0) {
            ozd ozdVar = this.a;
            if (ozdVar == null) {
                ozd a = oze.a();
                this.a = a;
                a.g = a;
                a.f = a;
                return a;
            }
            ozd ozdVar2 = ozdVar.g;
            ogo.b(ozdVar2);
            if (ozdVar2.c + i <= 8192 && ozdVar2.e) {
                return ozdVar2;
            }
            ozd a2 = oze.a();
            ozdVar2.d(a2);
            return a2;
        }
        throw new IllegalArgumentException("unexpected capacity");
    }

    public final String toString() {
        return r().toString();
    }

    @Override // defpackage.oyl
    public final short u() {
        int i;
        if (this.b >= 2) {
            ozd ozdVar = this.a;
            ogo.b(ozdVar);
            int i2 = ozdVar.b;
            int i3 = ozdVar.c;
            if (i3 - i2 < 2) {
                i = (d() & 255) | ((d() & 255) << 8);
            } else {
                byte[] bArr = ozdVar.a;
                int i4 = (bArr[i2] & 255) << 8;
                int i5 = bArr[i2 + 1] & 255;
                this.b -= 2;
                int i6 = i2 + 2;
                if (i6 == i3) {
                    this.a = ozdVar.a();
                    oze.b(ozdVar);
                } else {
                    ozdVar.b = i6;
                }
                i = i4 | i5;
            }
            return (short) i;
        }
        throw new EOFException();
    }

    public final short v() {
        short u = u();
        int i = u >>> 8;
        return (short) (((u & 255) << 8) | (i & 255));
    }

    public final void w() {
        y(this.b);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        ogo.e(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            ozd t = t(1);
            int min = Math.min(i, 8192 - t.c);
            byteBuffer.get(t.a, t.c, min);
            i -= min;
            t.c += min;
        }
        this.b += remaining;
        return remaining;
    }

    @Override // defpackage.oyl
    public final void x(long j) {
        throw null;
    }

    @Override // defpackage.oyl
    public final void y(long j) {
        while (j > 0) {
            ozd ozdVar = this.a;
            if (ozdVar != null) {
                int min = (int) Math.min(j, ozdVar.c - ozdVar.b);
                long j2 = min;
                this.b -= j2;
                j -= j2;
                int i = ozdVar.b + min;
                ozdVar.b = i;
                if (i == ozdVar.c) {
                    this.a = ozdVar.a();
                    oze.b(ozdVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // defpackage.oyl
    public final boolean z() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, defpackage.ozi
    public final void close() {
    }

    @Override // defpackage.oyk, defpackage.ozg, java.io.Flushable
    public final void flush() {
    }
}
