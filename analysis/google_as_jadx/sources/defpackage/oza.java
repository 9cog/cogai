package defpackage;

import java.nio.ByteBuffer;
/* compiled from: PG */
/* renamed from: oza  reason: default package */
/* loaded from: classes.dex */
public final class oza implements oyk {
    public final ozg a;
    public final oyj b;
    public boolean c;

    public oza(ozg ozgVar) {
        ogo.e(ozgVar, "sink");
        this.a = ozgVar;
        this.b = new oyj();
    }

    @Override // defpackage.oyk
    public final void G(byte[] bArr, int i, int i2) {
        ogo.e(bArr, "source");
        if (!this.c) {
            this.b.G(bArr, i, i2);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyk
    public final void J(int i) {
        if (!this.c) {
            this.b.I(i);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyk
    public final void L(int i) {
        if (!this.c) {
            this.b.K(i);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyk
    public final void M(int i) {
        if (!this.c) {
            oyj oyjVar = this.b;
            ozd t = oyjVar.t(2);
            byte[] bArr = t.a;
            int i2 = t.c;
            bArr[i2] = (byte) ((i >>> 8) & 255);
            bArr[i2 + 1] = (byte) (i & 255);
            t.c = i2 + 2;
            oyjVar.b += 2;
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.oyk
    public final void S(String str) {
        ogo.e(str, "string");
        if (!this.c) {
            this.b.R(str);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.ozg
    public final ozk a() {
        return this.a.a();
    }

    @Override // defpackage.ozg
    public final void bV(oyj oyjVar, long j) {
        ogo.e(oyjVar, "source");
        if (!this.c) {
            this.b.bV(oyjVar, j);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void c() {
        if (!this.c) {
            long g = this.b.g();
            if (g > 0) {
                this.a.bV(this.b, g);
                return;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, defpackage.ozg
    public final void close() {
        Throwable th;
        if (!this.c) {
            try {
                oyj oyjVar = this.b;
                long j = oyjVar.b;
                th = null;
                if (j > 0) {
                    this.a.bV(oyjVar, j);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.a.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // defpackage.oyk, defpackage.ozg, java.io.Flushable
    public final void flush() {
        if (!this.c) {
            oyj oyjVar = this.b;
            long j = oyjVar.b;
            if (j > 0) {
                this.a.bV(oyjVar, j);
            }
            this.a.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        if (!this.c) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "buffer(" + this.a + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        ogo.e(byteBuffer, "source");
        if (!this.c) {
            int write = this.b.write(byteBuffer);
            c();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
