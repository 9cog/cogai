package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
/* compiled from: PG */
/* renamed from: oyq  reason: default package */
/* loaded from: classes.dex */
public final class oyq implements ozi {
    private byte a;
    private final ozc b;
    private final Inflater c;
    private final oyr d;
    private final CRC32 e;

    public oyq(ozi oziVar) {
        ozc ozcVar = new ozc(oziVar);
        this.b = ozcVar;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new oyr(ozcVar, inflater);
        this.e = new CRC32();
    }

    private final void c(oyj oyjVar, long j, long j2) {
        ozd ozdVar = oyjVar.a;
        ogo.b(ozdVar);
        while (true) {
            long j3 = ozdVar.c - ozdVar.b;
            if (j < j3) {
                break;
            }
            ozdVar = ozdVar.f;
            ogo.b(ozdVar);
            j -= j3;
        }
        while (j2 > 0) {
            int i = (int) (ozdVar.b + j);
            int min = (int) Math.min(ozdVar.c - i, j2);
            this.e.update(ozdVar.a, i, min);
            ozdVar = ozdVar.f;
            ogo.b(ozdVar);
            j2 -= min;
            j = 0;
        }
    }

    private static final void d(String str, int i, int i2) {
        if (i2 == i) {
            return;
        }
        String H = ogy.H(nxl.u(i2), 8);
        String H2 = ogy.H(nxl.u(i), 8);
        throw new IOException(str + ": actual 0x" + H + " != expected 0x" + H2);
    }

    @Override // defpackage.ozi
    public final ozk a() {
        return this.b.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0129, code lost:
        if (r0 == 2) goto L49;
     */
    @Override // defpackage.ozi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(oyj oyjVar, long j) {
        long j2;
        long j3;
        long j4;
        byte b = this.a;
        if (b == 0) {
            this.b.x(10L);
            byte c = this.b.b.c(3L);
            int i = (c >> 1) & 1;
            if (i != 0) {
                c(this.b.b, 0L, 10L);
            }
            d("ID1ID2", 8075, this.b.u());
            this.b.y(8L);
            if (((c >> 2) & 1) == 1) {
                this.b.x(2L);
                if (i != 0) {
                    c(this.b.b, 0L, 2L);
                }
                long v = (char) this.b.b.v();
                this.b.x(v);
                if (i != 0) {
                    j4 = v;
                    c(this.b.b, 0L, v);
                } else {
                    j4 = v;
                }
                this.b.y(j4);
            }
            if (((c >> 3) & 1) == 1) {
                long e = this.b.e();
                if (e != -1) {
                    long j5 = e + 1;
                    if (i != 0) {
                        j3 = j5;
                        c(this.b.b, 0L, j5);
                    } else {
                        j3 = j5;
                    }
                    this.b.y(j3);
                } else {
                    throw new EOFException();
                }
            }
            if (((c >> 4) & 1) == 1) {
                long e2 = this.b.e();
                if (e2 != -1) {
                    long j6 = e2 + 1;
                    if (i != 0) {
                        j2 = j6;
                        c(this.b.b, 0L, j6);
                    } else {
                        j2 = j6;
                    }
                    this.b.y(j2);
                } else {
                    throw new EOFException();
                }
            }
            if (i != 0) {
                ozc ozcVar = this.b;
                ozcVar.x(2L);
                d("FHCRC", ozcVar.b.v(), (short) this.e.getValue());
                this.e.reset();
            }
            this.a = (byte) 1;
            b = 1;
        }
        if (b == 1) {
            long j7 = oyjVar.b;
            long b2 = this.d.b(oyjVar, 8192L);
            if (b2 != -1) {
                c(oyjVar, j7, b2);
                return b2;
            }
            this.a = (byte) 2;
        }
        d("CRC", this.b.c(), (int) this.e.getValue());
        d("ISIZE", this.b.c(), (int) this.c.getBytesWritten());
        this.a = (byte) 3;
        if (!this.b.z()) {
            throw new IOException("gzip finished without exhausting source");
        }
        return -1L;
    }

    @Override // defpackage.ozi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }
}
