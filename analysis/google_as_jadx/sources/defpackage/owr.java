package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: owr  reason: default package */
/* loaded from: classes.dex */
public final class owr implements Closeable {
    private static final Logger b = Logger.getLogger(ovt.class.getName());
    public int a;
    private final oyk c;
    private final oyj d;
    private boolean e;
    private final ovr f;

    public owr(oyk oykVar) {
        ogo.e(oykVar, "sink");
        this.c = oykVar;
        oyj oyjVar = new oyj();
        this.d = oyjVar;
        this.a = 16384;
        this.f = new ovr(oyjVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        r0 = r3.f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(owv owvVar) {
        ovr ovrVar;
        int min;
        int i;
        ogo.e(owvVar, "peerSettings");
        if (!this.e) {
            int i2 = this.a;
            if ((owvVar.a & 32) != 0) {
                i2 = owvVar.b[5];
            }
            this.a = i2;
            if (owvVar.b() != -1 && (i = ovrVar.d) != (min = Math.min(owvVar.b(), 16384))) {
                if (min < i) {
                    ovrVar.b = Math.min(ovrVar.b, min);
                }
                ovrVar.c = true;
                ovrVar.d = min;
                int i3 = ovrVar.h;
                if (min < i3) {
                    if (min == 0) {
                        ovrVar.a();
                    } else {
                        ovrVar.e(i3 - min);
                    }
                }
            }
            e(0, 0, 4, 1);
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void b() {
        if (!this.e) {
            Logger logger = b;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(oty.k(">> CONNECTION ".concat(ovt.a.d()), new Object[0]));
            }
            oyk oykVar = this.c;
            oym oymVar = ovt.a;
            ogo.e(oymVar, "byteString");
            if (!((oza) oykVar).c) {
                ((oza) oykVar).b.E(oymVar);
                ((oza) oykVar).c();
                this.c.flush();
            } else {
                throw new IllegalStateException("closed");
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void c(boolean z, int i, oyj oyjVar, int i2) {
        if (!this.e) {
            e(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                oyk oykVar = this.c;
                ogo.b(oyjVar);
                oykVar.bV(oyjVar, i2);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.c.close();
    }

    public final synchronized void d() {
        if (!this.e) {
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Logger logger = b;
        if (logger.isLoggable(Level.FINE)) {
            oym oymVar = ovt.a;
            logger.fine(ovt.b(false, i, i2, i3, i4));
        }
        int i5 = this.a;
        if (i2 <= i5) {
            if ((Integer.MIN_VALUE & i) == 0) {
                oyk oykVar = this.c;
                byte[] bArr = oty.a;
                ogo.e(oykVar, "<this>");
                oykVar.J((i2 >>> 16) & 255);
                oykVar.J((i2 >>> 8) & 255);
                oykVar.J(i2 & 255);
                this.c.J(i3);
                this.c.J(i4);
                this.c.L(i & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(a.ak(i, "reserved bit set: "));
        }
        throw new IllegalArgumentException(bfn.d(i2, i5, "FRAME_SIZE_ERROR length > ", ": "));
    }

    public final synchronized void f(boolean z, int i, List list) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!this.e) {
            ovr ovrVar = this.f;
            if (ovrVar.c) {
                int i6 = ovrVar.b;
                if (i6 < ovrVar.d) {
                    ovrVar.d(i6, 31, 32);
                }
                ovrVar.c = false;
                ovrVar.b = Integer.MAX_VALUE;
                ovrVar.d(ovrVar.d, 31, 32);
            }
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                ovp ovpVar = (ovp) list.get(i7);
                oym g = ovpVar.g.g();
                oym oymVar = ovpVar.h;
                ovp[] ovpVarArr = ovs.a;
                Integer num = (Integer) ovs.b.get(g);
                if (num != null) {
                    int intValue = num.intValue();
                    i5 = intValue + 1;
                    if (i5 >= 2 && i5 < 8) {
                        if (ogo.i(ovs.a[intValue].h, oymVar)) {
                            i4 = i5;
                        } else if (ogo.i(ovs.a[i5].h, oymVar)) {
                            i5 = intValue + 2;
                            i4 = i5;
                        }
                    }
                    i4 = i5;
                    i5 = -1;
                } else {
                    i4 = -1;
                    i5 = -1;
                }
                if (i5 == -1) {
                    int i8 = ovrVar.f + 1;
                    int length = ovrVar.e.length;
                    while (true) {
                        if (i8 < length) {
                            ovp ovpVar2 = ovrVar.e[i8];
                            ogo.b(ovpVar2);
                            if (ogo.i(ovpVar2.g, g)) {
                                ovp ovpVar3 = ovrVar.e[i8];
                                ogo.b(ovpVar3);
                                if (ogo.i(ovpVar3.h, oymVar)) {
                                    int i9 = i8 - ovrVar.f;
                                    int length2 = ovs.a.length;
                                    i5 = i9 + 61;
                                    break;
                                } else if (i4 == -1) {
                                    int length3 = ovs.a.length;
                                    i4 = (i8 - ovrVar.f) + 61;
                                }
                            }
                            i8++;
                        } else {
                            i5 = -1;
                            break;
                        }
                    }
                }
                if (i5 != -1) {
                    ovrVar.d(i5, 127, 128);
                } else if (i4 == -1) {
                    ovrVar.a.I(64);
                    ovrVar.c(g);
                    ovrVar.c(oymVar);
                    ovrVar.b(ovpVar);
                } else if (g.i(ovp.a) && !ogo.i(ovp.f, g)) {
                    ovrVar.d(i4, 15, 0);
                    ovrVar.c(oymVar);
                } else {
                    ovrVar.d(i4, 63, 64);
                    ovrVar.c(oymVar);
                    ovrVar.b(ovpVar);
                }
            }
            long j = this.d.b;
            long min = Math.min(this.a, j);
            int i10 = (j > min ? 1 : (j == min ? 0 : -1));
            if (i10 == 0) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            if (z) {
                i2 |= 1;
            }
            e(i, (int) min, 1, i2);
            this.c.bV(this.d, min);
            if (i10 > 0) {
                long j2 = j - min;
                while (j2 > 0) {
                    long min2 = Math.min(this.a, j2);
                    j2 -= min2;
                    int i11 = (int) min2;
                    if (j2 == 0) {
                        i3 = 4;
                    } else {
                        i3 = 0;
                    }
                    e(i, i11, 9, i3);
                    this.c.bV(this.d, min2);
                }
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void g(boolean z, int i, int i2) {
        if (!this.e) {
            e(0, 8, 6, z ? 1 : 0);
            this.c.L(i);
            this.c.L(i2);
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void h(int i, ovo ovoVar) {
        ogo.e(ovoVar, "errorCode");
        if (!this.e) {
            int i2 = ovoVar.o;
            e(i, 4, 3, 0);
            this.c.L(ovoVar.o);
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void i(owv owvVar) {
        int i;
        if (!this.e) {
            e(0, Integer.bitCount(owvVar.a) * 6, 4, 0);
            for (int i2 = 0; i2 < 10; i2++) {
                if (owvVar.f(i2)) {
                    if (i2 != 4) {
                        if (i2 != 7) {
                            i = i2;
                        } else {
                            i = 4;
                        }
                    } else {
                        i = 3;
                    }
                    this.c.M(i);
                    this.c.L(owvVar.a(i2));
                }
            }
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void j(int i, long j) {
        if (!this.e) {
            if (j != 0 && j <= 2147483647L) {
                e(i, 4, 8, 0);
                this.c.L((int) j);
                this.c.flush();
            } else {
                throw new IllegalArgumentException(a.as(j, "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: "));
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void k(int i, ovo ovoVar) {
        ogo.e(ovoVar, "errorCode");
        if (!this.e) {
            int i2 = ovoVar.o;
            e(0, 8, 7, 0);
            this.c.L(i);
            this.c.L(ovoVar.o);
            this.c.flush();
        } else {
            throw new IOException("closed");
        }
    }
}
