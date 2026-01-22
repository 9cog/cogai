package defpackage;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ozb  reason: default package */
/* loaded from: classes.dex */
public final class ozb extends InputStream implements InputStreamRetargetInterface {
    final /* synthetic */ ozc a;

    public ozb(ozc ozcVar) {
        this.a = ozcVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        ozc ozcVar = this.a;
        if (!ozcVar.c) {
            return (int) Math.min(ozcVar.b.b, 2147483647L);
        }
        throw new IOException("closed");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        ozc ozcVar = this.a;
        if (!ozcVar.c) {
            oyj oyjVar = ozcVar.b;
            if (oyjVar.b == 0 && ozcVar.a.b(oyjVar, 8192L) == -1) {
                return -1;
            }
            return this.a.b.d() & 255;
        }
        throw new IOException("closed");
    }

    public final String toString() {
        ozc ozcVar = this.a;
        Objects.toString(ozcVar);
        return ozcVar.toString().concat(".inputStream()");
    }

    @Override // j$.io.InputStreamRetargetInterface
    public final /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ogo.e(bArr, "data");
        if (!this.a.c) {
            nxl.v(bArr.length, i, i2);
            ozc ozcVar = this.a;
            oyj oyjVar = ozcVar.b;
            if (oyjVar.b == 0 && ozcVar.a.b(oyjVar, 8192L) == -1) {
                return -1;
            }
            return this.a.b.e(bArr, i, i2);
        }
        throw new IOException("closed");
    }
}
