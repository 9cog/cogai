package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
/* compiled from: PG */
/* renamed from: cvr  reason: default package */
/* loaded from: classes.dex */
public final class cvr extends OutputStream {
    public final int b;
    public cvp c;
    public volatile boolean d;
    private final boolean e;
    private final Queue f = new ArrayDeque();
    public final Object a = new Object();
    private long g = 0;

    public cvr(cvp cvpVar, boolean z, int i) {
        this.c = cvpVar;
        this.e = z;
        this.b = i;
    }

    public final long a() {
        long j;
        synchronized (this.a) {
            if (!this.f.isEmpty()) {
                long j2 = 0;
                for (byte[] bArr : this.f) {
                    j2 += bArr.length;
                }
                j = this.g - j2;
            } else {
                j = this.g;
            }
            this.d = true;
        }
        return j;
    }

    public final InputStream b() {
        return this.c.a;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        PipedOutputStream pipedOutputStream;
        this.g += i2;
        if (this.d || this.e) {
            synchronized (this.a) {
                pipedOutputStream = this.c.b;
            }
            if (this.d) {
                while (!this.f.isEmpty()) {
                    byte[] bArr2 = (byte[]) this.f.poll();
                    if (bArr2 != null) {
                        pipedOutputStream.write(bArr2, 0, bArr2.length);
                    }
                }
                pipedOutputStream.write(bArr, i, i2);
            } else if (this.e) {
                if (this.f.size() == 15) {
                    this.f.poll();
                }
                this.f.add(Arrays.copyOfRange(bArr, i, bArr.length + i));
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
