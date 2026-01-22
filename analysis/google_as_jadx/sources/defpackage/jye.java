package defpackage;

import java.io.FilterOutputStream;
import java.io.OutputStream;
/* compiled from: PG */
/* renamed from: jye  reason: default package */
/* loaded from: classes.dex */
public class jye extends FilterOutputStream {
    public jye(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        this.out.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.out.write(bArr, i, i2);
    }
}
