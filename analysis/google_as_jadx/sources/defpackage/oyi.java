package defpackage;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: oyi  reason: default package */
/* loaded from: classes.dex */
public final class oyi extends InputStream implements InputStreamRetargetInterface {
    final /* synthetic */ oyj a;

    public oyi(oyj oyjVar) {
        this.a = oyjVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.a.b, 2147483647L);
    }

    @Override // java.io.InputStream
    public final int read() {
        oyj oyjVar = this.a;
        if (oyjVar.b > 0) {
            return oyjVar.d() & 255;
        }
        return -1;
    }

    public final String toString() {
        oyj oyjVar = this.a;
        Objects.toString(oyjVar);
        return oyjVar.toString().concat(".inputStream()");
    }

    @Override // j$.io.InputStreamRetargetInterface
    public final /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ogo.e(bArr, "sink");
        return this.a.e(bArr, i, i2);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
