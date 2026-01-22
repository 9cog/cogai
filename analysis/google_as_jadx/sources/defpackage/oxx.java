package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
/* compiled from: PG */
/* renamed from: oxx  reason: default package */
/* loaded from: classes.dex */
final class oxx extends OutputStream {
    final /* synthetic */ long a;
    final /* synthetic */ oyk b;
    final /* synthetic */ oxy c;
    private long d;

    public oxx(oxy oxyVar, long j, oyk oykVar) {
        this.a = j;
        this.b = oykVar;
        this.c = oxyVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.f = true;
        long j = this.a;
        if (j != -1 && this.d < j) {
            long j2 = this.d;
            throw new ProtocolException("expected " + j + " bytes but received " + j2);
        }
        this.b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        if (this.c.f) {
            return;
        }
        this.b.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        if (this.c.f) {
            throw new IOException("closed");
        }
        long j = i2;
        long j2 = this.a;
        if (j2 != -1 && this.d + j > j2) {
            throw new ProtocolException("expected " + j2 + " bytes but received " + this.d + i2);
        }
        this.d += j;
        try {
            this.b.G(bArr, i, i2);
        } catch (InterruptedIOException e) {
            throw new SocketTimeoutException(e.getMessage());
        }
    }
}
