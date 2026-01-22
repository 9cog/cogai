package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: ozc  reason: default package */
/* loaded from: classes.dex */
public final class ozc implements oyl {
    public final ozi a;
    public final oyj b = new oyj();
    public boolean c;

    public ozc(ozi oziVar) {
        this.a = oziVar;
    }

    @Override // defpackage.oyl
    public final boolean A(long j) {
        oyj oyjVar;
        if (j >= 0) {
            if (!this.c) {
                do {
                    oyjVar = this.b;
                    if (oyjVar.b >= j) {
                        return true;
                    }
                } while (this.a.b(oyjVar, 8192L) != -1);
                return false;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(a.as(j, "byteCount < 0: "));
    }

    @Override // defpackage.oyl
    public final byte[] C(long j) {
        x(j);
        return this.b.C(j);
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.a.a();
    }

    @Override // defpackage.ozi
    public final long b(oyj oyjVar, long j) {
        if (j >= 0) {
            if (!this.c) {
                oyj oyjVar2 = this.b;
                if (oyjVar2.b == 0 && this.a.b(oyjVar2, 8192L) == -1) {
                    return -1L;
                }
                return this.b.b(oyjVar, Math.min(j, this.b.b));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(a.as(j, "byteCount < 0: "));
    }

    public final int c() {
        x(4L);
        int f = this.b.f();
        int i = f >>> 24;
        int i2 = 16711680 & f;
        int i3 = 65280 & f;
        return ((f & 255) << 24) | i | (i2 >>> 8) | (i3 << 8);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, defpackage.ozi
    public final void close() {
        if (!this.c) {
            this.c = true;
            this.a.close();
            this.b.w();
        }
    }

    @Override // defpackage.oyl
    public final byte d() {
        x(1L);
        return this.b.d();
    }

    public final long e() {
        return g((byte) 0, Long.MAX_VALUE);
    }

    @Override // defpackage.oyl
    public final int f() {
        x(4L);
        return this.b.f();
    }

    public final long g(byte b, long j) {
        if (!this.c) {
            long j2 = 0;
            while (j2 < j) {
                long h = this.b.h(b, j2, j);
                if (h != -1) {
                    return h;
                }
                oyj oyjVar = this.b;
                long j3 = oyjVar.b;
                if (j3 >= j || this.a.b(oyjVar, 8192L) == -1) {
                    return -1L;
                }
                j2 = Math.max(j2, j3);
            }
            return -1L;
        }
        throw new IllegalStateException("closed");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0168 A[SYNTHETIC] */
    @Override // defpackage.oyl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(oym oymVar) {
        String str;
        int i;
        int i2;
        long j;
        String str2 = "targetBytes";
        ogo.e(oymVar, "targetBytes");
        ogo.e(oymVar, "targetBytes");
        if (!this.c) {
            long j2 = 0;
            long j3 = 0;
            while (true) {
                oyj oyjVar = this.b;
                ogo.e(oymVar, str2);
                if (j3 >= j2) {
                    ozd ozdVar = oyjVar.a;
                    if (ozdVar != null) {
                        long j4 = oyjVar.b;
                        int i3 = 0;
                        if (j4 - j3 < j3) {
                            while (j4 > j3) {
                                ozdVar = ozdVar.g;
                                ogo.b(ozdVar);
                                j4 -= ozdVar.c - ozdVar.b;
                            }
                            if (ozdVar != null) {
                                if (oymVar.b() == 2) {
                                    byte a = oymVar.a(0);
                                    byte a2 = oymVar.a(1);
                                    long j5 = j3;
                                    while (j4 < oyjVar.b) {
                                        byte[] bArr = ozdVar.a;
                                        long j6 = ozdVar.b + j5;
                                        int i4 = ozdVar.c;
                                        for (int i5 = (int) (j6 - j4); i5 < i4; i5++) {
                                            byte b = bArr[i5];
                                            if (b == a || b == a2) {
                                                j = (i5 - ozdVar.b) + j4;
                                                str = str2;
                                                break;
                                            }
                                        }
                                        j5 = (ozdVar.c - ozdVar.b) + j4;
                                        ozdVar = ozdVar.f;
                                        ogo.b(ozdVar);
                                        j4 = j5;
                                    }
                                } else {
                                    byte[] bArr2 = oymVar.b;
                                    long j7 = j3;
                                    while (j4 < oyjVar.b) {
                                        byte[] bArr3 = ozdVar.a;
                                        long j8 = ozdVar.b + j7;
                                        int i6 = ozdVar.c;
                                        int i7 = (int) (j8 - j4);
                                        while (i7 < i6) {
                                            byte b2 = bArr3[i7];
                                            int length = bArr2.length;
                                            while (i3 < length) {
                                                str = str2;
                                                if (b2 == bArr2[i3]) {
                                                    j = (i7 - ozdVar.b) + j4;
                                                    break;
                                                }
                                                i3++;
                                                str2 = str;
                                            }
                                            i7++;
                                            i3 = 0;
                                        }
                                        j7 = (ozdVar.c - ozdVar.b) + j4;
                                        ozdVar = ozdVar.f;
                                        ogo.b(ozdVar);
                                        j4 = j7;
                                        str2 = str2;
                                        i3 = 0;
                                    }
                                }
                                j = -1;
                            }
                        } else {
                            str = str2;
                            long j9 = 0;
                            while (true) {
                                long j10 = (ozdVar.c - ozdVar.b) + j9;
                                if (j10 > j3) {
                                    break;
                                }
                                ozdVar = ozdVar.f;
                                ogo.b(ozdVar);
                                j9 = j10;
                            }
                            if (ozdVar != null) {
                                if (oymVar.b() == 2) {
                                    byte a3 = oymVar.a(0);
                                    byte a4 = oymVar.a(1);
                                    long j11 = j3;
                                    while (j9 < oyjVar.b) {
                                        byte[] bArr4 = ozdVar.a;
                                        long j12 = ozdVar.b + j11;
                                        int i8 = ozdVar.c;
                                        i = (int) (j12 - j9);
                                        while (i < i8) {
                                            byte b3 = bArr4[i];
                                            if (b3 != a3 && b3 != a4) {
                                                i++;
                                            } else {
                                                i2 = ozdVar.b;
                                                j = (i - i2) + j9;
                                                break;
                                            }
                                        }
                                        j11 = (ozdVar.c - ozdVar.b) + j9;
                                        ozdVar = ozdVar.f;
                                        ogo.b(ozdVar);
                                        j9 = j11;
                                    }
                                } else {
                                    int i9 = 0;
                                    byte[] bArr5 = oymVar.b;
                                    long j13 = j3;
                                    while (j9 < oyjVar.b) {
                                        byte[] bArr6 = ozdVar.a;
                                        long j14 = ozdVar.b + j13;
                                        int i10 = ozdVar.c;
                                        i = (int) (j14 - j9);
                                        while (i < i10) {
                                            byte b4 = bArr6[i];
                                            int length2 = bArr5.length;
                                            for (int i11 = i9; i11 < length2; i11++) {
                                                if (b4 == bArr5[i11]) {
                                                    i2 = ozdVar.b;
                                                    j = (i - i2) + j9;
                                                    break;
                                                }
                                            }
                                            i++;
                                            i9 = 0;
                                        }
                                        j13 = (ozdVar.c - ozdVar.b) + j9;
                                        ozdVar = ozdVar.f;
                                        ogo.b(ozdVar);
                                        j9 = j13;
                                        i9 = 0;
                                    }
                                }
                            }
                            j = -1;
                        }
                        if (j == -1) {
                            return j;
                        }
                        oyj oyjVar2 = this.b;
                        ozi oziVar = this.a;
                        long j15 = oyjVar2.b;
                        if (oziVar.b(oyjVar2, 8192L) == -1) {
                            return -1L;
                        }
                        j3 = Math.max(j3, j15);
                        str2 = str;
                        j2 = 0;
                    }
                    str = str2;
                    j = -1;
                    if (j == -1) {
                    }
                } else {
                    throw new IllegalArgumentException(a.as(j3, "fromIndex < 0: "));
                }
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        if (!this.c) {
            return true;
        }
        return false;
    }

    @Override // defpackage.oyl
    public final InputStream j() {
        return new ozb(this);
    }

    @Override // defpackage.oyl
    public final String n() {
        return o(Long.MAX_VALUE);
    }

    @Override // defpackage.oyl
    public final String o(long j) {
        long j2;
        if (j >= 0) {
            if (j == Long.MAX_VALUE) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j + 1;
            }
            long g = g((byte) 10, j2);
            if (g != -1) {
                return ozl.a(this.b, g);
            }
            if (j2 < Long.MAX_VALUE && A(j2) && this.b.c((-1) + j2) == 13 && A(1 + j2) && this.b.c(j2) == 10) {
                return ozl.a(this.b, j2);
            }
            oyj oyjVar = new oyj();
            oyj oyjVar2 = this.b;
            oyjVar2.D(oyjVar, 0L, Math.min(32L, oyjVar2.b));
            throw new EOFException("\\n not found: limit=" + Math.min(this.b.b, j) + " content=" + oyjVar.p().d() + "…");
        }
        throw new IllegalArgumentException(a.as(j, "limit < 0: "));
    }

    @Override // defpackage.oyl
    public final oym q(long j) {
        x(j);
        return this.b.q(j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        ogo.e(byteBuffer, "sink");
        oyj oyjVar = this.b;
        if (oyjVar.b == 0 && this.a.b(oyjVar, 8192L) == -1) {
            return -1;
        }
        return this.b.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.a + ")";
    }

    @Override // defpackage.oyl
    public final short u() {
        x(2L);
        return this.b.u();
    }

    @Override // defpackage.oyl
    public final void x(long j) {
        if (A(j)) {
            return;
        }
        throw new EOFException();
    }

    @Override // defpackage.oyl
    public final void y(long j) {
        if (!this.c) {
            while (j > 0) {
                oyj oyjVar = this.b;
                if (oyjVar.b == 0 && this.a.b(oyjVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.b.b);
                this.b.y(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyl
    public final boolean z() {
        if (!this.c) {
            oyj oyjVar = this.b;
            if (oyjVar.z() && this.a.b(oyjVar, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }
}
