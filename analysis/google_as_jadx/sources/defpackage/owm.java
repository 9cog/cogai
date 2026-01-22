package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: owm  reason: default package */
/* loaded from: classes.dex */
public final class owm implements Closeable {
    public static final Logger a;
    public final oyl b;
    private final owl c;
    private final ovq d;

    static {
        Logger logger = Logger.getLogger(ovt.class.getName());
        ogo.d(logger, "getLogger(...)");
        a = logger;
    }

    public owm(oyl oylVar) {
        ogo.e(oylVar, "source");
        this.b = oylVar;
        owl owlVar = new owl(oylVar);
        this.c = owlVar;
        this.d = new ovq(owlVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
        throw new java.io.IOException(defpackage.a.ak(r3, "Invalid dynamic table size update "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List b(int i, int i2, int i3, int i4) {
        int b;
        owl owlVar = this.c;
        owlVar.d = i;
        owlVar.a = i;
        owlVar.e = i2;
        owlVar.b = i3;
        owlVar.c = i4;
        while (true) {
            ovq ovqVar = this.d;
            if (!ovqVar.c.z()) {
                int z = oty.z(ovqVar.c.d());
                if (z != 128) {
                    if ((z & 128) == 128) {
                        b = ovqVar.b(z, 127);
                        int i5 = b - 1;
                        if (ovq.h(i5)) {
                            ovp[] ovpVarArr = ovs.a;
                            ovqVar.b.add(ovs.a[i5]);
                        } else {
                            ovp[] ovpVarArr2 = ovs.a;
                            int length = ovs.a.length;
                            int a2 = ovqVar.a(b - 62);
                            if (a2 < 0) {
                                break;
                            }
                            ovp[] ovpVarArr3 = ovqVar.d;
                            if (a2 >= ovpVarArr3.length) {
                                break;
                            }
                            List list = ovqVar.b;
                            ovp ovpVar = ovpVarArr3[a2];
                            ogo.b(ovpVar);
                            list.add(ovpVar);
                        }
                    } else if (z == 64) {
                        ovp[] ovpVarArr4 = ovs.a;
                        oym d = ovqVar.d();
                        ovs.a(d);
                        ovqVar.g(new ovp(d, ovqVar.d()));
                    } else if ((z & 64) == 64) {
                        ovqVar.g(new ovp(ovqVar.c(ovqVar.b(z, 63) - 1), ovqVar.d()));
                    } else if ((z & 32) == 32) {
                        int b2 = ovqVar.b(z, 31);
                        ovqVar.a = b2;
                        if (b2 < 0 || b2 > 4096) {
                            break;
                        }
                        int i6 = ovqVar.f;
                        if (b2 < i6) {
                            if (b2 == 0) {
                                ovqVar.e();
                            } else {
                                ovqVar.f(i6 - b2);
                            }
                        }
                    } else if (z != 16 && z != 0) {
                        ovqVar.b.add(new ovp(ovqVar.c(ovqVar.b(z, 15) - 1), ovqVar.d()));
                    } else {
                        ovp[] ovpVarArr5 = ovs.a;
                        oym d2 = ovqVar.d();
                        ovs.a(d2);
                        ovqVar.b.add(new ovp(d2, ovqVar.d()));
                    }
                } else {
                    throw new IOException("index == 0");
                }
            } else {
                List list2 = this.d.b;
                List as = obr.as(list2);
                list2.clear();
                return as;
            }
        }
        throw new IOException("Header index too large " + b);
    }

    private final void c() {
        this.b.f();
        this.b.d();
        byte[] bArr = oty.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x027d, code lost:
        throw new java.io.IOException(defpackage.a.ak(r8, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(boolean z, owb owbVar) {
        int i;
        boolean z2;
        long j;
        long j2;
        int i2;
        boolean z3;
        boolean z4;
        Object[] array;
        int i3 = 0;
        try {
            this.b.x(9L);
            int g = oty.g(this.b);
            if (g <= 16384) {
                int z5 = oty.z(this.b.d());
                int z6 = oty.z(this.b.d());
                int f = this.b.f();
                int i4 = f & Integer.MAX_VALUE;
                Logger logger = a;
                if (logger.isLoggable(Level.FINE)) {
                    oym oymVar = ovt.a;
                    logger.fine(ovt.b(true, i4, g, z5, z6));
                }
                if (z) {
                    if (z5 != 4) {
                        oym oymVar2 = ovt.a;
                        throw new IOException("Expected a SETTINGS frame but was ".concat(String.valueOf(ovt.a(z5))));
                    }
                } else {
                    switch (z5) {
                        case 0:
                            if (i4 != 0) {
                                int i5 = z6 & 1;
                                if ((z6 & 32) == 0) {
                                    if ((z6 & 8) != 0) {
                                        i3 = oty.z(this.b.d());
                                    }
                                    int B = nxl.B(g, z6, i3);
                                    long j3 = B;
                                    oyl oylVar = this.b;
                                    ogo.e(oylVar, "source");
                                    owj owjVar = owbVar.a;
                                    if (owj.n(i4)) {
                                        ogo.e(oylVar, "source");
                                        oyj oyjVar = new oyj();
                                        oylVar.x(j3);
                                        oylVar.b(oyjVar, j3);
                                        owjVar.j.e(new owc(owjVar.d + "[" + i4 + "] onData", owjVar, i4, oyjVar, B));
                                    } else {
                                        owq a2 = owjVar.a(i4);
                                        if (a2 == null) {
                                            owbVar.a.k(i4, ovo.b);
                                            owbVar.a.g(j3);
                                            oylVar.y(j3);
                                        } else {
                                            ogo.e(oylVar, "source");
                                            ogo.e(oylVar, "source");
                                            owo owoVar = a2.g;
                                            owq owqVar = owoVar.f;
                                            long j4 = j3;
                                            while (true) {
                                                if (j4 > 0) {
                                                    synchronized (owoVar.f) {
                                                        z2 = owoVar.b;
                                                        j = owoVar.d.b + j4;
                                                        i = i5;
                                                        j2 = owoVar.a;
                                                    }
                                                    if (j > j2) {
                                                        oylVar.y(j4);
                                                        owoVar.f.h(ovo.d);
                                                    } else if (z2) {
                                                        oylVar.y(j4);
                                                    } else {
                                                        long b = oylVar.b(owoVar.c, j4);
                                                        if (b != -1) {
                                                            j4 -= b;
                                                            owq owqVar2 = owoVar.f;
                                                            synchronized (owqVar2) {
                                                                if (owoVar.e) {
                                                                    owoVar.c.w();
                                                                } else {
                                                                    oyj oyjVar2 = owoVar.d;
                                                                    long j5 = oyjVar2.b;
                                                                    oyjVar2.H(owoVar.c);
                                                                    if (j5 == 0) {
                                                                        owqVar2.notifyAll();
                                                                    }
                                                                }
                                                            }
                                                            i5 = i;
                                                        } else {
                                                            throw new EOFException();
                                                        }
                                                    }
                                                } else {
                                                    i = i5;
                                                    owoVar.c(j3);
                                                }
                                            }
                                            if (i != 0) {
                                                a2.i(oty.b, true);
                                            }
                                        }
                                    }
                                    this.b.y(i3);
                                    return true;
                                }
                                throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                            }
                            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                        case 1:
                            if (i4 != 0) {
                                int i6 = z6 & 1;
                                int i7 = z6 & 32;
                                if ((z6 & 8) != 0) {
                                    i2 = oty.z(this.b.d());
                                } else {
                                    i2 = 0;
                                }
                                if (i7 != 0) {
                                    c();
                                    g -= 5;
                                }
                                List b2 = b(nxl.B(g, z6, i2), i2, z6, i4);
                                ogo.e(b2, "headerBlock");
                                owj owjVar2 = owbVar.a;
                                if (owj.n(i4)) {
                                    ogo.e(b2, "requestHeaders");
                                    owjVar2.j.e(new owd(owjVar2.d + "[" + i4 + "] onHeaders", owjVar2, i4, b2));
                                } else {
                                    synchronized (owjVar2) {
                                        owq a3 = owjVar2.a(i4);
                                        if (1 != i6) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                        if (a3 == null) {
                                            if (!owjVar2.g) {
                                                if (i4 > owjVar2.e) {
                                                    if ((f & 1) != owjVar2.f % 2) {
                                                        z4 = true;
                                                        owq owqVar3 = new owq(i4, owjVar2, false, z3, oty.p(b2));
                                                        owjVar2.e = i4;
                                                        owjVar2.c.put(Integer.valueOf(i4), owqVar3);
                                                        owjVar2.h.a().e(new ovy(owjVar2.d + "[" + i4 + "] onStream", owjVar2, owqVar3));
                                                    }
                                                }
                                            }
                                        } else {
                                            z4 = true;
                                            a3.i(oty.p(b2), z3);
                                        }
                                        return z4;
                                    }
                                }
                                return true;
                            }
                            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                        case 2:
                            if (g == 5) {
                                if (i4 != 0) {
                                    c();
                                    return true;
                                }
                                throw new IOException("TYPE_PRIORITY streamId == 0");
                            }
                            throw new IOException(a.ar(g, "TYPE_PRIORITY length: ", " != 5"));
                        case 3:
                            if (g == 4) {
                                if (i4 != 0) {
                                    int f2 = this.b.f();
                                    ovo C = nxl.C(f2);
                                    if (C != null) {
                                        owj owjVar3 = owbVar.a;
                                        if (owj.n(i4)) {
                                            owjVar3.j.e(new owf(owjVar3.d + "[" + i4 + "] onReset", owjVar3, i4));
                                        } else {
                                            owq b3 = owjVar3.b(i4);
                                            if (b3 != null) {
                                                b3.j(C);
                                            }
                                        }
                                        return true;
                                    }
                                    throw new IOException(a.ak(f2, "TYPE_RST_STREAM unexpected error code: "));
                                }
                                throw new IOException("TYPE_RST_STREAM streamId == 0");
                            }
                            throw new IOException(a.ar(g, "TYPE_RST_STREAM length: ", " != 4"));
                        case 4:
                            break;
                        case Barcode.PRODUCT /* 5 */:
                            if (i4 != 0) {
                                if ((z6 & 8) != 0) {
                                    i3 = oty.z(this.b.d());
                                }
                                int f3 = this.b.f() & Integer.MAX_VALUE;
                                List b4 = b(nxl.B(g - 4, z6, i3), i3, z6, i4);
                                ogo.e(b4, "requestHeaders");
                                ogo.e(b4, "requestHeaders");
                                owj owjVar4 = owbVar.a;
                                synchronized (owjVar4) {
                                    Set set = owjVar4.w;
                                    Integer valueOf = Integer.valueOf(f3);
                                    if (set.contains(valueOf)) {
                                        owjVar4.k(f3, ovo.b);
                                    } else {
                                        owjVar4.w.add(valueOf);
                                        owjVar4.j.e(new owe(owjVar4.d + "[" + f3 + "] onRequest", owjVar4, f3, b4));
                                    }
                                }
                                return true;
                            }
                            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                        case Barcode.SMS /* 6 */:
                            if (g == 8) {
                                if (i4 == 0) {
                                    int i8 = z6 & 1;
                                    oyl oylVar2 = this.b;
                                    int f4 = oylVar2.f();
                                    int f5 = oylVar2.f();
                                    if (i8 != 0) {
                                        owj owjVar5 = owbVar.a;
                                        synchronized (owjVar5) {
                                            if (f4 != 1) {
                                                if (f4 != 2) {
                                                    if (f4 == 3) {
                                                        owjVar5.o++;
                                                        owjVar5.notifyAll();
                                                    }
                                                } else {
                                                    owjVar5.n++;
                                                }
                                            } else {
                                                owjVar5.l++;
                                            }
                                        }
                                    } else {
                                        owj owjVar6 = owbVar.a;
                                        owjVar6.i.e(new ovz(String.valueOf(owjVar6.d).concat(" ping"), owjVar6, f4, f5));
                                    }
                                    return true;
                                }
                                throw new IOException("TYPE_PING streamId != 0");
                            }
                            throw new IOException(a.ak(g, "TYPE_PING length != 8: "));
                        case Barcode.TEXT /* 7 */:
                            if (g >= 8) {
                                if (i4 == 0) {
                                    oyl oylVar3 = this.b;
                                    int i9 = g - 8;
                                    int f6 = oylVar3.f();
                                    int f7 = oylVar3.f();
                                    if (nxl.C(f7) != null) {
                                        oym oymVar3 = oym.a;
                                        if (i9 > 0) {
                                            oymVar3 = this.b.q(i9);
                                        }
                                        ogo.e(oymVar3, "debugData");
                                        oymVar3.b();
                                        owj owjVar7 = owbVar.a;
                                        synchronized (owjVar7) {
                                            array = owjVar7.c.values().toArray(new owq[0]);
                                            owjVar7.g = true;
                                        }
                                        owq[] owqVarArr = (owq[]) array;
                                        int length = owqVarArr.length;
                                        while (i3 < length) {
                                            owq owqVar4 = owqVarArr[i3];
                                            if (owqVar4.a > f6 && owqVar4.l()) {
                                                owqVar4.j(ovo.h);
                                                owbVar.a.b(owqVar4.a);
                                            }
                                            i3++;
                                        }
                                        return true;
                                    }
                                    throw new IOException(a.ak(f7, "TYPE_GOAWAY unexpected error code: "));
                                }
                                throw new IOException("TYPE_GOAWAY streamId != 0");
                            }
                            throw new IOException(a.ak(g, "TYPE_GOAWAY length < 8: "));
                        case 8:
                            if (g == 4) {
                                long f8 = this.b.f() & 2147483647L;
                                if (f8 != 0) {
                                    if (i4 == 0) {
                                        owj owjVar8 = owbVar.a;
                                        synchronized (owjVar8) {
                                            owjVar8.t += f8;
                                            owjVar8.notifyAll();
                                        }
                                    } else {
                                        owq a4 = owbVar.a.a(i4);
                                        if (a4 != null) {
                                            synchronized (a4) {
                                                a4.d(f8);
                                            }
                                        }
                                    }
                                    return true;
                                }
                                throw new IOException("windowSizeIncrement was 0");
                            }
                            throw new IOException(a.ak(g, "TYPE_WINDOW_UPDATE length !=4: "));
                        default:
                            this.b.y(g);
                            return true;
                    }
                }
                if (i4 == 0) {
                    if ((z6 & 1) != 0) {
                        if (g != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                    } else if (g % 6 == 0) {
                        owv owvVar = new owv();
                        ohi n = ogl.n(ogl.o(0, g), 6);
                        int i10 = n.a;
                        int i11 = n.b;
                        int i12 = n.c;
                        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                            while (true) {
                                char u = (char) this.b.u();
                                int f9 = this.b.f();
                                if (u != 2) {
                                    if (u != 3) {
                                        if (u != 4) {
                                            if (u == 5 && (f9 < 16384 || f9 > 16777215)) {
                                            }
                                        } else if (f9 >= 0) {
                                            u = 7;
                                        } else {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                    } else {
                                        u = 4;
                                    }
                                } else if (f9 != 0 && f9 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                owvVar.g(u, f9);
                                if (i10 != i11) {
                                    i10 += i12;
                                }
                            }
                        }
                        owj owjVar9 = owbVar.a;
                        owjVar9.i.e(new owa(String.valueOf(owjVar9.d).concat(" applyAndAckSettings"), owbVar, owvVar));
                    } else {
                        throw new IOException(a.ak(g, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    return true;
                }
                throw new IOException("TYPE_SETTINGS streamId != 0");
            }
            throw new IOException(a.ak(g, "FRAME_SIZE_ERROR: "));
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
