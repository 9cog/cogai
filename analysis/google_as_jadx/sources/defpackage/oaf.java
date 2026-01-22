package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: oaf  reason: default package */
/* loaded from: classes.dex */
public final class oaf implements nzx {
    public int a;
    private final oyk b;
    private final oyj c;
    private final oaa d;
    private boolean e;

    public oaf(oyk oykVar) {
        this.b = oykVar;
        oyj oyjVar = new oyj();
        this.c = oyjVar;
        this.d = new oaa(oyjVar);
        this.a = 16384;
    }

    @Override // defpackage.nzx
    public final synchronized void a() {
        if (!this.e) {
            if (oag.a.isLoggable(Level.FINE)) {
                oag.a.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$Writer", "connectionPreface", String.format(">> CONNECTION %s", oag.b.d()));
            }
            oyk oykVar = this.b;
            byte[] k = oag.b.k();
            ogo.e(k, "source");
            if (!((oza) oykVar).c) {
                ((oza) oykVar).b.P(k);
                ((oza) oykVar).c();
                this.b.flush();
            } else {
                throw new IllegalStateException("closed");
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void b(boolean z, int i, oyj oyjVar, int i2) {
        if (!this.e) {
            k(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.b.bV(oyjVar, i2);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    @Override // defpackage.nzx
    public final synchronized void c() {
        if (!this.e) {
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.b.close();
    }

    @Override // defpackage.nzx
    public final synchronized void d(boolean z, int i, int i2) {
        if (!this.e) {
            k(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.b.L(i);
            this.b.L(i2);
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void e(int i, nzw nzwVar) {
        if (!this.e) {
            if (nzwVar.s != -1) {
                k(i, 4, (byte) 3, (byte) 0);
                this.b.L(nzwVar.s);
                this.b.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void f(int i, long j) {
        if (!this.e) {
            if (j != 0) {
                k(i, 4, (byte) 8, (byte) 0);
                this.b.L((int) j);
                this.b.flush();
            } else {
                throw oag.d("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", 0L);
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void g(nzw nzwVar, byte[] bArr) {
        if (!this.e) {
            if (nzwVar.s != -1) {
                k(0, 8, (byte) 7, (byte) 0);
                this.b.L(0);
                this.b.L(nzwVar.s);
                this.b.flush();
            } else {
                throw oag.d("errorCode.httpCode == -1", new Object[0]);
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void h(int i, List list) {
        byte b;
        byte b2;
        int i2;
        int i3;
        if (!this.e) {
            oaa oaaVar = this.d;
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                nzy nzyVar = (nzy) list.get(i4);
                oym g = nzyVar.f.g();
                oym oymVar = nzyVar.g;
                Integer num = (Integer) oab.c.get(g);
                if (num != null) {
                    int intValue = num.intValue();
                    i3 = intValue + 1;
                    if (i3 >= 2 && i3 <= 7) {
                        if (oab.b[intValue].g.equals(oymVar)) {
                            i2 = i3;
                        } else if (oab.b[i3].g.equals(oymVar)) {
                            i3 = intValue + 2;
                            i2 = i3;
                        }
                    }
                    i2 = i3;
                    i3 = -1;
                } else {
                    i2 = -1;
                    i3 = -1;
                }
                if (i3 == -1) {
                    int i5 = oaaVar.d + 1;
                    while (true) {
                        nzy[] nzyVarArr = oaaVar.b;
                        if (i5 < nzyVarArr.length) {
                            if (nzyVarArr[i5].f.equals(g)) {
                                if (oaaVar.b[i5].g.equals(oymVar)) {
                                    int i6 = i5 - oaaVar.d;
                                    int length = oab.b.length;
                                    i3 = i6 + 61;
                                    break;
                                } else if (i2 == -1) {
                                    int length2 = oab.b.length;
                                    i2 = (i5 - oaaVar.d) + 61;
                                }
                            }
                            i5++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                }
                if (i3 != -1) {
                    oaaVar.c(i3, 127, 128);
                } else if (i2 == -1) {
                    oaaVar.a.I(64);
                    oaaVar.b(g);
                    oaaVar.b(oymVar);
                    oaaVar.a(nzyVar);
                } else if (g.i(oab.a) && !nzy.e.equals(g)) {
                    oaaVar.c(i2, 15, 0);
                    oaaVar.b(oymVar);
                } else {
                    oaaVar.c(i2, 63, 64);
                    oaaVar.b(oymVar);
                    oaaVar.a(nzyVar);
                }
            }
            long j = this.c.b;
            int min = (int) Math.min(this.a, j);
            long j2 = min;
            int i7 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i7 == 0) {
                b = 4;
            } else {
                b = 0;
            }
            k(i, min, (byte) 1, b);
            this.b.bV(this.c, j2);
            if (i7 > 0) {
                long j3 = j - j2;
                while (j3 > 0) {
                    int min2 = (int) Math.min(this.a, j3);
                    long j4 = min2;
                    j3 -= j4;
                    if (j3 == 0) {
                        b2 = 4;
                    } else {
                        b2 = 0;
                    }
                    k(i, min2, (byte) 9, b2);
                    this.b.bV(this.c, j4);
                }
            }
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void i(out outVar) {
        if (!this.e) {
            int i = this.a;
            if ((outVar.a & 32) != 0) {
                i = ((int[]) outVar.b)[5];
            }
            this.a = i;
            k(0, 0, (byte) 4, (byte) 1);
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // defpackage.nzx
    public final synchronized void j(out outVar) {
        int i;
        if (!this.e) {
            int i2 = 0;
            k(0, Integer.bitCount(outVar.a) * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (outVar.e(i2)) {
                    if (i2 == 4) {
                        int i3 = i2;
                        i2 = 3;
                        i = i3;
                    } else {
                        i = 7;
                        if (i2 == 7) {
                            i2 = 4;
                        } else {
                            i = i2;
                        }
                    }
                    this.b.M(i2);
                    this.b.L(outVar.c(i));
                    i2 = i;
                }
                i2++;
            }
            this.b.flush();
        } else {
            throw new IOException("closed");
        }
    }

    final void k(int i, int i2, byte b, byte b2) {
        if (oag.a.isLoggable(Level.FINE)) {
            oag.a.logp(Level.FINE, "io.grpc.okhttp.internal.framed.Http2$Writer", "frameHeader", oad.a(false, i, i2, b, b2));
        }
        int i3 = this.a;
        if (i2 <= i3) {
            if ((Integer.MIN_VALUE & i) == 0) {
                oyk oykVar = this.b;
                oykVar.J((i2 >>> 16) & 255);
                oykVar.J((i2 >>> 8) & 255);
                oykVar.J(i2 & 255);
                this.b.J(b);
                this.b.J(b2);
                this.b.L(i & Integer.MAX_VALUE);
                return;
            }
            throw oag.d("reserved bit set: %s", Integer.valueOf(i));
        }
        throw oag.d("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
    }
}
