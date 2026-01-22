package defpackage;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: hfo  reason: default package */
/* loaded from: classes.dex */
final class hfo extends FilterInputStream implements InputStreamRetargetInterface {
    final /* synthetic */ hfp a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hfo(hfp hfpVar, InputStream inputStream) {
        super(inputStream);
        this.a = hfpVar;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.a.f.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.a.g();
        this.in.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        this.a.g();
        return this.in.read();
    }

    @Override // j$.io.InputStreamRetargetInterface
    public final /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        this.a.g();
        return this.in.read(bArr);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        this.a.g();
        return this.in.read(bArr, i, i2);
    }
}
