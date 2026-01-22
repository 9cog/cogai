package h5;

import java.io.OutputStream;
/* loaded from: classes.dex */
final class b extends OutputStream {

    /* renamed from: e  reason: collision with root package name */
    private long f9591e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.f9591e;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f9591e++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f9591e += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) > bArr.length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f9591e += i11;
    }
}
