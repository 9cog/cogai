package defpackage;

import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: nyy  reason: default package */
/* loaded from: classes.dex */
public final class nyy extends nny {
    private final oyj a;

    public nyy(oyj oyjVar) {
        this.a = oyjVar;
    }

    @Override // defpackage.nny, defpackage.nux, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.w();
    }

    @Override // defpackage.nux
    public final int e() {
        try {
            return this.a.d() & 255;
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // defpackage.nux
    public final int f() {
        return (int) this.a.b;
    }

    @Override // defpackage.nux
    public final nux g(int i) {
        oyj oyjVar = new oyj();
        oyjVar.bV(this.a, i);
        return new nyy(oyjVar);
    }

    @Override // defpackage.nux
    public final void i(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nux
    public final void j(OutputStream outputStream, int i) {
        ogo.e(outputStream, "out");
        oyj oyjVar = this.a;
        long j = i;
        nxl.v(oyjVar.b, 0L, j);
        ozd ozdVar = oyjVar.a;
        while (j > 0) {
            ogo.b(ozdVar);
            int min = (int) Math.min(j, ozdVar.c - ozdVar.b);
            outputStream.write(ozdVar.a, ozdVar.b, min);
            int i2 = ozdVar.b + min;
            ozdVar.b = i2;
            long j2 = min;
            oyjVar.b -= j2;
            j -= j2;
            if (i2 == ozdVar.c) {
                ozd a = ozdVar.a();
                oyjVar.a = a;
                oze.b(ozdVar);
                ozdVar = a;
            }
        }
    }

    @Override // defpackage.nux
    public final void k(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int e = this.a.e(bArr, i, i2);
            if (e != -1) {
                i2 -= e;
                i += e;
            } else {
                throw new IndexOutOfBoundsException(a.ar(i2, "EOF trying to read ", " bytes"));
            }
        }
    }

    @Override // defpackage.nux
    public final void l(int i) {
        try {
            this.a.y(i);
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }
}
