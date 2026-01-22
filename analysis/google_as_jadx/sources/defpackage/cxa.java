package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
/* compiled from: PG */
/* renamed from: cxa  reason: default package */
/* loaded from: classes.dex */
public final class cxa extends OutputStream {
    public cwy b;
    public volatile boolean c;
    private final boolean d;
    private final Queue e = new ArrayDeque();
    public final Object a = new Object();

    public cxa(cwy cwyVar, boolean z) {
        this.b = cwyVar;
        this.d = z;
    }

    public final InputStream a() {
        return this.b.a;
    }

    public final void b() {
        synchronized (this.a) {
            this.c = true;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        PipedOutputStream pipedOutputStream;
        if (this.c || this.d) {
            synchronized (this.a) {
                pipedOutputStream = this.b.b;
            }
            if (this.c) {
                while (!this.e.isEmpty()) {
                    byte[] bArr2 = (byte[]) this.e.poll();
                    if (bArr2 != null) {
                        pipedOutputStream.write(bArr2, 0, bArr2.length);
                    }
                }
                pipedOutputStream.write(bArr, i, i2);
            } else if (this.d) {
                if (this.e.size() == 15) {
                    this.e.poll();
                }
                this.e.add(Arrays.copyOfRange(bArr, i, bArr.length + i));
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
