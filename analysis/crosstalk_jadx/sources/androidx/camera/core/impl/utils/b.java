package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
class b extends FilterOutputStream {

    /* renamed from: e  reason: collision with root package name */
    final OutputStream f2422e;

    /* renamed from: f  reason: collision with root package name */
    private ByteOrder f2423f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f2422e = outputStream;
        this.f2423f = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.f2423f = byteOrder;
    }

    public void b(int i10) {
        this.f2422e.write(i10);
    }

    public void c(int i10) {
        OutputStream outputStream;
        int i11;
        ByteOrder byteOrder = this.f2423f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2422e.write((i10 >>> 0) & 255);
            this.f2422e.write((i10 >>> 8) & 255);
            this.f2422e.write((i10 >>> 16) & 255);
            outputStream = this.f2422e;
            i11 = i10 >>> 24;
        } else if (byteOrder != ByteOrder.BIG_ENDIAN) {
            return;
        } else {
            this.f2422e.write((i10 >>> 24) & 255);
            this.f2422e.write((i10 >>> 16) & 255);
            this.f2422e.write((i10 >>> 8) & 255);
            outputStream = this.f2422e;
            i11 = i10 >>> 0;
        }
        outputStream.write(i11 & 255);
    }

    public void g(short s9) {
        OutputStream outputStream;
        int i10;
        ByteOrder byteOrder = this.f2423f;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2422e.write((s9 >>> 0) & 255);
            outputStream = this.f2422e;
            i10 = s9 >>> 8;
        } else if (byteOrder != ByteOrder.BIG_ENDIAN) {
            return;
        } else {
            this.f2422e.write((s9 >>> 8) & 255);
            outputStream = this.f2422e;
            i10 = s9 >>> 0;
        }
        outputStream.write(i10 & 255);
    }

    public void h(long j10) {
        c((int) j10);
    }

    public void i(int i10) {
        g((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        this.f2422e.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f2422e.write(bArr, i10, i11);
    }
}
